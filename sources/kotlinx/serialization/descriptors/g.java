package kotlinx.serialization.descriptors;

import java.util.Iterator;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\"$\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00000\u0001*\u00020\u00008FX\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0002\u0010\u0003\"$\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0001*\u00020\u00008FX\u0004¢\u0006\f\u0012\u0004\b\t\u0010\u0005\u001a\u0004\b\b\u0010\u0003¨\u0006\u000b"}, d2 = {"Lkotlinx/serialization/descriptors/f;", "", "a", "(Lkotlinx/serialization/descriptors/f;)Ljava/lang/Iterable;", "getElementDescriptors$annotations", "(Lkotlinx/serialization/descriptors/f;)V", "elementDescriptors", "", "b", "getElementNames$annotations", "elementNames", "kotlinx-serialization-core"}, k = 2, mv = {1, 7, 1})
public final class g {

    @Metadata(bv = {}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\t\u0010\u0004\u001a\u00020\u0003H\u0002J\t\u0010\u0005\u001a\u00020\u0002H\u0002R\u0016\u0010\t\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"kotlinx/serialization/descriptors/g$a", "", "Lkotlinx/serialization/descriptors/f;", "", "hasNext", "b", "", "a", "I", "elementsLeft", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
    public static final class a implements Iterator<f>, dl.a {

        /* renamed from: a  reason: collision with root package name */
        private int f43435a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ f f43436b;

        a(f fVar) {
            this.f43436b = fVar;
            this.f43435a = fVar.d();
        }

        @NotNull
        /* renamed from: b */
        public f next() {
            f fVar = this.f43436b;
            int d10 = fVar.d();
            int i10 = this.f43435a;
            this.f43435a = i10 - 1;
            return fVar.g(d10 - i10);
        }

        public boolean hasNext() {
            return this.f43435a > 0;
        }

        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0010(\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\t\u0010\u0004\u001a\u00020\u0003H\u0002J\t\u0010\u0005\u001a\u00020\u0002H\u0002R\u0016\u0010\t\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"kotlinx/serialization/descriptors/g$b", "", "", "", "hasNext", "b", "", "a", "I", "elementsLeft", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
    public static final class b implements Iterator<String>, dl.a {

        /* renamed from: a  reason: collision with root package name */
        private int f43437a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ f f43438b;

        b(f fVar) {
            this.f43438b = fVar;
            this.f43437a = fVar.d();
        }

        @NotNull
        /* renamed from: b */
        public String next() {
            f fVar = this.f43438b;
            int d10 = fVar.d();
            int i10 = this.f43437a;
            this.f43437a = i10 - 1;
            return fVar.e(d10 - i10);
        }

        public boolean hasNext() {
            return this.f43437a > 0;
        }

        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0010\u001c\n\u0002\u0010(\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0002¨\u0006\u0004"}, d2 = {"kotlinx/serialization/descriptors/g$c", "", "", "iterator", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class c implements Iterable<f>, dl.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f43439a;

        public c(f fVar) {
            this.f43439a = fVar;
        }

        @NotNull
        public Iterator<f> iterator() {
            return new a(this.f43439a);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0010\u001c\n\u0002\u0010(\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0002¨\u0006\u0004"}, d2 = {"kotlinx/serialization/descriptors/g$d", "", "", "iterator", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class d implements Iterable<String>, dl.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f43440a;

        public d(f fVar) {
            this.f43440a = fVar;
        }

        @NotNull
        public Iterator<String> iterator() {
            return new b(this.f43440a);
        }
    }

    @NotNull
    public static final Iterable<f> a(@NotNull f fVar) {
        return new c(fVar);
    }

    @NotNull
    public static final Iterable<String> b(@NotNull f fVar) {
        return new d(fVar);
    }
}
