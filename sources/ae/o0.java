package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.pokerstars.casinog.views.ExoPlayerView;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class o0 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final RelativeLayout f19951a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ConstraintLayout f19952b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f19953c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RelativeLayout f19954d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f19955e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f19956f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f19957g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ExoPlayerView f19958h;

    private o0(@NonNull RelativeLayout relativeLayout, @NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull RelativeLayout relativeLayout2, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ExoPlayerView exoPlayerView) {
        this.f19951a = relativeLayout;
        this.f19952b = constraintLayout;
        this.f19953c = imageView;
        this.f19954d = relativeLayout2;
        this.f19955e = recyclerView;
        this.f19956f = textView;
        this.f19957g = textView2;
        this.f19958h = exoPlayerView;
    }

    @NonNull
    public static o0 a(@NonNull View view) {
        int i10 = m1.clOutOfFuel;
        ConstraintLayout constraintLayout = (ConstraintLayout) b.a(view, i10);
        if (constraintLayout != null) {
            i10 = m1.ivWatermark;
            ImageView imageView = (ImageView) b.a(view, i10);
            if (imageView != null) {
                RelativeLayout relativeLayout = (RelativeLayout) view;
                i10 = m1.recyclerView;
                RecyclerView recyclerView = (RecyclerView) b.a(view, i10);
                if (recyclerView != null) {
                    i10 = m1.tvOutOfFuelSubtitle;
                    TextView textView = (TextView) b.a(view, i10);
                    if (textView != null) {
                        i10 = m1.tvOutOfFuelTitle;
                        TextView textView2 = (TextView) b.a(view, i10);
                        if (textView2 != null) {
                            i10 = m1.videoOutOfFuel;
                            ExoPlayerView exoPlayerView = (ExoPlayerView) b.a(view, i10);
                            if (exoPlayerView != null) {
                                return new o0(relativeLayout, constraintLayout, imageView, relativeLayout, recyclerView, textView, textView2, exoPlayerView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static o0 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_casino_races, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public RelativeLayout b() {
        return this.f19951a;
    }
}
