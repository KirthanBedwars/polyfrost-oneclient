

package net.fabricmc.loom.util;

import java.io.Serializable;

public record Pair<L, R>(L left, R right) implements Serializable {
}
