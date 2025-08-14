package j;

import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.google.android.material.snackbar.Snackbar;

public final /* synthetic */ class i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j f11720a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ k f11721b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Snackbar f11722c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ CardView f11723d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ CardView f11724e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ TextView f11725f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ TextView f11726g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ Button f11727h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ ImageView f11728i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ ImageView f11729j;

    public /* synthetic */ i(j jVar, k kVar, Snackbar snackbar, CardView cardView, CardView cardView2, TextView textView, TextView textView2, Button button, ImageView imageView, ImageView imageView2) {
        this.f11720a = jVar;
        this.f11721b = kVar;
        this.f11722c = snackbar;
        this.f11723d = cardView;
        this.f11724e = cardView2;
        this.f11725f = textView;
        this.f11726g = textView2;
        this.f11727h = button;
        this.f11728i = imageView;
        this.f11729j = imageView2;
    }

    public final void run() {
        this.f11720a.l(this.f11721b, this.f11722c, this.f11723d, this.f11724e, this.f11725f, this.f11726g, this.f11727h, this.f11728i, this.f11729j);
    }
}
