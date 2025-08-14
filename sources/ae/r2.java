package ae;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import j3.a;
import j3.b;
import ld.m1;

public final class r2 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final RelativeLayout f20137a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f20138b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f20139c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f20140d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f20141e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final RelativeLayout f20142f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f20143g;

    private r2(@NonNull RelativeLayout relativeLayout, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull RelativeLayout relativeLayout2, @NonNull TextView textView2) {
        this.f20137a = relativeLayout;
        this.f20138b = textView;
        this.f20139c = imageView;
        this.f20140d = imageView2;
        this.f20141e = imageView3;
        this.f20142f = relativeLayout2;
        this.f20143g = textView2;
    }

    @NonNull
    public static r2 a(@NonNull View view) {
        int i10 = m1.appVersion;
        TextView textView = (TextView) b.a(view, i10);
        if (textView != null) {
            i10 = m1.back;
            ImageView imageView = (ImageView) b.a(view, i10);
            if (imageView != null) {
                i10 = m1.backgroundView;
                ImageView imageView2 = (ImageView) b.a(view, i10);
                if (imageView2 != null) {
                    i10 = m1.f26671f6;
                    ImageView imageView3 = (ImageView) b.a(view, i10);
                    if (imageView3 != null) {
                        RelativeLayout relativeLayout = (RelativeLayout) view;
                        i10 = m1.Eg;
                        TextView textView2 = (TextView) b.a(view, i10);
                        if (textView2 != null) {
                            return new r2(relativeLayout, textView, imageView, imageView2, imageView3, relativeLayout, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
