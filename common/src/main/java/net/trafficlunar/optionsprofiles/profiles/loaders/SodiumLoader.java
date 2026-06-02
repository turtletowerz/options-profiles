package net.trafficlunar.optionsprofiles.profiles.loaders;

import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.caffeinemc.mods.sodium.client.SodiumClientMod;
import net.caffeinemc.mods.sodium.client.gui.SodiumOptions;
import net.caffeinemc.mods.sodium.client.render.chunk.DeferMode;
import net.caffeinemc.mods.sodium.client.render.chunk.translucent_sorting.QuadSplittingMode;
import net.trafficlunar.optionsprofiles.OptionsProfilesMod;

import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Modifier;
import java.nio.file.Path;

public class SodiumLoader {
    private static final Gson GSON = new GsonBuilder()
            .setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES)
            .excludeFieldsWithModifiers(Modifier.PRIVATE)
            .create();

    public static void load(Path file) {
        try (FileReader reader = new FileReader(file.toFile())) {
            Configuration configuration = GSON.fromJson(reader, Configuration.class);

            apply(configuration);
        } catch (IOException e) {
            OptionsProfilesMod.LOGGER.error("An error occurred when loading Sodium's configuration", e);
        }
    }

    private static void apply(Configuration configuration) {
        SodiumOptions options = SodiumClientMod.options();

        options.quality.hiddenFluidCulling = configuration.quality.hidden_fluid_culling;
        options.quality.improvedFluidShaping = configuration.quality.improved_fluid_shaping;

        options.advanced.enableMemoryTracing = configuration.advanced.enable_memory_tracing;
        options.advanced.useAdvancedStagingBuffers = configuration.advanced.use_advanced_staging_buffers;
        options.advanced.cpuRenderAheadLimit = configuration.advanced.cpu_render_ahead_limit;

        options.performance.chunkBuilderThreads = configuration.performance.chunk_builder_threads;
        options.performance.chunkBuildDeferMode = configuration.performance.chunk_build_defer_mode;
        options.performance.animateOnlyVisibleTextures = configuration.performance.animate_only_visible_textures;
        options.performance.useEntityCulling = configuration.performance.use_entity_culling;
        options.performance.useFogOcclusion = configuration.performance.use_fog_occlusion;
        options.performance.useBlockFaceCulling = configuration.performance.use_block_face_culling;
        options.performance.useNoErrorGLContext = configuration.performance.use_no_error_g_l_context;
        options.performance.quadSplittingMode = configuration.performance.quad_splitting_mode;

        options.notifications.hasClearedDonationButton = configuration.notifications.has_cleared_donation_button;
        options.notifications.hasSeenDonationPrompt = configuration.notifications.has_seen_donation_prompt;
        options.notifications.hasEditedFullscreenOption = configuration.notifications.has_edited_fullscreen_option;

        options.debug.terrainSortingEnabled = configuration.debug.terrain_sorting_enabled;

        try {
            SodiumOptions.writeToDisk(options);
        } catch (IOException e) {
            OptionsProfilesMod.LOGGER.error("An error occurred when loading Sodium's configuration", e);
        }
    }

    public static class Configuration {
        public Quality quality;
        public Advanced advanced;
        public Performance performance;
        public Notifications notifications;
        public Debug debug;

        public static class Quality {
            public boolean hidden_fluid_culling;
            public boolean improved_fluid_shaping;
        }

        public static class Advanced {
            public boolean enable_memory_tracing;
            public boolean use_advanced_staging_buffers;
            public int cpu_render_ahead_limit;
        }

        public static class Performance {
            public int chunk_builder_threads;
            public DeferMode chunk_build_defer_mode;
            public boolean animate_only_visible_textures;
            public boolean use_entity_culling;
            public boolean use_fog_occlusion;
            public boolean use_block_face_culling;
            public boolean use_no_error_g_l_context;
            public QuadSplittingMode quad_splitting_mode;
        }

        public static class Notifications {
            public boolean has_cleared_donation_button;
            public boolean has_seen_donation_prompt;
            public boolean has_edited_fullscreen_option;
        }

        public static class Debug {
            public boolean terrain_sorting_enabled;
        }
    }
}
