package com.gabriaum.generator.util.binary.arena.file;

import lombok.AllArgsConstructor;
import lombok.Getter;
import com.gabriaum.generator.util.binary.Binary;
import com.gabriaum.generator.util.binary.arena.BinaryArena;
import com.gabriaum.generator.util.binary.handle.BlockHandle;
import com.gabriaum.generator.util.binary.reader.BinaryReader;
import org.apache.commons.lang3.StringUtils;
import org.bukkit.Location;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Getter
@AllArgsConstructor
public class BinaryFileArena extends BinaryArena {

    @Getter
    private final List<BinaryFileArena> loadedArenas = new ArrayList<>();

    private final String name;

    private final Binary binary;

    public BinaryFileArena(File file) {
        this.name = StringUtils.replace(file.getName(), ".bo3", "");
        this.binary = new BinaryReader(file).read();
    }

    @Override
    public void handleSpawn(Location location, BlockHandle blockHandle) {
        getBinary().handleSpawn(location, blockHandle);
    }

    public void load(File directory) {

        if (directory.exists() && directory.isDirectory()) {
            File[] files = directory.listFiles();

            if (files == null) {
                return;
            }

            for (File file : files) {

                if (file.isDirectory()) {
                    load(file);
                    continue;
                }

                loadedArenas.add(new BinaryFileArena(file));
            }

        } else if (directory.exists()) {
            loadedArenas.add(new BinaryFileArena(directory));
        }
    }

    public BinaryFileArena getArena(String name) {
        return loadedArenas.stream().filter(binaryFileArena -> binaryFileArena.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }

    @Override
    public String toString() {
        return "BinaryFileArena{" +
                "loadedArenas=" + loadedArenas +
                ", name='" + name + '\'' +
                ", binary=" + binary +
                '}';
    }
}