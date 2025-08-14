package cf;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.pokerstars.mf.casinoraces.MfCasinoRacesProvider;
import com.pokerstars.mf.e1;
import com.pokerstars.mf.f1;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import ld.k1;
import mf.b;
import mf.d;
import mf.e;
import org.jetbrains.annotations.NotNull;
import tf.q;

public class t extends l {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final String f30054d = "-";

    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f30055a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                mf.e[] r0 = mf.e.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                mf.e r1 = mf.e.CASH     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                mf.e r1 = mf.e.IB     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                mf.e r1 = mf.e.FSB     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f30055a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: cf.t.a.<clinit>():void");
        }
    }

    public t(@NotNull View view) {
        super(view);
    }

    public static /* synthetic */ void r(t tVar, e eVar, String str, long j10, TextView textView, ImageView imageView, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 16) != 0) {
                imageView = null;
            }
            tVar.q(eVar, str, j10, textView, imageView);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setPrize");
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final String o() {
        return this.f30054d;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final b p(@NotNull mf.a aVar) {
        T t10;
        b p10;
        boolean z10;
        Iterator<T> it = MfCasinoRacesProvider.f31049a.V().iterator();
        while (true) {
            if (!it.hasNext()) {
                t10 = null;
                break;
            }
            t10 = it.next();
            mf.a aVar2 = (mf.a) t10;
            if (!aVar.w() || !Intrinsics.a(aVar2.c(), aVar.c())) {
                z10 = false;
                continue;
            } else {
                z10 = true;
                continue;
            }
            if (z10) {
                break;
            }
        }
        mf.a aVar3 = (mf.a) t10;
        if (aVar3 == null || (p10 = aVar3.p()) == null) {
            return new b("", 0, 0, (d) null, 0, false);
        }
        return p10;
    }

    /* access modifiers changed from: protected */
    public final void q(@NotNull e eVar, @NotNull String str, long j10, TextView textView, ImageView imageView) {
        int i10 = a.f30055a[eVar.ordinal()];
        if (i10 == 1) {
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            if (imageView != null) {
                imageView.setImageResource(k1.races_ic_cash);
            }
            if (textView != null) {
                textView.setText(f1.l(j10, e1.Companion.a(str), 0, 0, (q) null, false, 56, (Object) null));
            }
        } else if (i10 == 2) {
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            if (imageView != null) {
                imageView.setImageResource(k1.races_ic_diamond);
            }
            if (textView != null) {
                textView.setText(String.valueOf(j10 / ((long) 100)));
            }
        } else if (i10 != 3) {
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            if (textView != null) {
                textView.setText(this.f30054d);
            }
        } else {
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            if (imageView != null) {
                imageView.setImageResource(k1.races_ic_freespins);
            }
            if (textView != null) {
                textView.setText(String.valueOf(j10));
            }
        }
    }
}
