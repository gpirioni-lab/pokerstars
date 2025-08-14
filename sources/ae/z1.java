package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class z1 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final FrameLayout f20388a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ConstraintLayout f20389b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f20390c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f20391d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ConstraintLayout f20392e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final AppCompatImageView f20393f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final FrameLayout f20394g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final RecyclerView f20395h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final AppCompatImageView f20396i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final EditText f20397j;

    private z1(@NonNull FrameLayout frameLayout, @NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ConstraintLayout constraintLayout2, @NonNull AppCompatImageView appCompatImageView, @NonNull FrameLayout frameLayout2, @NonNull RecyclerView recyclerView, @NonNull AppCompatImageView appCompatImageView2, @NonNull EditText editText) {
        this.f20388a = frameLayout;
        this.f20389b = constraintLayout;
        this.f20390c = textView;
        this.f20391d = textView2;
        this.f20392e = constraintLayout2;
        this.f20393f = appCompatImageView;
        this.f20394g = frameLayout2;
        this.f20395h = recyclerView;
        this.f20396i = appCompatImageView2;
        this.f20397j = editText;
    }

    @NonNull
    public static z1 a(@NonNull View view) {
        int i10 = m1.search_games_constraint_layout;
        ConstraintLayout constraintLayout = (ConstraintLayout) b.a(view, i10);
        if (constraintLayout != null) {
            i10 = m1.search_games_games_count;
            TextView textView = (TextView) b.a(view, i10);
            if (textView != null) {
                i10 = m1.search_games_games_title;
                TextView textView2 = (TextView) b.a(view, i10);
                if (textView2 != null) {
                    i10 = m1.search_games_header;
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) b.a(view, i10);
                    if (constraintLayout2 != null) {
                        i10 = m1.search_games_magnifying_glass_icon;
                        AppCompatImageView appCompatImageView = (AppCompatImageView) b.a(view, i10);
                        if (appCompatImageView != null) {
                            FrameLayout frameLayout = (FrameLayout) view;
                            i10 = m1.search_games_recycler_view;
                            RecyclerView recyclerView = (RecyclerView) b.a(view, i10);
                            if (recyclerView != null) {
                                i10 = m1.search_games_search_clear;
                                AppCompatImageView appCompatImageView2 = (AppCompatImageView) b.a(view, i10);
                                if (appCompatImageView2 != null) {
                                    i10 = m1.search_games_search_edit_text;
                                    EditText editText = (EditText) b.a(view, i10);
                                    if (editText != null) {
                                        return new z1(frameLayout, constraintLayout, textView, textView2, constraintLayout2, appCompatImageView, frameLayout, recyclerView, appCompatImageView2, editText);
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
    public static z1 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_search_casino_games, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public FrameLayout b() {
        return this.f20388a;
    }
}
