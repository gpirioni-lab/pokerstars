package androidx.lifecycle;

import androidx.lifecycle.u0;
import androidx.lifecycle.x0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import kotlin.reflect.d;
import o2.a;
import org.jetbrains.annotations.NotNull;
import sk.m;

public final class w0<VM extends u0> implements m<VM> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final d<VM> f5998a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Function0<a1> f5999b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Function0<x0.b> f6000c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Function0<o2.a> f6001d;

    /* renamed from: e  reason: collision with root package name */
    private VM f6002e;

    static final class a extends t implements Function0<a.C0185a> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f6003l = new a();

        a() {
            super(0);
        }

        @NotNull
        /* renamed from: b */
        public final a.C0185a invoke() {
            return a.C0185a.f13160b;
        }
    }

    public w0(@NotNull d<VM> dVar, @NotNull Function0<? extends a1> function0, @NotNull Function0<? extends x0.b> function02) {
        this(dVar, function0, function02, (Function0) null, 8, (DefaultConstructorMarker) null);
    }

    public w0(@NotNull d<VM> dVar, @NotNull Function0<? extends a1> function0, @NotNull Function0<? extends x0.b> function02, @NotNull Function0<? extends o2.a> function03) {
        this.f5998a = dVar;
        this.f5999b = function0;
        this.f6000c = function02;
        this.f6001d = function03;
    }

    @NotNull
    /* renamed from: a */
    public VM getValue() {
        VM vm2 = this.f6002e;
        if (vm2 != null) {
            return vm2;
        }
        VM a10 = new x0(this.f5999b.invoke(), this.f6000c.invoke(), this.f6001d.invoke()).a(bl.a.b(this.f5998a));
        this.f6002e = a10;
        return a10;
    }

    public boolean isInitialized() {
        return this.f6002e != null;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w0(d dVar, Function0 function0, Function0 function02, Function0 function03, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(dVar, function0, function02, (i10 & 8) != 0 ? a.f6003l : function03);
    }
}
