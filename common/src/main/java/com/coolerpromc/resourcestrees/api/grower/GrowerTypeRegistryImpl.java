package com.coolerpromc.resourcestrees.api.grower;

import com.coolerpromc.resourcestrees.Constants;
import com.coolerpromc.resourcestrees.platform.Services;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.serialization.JsonOps;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.level.block.grower.TreeGrower;
import org.apache.commons.io.IOUtils;
import org.jetbrains.annotations.ApiStatus;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

@ApiStatus.Internal
public class GrowerTypeRegistryImpl implements IGrowerTypeRegistry{
    public static final GrowerTypeRegistryImpl INSTANCE = new GrowerTypeRegistryImpl();

    /**
     * The vanilla growers, by the name they used to be registered under in {@code TreeGrower.GROWERS}, which
     * Minecraft removed in 26.4. Tree types referencing a vanilla grower name ("oak", "birch", ...) resolve
     * through here; a registered {@link GrowerType} with the same name overrides it.
     */
    private static final Map<String, TreeGrower> VANILLA_GROWERS = Map.ofEntries(
            Map.entry("oak", TreeGrower.OAK),
            Map.entry("spruce", TreeGrower.SPRUCE),
            Map.entry("mangrove", TreeGrower.MANGROVE),
            Map.entry("azalea", TreeGrower.AZALEA),
            Map.entry("birch", TreeGrower.BIRCH),
            Map.entry("jungle", TreeGrower.JUNGLE),
            Map.entry("acacia", TreeGrower.ACACIA),
            Map.entry("cherry", TreeGrower.CHERRY),
            Map.entry("dark_oak", TreeGrower.DARK_OAK),
            Map.entry("pale_oak", TreeGrower.PALE_OAK),
            Map.entry("poplar", TreeGrower.POPLAR)
    );

    public static void registerGrowerTypes(){
        Services.PLATFORM.plugins().forEach(plugin -> {
            try{
                plugin.registerGrowerType(INSTANCE);
            }
            catch (Exception e){
                Constants.LOG.error("Plugin failed: {}", plugin.getClass().getName(), e);
            }
        });

        registerFromConfig();

        GrowerTypes.GROWER_BY_NAME.putAll(VANILLA_GROWERS);
        GrowerTypes.getTypes().forEach(type -> GrowerTypes.GROWER_BY_NAME.put(type.name(), new TreeGrower(WeightedList.of(type.trees()), WeightedList.of(type.megaTrees()), WeightedList.of(type.flowerTrees()), type.shortestTreeType().orElse(null))));
    }

    private static void registerFromConfig(){
        File dir = Services.PLATFORM.getConfigDir().resolve("resourcestrees/grower_type/").toFile();
        if (!dir.exists() && dir.mkdirs()) {
            Constants.LOG.info("Created /config/resourcestrees/grower_type/ directory");
        }

        try (var paths = Files.walk(dir.toPath())) {
            List<File> files = paths.filter(Files::isRegularFile).filter(path -> path.toString().toLowerCase().endsWith(".json")).map(Path::toFile).toList();

            for (File file : files) {
                InputStreamReader reader = null;
                String name = null;
                GrowerType growerType = null;

                try {
                    reader = new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8);
                    JsonObject json = JsonParser.parseReader(reader).getAsJsonObject();
                    name = file.getName().replace(".json", "");

                    growerType = GrowerType.CODEC.parse(JsonOps.INSTANCE, json).getOrThrow();

                    reader.close();
                } catch (Exception e) {
                    Constants.LOG.error("Something is wrong when registering {} tree type.", name, e);
                } finally {
                    IOUtils.closeQuietly(reader);
                }

                if (growerType != null){
                    GrowerTypes.TYPES.add(growerType);
                    GrowerTypes.TYPE_BY_NAME.put(growerType.name(), growerType);
                }
            }
        } catch (Exception e) {
            Constants.LOG.error("Something is wrong when registering tree type.", e);
        }
    }

    @Override
    public void register(GrowerType growerType) {
        GrowerTypes.TYPES.add(growerType);
        GrowerTypes.TYPE_BY_NAME.put(growerType.name(), growerType);
    }
}
