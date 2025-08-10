package com.gabriaum.generator.util.binary.reader;

import lombok.RequiredArgsConstructor;
import com.gabriaum.generator.util.binary.Binary;
import com.gabriaum.generator.util.binary.block.BinaryBlock;
import com.gabriaum.generator.util.binary.list.EmptyBinary;
import com.gabriaum.generator.util.worldedit.pattern.Pattern;
import org.bukkit.Material;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

@RequiredArgsConstructor
public class BinaryReader {

    private final File file;

    public Binary read() {

        Binary binary = new Binary();

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();

                if (line.startsWith("#")) {
                    continue;
                }

                if (line.startsWith("hide();")) {
                    binary.setHidden(true);
                    continue;
                }

                if (line.startsWith("Block(")) {
                    line = line.substring("Block(".length(), line.length() - 1);

                    String[] arr = line.split(",");

                    int x = Integer.parseInt(arr[0]);
                    int y = Integer.parseInt(arr[1]);
                    int z = Integer.parseInt(arr[2]);

                    String rawMats = arr[3];

                    Material material;
                    byte data = 0;

                    if (rawMats.contains(":")) {
                        String[] mats = arr[3].split(":");

                        material = Material.valueOf(mats[0]);

                        data = Byte.parseByte(mats[1]);

                    } else {
                        material = Material.valueOf(rawMats);
                    }

                    binary.addBlock(new BinaryBlock(x, y, z, Pattern.of(material, data)));
                }
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();

            return new EmptyBinary();
        }

        return binary;
    }
}