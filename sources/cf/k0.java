package cf;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import java.text.DateFormat;
import java.util.List;
import ld.m1;
import mf.a;
import mf.b;
import mf.e;
import nd.h;
import org.jetbrains.annotations.NotNull;

public final class k0 extends t {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final List<a> f29798e;

    /* renamed from: f  reason: collision with root package name */
    private final TextView f29799f;

    /* renamed from: g  reason: collision with root package name */
    private final TextView f29800g;

    /* renamed from: h  reason: collision with root package name */
    private final TextView f29801h;

    /* renamed from: i  reason: collision with root package name */
    private final TextView f29802i;

    /* renamed from: j  reason: collision with root package name */
    private final TextView f29803j;

    /* renamed from: k  reason: collision with root package name */
    private final ImageView f29804k;

    /* renamed from: l  reason: collision with root package name */
    private final View f29805l;

    public k0(@NotNull View view, @NotNull List<a> list) {
        super(view);
        this.f29798e = list;
        this.f29799f = (TextView) view.findViewById(m1.tvGameName);
        this.f29800g = (TextView) view.findViewById(m1.tvRank);
        this.f29801h = (TextView) view.findViewById(m1.tvReward);
        this.f29802i = (TextView) view.findViewById(m1.tvRewardEmpty);
        this.f29803j = (TextView) view.findViewById(m1.tvDateStarted);
        this.f29804k = (ImageView) view.findViewById(m1.ivRewardIcon);
        this.f29805l = view.findViewById(m1.mainLayout);
        d.K(view, w1.L(y7.e().h("races_completed")));
    }

    /* access modifiers changed from: private */
    public static final void u(a aVar, View view) {
        h.f27271l.a(aVar);
    }

    public final void t(int i10) {
        boolean z10;
        int i11;
        String str;
        a aVar = this.f29798e.get(i10);
        TextView textView = this.f29799f;
        if (textView != null) {
            textView.setText(aVar.g());
        }
        b p10 = p(aVar);
        int b10 = p10.b();
        TextView textView2 = this.f29800g;
        if (textView2 != null) {
            if (b10 > 0) {
                str = String.valueOf(b10);
            } else {
                str = o();
            }
            textView2.setText(z2.r("TXTMOB_RankX_N0", str, (String) null, (String) null, (String) null, (String) null, 60, (Object) null));
        }
        mf.d e10 = p10.e();
        int i12 = 0;
        if (e10 == null || e10.a() <= 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            ImageView imageView = this.f29804k;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            TextView textView3 = this.f29802i;
            if (textView3 != null) {
                textView3.setText(o());
            }
        } else if (e10 != null) {
            q(e.valueOf(e10.c()), e10.b(), e10.a(), this.f29801h, this.f29804k);
        }
        TextView textView4 = this.f29801h;
        if (textView4 != null) {
            if (z10) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            textView4.setVisibility(i11);
        }
        TextView textView5 = this.f29802i;
        if (textView5 != null) {
            if (z10) {
                i12 = 8;
            }
            textView5.setVisibility(i12);
        }
        TextView textView6 = this.f29803j;
        if (textView6 != null) {
            textView6.setText(DateFormat.getDateTimeInstance(2, 3).format(Long.valueOf(aVar.a())));
        }
        View view = this.f29805l;
        if (view != null) {
            view.setOnClickListener(new j0(aVar));
        }
    }
}
