package com.plaid.internal;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.plaid.link.R;
import j3.a;
import j3.b;

public final class jd implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final ConstraintLayout f22593a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f22594b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f22595c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f22596d;

    public jd(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.f22593a = constraintLayout;
        this.f22594b = textView;
        this.f22595c = textView2;
        this.f22596d = textView3;
    }

    @NonNull
    public static jd a(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.plaid_ordered_list_item, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        int i10 = R.id.detail;
        TextView textView = (TextView) b.a(inflate, i10);
        if (textView != null) {
            i10 = R.id.label;
            TextView textView2 = (TextView) b.a(inflate, i10);
            if (textView2 != null) {
                i10 = R.id.number;
                TextView textView3 = (TextView) b.a(inflate, i10);
                if (textView3 != null) {
                    return new jd((ConstraintLayout) inflate, textView, textView2, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i10)));
    }

    @NonNull
    public View getRoot() {
        return this.f22593a;
    }
}
