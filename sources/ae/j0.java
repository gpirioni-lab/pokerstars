package ae;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import j3.a;
import j3.b;
import ld.m1;

public final class j0 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final FrameLayout f19670a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f19671b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final LinearLayout f19672c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final AppCompatImageView f19673d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final FrameLayout f19674e;

    private j0(@NonNull FrameLayout frameLayout, @NonNull TextView textView, @NonNull LinearLayout linearLayout, @NonNull AppCompatImageView appCompatImageView, @NonNull FrameLayout frameLayout2) {
        this.f19670a = frameLayout;
        this.f19671b = textView;
        this.f19672c = linearLayout;
        this.f19673d = appCompatImageView;
        this.f19674e = frameLayout2;
    }

    @NonNull
    public static j0 a(@NonNull View view) {
        int i10 = m1.banner_msg;
        TextView textView = (TextView) b.a(view, i10);
        if (textView != null) {
            i10 = m1.bannering_group;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i10);
            if (linearLayout != null) {
                i10 = m1.bannering_image;
                AppCompatImageView appCompatImageView = (AppCompatImageView) b.a(view, i10);
                if (appCompatImageView != null) {
                    FrameLayout frameLayout = (FrameLayout) view;
                    return new j0(frameLayout, textView, linearLayout, appCompatImageView, frameLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public FrameLayout b() {
        return this.f19670a;
    }
}
