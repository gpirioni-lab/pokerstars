package androidx.core.view;

import android.view.View;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.k;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u001b\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00000\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroid/view/View;", "Lkotlin/sequences/Sequence;", "a", "(Landroid/view/View;)Lkotlin/sequences/Sequence;", "allViews", "core-ktx_release"}, k = 2, mv = {1, 7, 1})
public final class m2 {

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H@"}, d2 = {"Lkotlin/sequences/k;", "Landroid/view/View;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "androidx.core.view.ViewKt$allViews$1", f = "View.kt", l = {414, 416}, m = "invokeSuspend")
    static final class a extends k implements Function2<kotlin.sequences.k<? super View>, d<? super Unit>, Object> {

        /* renamed from: r  reason: collision with root package name */
        int f4788r;

        /* renamed from: s  reason: collision with root package name */
        private /* synthetic */ Object f4789s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ View f4790t;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(View view, d<? super a> dVar) {
            super(2, dVar);
            this.f4790t = view;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            a aVar = new a(this.f4790t, dVar);
            aVar.f4789s = obj;
            return aVar;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v6, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: kotlin.sequences.k} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r4.f4788r
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L_0x0022
                if (r1 == r3) goto L_0x001a
                if (r1 != r2) goto L_0x0012
                sk.u.b(r5)
                goto L_0x004f
            L_0x0012:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L_0x001a:
                java.lang.Object r1 = r4.f4789s
                kotlin.sequences.k r1 = (kotlin.sequences.k) r1
                sk.u.b(r5)
                goto L_0x0037
            L_0x0022:
                sk.u.b(r5)
                java.lang.Object r5 = r4.f4789s
                r1 = r5
                kotlin.sequences.k r1 = (kotlin.sequences.k) r1
                android.view.View r5 = r4.f4790t
                r4.f4789s = r1
                r4.f4788r = r3
                java.lang.Object r5 = r1.c(r5, r4)
                if (r5 != r0) goto L_0x0037
                return r0
            L_0x0037:
                android.view.View r5 = r4.f4790t
                boolean r3 = r5 instanceof android.view.ViewGroup
                if (r3 == 0) goto L_0x004f
                android.view.ViewGroup r5 = (android.view.ViewGroup) r5
                kotlin.sequences.Sequence r5 = androidx.core.view.l2.c(r5)
                r3 = 0
                r4.f4789s = r3
                r4.f4788r = r2
                java.lang.Object r5 = r1.g(r5, r4)
                if (r5 != r0) goto L_0x004f
                return r0
            L_0x004f:
                kotlin.Unit r5 = kotlin.Unit.f39065a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.m2.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* renamed from: l */
        public final Object invoke(@NotNull kotlin.sequences.k<? super View> kVar, d<? super Unit> dVar) {
            return ((a) create(kVar, dVar)).invokeSuspend(Unit.f39065a);
        }
    }

    @NotNull
    public static final Sequence<View> a(@NotNull View view) {
        return m.b(new a(view, (d<? super a>) null));
    }
}
