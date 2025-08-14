package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SearchView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class a2 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f19204a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ConstraintLayout f19205b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f19206c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final FrameLayout f19207d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f19208e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f19209f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Group f19210g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final SearchView f19211h;

    private a2(@NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull RecyclerView recyclerView, @NonNull FrameLayout frameLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull Group group, @NonNull SearchView searchView) {
        this.f19204a = constraintLayout;
        this.f19205b = constraintLayout2;
        this.f19206c = recyclerView;
        this.f19207d = frameLayout;
        this.f19208e = textView;
        this.f19209f = textView2;
        this.f19210g = group;
        this.f19211h = searchView;
    }

    @NonNull
    public static a2 a(@NonNull View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i10 = m1.recyclerView;
        RecyclerView recyclerView = (RecyclerView) b.a(view, i10);
        if (recyclerView != null) {
            i10 = m1.searchFrameView;
            FrameLayout frameLayout = (FrameLayout) b.a(view, i10);
            if (frameLayout != null) {
                i10 = m1.searchInfo1;
                TextView textView = (TextView) b.a(view, i10);
                if (textView != null) {
                    i10 = m1.searchInfo2;
                    TextView textView2 = (TextView) b.a(view, i10);
                    if (textView2 != null) {
                        i10 = m1.searchInfoGroup;
                        Group group = (Group) b.a(view, i10);
                        if (group != null) {
                            i10 = m1.searchView;
                            SearchView searchView = (SearchView) b.a(view, i10);
                            if (searchView != null) {
                                return new a2(constraintLayout, constraintLayout, recyclerView, frameLayout, textView, textView2, group, searchView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static a2 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_search_poker_tournaments, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.f19204a;
    }
}
