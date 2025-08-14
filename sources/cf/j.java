package cf;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.CountDownTimer;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.ExoPlayerView;
import com.pokerstars.casinog.views.LiveCasinoBannerView;
import com.pokerstars.mf.n3;
import com.pokerstars.mf.w0;
import com.pokerstars.mf.w1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s0;
import ld.j1;
import ld.m1;
import le.e;
import org.jetbrains.annotations.NotNull;

public abstract class j extends e {
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    public static final a f29748u = new a((DefaultConstructorMarker) null);

    /* renamed from: m  reason: collision with root package name */
    private CountDownTimer f29749m;

    /* renamed from: n  reason: collision with root package name */
    private TextView f29750n;

    /* renamed from: o  reason: collision with root package name */
    private ImageView f29751o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public TextView f29752p;

    /* renamed from: q  reason: collision with root package name */
    private TextView f29753q;

    /* renamed from: r  reason: collision with root package name */
    private LiveCasinoBannerView f29754r;

    /* renamed from: s  reason: collision with root package name */
    private TextView f29755s;

    /* renamed from: t  reason: collision with root package name */
    private ExoPlayerView f29756t;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final class b extends CountDownTimer {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ j f29757a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(long j10, j jVar) {
            super(j10, 1000);
            this.f29757a = jVar;
        }

        public void onFinish() {
            TextView J = this.f29757a.f29752p;
            if (J != null) {
                J.setVisibility(8);
            }
        }

        public void onTick(long j10) {
            s0 s0Var = s0.f39155a;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            String format = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(timeUnit.toHours(j10)), Long.valueOf(timeUnit.toMinutes(j10) % TimeUnit.HOURS.toMinutes(1)), Long.valueOf(timeUnit.toSeconds(j10) % TimeUnit.MINUTES.toSeconds(1))}, 3));
            int color = androidx.core.content.a.getColor(this.f29757a.itemView.getContext(), j1.starsNeutral);
            String str = "Table opens in:\n " + format;
            SpannableString spannableString = new SpannableString(str);
            spannableString.setSpan(new RelativeSizeSpan(3.0f), 16, str.length(), 0);
            spannableString.setSpan(new ForegroundColorSpan(color), 16, str.length(), 0);
            TextView J = this.f29757a.f29752p;
            if (J != null) {
                J.setVisibility(0);
            }
            TextView J2 = this.f29757a.f29752p;
            if (J2 != null) {
                J2.setText(spannableString);
            }
        }
    }

    public j(@NotNull View view, @NotNull JsonObject jsonObject, int i10, @NotNull e eVar) {
        super(view, jsonObject, i10, eVar);
    }

    private final void L() {
        TextView textView = this.f29752p;
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = this.f29753q;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        LiveCasinoBannerView liveCasinoBannerView = this.f29754r;
        if (liveCasinoBannerView != null) {
            liveCasinoBannerView.setVisibility(8);
        }
        LiveCasinoBannerView liveCasinoBannerView2 = this.f29754r;
        if (liveCasinoBannerView2 != null) {
            liveCasinoBannerView2.clear();
        }
    }

    private final void M() {
        P(this.itemView.getContext(), j1.white);
        TextView textView = this.f29750n;
        if (textView != null) {
            textView.setText("");
        }
    }

    private final void N() {
        CountDownTimer countDownTimer = this.f29749m;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.f29749m = null;
    }

    private final void O(boolean z10) {
        if (z10) {
            L();
            ImageView m10 = m();
            if (m10 != null) {
                m10.setImageDrawable((Drawable) null);
            }
        }
        N();
        M();
    }

    private final void P(Context context, int i10) {
        TextView textView = this.f29750n;
        if (textView != null) {
            textView.setTextColor(androidx.core.content.a.getColor(context, i10));
        }
        ImageView imageView = this.f29751o;
        if (imageView != null) {
            imageView.setColorFilter(androidx.core.content.a.getColor(context, i10));
        }
    }

    private final void Q(boolean z10) {
        int i10;
        TextView textView = this.f29750n;
        int i11 = 0;
        if (textView != null) {
            if (z10) {
                i10 = 0;
            } else {
                i10 = 4;
            }
            textView.setVisibility(i10);
        }
        ImageView imageView = this.f29751o;
        if (imageView != null) {
            if (!z10) {
                i11 = 4;
            }
            imageView.setVisibility(i11);
        }
    }

    private final void R(Context context, long j10, long j11, boolean z10) {
        boolean z11 = true;
        if (z10) {
            Q(true);
            int i10 = (j11 > j10 ? 1 : (j11 == j10 ? 0 : -1));
            if (i10 == 0) {
                P(context, j1.starsRed);
            } else {
                if (0 > j11 || i10 >= 0) {
                    z11 = false;
                }
                if (z11) {
                    P(context, j1.warning_green);
                } else {
                    Q(false);
                }
            }
            TextView textView = this.f29750n;
            if (textView != null) {
                textView.setText(j11 + "/" + j10);
            }
        } else if (j11 >= 0) {
            P(context, j1.white);
            Q(true);
            TextView textView2 = this.f29750n;
            if (textView2 != null) {
                textView2.setText(String.valueOf(j11));
            }
        } else {
            Q(false);
        }
    }

    private final void S(n3 n3Var) {
        LiveCasinoBannerView liveCasinoBannerView = this.f29754r;
        if (liveCasinoBannerView != null) {
            liveCasinoBannerView.setVisibility(0);
            if (n3Var.c() != null) {
                U(liveCasinoBannerView, n3Var.c());
                return;
            }
            L();
            liveCasinoBannerView.setVisibility(8);
        }
    }

    private final void T(Long l10) {
        long currentTimeMillis = System.currentTimeMillis() / ((long) 1000);
        if (l10 != null && l10.longValue() != 0 && l10.longValue() > currentTimeMillis) {
            this.f29749m = new b(l10.longValue() - currentTimeMillis, this).start();
        }
    }

    private final void U(LiveCasinoBannerView liveCasinoBannerView, JsonArray jsonArray) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<JsonElement> it = jsonArray.iterator();
        while (it.hasNext()) {
            String N = w1.N(it.next());
            if (N != null) {
                if (s.V(N, '|', false, 2, (Object) null)) {
                    List N0 = s.N0(N, new char[]{'|'}, false, 0, 6, (Object) null);
                    arrayList2.add(new Pair(N0.get(0), N0.get(1)));
                } else if (s.V(N, '%', false, 2, (Object) null)) {
                    List N02 = s.N0(N, new char[]{'%'}, false, 0, 6, (Object) null);
                    arrayList.add(new Pair(N02.get(0), N02.get(1)));
                } else {
                    arrayList.add(new Pair(N, null));
                }
            }
        }
        if (!arrayList.isEmpty()) {
            liveCasinoBannerView.g(arrayList);
        }
        if (!arrayList2.isEmpty()) {
            liveCasinoBannerView.f(arrayList2);
        }
        if (arrayList.isEmpty() && arrayList2.isEmpty()) {
            L();
        }
    }

    public final void K(@NotNull String str, @NotNull n3 n3Var, Long l10, String str2, boolean z10) {
        long j10;
        long j11;
        this.f29750n = (TextView) this.itemView.findViewById(m1.multiplayerText);
        this.f29751o = (ImageView) this.itemView.findViewById(m1.multiplayerIcon);
        this.f29752p = (TextView) this.itemView.findViewById(m1.tableOpensCountdown);
        this.f29753q = (TextView) this.itemView.findViewById(m1.blackjackMessageBanner);
        this.f29754r = (LiveCasinoBannerView) this.itemView.findViewById(m1.rouletteBannerView);
        this.f29755s = (TextView) this.itemView.findViewById(m1.casinoGameTitle);
        this.f29756t = (ExoPlayerView) this.itemView.findViewById(m1.casinoCellVideoView);
        O(z10);
        TextView textView = this.f29755s;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = this.f29755s;
        if (textView2 != null) {
            textView2.setText(str);
        }
        TextView textView3 = this.f29753q;
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        TextView textView4 = this.f29752p;
        if (textView4 != null) {
            textView4.setVisibility(8);
        }
        T(n3Var.b());
        S(n3Var);
        Context context = this.itemView.getContext();
        if (l10 != null) {
            j10 = l10.longValue();
        } else {
            j10 = -1;
        }
        Long a10 = n3Var.a();
        if (a10 != null) {
            j11 = a10.longValue();
        } else {
            j11 = -1;
        }
        R(context, j10, j11, w0.f31763a.h(str2));
    }

    public void r(boolean z10) {
        super.r(z10);
        if (!z10) {
            N();
            M();
            L();
        }
    }
}
