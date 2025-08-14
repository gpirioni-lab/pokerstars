package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class p3 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f20024a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final LinearLayout f20025b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f20026c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f20027d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f20028e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f20029f;

    private p3(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4) {
        this.f20024a = linearLayout;
        this.f20025b = linearLayout2;
        this.f20026c = textView;
        this.f20027d = textView2;
        this.f20028e = textView3;
        this.f20029f = textView4;
    }

    @NonNull
    public static p3 a(@NonNull View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i10 = m1.tvBounty;
        TextView textView = (TextView) b.a(view, i10);
        if (textView != null) {
            i10 = m1.tvChips;
            TextView textView2 = (TextView) b.a(view, i10);
            if (textView2 != null) {
                i10 = m1.tvPlayer;
                TextView textView3 = (TextView) b.a(view, i10);
                if (textView3 != null) {
                    i10 = m1.tvRank;
                    TextView textView4 = (TextView) b.a(view, i10);
                    if (textView4 != null) {
                        return new p3(linearLayout, linearLayout, textView, textView2, textView3, textView4);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static p3 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.player_list_item, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public LinearLayout b() {
        return this.f20024a;
    }
}
