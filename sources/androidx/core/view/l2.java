package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.k;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010)\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0015\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002\u001a\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005*\u00020\u0000H\u0002\"\u001b\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\b\u0010\t\"\u001b\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t¨\u0006\r"}, d2 = {"Landroid/view/ViewGroup;", "", "index", "Landroid/view/View;", "a", "", "d", "Lkotlin/sequences/Sequence;", "b", "(Landroid/view/ViewGroup;)Lkotlin/sequences/Sequence;", "children", "c", "descendants", "core-ktx_release"}, k = 2, mv = {1, 7, 1})
public final class l2 {

    @Metadata(bv = {}, d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010)\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003H\u0002¨\u0006\u0005"}, d2 = {"androidx/core/view/l2$a", "Lkotlin/sequences/Sequence;", "Landroid/view/View;", "", "iterator", "core-ktx_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements Sequence<View> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ViewGroup f4778a;

        a(ViewGroup viewGroup) {
            this.f4778a = viewGroup;
        }

        @NotNull
        public Iterator<View> iterator() {
            return l2.d(this.f4778a);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H@"}, d2 = {"Lkotlin/sequences/k;", "Landroid/view/View;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "androidx.core.view.ViewGroupKt$descendants$1", f = "ViewGroup.kt", l = {119, 121}, m = "invokeSuspend")
    static final class b extends k implements Function2<kotlin.sequences.k<? super View>, d<? super Unit>, Object> {

        /* renamed from: r  reason: collision with root package name */
        Object f4779r;

        /* renamed from: s  reason: collision with root package name */
        Object f4780s;

        /* renamed from: t  reason: collision with root package name */
        int f4781t;

        /* renamed from: u  reason: collision with root package name */
        int f4782u;

        /* renamed from: v  reason: collision with root package name */
        int f4783v;

        /* renamed from: w  reason: collision with root package name */
        private /* synthetic */ Object f4784w;

        /* renamed from: x  reason: collision with root package name */
        final /* synthetic */ ViewGroup f4785x;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(ViewGroup viewGroup, d<? super b> dVar) {
            super(2, dVar);
            this.f4785x = viewGroup;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            b bVar = new b(this.f4785x, dVar);
            bVar.f4784w = obj;
            return bVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:10:0x004e  */
        /* JADX WARNING: Removed duplicated region for block: B:19:0x0089  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r11.f4783v
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L_0x003d
                if (r1 == r3) goto L_0x0028
                if (r1 != r2) goto L_0x0020
                int r1 = r11.f4782u
                int r4 = r11.f4781t
                java.lang.Object r5 = r11.f4779r
                android.view.ViewGroup r5 = (android.view.ViewGroup) r5
                java.lang.Object r6 = r11.f4784w
                kotlin.sequences.k r6 = (kotlin.sequences.k) r6
                sk.u.b(r12)
                r12 = r11
                goto L_0x008b
            L_0x0020:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L_0x0028:
                int r1 = r11.f4782u
                int r4 = r11.f4781t
                java.lang.Object r5 = r11.f4780s
                android.view.View r5 = (android.view.View) r5
                java.lang.Object r6 = r11.f4779r
                android.view.ViewGroup r6 = (android.view.ViewGroup) r6
                java.lang.Object r7 = r11.f4784w
                kotlin.sequences.k r7 = (kotlin.sequences.k) r7
                sk.u.b(r12)
                r12 = r11
                goto L_0x006b
            L_0x003d:
                sk.u.b(r12)
                java.lang.Object r12 = r11.f4784w
                kotlin.sequences.k r12 = (kotlin.sequences.k) r12
                android.view.ViewGroup r1 = r11.f4785x
                r4 = 0
                int r5 = r1.getChildCount()
                r6 = r11
            L_0x004c:
                if (r4 >= r5) goto L_0x0098
                android.view.View r7 = r1.getChildAt(r4)
                r6.f4784w = r12
                r6.f4779r = r1
                r6.f4780s = r7
                r6.f4781t = r4
                r6.f4782u = r5
                r6.f4783v = r3
                java.lang.Object r8 = r12.c(r7, r6)
                if (r8 != r0) goto L_0x0065
                return r0
            L_0x0065:
                r9 = r7
                r7 = r12
                r12 = r6
                r6 = r1
                r1 = r5
                r5 = r9
            L_0x006b:
                boolean r8 = r5 instanceof android.view.ViewGroup
                if (r8 == 0) goto L_0x0092
                android.view.ViewGroup r5 = (android.view.ViewGroup) r5
                kotlin.sequences.Sequence r5 = androidx.core.view.l2.c(r5)
                r12.f4784w = r7
                r12.f4779r = r6
                r8 = 0
                r12.f4780s = r8
                r12.f4781t = r4
                r12.f4782u = r1
                r12.f4783v = r2
                java.lang.Object r5 = r7.g(r5, r12)
                if (r5 != r0) goto L_0x0089
                return r0
            L_0x0089:
                r5 = r6
                r6 = r7
            L_0x008b:
                r9 = r6
                r6 = r12
                r12 = r9
                r10 = r5
                r5 = r1
                r1 = r10
                goto L_0x0096
            L_0x0092:
                r5 = r1
                r1 = r6
                r6 = r12
                r12 = r7
            L_0x0096:
                int r4 = r4 + r3
                goto L_0x004c
            L_0x0098:
                kotlin.Unit r12 = kotlin.Unit.f39065a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.l2.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* renamed from: l */
        public final Object invoke(@NotNull kotlin.sequences.k<? super View> kVar, d<? super Unit> dVar) {
            return ((b) create(kVar, dVar)).invokeSuspend(Unit.f39065a);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000#\n\u0000\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\t\u0010\u0004\u001a\u00020\u0003H\u0002J\t\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016R\u0016\u0010\u000b\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"androidx/core/view/l2$c", "", "Landroid/view/View;", "", "hasNext", "b", "", "remove", "", "a", "I", "index", "core-ktx_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements Iterator<View>, dl.a {

        /* renamed from: a  reason: collision with root package name */
        private int f4786a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ViewGroup f4787b;

        c(ViewGroup viewGroup) {
            this.f4787b = viewGroup;
        }

        @NotNull
        /* renamed from: b */
        public View next() {
            ViewGroup viewGroup = this.f4787b;
            int i10 = this.f4786a;
            this.f4786a = i10 + 1;
            View childAt = viewGroup.getChildAt(i10);
            if (childAt != null) {
                return childAt;
            }
            throw new IndexOutOfBoundsException();
        }

        public boolean hasNext() {
            return this.f4786a < this.f4787b.getChildCount();
        }

        public void remove() {
            ViewGroup viewGroup = this.f4787b;
            int i10 = this.f4786a - 1;
            this.f4786a = i10;
            viewGroup.removeViewAt(i10);
        }
    }

    @NotNull
    public static final View a(@NotNull ViewGroup viewGroup, int i10) {
        View childAt = viewGroup.getChildAt(i10);
        if (childAt != null) {
            return childAt;
        }
        throw new IndexOutOfBoundsException("Index: " + i10 + ", Size: " + viewGroup.getChildCount());
    }

    @NotNull
    public static final Sequence<View> b(@NotNull ViewGroup viewGroup) {
        return new a(viewGroup);
    }

    @NotNull
    public static final Sequence<View> c(@NotNull ViewGroup viewGroup) {
        return m.b(new b(viewGroup, (d<? super b>) null));
    }

    @NotNull
    public static final Iterator<View> d(@NotNull ViewGroup viewGroup) {
        return new c(viewGroup);
    }
}
