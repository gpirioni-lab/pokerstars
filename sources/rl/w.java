package rl;

import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;

public final class w implements v {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final List<x> f46327a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Set<x> f46328b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final List<x> f46329c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Set<x> f46330d;

    public w(@NotNull List<x> list, @NotNull Set<x> set, @NotNull List<x> list2, @NotNull Set<x> set2) {
        this.f46327a = list;
        this.f46328b = set;
        this.f46329c = list2;
        this.f46330d = set2;
    }

    @NotNull
    public List<x> a() {
        return this.f46327a;
    }

    @NotNull
    public List<x> b() {
        return this.f46329c;
    }

    @NotNull
    public Set<x> c() {
        return this.f46328b;
    }
}
