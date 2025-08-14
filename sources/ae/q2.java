package ae;

import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import j3.a;
import j3.b;
import ld.m1;

public final class q2 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f20101a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final LinearLayout f20102b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final LinearLayout f20103c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final LinearLayout f20104d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final LinearLayout f20105e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final LinearLayout f20106f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final LinearLayout f20107g;

    private q2(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull LinearLayout linearLayout3, @NonNull LinearLayout linearLayout4, @NonNull LinearLayout linearLayout5, @NonNull LinearLayout linearLayout6, @NonNull LinearLayout linearLayout7) {
        this.f20101a = linearLayout;
        this.f20102b = linearLayout2;
        this.f20103c = linearLayout3;
        this.f20104d = linearLayout4;
        this.f20105e = linearLayout5;
        this.f20106f = linearLayout6;
        this.f20107g = linearLayout7;
    }

    @NonNull
    public static q2 a(@NonNull View view) {
        int i10 = m1.icons_container_bottom;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i10);
        if (linearLayout != null) {
            i10 = m1.icons_container_bottom_left;
            LinearLayout linearLayout2 = (LinearLayout) b.a(view, i10);
            if (linearLayout2 != null) {
                i10 = m1.icons_container_bottom_right;
                LinearLayout linearLayout3 = (LinearLayout) b.a(view, i10);
                if (linearLayout3 != null) {
                    i10 = m1.icons_container_left;
                    LinearLayout linearLayout4 = (LinearLayout) b.a(view, i10);
                    if (linearLayout4 != null) {
                        i10 = m1.icons_container_right;
                        LinearLayout linearLayout5 = (LinearLayout) b.a(view, i10);
                        if (linearLayout5 != null) {
                            i10 = m1.icons_container_top;
                            LinearLayout linearLayout6 = (LinearLayout) b.a(view, i10);
                            if (linearLayout6 != null) {
                                return new q2((LinearLayout) view, linearLayout, linearLayout2, linearLayout3, linearLayout4, linearLayout5, linearLayout6);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
