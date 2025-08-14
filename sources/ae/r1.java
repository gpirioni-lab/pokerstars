package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.google.android.flexbox.FlexboxLayout;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class r1 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final FrameLayout f20127a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final LinearLayout f20128b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final FlexboxLayout f20129c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ConstraintLayout f20130d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Button f20131e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final LinearLayout f20132f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ConstraintLayout f20133g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final NestedScrollView f20134h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f20135i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f20136j;

    private r1(@NonNull FrameLayout frameLayout, @NonNull LinearLayout linearLayout, @NonNull FlexboxLayout flexboxLayout, @NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull LinearLayout linearLayout2, @NonNull ConstraintLayout constraintLayout2, @NonNull NestedScrollView nestedScrollView, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f20127a = frameLayout;
        this.f20128b = linearLayout;
        this.f20129c = flexboxLayout;
        this.f20130d = constraintLayout;
        this.f20131e = button;
        this.f20132f = linearLayout2;
        this.f20133g = constraintLayout2;
        this.f20134h = nestedScrollView;
        this.f20135i = textView;
        this.f20136j = textView2;
    }

    @NonNull
    public static r1 a(@NonNull View view) {
        int i10 = m1.backgroundFrame;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i10);
        if (linearLayout != null) {
            i10 = m1.bodyLayout;
            FlexboxLayout flexboxLayout = (FlexboxLayout) b.a(view, i10);
            if (flexboxLayout != null) {
                i10 = m1.bottomLayout;
                ConstraintLayout constraintLayout = (ConstraintLayout) b.a(view, i10);
                if (constraintLayout != null) {
                    i10 = m1.btnShowGames;
                    Button button = (Button) b.a(view, i10);
                    if (button != null) {
                        i10 = m1.layoutGamesCount;
                        LinearLayout linearLayout2 = (LinearLayout) b.a(view, i10);
                        if (linearLayout2 != null) {
                            i10 = m1.mainLayout;
                            ConstraintLayout constraintLayout2 = (ConstraintLayout) b.a(view, i10);
                            if (constraintLayout2 != null) {
                                i10 = m1.scroll;
                                NestedScrollView nestedScrollView = (NestedScrollView) b.a(view, i10);
                                if (nestedScrollView != null) {
                                    i10 = m1.textGamesAvailable;
                                    TextView textView = (TextView) b.a(view, i10);
                                    if (textView != null) {
                                        i10 = m1.textGamesCount;
                                        TextView textView2 = (TextView) b.a(view, i10);
                                        if (textView2 != null) {
                                            return new r1((FrameLayout) view, linearLayout, flexboxLayout, constraintLayout, button, linearLayout2, constraintLayout2, nestedScrollView, textView, textView2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static r1 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_poker_filter, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public FrameLayout b() {
        return this.f20127a;
    }
}
