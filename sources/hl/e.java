package hl;

import java.lang.Comparable;
import org.jetbrains.annotations.NotNull;

public interface e<T extends Comparable<? super T>> extends f<T> {
    boolean b(@NotNull T t10, @NotNull T t11);

    boolean contains(@NotNull T t10);

    boolean isEmpty();
}
