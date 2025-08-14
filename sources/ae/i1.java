package ae;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import j3.a;
import j3.b;
import ld.m1;

public final class i1 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final FrameLayout f19646a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RelativeLayout f19647b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final AppCompatImageView f19648c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f19649d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final FrameLayout f19650e;

    private i1(@NonNull FrameLayout frameLayout, @NonNull RelativeLayout relativeLayout, @NonNull AppCompatImageView appCompatImageView, @NonNull TextView textView, @NonNull FrameLayout frameLayout2) {
        this.f19646a = frameLayout;
        this.f19647b = relativeLayout;
        this.f19648c = appCompatImageView;
        this.f19649d = textView;
        this.f19650e = frameLayout2;
    }

    @NonNull
    public static i1 a(@NonNull View view) {
        int i10 = m1.maintenance_group;
        RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i10);
        if (relativeLayout != null) {
            i10 = m1.maintenance_image;
            AppCompatImageView appCompatImageView = (AppCompatImageView) b.a(view, i10);
            if (appCompatImageView != null) {
                i10 = m1.maintenance_msg;
                TextView textView = (TextView) b.a(view, i10);
                if (textView != null) {
                    FrameLayout frameLayout = (FrameLayout) view;
                    return new i1(frameLayout, relativeLayout, appCompatImageView, textView, frameLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public FrameLayout b() {
        return this.f19646a;
    }
}
