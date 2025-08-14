package kotlinx.serialization.internal;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Metadata;
import kotlinx.serialization.descriptors.e;
import kotlinx.serialization.descriptors.f;
import org.jetbrains.annotations.NotNull;
import sk.i;

@Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0014\u001a\u00020\u0006\u0012\u0006\u0010\u001a\u001a\u00020\u0015¢\u0006\u0004\b\u001e\u0010\u001fJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0006H\u0016J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\f\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0010\u001a\u00020\u0006H\u0016R\u001a\u0010\u0014\u001a\u00020\u00068\u0016X\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u001a\u001a\u00020\u00158\u0016X\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u00048VX\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lkotlinx/serialization/internal/v1;", "Lkotlinx/serialization/descriptors/f;", "", "a", "", "index", "", "e", "name", "c", "", "i", "g", "", "", "f", "toString", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "serialName", "Lkotlinx/serialization/descriptors/e;", "b", "Lkotlinx/serialization/descriptors/e;", "j", "()Lkotlinx/serialization/descriptors/e;", "kind", "d", "()I", "elementsCount", "<init>", "(Ljava/lang/String;Lkotlinx/serialization/descriptors/e;)V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public final class v1 implements f {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f43598a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final e f43599b;

    public v1(@NotNull String str, @NotNull e eVar) {
        this.f43598a = str;
        this.f43599b = eVar;
    }

    private final Void a() {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public boolean b() {
        return f.a.c(this);
    }

    public int c(@NotNull String str) {
        a();
        throw new i();
    }

    public int d() {
        return 0;
    }

    @NotNull
    public String e(int i10) {
        a();
        throw new i();
    }

    @NotNull
    public List<Annotation> f(int i10) {
        a();
        throw new i();
    }

    @NotNull
    public f g(int i10) {
        a();
        throw new i();
    }

    @NotNull
    public List<Annotation> getAnnotations() {
        return f.a.a(this);
    }

    @NotNull
    public String h() {
        return this.f43598a;
    }

    public boolean i(int i10) {
        a();
        throw new i();
    }

    public boolean isInline() {
        return f.a.b(this);
    }

    @NotNull
    /* renamed from: j */
    public e getKind() {
        return this.f43599b;
    }

    @NotNull
    public String toString() {
        return "PrimitiveDescriptor(" + h() + ')';
    }
}
