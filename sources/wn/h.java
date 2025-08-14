package wn;

import java.lang.annotation.Annotation;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.e0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.t;
import kotlin.reflect.d;
import kotlinx.serialization.descriptors.d;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.descriptors.i;
import org.jetbrains.annotations.NotNull;
import sk.m;
import sk.q;
import yn.c;

@Metadata(bv = {}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0007\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003BI\u0012\u0006\u0010%\u001a\u00020\u0006\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\u0012\u0014\u0010'\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00100&\u0012\u0014\u0010(\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000!0&¢\u0006\u0004\b)\u0010*BY\b\u0011\u0012\u0006\u0010%\u001a\u00020\u0006\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\u0012\u0014\u0010'\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00100&\u0012\u0014\u0010(\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000!0&\u0012\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00170&¢\u0006\u0004\b)\u0010,J$\u0010\t\u001a\f\u0012\u0006\b\u0001\u0012\u00028\u0000\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J'\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00108\u0016X\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u001b8VX\u0002¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR0\u0010#\u001a\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000!0 8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\"R(\u0010$\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000!0 8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\"¨\u0006-"}, d2 = {"Lwn/h;", "", "T", "Lkotlinx/serialization/internal/b;", "Lyn/c;", "decoder", "", "klassName", "Lwn/b;", "c", "Lyn/f;", "encoder", "value", "Lwn/l;", "d", "(Lyn/f;Ljava/lang/Object;)Lwn/l;", "Lkotlin/reflect/d;", "a", "Lkotlin/reflect/d;", "e", "()Lkotlin/reflect/d;", "baseClass", "", "", "b", "Ljava/util/List;", "_annotations", "Lkotlinx/serialization/descriptors/f;", "Lsk/m;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "", "Lwn/c;", "Ljava/util/Map;", "class2Serializer", "serialName2Serializer", "serialName", "", "subclasses", "subclassSerializers", "<init>", "(Ljava/lang/String;Lkotlin/reflect/d;[Lkotlin/reflect/d;[Lwn/c;)V", "classAnnotations", "(Ljava/lang/String;Lkotlin/reflect/d;[Lkotlin/reflect/d;[Lwn/c;[Ljava/lang/annotation/Annotation;)V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public final class h<T> extends kotlinx.serialization.internal.b<T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final d<T> f46716a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public List<? extends Annotation> f46717b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final m f46718c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Map<d<? extends T>, c<? extends T>> f46719d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final Map<String, c<? extends T>> f46720e;

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "T", "Lkotlinx/serialization/descriptors/f;", "b", "()Lkotlinx/serialization/descriptors/f;"}, k = 3, mv = {1, 7, 1})
    static final class a extends t implements Function0<f> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f46721l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ h<T> f46722m;

        /* renamed from: n  reason: collision with root package name */
        final /* synthetic */ c<? extends T>[] f46723n;

        @Metadata(bv = {}, d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "T", "Lkotlinx/serialization/descriptors/a;", "", "a", "(Lkotlinx/serialization/descriptors/a;)V"}, k = 3, mv = {1, 7, 1})
        /* renamed from: wn.h$a$a  reason: collision with other inner class name */
        static final class C0873a extends t implements Function1<kotlinx.serialization.descriptors.a, Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ h<T> f46724l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ c<? extends T>[] f46725m;

            @Metadata(bv = {}, d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "T", "Lkotlinx/serialization/descriptors/a;", "", "a", "(Lkotlinx/serialization/descriptors/a;)V"}, k = 3, mv = {1, 7, 1})
            /* renamed from: wn.h$a$a$a  reason: collision with other inner class name */
            static final class C0874a extends t implements Function1<kotlinx.serialization.descriptors.a, Unit> {

                /* renamed from: l  reason: collision with root package name */
                final /* synthetic */ c<? extends T>[] f46726l;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                C0874a(c<? extends T>[] cVarArr) {
                    super(1);
                    this.f46726l = cVarArr;
                }

                public final void a(@NotNull kotlinx.serialization.descriptors.a aVar) {
                    for (c descriptor : m.B(this.f46726l)) {
                        f descriptor2 = descriptor.getDescriptor();
                        kotlinx.serialization.descriptors.a.b(aVar, descriptor2.h(), descriptor2, (List) null, false, 12, (Object) null);
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    a((kotlinx.serialization.descriptors.a) obj);
                    return Unit.f39065a;
                }
            }

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0873a(h<T> hVar, c<? extends T>[] cVarArr) {
                super(1);
                this.f46724l = hVar;
                this.f46725m = cVarArr;
            }

            public final void a(@NotNull kotlinx.serialization.descriptors.a aVar) {
                kotlinx.serialization.descriptors.a.b(aVar, SessionDescription.ATTR_TYPE, xn.a.E(s0.f39155a).getDescriptor(), (List) null, false, 12, (Object) null);
                kotlinx.serialization.descriptors.a.b(aVar, "value", kotlinx.serialization.descriptors.h.c("kotlinx.serialization.Sealed<" + this.f46724l.e().n() + '>', i.a.f43442a, new f[0], new C0874a(this.f46725m)), (List) null, false, 12, (Object) null);
                aVar.h(this.f46724l.f46717b);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((kotlinx.serialization.descriptors.a) obj);
                return Unit.f39065a;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(String str, h<T> hVar, c<? extends T>[] cVarArr) {
            super(0);
            this.f46721l = str;
            this.f46722m = hVar;
            this.f46723n = cVarArr;
        }

        @NotNull
        /* renamed from: b */
        public final f invoke() {
            return kotlinx.serialization.descriptors.h.c(this.f46721l, d.b.f43425a, new f[0], new C0873a(this.f46722m, this.f46723n));
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001J\u000e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0016J\u0017\u0010\u0005\u001a\u00028\u00012\u0006\u0010\u0004\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"wn/h$b", "Lkotlin/collections/e0;", "", "b", "element", "a", "(Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class b implements e0<Map.Entry<? extends kotlin.reflect.d<? extends T>, ? extends c<? extends T>>, String> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Iterable f46727a;

        public b(Iterable iterable) {
            this.f46727a = iterable;
        }

        public String a(Map.Entry<? extends kotlin.reflect.d<? extends T>, ? extends c<? extends T>> entry) {
            return ((c) entry.getValue()).getDescriptor().h();
        }

        @NotNull
        public Iterator<Map.Entry<? extends kotlin.reflect.d<? extends T>, ? extends c<? extends T>>> b() {
            return this.f46727a.iterator();
        }
    }

    public h(@NotNull String str, @NotNull kotlin.reflect.d<T> dVar, @NotNull kotlin.reflect.d<? extends T>[] dVarArr, @NotNull c<? extends T>[] cVarArr) {
        this.f46716a = dVar;
        this.f46717b = r.j();
        this.f46718c = o.b(q.PUBLICATION, new a(str, this, cVarArr));
        if (dVarArr.length == cVarArr.length) {
            Map<kotlin.reflect.d<? extends T>, c<? extends T>> t10 = n0.t(m.G0(dVarArr, cVarArr));
            this.f46719d = t10;
            b bVar = new b(t10.entrySet());
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator b10 = bVar.b();
            while (b10.hasNext()) {
                Object next = b10.next();
                Object a10 = bVar.a(next);
                Object obj = linkedHashMap.get(a10);
                if (obj == null) {
                    linkedHashMap.containsKey(a10);
                }
                Map.Entry entry = (Map.Entry) next;
                Map.Entry entry2 = (Map.Entry) obj;
                String str2 = (String) a10;
                if (entry2 == null) {
                    linkedHashMap.put(a10, entry);
                } else {
                    throw new IllegalStateException(("Multiple sealed subclasses of '" + e() + "' have the same serial name '" + str2 + "': '" + entry2.getKey() + "', '" + entry.getKey() + '\'').toString());
                }
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(m0.e(linkedHashMap.size()));
            for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                linkedHashMap2.put(entry3.getKey(), (c) ((Map.Entry) entry3.getValue()).getValue());
            }
            this.f46720e = linkedHashMap2;
            return;
        }
        throw new IllegalArgumentException("All subclasses of sealed class " + e().n() + " should be marked @Serializable");
    }

    public b<? extends T> c(@NotNull c cVar, String str) {
        c cVar2 = this.f46720e.get(str);
        return cVar2 != null ? cVar2 : super.c(cVar, str);
    }

    public l<T> d(@NotNull yn.f fVar, @NotNull T t10) {
        l<T> lVar = this.f46719d.get(n0.b(t10.getClass()));
        if (lVar == null) {
            lVar = super.d(fVar, t10);
        }
        if (lVar != null) {
            return lVar;
        }
        return null;
    }

    @NotNull
    public kotlin.reflect.d<T> e() {
        return this.f46716a;
    }

    @NotNull
    public f getDescriptor() {
        return (f) this.f46718c.getValue();
    }

    public h(@NotNull String str, @NotNull kotlin.reflect.d<T> dVar, @NotNull kotlin.reflect.d<? extends T>[] dVarArr, @NotNull c<? extends T>[] cVarArr, @NotNull Annotation[] annotationArr) {
        this(str, dVar, dVarArr, cVarArr);
        this.f46717b = l.d(annotationArr);
    }
}
