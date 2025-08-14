package ln;

import org.jetbrains.annotations.NotNull;

final class h1 implements t1 {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f43775a;

    public h1(boolean z10) {
        this.f43775a = z10;
    }

    public l2 b() {
        return null;
    }

    public boolean isActive() {
        return this.f43775a;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Empty{");
        sb2.append(isActive() ? "Active" : "New");
        sb2.append('}');
        return sb2.toString();
    }
}
