package com.gabriaum.generator.manager;

import com.google.common.collect.ImmutableList;
import com.gabriaum.generator.GeneratorMain;
import org.jetbrains.annotations.NotNull;

import java.io.File;
import java.util.List;

public class StructureManager {

    private final GeneratorMain plugin;

    public StructureManager(GeneratorMain plugin) {
        this.plugin = plugin;
    }

    public File getStructureDirectory() {
        return new File(plugin.getDataFolder(), "BO3");
    }

    @NotNull
    public List<File> getStructureFiles() {
        File[] files = getStructureDirectory().listFiles((dir, name) -> name.endsWith(".bo3"));
        if (files == null) {
            return ImmutableList.of();
        }

        return ImmutableList.copyOf(files);
    }

    public File getStructureFile(String name) {
        return new File(plugin.getDataFolder(), name + ".bo3");
    }

}
