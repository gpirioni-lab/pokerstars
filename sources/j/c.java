package j;

import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.google.android.material.snackbar.Snackbar;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;

public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f11696a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ k f11697b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Snackbar f11698c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ CardView f11699d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ CardView f11700e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ TextView f11701f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ TextView f11702g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ Button f11703h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ ImageView f11704i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ ImageView f11705j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ OTConfiguration f11706k;

    public /* synthetic */ c(d dVar, k kVar, Snackbar snackbar, CardView cardView, CardView cardView2, TextView textView, TextView textView2, Button button, ImageView imageView, ImageView imageView2, OTConfiguration oTConfiguration) {
        this.f11696a = dVar;
        this.f11697b = kVar;
        this.f11698c = snackbar;
        this.f11699d = cardView;
        this.f11700e = cardView2;
        this.f11701f = textView;
        this.f11702g = textView2;
        this.f11703h = button;
        this.f11704i = imageView;
        this.f11705j = imageView2;
        this.f11706k = oTConfiguration;
    }

    public final void run() {
        this.f11696a.h(this.f11697b, this.f11698c, this.f11699d, this.f11700e, this.f11701f, this.f11702g, this.f11703h, this.f11704i, this.f11705j, this.f11706k);
    }
}
