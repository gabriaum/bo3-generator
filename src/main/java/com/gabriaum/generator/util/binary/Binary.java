package com.gabriaum.generator.util.binary;

import lombok.Getter;
import lombok.Setter;
import com.gabriaum.generator.util.binary.block.BinaryBlock;
import com.gabriaum.generator.util.binary.handle.BlockHandle;
import com.gabriaum.generator.util.worldedit.api.WorldEditAPI;
import com.gabriaum.generator.util.worldedit.pattern.Pattern;
import org.bukkit.Location;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
public class Binary {

    private final Set<BinaryBlock> blocks = new HashSet<>();

    private boolean hidden;

    public void addBlock(BinaryBlock block) {
        blocks.add(block);
    }

    public void removeBlock(BinaryBlock block) {
        blocks.remove(block);
    }

    public void handleSpawn(Location location, BlockHandle blockHandle) {

        for (BinaryBlock binaryBlock : getBlocks()) {
            Location block = location.clone().add(binaryBlock.getX(), binaryBlock.getY(), binaryBlock.getZ());

            Pattern pattern = binaryBlock.getPattern();

            if (blockHandle.canPlace(block, pattern)) {
                WorldEditAPI.getInstance().setBlock(block, pattern.getMaterial(), pattern.getData());
            }
        }
    }
}