package wn;

import bo.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.t;
import kotlin.reflect.p;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.o;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u001a(\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0000\u001aF\u0010\u000b\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00050\n2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0000ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\"\"\u0010\u0011\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\r8\u0002X\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u0012\u0004\b\u000f\u0010\u0010\"\"\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\r8\u0002X\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u000e\u0012\u0004\b\u0012\u0010\u0010\"\"\u0010\u0018\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00148\u0002X\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u0012\u0004\b\u0017\u0010\u0010\"\"\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00148\u0002X\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u0012\u0004\b\u001a\u0010\u0010\u0002\u0004\n\u0002\b\u0019¨\u0006\u001c"}, d2 = {"Lkotlin/reflect/d;", "", "clazz", "", "isNullable", "Lwn/c;", "a", "", "Lkotlin/reflect/p;", "types", "Lsk/t;", "b", "(Lkotlin/reflect/d;Ljava/util/List;Z)Ljava/lang/Object;", "Lkotlinx/serialization/internal/a2;", "Lkotlinx/serialization/internal/a2;", "getSERIALIZERS_CACHE$annotations", "()V", "SERIALIZERS_CACHE", "getSERIALIZERS_CACHE_NULLABLE$annotations", "SERIALIZERS_CACHE_NULLABLE", "Lkotlinx/serialization/internal/m1;", "c", "Lkotlinx/serialization/internal/m1;", "getPARAMETRIZED_SERIALIZERS_CACHE$annotations", "PARAMETRIZED_SERIALIZERS_CACHE", "d", "getPARAMETRIZED_SERIALIZERS_CACHE_NULLABLE$annotations", "PARAMETRIZED_SERIALIZERS_CACHE_NULLABLE", "kotlinx-serialization-core"}, k = 2, mv = {1, 7, 1})
public final class m {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private static final a2<? extends Object> f46728a = o.a(c.f46734l);
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final a2<Object> f46729b = o.a(d.f46735l);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final m1<? extends Object> f46730c = o.b(a.f46732l);
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final m1<Object> f46731d = o.b(b.f46733l);

    @Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0001\u0018\u00010\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lkotlin/reflect/d;", "", "clazz", "", "Lkotlin/reflect/p;", "types", "Lwn/c;", "a", "(Lkotlin/reflect/d;Ljava/util/List;)Lwn/c;"}, k = 3, mv = {1, 7, 1})
    static final class a extends t implements Function2<kotlin.reflect.d<Object>, List<? extends p>, c<? extends Object>> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f46732l = new a();

        a() {
            super(2);
        }

        /* renamed from: a */
        public final c<? extends Object> invoke(@NotNull kotlin.reflect.d<Object> dVar, @NotNull List<? extends p> list) {
            return n.a(dVar, list, n.h(f.a(), list, true));
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lkotlin/reflect/d;", "", "clazz", "", "Lkotlin/reflect/p;", "types", "Lwn/c;", "a", "(Lkotlin/reflect/d;Ljava/util/List;)Lwn/c;"}, k = 3, mv = {1, 7, 1})
    static final class b extends t implements Function2<kotlin.reflect.d<Object>, List<? extends p>, c<Object>> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f46733l = new b();

        b() {
            super(2);
        }

        /* renamed from: a */
        public final c<Object> invoke(@NotNull kotlin.reflect.d<Object> dVar, @NotNull List<? extends p> list) {
            c<Object> t10;
            c<? extends Object> a10 = n.a(dVar, list, n.h(f.a(), list, true));
            if (a10 == null || (t10 = xn.a.t(a10)) == null) {
                return null;
            }
            return t10;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0003\u0018\u00010\u00022\n\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/reflect/d;", "it", "Lwn/c;", "", "a", "(Lkotlin/reflect/d;)Lwn/c;"}, k = 3, mv = {1, 7, 1})
    static final class c extends t implements Function1<kotlin.reflect.d<?>, c<? extends Object>> {

        /* renamed from: l  reason: collision with root package name */
        public static final c f46734l = new c();

        c() {
            super(1);
        }

        /* renamed from: a */
        public final c<? extends Object> invoke(@NotNull kotlin.reflect.d<?> dVar) {
            return n.g(dVar);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\n\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/reflect/d;", "it", "Lwn/c;", "", "a", "(Lkotlin/reflect/d;)Lwn/c;"}, k = 3, mv = {1, 7, 1})
    static final class d extends t implements Function1<kotlin.reflect.d<?>, c<Object>> {

        /* renamed from: l  reason: collision with root package name */
        public static final d f46735l = new d();

        d() {
            super(1);
        }

        /* renamed from: a */
        public final c<Object> invoke(@NotNull kotlin.reflect.d<?> dVar) {
            c<Object> t10;
            c<?> g10 = n.g(dVar);
            if (g10 == null || (t10 = xn.a.t(g10)) == null) {
                return null;
            }
            return t10;
        }
    }

    public static final c<Object> a(@NotNull kotlin.reflect.d<Object> dVar, boolean z10) {
        if (z10) {
            return f46729b.a(dVar);
        }
        c<? extends Object> a10 = f46728a.a(dVar);
        if (a10 != null) {
            return a10;
        }
        return null;
    }

    @NotNull
    public static final Object b(@NotNull kotlin.reflect.d<Object> dVar, @NotNull List<? extends p> list, boolean z10) {
        if (!z10) {
            return f46730c.a(dVar, list);
        }
        return f46731d.a(dVar, list);
    }
}
