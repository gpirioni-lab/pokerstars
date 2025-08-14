package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.casinog.views.MfLottieAnimationView;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class l4 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final RelativeLayout f19828a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MfLottieAnimationView f19829b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final MfLottieAnimationView f19830c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f19831d;

    private l4(@NonNull RelativeLayout relativeLayout, @NonNull MfLottieAnimationView mfLottieAnimationView, @NonNull MfLottieAnimationView mfLottieAnimationView2, @NonNull TextView textView) {
        this.f19828a = relativeLayout;
        this.f19829b = mfLottieAnimationView;
        this.f19830c = mfLottieAnimationView2;
        this.f19831d = textView;
    }

    @NonNull
    public static l4 a(@NonNull View view) {
        int i10 = m1.chest_view;
        MfLottieAnimationView mfLottieAnimationView = (MfLottieAnimationView) b.a(view, i10);
        if (mfLottieAnimationView != null) {
            i10 = m1.progress_view;
            MfLottieAnimationView mfLottieAnimationView2 = (MfLottieAnimationView) b.a(view, i10);
            if (mfLottieAnimationView2 != null) {
                i10 = m1.tv_notif_count;
                TextView textView = (TextView) b.a(view, i10);
                if (textView != null) {
                    return new l4((RelativeLayout) view, mfLottieAnimationView, mfLottieAnimationView2, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static l4 b(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.table_stars_reward_widget, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }
}
