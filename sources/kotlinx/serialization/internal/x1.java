package kotlinx.serialization.internal;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.d;
import kotlinx.serialization.descriptors.f;
import org.jetbrains.annotations.NotNull;
import wn.c;

@Metadata(bv = {}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\n\b\u0001\u0010\u0003*\u0004\u0018\u00018\u00002*\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00028\u00010\u0006j\b\u0012\u0004\u0012\u00028\u0001`\u00070\u0004B#\u0012\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001b\u0012\f\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00010%¢\u0006\u0004\b'\u0010(J\u0019\u0010\t\u001a\u00020\b*\b\u0012\u0004\u0012\u00028\u00010\u0005H\u0014¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000b*\b\u0012\u0004\u0012\u00028\u00010\u0005H\u0014¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00028\u00010\u0006j\b\u0012\u0004\u0012\u00028\u0001`\u0007H\u0014J\u001c\u0010\u000f\u001a\u00020\b*\u0012\u0012\u0004\u0012\u00028\u00010\u0006j\b\u0012\u0004\u0012\u00028\u0001`\u0007H\u0014J)\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005*\u0012\u0012\u0004\u0012\u00028\u00010\u0006j\b\u0012\u0004\u0012\u00028\u0001`\u0007H\u0014¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00028\u00010\u0006j\b\u0012\u0004\u0012\u00028\u0001`\u0007*\b\u0012\u0004\u0012\u00028\u00010\u0005H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J$\u0010\u0016\u001a\u00020\u0015*\u0012\u0012\u0004\u0012\u00028\u00010\u0006j\b\u0012\u0004\u0012\u00028\u0001`\u00072\u0006\u0010\u0014\u001a\u00020\bH\u0014J3\u0010\u0019\u001a\u00020\u0015*\u0012\u0012\u0004\u0012\u00028\u00010\u0006j\b\u0012\u0004\u0012\u00028\u0001`\u00072\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00028\u0001H\u0014¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010$\u001a\u00020\u001f8\u0016X\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006)"}, d2 = {"Lkotlinx/serialization/internal/x1;", "", "ElementKlass", "Element", "Lkotlinx/serialization/internal/u;", "", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "", "s", "([Ljava/lang/Object;)I", "", "r", "([Ljava/lang/Object;)Ljava/util/Iterator;", "o", "p", "v", "(Ljava/util/ArrayList;)[Ljava/lang/Object;", "u", "([Ljava/lang/Object;)Ljava/util/ArrayList;", "size", "", "q", "index", "element", "t", "(Ljava/util/ArrayList;ILjava/lang/Object;)V", "Lkotlin/reflect/d;", "b", "Lkotlin/reflect/d;", "kClass", "Lkotlinx/serialization/descriptors/f;", "c", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "Lwn/c;", "eSerializer", "<init>", "(Lkotlin/reflect/d;Lwn/c;)V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public final class x1<ElementKlass, Element extends ElementKlass> extends u<Element, Element[], ArrayList<Element>> {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final d<ElementKlass> f43608b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final f f43609c;

    public x1(@NotNull d<ElementKlass> dVar, @NotNull c<Element> cVar) {
        super(cVar, (DefaultConstructorMarker) null);
        this.f43608b = dVar;
        this.f43609c = new d(cVar.getDescriptor());
    }

    @NotNull
    public f getDescriptor() {
        return this.f43609c;
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: o */
    public ArrayList<Element> a() {
        return new ArrayList<>();
    }

    /* access modifiers changed from: protected */
    /* renamed from: p */
    public int b(@NotNull ArrayList<Element> arrayList) {
        return arrayList.size();
    }

    /* access modifiers changed from: protected */
    /* renamed from: q */
    public void c(@NotNull ArrayList<Element> arrayList, int i10) {
        arrayList.ensureCapacity(i10);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: r */
    public Iterator<Element> d(@NotNull Element[] elementArr) {
        return kotlin.jvm.internal.c.a(elementArr);
    }

    /* access modifiers changed from: protected */
    /* renamed from: s */
    public int e(@NotNull Element[] elementArr) {
        return elementArr.length;
    }

    /* access modifiers changed from: protected */
    /* renamed from: t */
    public void n(@NotNull ArrayList<Element> arrayList, int i10, Element element) {
        arrayList.add(i10, element);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: u */
    public ArrayList<Element> k(@NotNull Element[] elementArr) {
        return new ArrayList<>(l.d(elementArr));
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: v */
    public Element[] l(@NotNull ArrayList<Element> arrayList) {
        return n1.o(arrayList, this.f43608b);
    }
}
