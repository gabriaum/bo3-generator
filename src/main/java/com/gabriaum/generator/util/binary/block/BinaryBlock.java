package com.gabriaum.generator.util.binary.block;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import com.gabriaum.generator.util.worldedit.pattern.Pattern;

@Getter
@RequiredArgsConstructor
public class BinaryBlock {

    protected final int x, y, z;

    protected final Pattern pattern;
}