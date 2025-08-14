package com.plaid.internal;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$ButtonContent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString;
import id.p;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public final class ib extends RecyclerView.h<b> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final a f22376a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final List<Common$ButtonContent> f22377b = new ArrayList();
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final ViewGroup.LayoutParams f22378c = new ViewGroup.LayoutParams(-1, -2);

    public interface a {
        void a(int i10);
    }

    public static final class b extends RecyclerView.f0 {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public final TextView f22379a;

        public b(@NotNull TextView textView) {
            super(textView);
            this.f22379a = textView;
        }
    }

    public ib(@NotNull a aVar) {
        this.f22376a = aVar;
    }

    /* renamed from: a */
    public void onBindViewHolder(@NotNull b bVar, int i10) {
        bVar.getClass();
        TextView textView = bVar.f22379a;
        Common$LocalizedString title = this.f22377b.get(i10).getTitle();
        String str = null;
        if (title != null) {
            str = g9.a(title, bVar.f22379a.getResources(), (String) null, 0, 6);
        }
        textView.setText(str);
        bVar.itemView.setOnClickListener(new p(this, i10));
    }

    public int getItemCount() {
        return this.f22377b.size();
    }

    public int getItemViewType(int i10) {
        if (i10 != 0) {
            return i10 != 1 ? 3 : 2;
        }
        return 1;
    }

    /* JADX WARNING: type inference failed for: r9v1, types: [android.widget.TextView] */
    /* JADX WARNING: type inference failed for: r1v3, types: [com.plaid.internal.core.ui_components.PlaidPrimaryButton] */
    /* JADX WARNING: type inference failed for: r1v4, types: [com.plaid.internal.core.ui_components.PlaidSecondaryButton] */
    /* JADX WARNING: type inference failed for: r1v5, types: [com.plaid.internal.core.ui_components.PlaidTertiaryButton] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public androidx.recyclerview.widget.RecyclerView.f0 onCreateViewHolder(android.view.ViewGroup r8, int r9) {
        /*
            r7 = this;
            r0 = 1
            if (r9 == r0) goto L_0x004c
            r0 = 2
            if (r9 == r0) goto L_0x0033
            r0 = 3
            if (r9 != r0) goto L_0x0022
            com.plaid.internal.core.ui_components.PlaidTertiaryButton r9 = new com.plaid.internal.core.ui_components.PlaidTertiaryButton
            android.content.Context r2 = r8.getContext()
            r3 = 0
            r4 = 0
            r5 = 6
            r6 = 0
            r1 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            android.view.ViewGroup$LayoutParams r8 = new android.view.ViewGroup$LayoutParams
            android.view.ViewGroup$LayoutParams r0 = r7.f22378c
            r8.<init>(r0)
            r9.setLayoutParams(r8)
            goto L_0x0064
        L_0x0022:
            com.plaid.internal.w7 r8 = new com.plaid.internal.w7
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            java.lang.String r0 = "View type unsupported: "
            java.lang.String r9 = kotlin.jvm.internal.Intrinsics.i(r0, r9)
            r0 = 0
            r8.<init>(r9, r0, r0)
            throw r8
        L_0x0033:
            com.plaid.internal.core.ui_components.PlaidSecondaryButton r9 = new com.plaid.internal.core.ui_components.PlaidSecondaryButton
            android.content.Context r2 = r8.getContext()
            r3 = 0
            r4 = 0
            r5 = 6
            r6 = 0
            r1 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            android.view.ViewGroup$LayoutParams r8 = new android.view.ViewGroup$LayoutParams
            android.view.ViewGroup$LayoutParams r0 = r7.f22378c
            r8.<init>(r0)
            r9.setLayoutParams(r8)
            goto L_0x0064
        L_0x004c:
            com.plaid.internal.core.ui_components.PlaidPrimaryButton r9 = new com.plaid.internal.core.ui_components.PlaidPrimaryButton
            android.content.Context r2 = r8.getContext()
            r3 = 0
            r4 = 0
            r5 = 6
            r6 = 0
            r1 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            android.view.ViewGroup$LayoutParams r8 = new android.view.ViewGroup$LayoutParams
            android.view.ViewGroup$LayoutParams r0 = r7.f22378c
            r8.<init>(r0)
            r9.setLayoutParams(r8)
        L_0x0064:
            com.plaid.internal.ib$b r8 = new com.plaid.internal.ib$b
            r8.<init>(r9)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.ib.onCreateViewHolder(android.view.ViewGroup, int):androidx.recyclerview.widget.RecyclerView$f0");
    }

    public static final void a(ib ibVar, int i10, View view) {
        ibVar.f22376a.a(i10);
    }
}
