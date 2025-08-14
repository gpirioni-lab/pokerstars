package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class v1 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f20259a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f20260b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f20261c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ListView f20262d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ConstraintLayout f20263e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f20264f;

    private v1(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TextView textView, @NonNull ListView listView, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView2) {
        this.f20259a = constraintLayout;
        this.f20260b = button;
        this.f20261c = textView;
        this.f20262d = listView;
        this.f20263e = constraintLayout2;
        this.f20264f = textView2;
    }

    @NonNull
    public static v1 a(@NonNull View view) {
        int i10 = m1.confirmButton;
        Button button = (Button) b.a(view, i10);
        if (button != null) {
            i10 = m1.f26672o3;
            TextView textView = (TextView) b.a(view, i10);
            if (textView != null) {
                i10 = m1.list;
                ListView listView = (ListView) b.a(view, i10);
                if (listView != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                    i10 = m1.Eg;
                    TextView textView2 = (TextView) b.a(view, i10);
                    if (textView2 != null) {
                        return new v1(constraintLayout, button, textView, listView, constraintLayout, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static v1 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_province_choice, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.f20259a;
    }
}
