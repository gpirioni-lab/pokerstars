package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.LinearLayoutCompat;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class a4 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayoutCompat f19223a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final LinearLayoutCompat f19224b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final LinearLayoutCompat f19225c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f19226d;

    private a4(@NonNull LinearLayoutCompat linearLayoutCompat, @NonNull LinearLayoutCompat linearLayoutCompat2, @NonNull LinearLayoutCompat linearLayoutCompat3, @NonNull TextView textView) {
        this.f19223a = linearLayoutCompat;
        this.f19224b = linearLayoutCompat2;
        this.f19225c = linearLayoutCompat3;
        this.f19226d = textView;
    }

    @NonNull
    public static a4 a(@NonNull View view) {
        int i10 = m1.llLimits;
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) b.a(view, i10);
        if (linearLayoutCompat != null) {
            LinearLayoutCompat linearLayoutCompat2 = (LinearLayoutCompat) view;
            int i11 = m1.tvTitle;
            TextView textView = (TextView) b.a(view, i11);
            if (textView != null) {
                return new a4(linearLayoutCompat2, linearLayoutCompat, linearLayoutCompat2, textView);
            }
            i10 = i11;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static a4 b(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.quick_limit_amounts_view, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }
}
