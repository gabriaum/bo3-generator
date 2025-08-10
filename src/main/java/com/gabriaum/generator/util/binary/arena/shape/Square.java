package com.gabriaum.generator.util.binary.arena.shape;

import lombok.Getter;
import com.gabriaum.generator.util.binary.arena.BinaryArena;
import com.gabriaum.generator.util.binary.handle.BlockHandle;
import com.gabriaum.generator.util.worldedit.api.WorldEditAPI;
import com.gabriaum.generator.util.worldedit.pattern.Pattern;
import org.bukkit.Location;

import java.util.List;
import java.util.Random;

@Getter
public class Square extends BinaryArena {

    private final List<Pattern> patterns;

    private final boolean roof, ground;

    public Square(int size, int height, List<Pattern> patterns, boolean roof, boolean ground) {
        super(size, height);

        this.patterns = patterns;
        this.roof = roof;
        this.ground = ground;
    }

    @Override
    public void handleSpawn(Location location, BlockHandle blockHandle) {

        int size = getSize();

        for (int y = 0; y <= getHeight(); y++) {
            if (ground && y == 0) {
                for (int x = -size; x <= size; x++) {
                    for (int z = -size; z <= size; z++) {

                        Location loc = location.clone().add(x, y, z);

                        Pattern pattern = patterns.get(new Random().nextInt(patterns.size()));

                        if (blockHandle.canPlace(loc, pattern)) {
                            WorldEditAPI.getInstance().setBlock(loc, pattern.getMaterial(), pattern.getData());
                        }
                    }
                }

            } else {

                for (int x = -size; x <= size; x++) {

                    Location loc = location.clone().add(x, y, size), minusLoc = location.clone().add(x, y, -size);

                    Pattern pattern = patterns.get(new Random().nextInt(patterns.size()));

                    if (blockHandle.canPlace(loc, pattern)) {
                        WorldEditAPI.getInstance().setBlock(loc, pattern.getMaterial(), pattern.getData());
                    }

                    pattern = patterns.get(new Random().nextInt(patterns.size()));

                    if (blockHandle.canPlace(minusLoc, pattern)) {
                        WorldEditAPI.getInstance().setBlock(minusLoc, pattern.getMaterial(), pattern.getData());
                    }
                }

                for (int z = -size; z <= size; z++) {

                    Location loc = location.clone().add(size, y, z), minusLoc = location.clone().add(-size, y, z);

                    Pattern pattern = patterns.get(new Random().nextInt(patterns.size()));

                    if (blockHandle.canPlace(loc, pattern)) {
                        WorldEditAPI.getInstance().setBlock(loc, pattern.getMaterial(), pattern.getData());
                    }

                    pattern = patterns.get(new Random().nextInt(patterns.size()));

                    if (blockHandle.canPlace(minusLoc, pattern)) {
                        WorldEditAPI.getInstance().setBlock(minusLoc, pattern.getMaterial(), pattern.getData());
                    }
                }

                if (roof && y == getHeight()) {
                    for (int x = -size; x <= size; x++) {
                        for (int z = -size; z <= size; z++) {

                            Location loc = location.clone().add(x, y, z);

                            Pattern pattern = patterns.get(new Random().nextInt(patterns.size()));

                            if (blockHandle.canPlace(loc, pattern)) {
                                WorldEditAPI.getInstance().setBlock(loc, pattern.getMaterial(), pattern.getData());
                            }
                        }
                    }
                }
            }
        }
    }
}