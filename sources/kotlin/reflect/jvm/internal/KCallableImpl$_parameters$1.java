package kotlin.reflect.jvm.internal;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import kotlin.reflect.k;
import org.jetbrains.annotations.NotNull;
import pl.b;
import pl.r0;
import pl.x0;
import zl.a;

final class KCallableImpl$_parameters$1 extends t implements Function0<ArrayList<k>> {
    final /* synthetic */ KCallableImpl<R> this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    KCallableImpl$_parameters$1(KCallableImpl<? extends R> kCallableImpl) {
        super(0);
        this.this$0 = kCallableImpl;
    }

    public final ArrayList<k> invoke() {
        int i10;
        final b A = this.this$0.A();
        ArrayList<k> arrayList = new ArrayList<>();
        final int i11 = 0;
        if (!this.this$0.C()) {
            final x0 i12 = g0.i(A);
            if (i12 != null) {
                arrayList.add(new s(this.this$0, 0, k.a.INSTANCE, new Function0<r0>() {
                    @NotNull
                    public final r0 invoke() {
                        return i12;
                    }
                }));
                i10 = 1;
            } else {
                i10 = 0;
            }
            final x0 L = A.L();
            if (L != null) {
                arrayList.add(new s(this.this$0, i10, k.a.EXTENSION_RECEIVER, new Function0<r0>() {
                    @NotNull
                    public final r0 invoke() {
                        return L;
                    }
                }));
                i10++;
            }
        } else {
            i10 = 0;
        }
        int size = A.h().size();
        while (i11 < size) {
            arrayList.add(new s(this.this$0, i10, k.a.VALUE, new Function0<r0>() {
                @NotNull
                public final r0 invoke() {
                    return A.h().get(i11);
                }
            }));
            i11++;
            i10++;
        }
        if (this.this$0.B() && (A instanceof a) && arrayList.size() > 1) {
            v.y(arrayList, new KCallableImpl$_parameters$1$invoke$$inlined$sortBy$1());
        }
        arrayList.trimToSize();
        return arrayList;
    }
}
