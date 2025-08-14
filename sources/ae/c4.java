package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.casinog.views.BaseSlider;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class c4 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final View f19323a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public final LinearLayout f19324b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final BaseSlider f19325c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f19326d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f19327e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    public final TextView f19328f;

    private c4(@NonNull View view, @Nullable LinearLayout linearLayout, @NonNull BaseSlider baseSlider, @NonNull TextView textView, @NonNull TextView textView2, @Nullable TextView textView3) {
        this.f19323a = view;
        this.f19324b = linearLayout;
        this.f19325c = baseSlider;
        this.f19326d = textView;
        this.f19327e = textView2;
        this.f19328f = textView3;
    }

    @NonNull
    public static c4 a(@NonNull View view) {
        LinearLayout linearLayout = (LinearLayout) b.a(view, m1.minmax_layout);
        int i10 = m1.range_slider;
        BaseSlider baseSlider = (BaseSlider) b.a(view, i10);
        if (baseSlider != null) {
            i10 = m1.tv_max;
            TextView textView = (TextView) b.a(view, i10);
            if (textView != null) {
                i10 = m1.tv_min;
                TextView textView2 = (TextView) b.a(view, i10);
                if (textView2 != null) {
                    return new c4(view, linearLayout, baseSlider, textView, textView2, (TextView) b.a(view, m1.tv_separator));
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static c4 b(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup != null) {
            layoutInflater.inflate(o1.range_slider, viewGroup);
            return a(viewGroup);
        }
        throw new NullPointerException("parent");
    }
}
