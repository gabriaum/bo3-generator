package com.gabriaum.generator.util.binary.handle;

import com.gabriaum.generator.util.worldedit.pattern.Pattern;
import org.bukkit.Location;

public interface BlockHandle {

    boolean canPlace(Location location, Pattern pattern);
}