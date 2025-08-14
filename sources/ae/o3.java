package ae;

import android.view.View;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.pokerstars.casinog.views.MfLottieAnimationView;
import com.pokerstars.casinog.views.PinView;
import j3.a;
import j3.b;
import ld.m1;

public final class o3 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final PinView f19977a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final EditText f19978b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final AppCompatImageView f19979c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final MfLottieAnimationView f19980d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final LinearLayoutCompat f19981e;

    private o3(@NonNull PinView pinView, @NonNull EditText editText, @NonNull AppCompatImageView appCompatImageView, @NonNull MfLottieAnimationView mfLottieAnimationView, @NonNull LinearLayoutCompat linearLayoutCompat) {
        this.f19977a = pinView;
        this.f19978b = editText;
        this.f19979c = appCompatImageView;
        this.f19980d = mfLottieAnimationView;
        this.f19981e = linearLayoutCompat;
    }

    @NonNull
    public static o3 a(@NonNull View view) {
        int i10 = m1.pin_hidden_input;
        EditText editText = (EditText) b.a(view, i10);
        if (editText != null) {
            i10 = m1.pin_visibility_button;
            AppCompatImageView appCompatImageView = (AppCompatImageView) b.a(view, i10);
            if (appCompatImageView != null) {
                i10 = m1.progress_animation;
                MfLottieAnimationView mfLottieAnimationView = (MfLottieAnimationView) b.a(view, i10);
                if (mfLottieAnimationView != null) {
                    i10 = m1.stars_pin_digits_container;
                    LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) b.a(view, i10);
                    if (linearLayoutCompat != null) {
                        return new o3((PinView) view, editText, appCompatImageView, mfLottieAnimationView, linearLayoutCompat);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public PinView b() {
        return this.f19977a;
    }
}
