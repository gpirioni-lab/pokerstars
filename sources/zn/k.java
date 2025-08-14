package zn;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.n0;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.descriptors.i;
import org.jetbrains.annotations.NotNull;
import sk.m;
import yn.e;

@Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0010\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002\u001a\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u001a\f\u0010\b\u001a\u00020\u0007*\u00020\u0004H\u0000\u001a\f\u0010\n\u001a\u00020\t*\u00020\u0000H\u0000\u001a\u0016\u0010\u000e\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¨\u0006\u000f"}, d2 = {"Lyn/f;", "encoder", "", "h", "Lyn/e;", "decoder", "g", "Lzn/g;", "d", "Lzn/l;", "e", "Lkotlin/Function0;", "Lkotlinx/serialization/descriptors/f;", "deferred", "f", "kotlinx-serialization-json"}, k = 2, mv = {1, 7, 1})
public final class k {

    @Metadata(bv = {}, d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u001b\u0010\u0011\u001a\u00020\u00018BX\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00048VX\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158VX\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00028VX\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"zn/k$a", "Lkotlinx/serialization/descriptors/f;", "", "index", "", "e", "name", "c", "", "", "f", "g", "", "i", "a", "Lsk/m;", "()Lkotlinx/serialization/descriptors/f;", "original", "h", "()Ljava/lang/String;", "serialName", "Lkotlinx/serialization/descriptors/i;", "getKind", "()Lkotlinx/serialization/descriptors/i;", "kind", "d", "()I", "elementsCount", "kotlinx-serialization-json"}, k = 1, mv = {1, 7, 1})
    public static final class a implements f {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final m f47177a;

        a(Function0<? extends f> function0) {
            this.f47177a = o.a(function0);
        }

        private final f a() {
            return (f) this.f47177a.getValue();
        }

        public boolean b() {
            return f.a.c(this);
        }

        public int c(@NotNull String str) {
            return a().c(str);
        }

        public int d() {
            return a().d();
        }

        @NotNull
        public String e(int i10) {
            return a().e(i10);
        }

        @NotNull
        public List<Annotation> f(int i10) {
            return a().f(i10);
        }

        @NotNull
        public f g(int i10) {
            return a().g(i10);
        }

        @NotNull
        public List<Annotation> getAnnotations() {
            return f.a.a(this);
        }

        @NotNull
        public i getKind() {
            return a().getKind();
        }

        @NotNull
        public String h() {
            return a().h();
        }

        public boolean i(int i10) {
            return a().i(i10);
        }

        public boolean isInline() {
            return f.a.b(this);
        }
    }

    @NotNull
    public static final g d(@NotNull e eVar) {
        g gVar;
        if (eVar instanceof g) {
            gVar = (g) eVar;
        } else {
            gVar = null;
        }
        if (gVar != null) {
            return gVar;
        }
        throw new IllegalStateException("This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got " + n0.b(eVar.getClass()));
    }

    @NotNull
    public static final l e(@NotNull yn.f fVar) {
        l lVar;
        if (fVar instanceof l) {
            lVar = (l) fVar;
        } else {
            lVar = null;
        }
        if (lVar != null) {
            return lVar;
        }
        throw new IllegalStateException("This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got " + n0.b(fVar.getClass()));
    }

    /* access modifiers changed from: private */
    public static final f f(Function0<? extends f> function0) {
        return new a(function0);
    }

    /* access modifiers changed from: private */
    public static final void g(e eVar) {
        d(eVar);
    }

    /* access modifiers changed from: private */
    public static final void h(yn.f fVar) {
        e(fVar);
    }
}
