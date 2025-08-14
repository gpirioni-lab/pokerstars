package oe;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class e {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f27611e;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final Map<Character, e> f27612f = new LinkedHashMap();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final e f27613g;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final char f27614a;

    /* renamed from: b  reason: collision with root package name */
    private final int f27615b;

    /* renamed from: c  reason: collision with root package name */
    private final int f27616c;

    /* renamed from: d  reason: collision with root package name */
    private final float f27617d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final void b(e eVar) {
            e.f27612f.put(Character.valueOf(eVar.f27614a), eVar);
        }

        @NotNull
        public final e c(char c10) {
            e eVar = (e) e.f27612f.get(Character.valueOf(c10));
            return eVar == null ? d() : eVar;
        }

        @NotNull
        public final e d() {
            return e.f27613g;
        }
    }

    static {
        a aVar = new a((DefaultConstructorMarker) null);
        f27611e = aVar;
        e eVar = new e('1', 1, 1);
        f27613g = eVar;
        aVar.b(eVar);
        aVar.b(new e('2', 2, 1));
        aVar.b(new e('3', 1, 2));
        aVar.b(new e('4', 3, 1));
        aVar.b(new e('5', 3, 2));
        aVar.b(new e('6', 2, 3));
    }

    private e(char c10, int i10, int i11) {
        this.f27614a = c10;
        this.f27615b = i10;
        this.f27616c = i11;
        this.f27617d = ((float) i10) / ((float) i11);
    }

    public final float d() {
        return this.f27617d;
    }

    public final int e() {
        return this.f27616c;
    }

    public final int f() {
        return this.f27615b;
    }

    @NotNull
    public String toString() {
        return String.valueOf(this.f27614a);
    }
}
