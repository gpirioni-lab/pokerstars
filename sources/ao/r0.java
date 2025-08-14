package ao;

import bo.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.d;
import kotlinx.serialization.descriptors.e;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.descriptors.i;
import kotlinx.serialization.descriptors.j;
import org.jetbrains.annotations.NotNull;
import wn.b;
import wn.c;
import wn.l;

@Metadata(bv = {}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u001f\u001a\u00020\u001d\u0012\u0006\u0010\"\u001a\u00020\u0019¢\u0006\u0004\b#\u0010$J\u001c\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0002J\u001c\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0002JB\u0010\u0010\u001a\u00020\u0006\"\b\b\u0000\u0010\n*\u00020\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042 \u0010\u000f\u001a\u001c\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e0\r\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e0\fH\u0016JF\u0010\u0015\u001a\u00020\u0006\"\b\b\u0000\u0010\u0011*\u00020\t\"\b\b\u0001\u0010\u0012*\u00028\u00002\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u00042\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u000eH\u0016J<\u0010\u0018\u001a\u00020\u0006\"\b\b\u0000\u0010\u0011*\u00020\t2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u001a\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00160\fH\u0016J@\u0010\u001c\u001a\u00020\u0006\"\b\b\u0000\u0010\u0011*\u00020\t2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u001e\u0010\u001b\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0012\u000e\u0012\f\u0012\u0006\b\u0001\u0012\u00028\u0000\u0018\u00010\u001a0\fH\u0016R\u0014\u0010\u001f\u001a\u00020\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001eR\u0014\u0010\"\u001a\u00020\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006%"}, d2 = {"Lao/r0;", "Lbo/g;", "Lkotlinx/serialization/descriptors/f;", "descriptor", "Lkotlin/reflect/d;", "actualClass", "", "g", "f", "", "T", "kClass", "Lkotlin/Function1;", "", "Lwn/c;", "provider", "e", "Base", "Sub", "baseClass", "actualSerializer", "d", "Lwn/l;", "defaultSerializerProvider", "c", "", "Lwn/b;", "defaultDeserializerProvider", "a", "", "Z", "useArrayPolymorphism", "b", "Ljava/lang/String;", "discriminator", "<init>", "(ZLjava/lang/String;)V", "kotlinx-serialization-json"}, k = 1, mv = {1, 7, 1})
public final class r0 implements g {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f41232a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f41233b;

    public r0(boolean z10, @NotNull String str) {
        this.f41232a = z10;
        this.f41233b = str;
    }

    private final void f(f fVar, d<?> dVar) {
        int d10 = fVar.d();
        int i10 = 0;
        while (i10 < d10) {
            String e10 = fVar.e(i10);
            if (!Intrinsics.a(e10, this.f41233b)) {
                i10++;
            } else {
                throw new IllegalArgumentException("Polymorphic serializer for " + dVar + " has property '" + e10 + "' that conflicts with JSON class discriminator. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism");
            }
        }
    }

    private final void g(f fVar, d<?> dVar) {
        i kind = fVar.getKind();
        if ((kind instanceof kotlinx.serialization.descriptors.d) || Intrinsics.a(kind, i.a.f43442a)) {
            throw new IllegalArgumentException("Serializer for " + dVar.n() + " can't be registered as a subclass for polymorphic serialization because its kind " + kind + " is not concrete. To work with multiple hierarchies, register it as a base class.");
        } else if (!this.f41232a) {
            if (Intrinsics.a(kind, j.b.f43445a) || Intrinsics.a(kind, j.c.f43446a) || (kind instanceof e) || (kind instanceof i.b)) {
                throw new IllegalArgumentException("Serializer for " + dVar.n() + " of kind " + kind + " cannot be serialized polymorphically with class discriminator.");
            }
        }
    }

    public <Base> void a(@NotNull d<Base> dVar, @NotNull Function1<? super String, ? extends b<? extends Base>> function1) {
    }

    public <T> void b(@NotNull d<T> dVar, @NotNull c<T> cVar) {
        g.a.a(this, dVar, cVar);
    }

    public <Base> void c(@NotNull d<Base> dVar, @NotNull Function1<? super Base, ? extends l<? super Base>> function1) {
    }

    public <Base, Sub extends Base> void d(@NotNull d<Base> dVar, @NotNull d<Sub> dVar2, @NotNull c<Sub> cVar) {
        f descriptor = cVar.getDescriptor();
        g(descriptor, dVar2);
        if (!this.f41232a) {
            f(descriptor, dVar2);
        }
    }

    public <T> void e(@NotNull d<T> dVar, @NotNull Function1<? super List<? extends c<?>>, ? extends c<?>> function1) {
    }
}
