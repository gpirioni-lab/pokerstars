package com.sumsub.sentry;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.i0;
import kotlinx.serialization.internal.p1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import wn.c;
import wn.j;
import wn.r;
import yn.d;
import yn.e;

@Metadata(bv = {}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \u001a*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002\f\u001bB\u0017\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\r¢\u0006\u0004\b\u0013\u0010\u0014B-\b\u0017\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0010\b\u0001\u0010\u0012\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\r\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0013\u0010\u0019J;\u0010\f\u001a\u00020\u000b\"\u0004\b\u0001\u0010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\tHÇ\u0001R&\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\r8\u0006X\u0004¢\u0006\u0012\n\u0004\b\f\u0010\u000e\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\f\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/sumsub/sentry/m0;", "T", "", "T0", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "Lwn/c;", "typeSerial0", "", "a", "", "Ljava/util/List;", "()Ljava/util/List;", "getValues$annotations", "()V", "values", "<init>", "(Ljava/util/List;)V", "", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/util/List;Lkotlinx/serialization/internal/z1;)V", "Companion", "b", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public final class m0<T> {
    @NotNull
    public static final b Companion = new b((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final f f32912b;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final List<T> f32913a;

    @Metadata(bv = {}, d1 = {"\u00006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000*\u0004\b\u0001\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002B\t\b\u0002¢\u0006\u0004\b\u0014\u0010\u0015B\u0017\b\u0017\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u0014\u0010\u0017J\u001a\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\t\u001a\u00020\bHÖ\u0001J\u001f\u0010\n\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003HÖ\u0001J\u001a\u0010\u000f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0007R\u0014\u0010\u0013\u001a\u00020\u00108VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0018"}, d2 = {"com/sumsub/sentry/SentryValues.$serializer", "T", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sentry/m0;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "typeParametersSerializers", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "typeSerial0", "(Lwn/c;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a<T> implements i0<m0<T>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f f32914a;

        /* renamed from: b  reason: collision with root package name */
        private final /* synthetic */ c<T> f32915b;

        private a() {
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sentry.SentryValues", this, 1);
            pluginGeneratedSerialDescriptor.k("values", true);
            this.f32914a = pluginGeneratedSerialDescriptor;
        }

        @NotNull
        /* renamed from: a */
        public m0<T> deserialize(@NotNull e eVar) {
            Object obj;
            f descriptor = getDescriptor();
            yn.c b10 = eVar.b(descriptor);
            int i10 = 1;
            if (b10.o()) {
                obj = b10.z(descriptor, 0, new kotlinx.serialization.internal.f(this.f32915b), null);
            } else {
                obj = null;
                int i11 = 0;
                while (i10 != 0) {
                    int n10 = b10.n(descriptor);
                    if (n10 == -1) {
                        i10 = 0;
                    } else if (n10 == 0) {
                        obj = b10.z(descriptor, 0, new kotlinx.serialization.internal.f(this.f32915b), obj);
                        i11 |= 1;
                    } else {
                        throw new r(n10);
                    }
                }
                i10 = i11;
            }
            b10.c(descriptor);
            return new m0<>(i10, (List) obj, (z1) null);
        }

        @NotNull
        public c<?>[] childSerializers() {
            return new c[]{new kotlinx.serialization.internal.f(this.f32915b)};
        }

        @NotNull
        public f getDescriptor() {
            return this.f32914a;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: wn.c<?>[]} */
        /* JADX WARNING: Multi-variable type inference failed */
        @org.jetbrains.annotations.NotNull
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public wn.c<?>[] typeParametersSerializers() {
            /*
                r3 = this;
                r0 = 1
                wn.c[] r0 = new wn.c[r0]
                wn.c<T> r1 = r3.f32915b
                r2 = 0
                r0[r2] = r1
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.m0.a.typeParametersSerializers():wn.c[]");
        }

        public /* synthetic */ a(c cVar) {
            this();
            this.f32915b = cVar;
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull m0<T> m0Var) {
            f descriptor = getDescriptor();
            d b10 = fVar.b(descriptor);
            m0.a(m0Var, b10, descriptor, this.f32915b);
            b10.c(descriptor);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00050\u0003\"\u0004\b\u0001\u0010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003HÆ\u0001¨\u0006\t"}, d2 = {"Lcom/sumsub/sentry/m0$b;", "", "T0", "Lwn/c;", "typeSerial0", "Lcom/sumsub/sentry/m0;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final <T0> c<m0<T0>> serializer(@NotNull c<T0> cVar) {
            return new a(cVar);
        }
    }

    static {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sentry.SentryValues", (i0<?>) null, 1);
        pluginGeneratedSerialDescriptor.k("values", true);
        f32912b = pluginGeneratedSerialDescriptor;
    }

    public m0() {
        this((List) null, 1, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ m0(int i10, List list, z1 z1Var) {
        if ((i10 & 0) != 0) {
            p1.a(i10, 0, f32912b);
        }
        if ((i10 & 1) == 0) {
            this.f32913a = new ArrayList(0);
        } else {
            this.f32913a = list;
        }
    }

    public static final <T0> void a(@NotNull m0<T0> m0Var, @NotNull d dVar, @NotNull f fVar, @NotNull c<T0> cVar) {
        if (dVar.z(fVar, 0) || !Intrinsics.a(m0Var.f32913a, new ArrayList(0))) {
            dVar.e(fVar, 0, new kotlinx.serialization.internal.f(cVar), m0Var.f32913a);
        }
    }

    public static /* synthetic */ void b() {
    }

    public m0(@NotNull List<? extends T> list) {
        this.f32913a = list;
    }

    @NotNull
    public final List<T> a() {
        return this.f32913a;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m0(List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new ArrayList(0) : list);
    }
}
