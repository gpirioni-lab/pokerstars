package ae;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.SwitchCompat;
import j3.a;
import j3.b;
import ld.m1;

public final class h4 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final RelativeLayout f19619a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final SwitchCompat f19620b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f19621c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RelativeLayout f19622d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f19623e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final RelativeLayout f19624f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f19625g;

    private h4(@NonNull RelativeLayout relativeLayout, @NonNull SwitchCompat switchCompat, @NonNull ImageView imageView, @NonNull RelativeLayout relativeLayout2, @NonNull TextView textView, @NonNull RelativeLayout relativeLayout3, @NonNull TextView textView2) {
        this.f19619a = relativeLayout;
        this.f19620b = switchCompat;
        this.f19621c = imageView;
        this.f19622d = relativeLayout2;
        this.f19623e = textView;
        this.f19624f = relativeLayout3;
        this.f19625g = textView2;
    }

    @NonNull
    public static h4 a(@NonNull View view) {
        int i10 = m1.cellSwitch;
        SwitchCompat switchCompat = (SwitchCompat) b.a(view, i10);
        if (switchCompat != null) {
            i10 = m1.f26671f6;
            ImageView imageView = (ImageView) b.a(view, i10);
            if (imageView != null) {
                RelativeLayout relativeLayout = (RelativeLayout) view;
                i10 = m1.subtitle;
                TextView textView = (TextView) b.a(view, i10);
                if (textView != null) {
                    i10 = m1.textLayout;
                    RelativeLayout relativeLayout2 = (RelativeLayout) b.a(view, i10);
                    if (relativeLayout2 != null) {
                        i10 = m1.Eg;
                        TextView textView2 = (TextView) b.a(view, i10);
                        if (textView2 != null) {
                            return new h4(relativeLayout, switchCompat, imageView, relativeLayout, textView, relativeLayout2, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
