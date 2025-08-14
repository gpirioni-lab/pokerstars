package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TableRow;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class i implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TableRow f19626a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ConstraintLayout f19627b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f19628c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f19629d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f19630e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f19631f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f19632g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f19633h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f19634i;

    private i(@NonNull TableRow tableRow, @NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4) {
        this.f19626a = tableRow;
        this.f19627b = constraintLayout;
        this.f19628c = imageView;
        this.f19629d = imageView2;
        this.f19630e = imageView3;
        this.f19631f = textView;
        this.f19632g = textView2;
        this.f19633h = textView3;
        this.f19634i = textView4;
    }

    @NonNull
    public static i a(@NonNull View view) {
        int i10 = m1.clWreath;
        ConstraintLayout constraintLayout = (ConstraintLayout) b.a(view, i10);
        if (constraintLayout != null) {
            i10 = m1.ivLeaderBoardCup;
            ImageView imageView = (ImageView) b.a(view, i10);
            if (imageView != null) {
                i10 = m1.ivWreathLeft;
                ImageView imageView2 = (ImageView) b.a(view, i10);
                if (imageView2 != null) {
                    i10 = m1.ivWreathRight;
                    ImageView imageView3 = (ImageView) b.a(view, i10);
                    if (imageView3 != null) {
                        i10 = m1.tvValuePlayer;
                        TextView textView = (TextView) b.a(view, i10);
                        if (textView != null) {
                            i10 = m1.tvValuePrize;
                            TextView textView2 = (TextView) b.a(view, i10);
                            if (textView2 != null) {
                                i10 = m1.tvValueRank;
                                TextView textView3 = (TextView) b.a(view, i10);
                                if (textView3 != null) {
                                    i10 = m1.tvValueScore;
                                    TextView textView4 = (TextView) b.a(view, i10);
                                    if (textView4 != null) {
                                        return new i((TableRow) view, constraintLayout, imageView, imageView2, imageView3, textView, textView2, textView3, textView4);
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
    public static i c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static i d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.casino_races_leaderboard_row, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public TableRow b() {
        return this.f19626a;
    }
}
