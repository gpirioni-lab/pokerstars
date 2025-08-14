package ao;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.t;
import kotlinx.serialization.descriptors.e;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.descriptors.i;
import kotlinx.serialization.json.JsonElement;
import org.jetbrains.annotations.NotNull;
import wn.l;

@Metadata(bv = {}, d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a/\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0002\u001a\u00028\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\"\u0018\u0010\f\u001a\u00020\t*\u00020\b8BX\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"T", "Lzn/a;", "value", "Lwn/l;", "serializer", "Lkotlinx/serialization/json/JsonElement;", "c", "(Lzn/a;Ljava/lang/Object;Lwn/l;)Lkotlinx/serialization/json/JsonElement;", "Lkotlinx/serialization/descriptors/f;", "", "b", "(Lkotlinx/serialization/descriptors/f;)Z", "requiresTopLevelTag", "kotlinx-serialization-json"}, k = 2, mv = {1, 7, 1})
public final class y0 {

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lkotlinx/serialization/json/JsonElement;", "it", "", "a", "(Lkotlinx/serialization/json/JsonElement;)V"}, k = 3, mv = {1, 7, 1})
    static final class a extends t implements Function1<JsonElement, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ m0<JsonElement> f41264l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(m0<JsonElement> m0Var) {
            super(1);
            this.f41264l = m0Var;
        }

        public final void a(@NotNull JsonElement jsonElement) {
            this.f41264l.f39149a = jsonElement;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((JsonElement) obj);
            return Unit.f39065a;
        }
    }

    /* access modifiers changed from: private */
    public static final boolean b(f fVar) {
        return (fVar.getKind() instanceof e) || fVar.getKind() == i.b.f43443a;
    }

    @NotNull
    public static final <T> JsonElement c(@NotNull zn.a aVar, T t10, @NotNull l<? super T> lVar) {
        m0 m0Var = new m0();
        new j0(aVar, new a(m0Var)).C(lVar, t10);
        T t11 = m0Var.f39149a;
        if (t11 == null) {
            return null;
        }
        return (JsonElement) t11;
    }
}
