package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.casinog.views.ExoPlayerView;
import com.pokerstars.casinog.views.MfLottieAnimationView;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class w2 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final FrameLayout f20287a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f20288b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final FrameLayout f20289c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final FrameLayout f20290d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ProgressBar f20291e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final MfLottieAnimationView f20292f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final RelativeLayout f20293g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final FrameLayout f20294h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ImageView f20295i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f20296j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ExoPlayerView f20297k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final ExoPlayerView f20298l;

    private w2(@NonNull FrameLayout frameLayout, @NonNull TextView textView, @NonNull FrameLayout frameLayout2, @NonNull FrameLayout frameLayout3, @NonNull ProgressBar progressBar, @NonNull MfLottieAnimationView mfLottieAnimationView, @NonNull RelativeLayout relativeLayout, @NonNull FrameLayout frameLayout4, @NonNull ImageView imageView, @NonNull TextView textView2, @NonNull ExoPlayerView exoPlayerView, @NonNull ExoPlayerView exoPlayerView2) {
        this.f20287a = frameLayout;
        this.f20288b = textView;
        this.f20289c = frameLayout2;
        this.f20290d = frameLayout3;
        this.f20291e = progressBar;
        this.f20292f = mfLottieAnimationView;
        this.f20293g = relativeLayout;
        this.f20294h = frameLayout4;
        this.f20295i = imageView;
        this.f20296j = textView2;
        this.f20297k = exoPlayerView;
        this.f20298l = exoPlayerView2;
    }

    @NonNull
    public static w2 a(@NonNull View view) {
        int i10 = m1.appVersion;
        TextView textView = (TextView) b.a(view, i10);
        if (textView != null) {
            i10 = m1.exoBorder;
            FrameLayout frameLayout = (FrameLayout) b.a(view, i10);
            if (frameLayout != null) {
                i10 = m1.exoCover;
                FrameLayout frameLayout2 = (FrameLayout) b.a(view, i10);
                if (frameLayout2 != null) {
                    i10 = m1.indeterminateProgress;
                    ProgressBar progressBar = (ProgressBar) b.a(view, i10);
                    if (progressBar != null) {
                        i10 = m1.lottie;
                        MfLottieAnimationView mfLottieAnimationView = (MfLottieAnimationView) b.a(view, i10);
                        if (mfLottieAnimationView != null) {
                            i10 = m1.progressGroup;
                            RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i10);
                            if (relativeLayout != null) {
                                FrameLayout frameLayout3 = (FrameLayout) view;
                                i10 = m1.progressIcon;
                                ImageView imageView = (ImageView) b.a(view, i10);
                                if (imageView != null) {
                                    i10 = m1.progressMsg;
                                    TextView textView2 = (TextView) b.a(view, i10);
                                    if (textView2 != null) {
                                        i10 = m1.videoCenter;
                                        ExoPlayerView exoPlayerView = (ExoPlayerView) b.a(view, i10);
                                        if (exoPlayerView != null) {
                                            i10 = m1.videoFull;
                                            ExoPlayerView exoPlayerView2 = (ExoPlayerView) b.a(view, i10);
                                            if (exoPlayerView2 != null) {
                                                return new w2(frameLayout3, textView, frameLayout, frameLayout2, progressBar, mfLottieAnimationView, relativeLayout, frameLayout3, imageView, textView2, exoPlayerView, exoPlayerView2);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static w2 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static w2 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.loading_overlay, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public FrameLayout b() {
        return this.f20287a;
    }
}
