package hl;

import java.lang.Comparable;
import org.jetbrains.annotations.NotNull;

public interface f<T extends Comparable<? super T>> {
    @NotNull
    T c();

    @NotNull
    T getStart();

    boolean isEmpty();
}
