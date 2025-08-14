package kotlinx.serialization.internal;

import java.lang.Enum;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import kotlinx.serialization.descriptors.f;
import org.jetbrains.annotations.NotNull;
import sk.m;
import wn.c;
import wn.k;
import yn.e;

@Metadata(bv = {}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\r\b\u0001\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0012\u001a\u00020\u0004H\u0016R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001d\u001a\u00020\u00068VX\u0002¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lkotlinx/serialization/internal/e0;", "", "T", "Lwn/c;", "", "serialName", "Lkotlinx/serialization/descriptors/f;", "c", "Lyn/f;", "encoder", "value", "", "e", "(Lyn/f;Ljava/lang/Enum;)V", "Lyn/e;", "decoder", "d", "(Lyn/e;)Ljava/lang/Enum;", "toString", "", "a", "[Ljava/lang/Enum;", "values", "b", "Lkotlinx/serialization/descriptors/f;", "overriddenDescriptor", "Lsk/m;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "(Ljava/lang/String;[Ljava/lang/Enum;)V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public final class e0<T extends Enum<T>> implements c<T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final T[] f43495a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public f f43496b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final m f43497c;

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "T", "Lkotlinx/serialization/descriptors/f;", "b", "()Lkotlinx/serialization/descriptors/f;"}, k = 3, mv = {1, 7, 1})
    static final class a extends t implements Function0<f> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ e0<T> f43498l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ String f43499m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(e0<T> e0Var, String str) {
            super(0);
            this.f43498l = e0Var;
            this.f43499m = str;
        }

        @NotNull
        /* renamed from: b */
        public final f invoke() {
            f b10 = this.f43498l.f43496b;
            return b10 == null ? this.f43498l.c(this.f43499m) : b10;
        }
    }

    public e0(@NotNull String str, @NotNull T[] tArr) {
        this.f43495a = tArr;
        this.f43497c = o.a(new a(this, str));
    }

    /* access modifiers changed from: private */
    public final f c(String str) {
        d0 d0Var = new d0(str, this.f43495a.length);
        for (T name : this.f43495a) {
            PluginGeneratedSerialDescriptor.l(d0Var, name.name(), false, 2, (Object) null);
        }
        return d0Var;
    }

    @NotNull
    /* renamed from: d */
    public T deserialize(@NotNull e eVar) {
        int e10 = eVar.e(getDescriptor());
        boolean z10 = false;
        if (e10 >= 0 && e10 < this.f43495a.length) {
            z10 = true;
        }
        if (z10) {
            return this.f43495a[e10];
        }
        throw new k(e10 + " is not among valid " + getDescriptor().h() + " enum values, values size is " + this.f43495a.length);
    }

    /* renamed from: e */
    public void serialize(@NotNull yn.f fVar, @NotNull T t10) {
        int R = m.R(this.f43495a, t10);
        if (R != -1) {
            fVar.k(getDescriptor(), R);
            return;
        }
        throw new k(t10 + " is not a valid enum " + getDescriptor().h() + ", must be one of " + Arrays.toString(this.f43495a));
    }

    @NotNull
    public f getDescriptor() {
        return (f) this.f43497c.getValue();
    }

    @NotNull
    public String toString() {
        return "kotlinx.serialization.internal.EnumSerializer<" + getDescriptor().h() + '>';
    }
}
