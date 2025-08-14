package ae;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import j3.a;
import j3.b;
import ld.m1;

public final class a3 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f19212a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f19213b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f19214c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f19215d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f19216e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ConstraintLayout f19217f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final LinearLayout f19218g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f19219h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ConstraintLayout f19220i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f19221j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f19222k;

    private a3(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TextView textView, @NonNull TextView textView2, @NonNull RecyclerView recyclerView, @NonNull ConstraintLayout constraintLayout2, @NonNull LinearLayout linearLayout, @NonNull TextView textView3, @NonNull ConstraintLayout constraintLayout3, @NonNull TextView textView4, @NonNull TextView textView5) {
        this.f19212a = constraintLayout;
        this.f19213b = button;
        this.f19214c = textView;
        this.f19215d = textView2;
        this.f19216e = recyclerView;
        this.f19217f = constraintLayout2;
        this.f19218g = linearLayout;
        this.f19219h = textView3;
        this.f19220i = constraintLayout3;
        this.f19221j = textView4;
        this.f19222k = textView5;
    }

    @NonNull
    public static a3 a(@NonNull View view) {
        int i10 = m1.btnJoinClub;
        Button button = (Button) b.a(view, i10);
        if (button != null) {
            i10 = m1.f26674p3;
            TextView textView = (TextView) b.a(view, i10);
            if (textView != null) {
                i10 = m1.gameCount;
                TextView textView2 = (TextView) b.a(view, i10);
                if (textView2 != null) {
                    i10 = m1.list;
                    RecyclerView recyclerView = (RecyclerView) b.a(view, i10);
                    if (recyclerView != null) {
                        ConstraintLayout constraintLayout = (ConstraintLayout) view;
                        i10 = m1.rlJoinClubContainer;
                        LinearLayout linearLayout = (LinearLayout) b.a(view, i10);
                        if (linearLayout != null) {
                            i10 = m1.Eg;
                            TextView textView3 = (TextView) b.a(view, i10);
                            if (textView3 != null) {
                                i10 = m1.titleContainer;
                                ConstraintLayout constraintLayout2 = (ConstraintLayout) b.a(view, i10);
                                if (constraintLayout2 != null) {
                                    i10 = m1.tvJoinClub;
                                    TextView textView4 = (TextView) b.a(view, i10);
                                    if (textView4 != null) {
                                        i10 = m1.tvNoGames;
                                        TextView textView5 = (TextView) b.a(view, i10);
                                        if (textView5 != null) {
                                            return new a3(constraintLayout, button, textView, textView2, recyclerView, constraintLayout, linearLayout, textView3, constraintLayout2, textView4, textView5);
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
    public ConstraintLayout b() {
        return this.f19212a;
    }
}
