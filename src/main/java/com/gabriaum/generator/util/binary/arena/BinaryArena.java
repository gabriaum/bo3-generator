package com.gabriaum.generator.util.binary.arena;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.gabriaum.generator.util.binary.handle.BlockHandle;
import org.bukkit.Location;

@Getter
@Setter
@NoArgsConstructor
public abstract class BinaryArena {

    private int size, height;

    public BinaryArena(int size, int height) {
        this.size = size;
        this.height = height;
    }

    public abstract void handleSpawn(Location location, BlockHandle blockHandle);

    @Override
    public String toString() {
        return "BinaryArena{" +
                "size=" + size +
                ", height=" + height +
                '}';
    }
}