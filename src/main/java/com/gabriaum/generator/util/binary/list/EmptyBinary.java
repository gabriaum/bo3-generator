package com.gabriaum.generator.util.binary.list;

import com.gabriaum.generator.util.binary.Binary;
import com.gabriaum.generator.util.binary.block.BinaryBlock;
import com.gabriaum.generator.util.binary.handle.BlockHandle;
import org.bukkit.Location;

import java.util.Collections;
import java.util.Set;

public class EmptyBinary extends Binary {

    @Override
    public Set<BinaryBlock> getBlocks() {
        return Collections.emptySet();
    }

    @Override
    public void handleSpawn(Location location, BlockHandle blockHandle) {
        super.handleSpawn(location, blockHandle);
    }
}