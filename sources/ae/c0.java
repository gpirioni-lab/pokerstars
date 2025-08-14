package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class c0 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final RelativeLayout f19290a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RelativeLayout f19291b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f19292c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f19293d;

    private c0(@NonNull RelativeLayout relativeLayout, @NonNull RelativeLayout relativeLayout2, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f19290a = relativeLayout;
        this.f19291b = relativeLayout2;
        this.f19292c = textView;
        this.f19293d = textView2;
    }

    @NonNull
    public static c0 a(@NonNull View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view;
        int i10 = m1.tvDetail;
        TextView textView = (TextView) b.a(view, i10);
        if (textView != null) {
            i10 = m1.tvTitle;
            TextView textView2 = (TextView) b.a(view, i10);
            if (textView2 != null) {
                return new c0(relativeLayout, relativeLayout, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static c0 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.deposit_limit_explained_item, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public RelativeLayout b() {
        return this.f19290a;
    }
}
