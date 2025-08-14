package hl;

import kotlin.collections.o;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import xk.c;

public class a implements Iterable<Character>, dl.a {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final C0669a f38707d = new C0669a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final char f38708a;

    /* renamed from: b  reason: collision with root package name */
    private final char f38709b;

    /* renamed from: c  reason: collision with root package name */
    private final int f38710c;

    /* renamed from: hl.a$a  reason: collision with other inner class name */
    public static final class C0669a {
        private C0669a() {
        }

        public /* synthetic */ C0669a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public a(char c10, char c11, int i10) {
        if (i10 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        } else if (i10 != Integer.MIN_VALUE) {
            this.f38708a = c10;
            this.f38709b = (char) c.c(c10, c11, i10);
            this.f38710c = i10;
        } else {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
    }

    public final char d() {
        return this.f38708a;
    }

    public final char e() {
        return this.f38709b;
    }

    @NotNull
    /* renamed from: f */
    public o iterator() {
        return new b(this.f38708a, this.f38709b, this.f38710c);
    }
}
