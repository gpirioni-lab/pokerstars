package com.plaid.internal;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.ConsentPaneOuterClass$ConsentPane;
import com.plaid.internal.core.ui_components.PlaidSellingPoint;
import com.plaid.link.R;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public final class cf extends RecyclerView.h<a> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final List<ConsentPaneOuterClass$ConsentPane.Rendering.Section> f21633a = new ArrayList();

    public static final class a extends RecyclerView.f0 {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public final PlaidSellingPoint f21634a;

        public a(@NotNull PlaidSellingPoint plaidSellingPoint) {
            super(plaidSellingPoint);
            this.f21634a = plaidSellingPoint;
        }
    }

    public int getItemCount() {
        return this.f21633a.size();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x002e, code lost:
        if (r1 == null) goto L_0x0030;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.f0 r13, int r14) {
        /*
            r12 = this;
            com.plaid.internal.cf$a r13 = (com.plaid.internal.cf.a) r13
            java.util.List<com.plaid.internal.core.protos.link.workflow.nodes.panes.ConsentPaneOuterClass$ConsentPane$Rendering$Section> r0 = r12.f21633a
            java.lang.Object r14 = r0.get(r14)
            com.plaid.internal.core.protos.link.workflow.nodes.panes.ConsentPaneOuterClass$ConsentPane$Rendering$Section r14 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.ConsentPaneOuterClass.ConsentPane.Rendering.Section) r14
            com.plaid.internal.core.ui_components.PlaidSellingPoint r0 = r13.f21634a
            android.content.res.Resources r0 = r0.getResources()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString r1 = r14.getHeader()
            r2 = 4
            r3 = 0
            java.lang.String r4 = ""
            r5 = 0
            if (r1 != 0) goto L_0x001c
            goto L_0x0030
        L_0x001c:
            com.plaid.internal.core.ui_components.PlaidSellingPoint r6 = r13.f21634a
            android.content.Context r6 = r6.getContext()
            if (r6 != 0) goto L_0x0026
            r6 = r5
            goto L_0x002a
        L_0x0026:
            java.lang.String r6 = r6.getPackageName()
        L_0x002a:
            java.lang.String r1 = com.plaid.internal.g9.a(r1, r0, r6, r3, r2)
            if (r1 != 0) goto L_0x0031
        L_0x0030:
            r1 = r4
        L_0x0031:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString r6 = r14.getDescription()
            if (r6 != 0) goto L_0x0038
            goto L_0x004e
        L_0x0038:
            com.plaid.internal.core.ui_components.PlaidSellingPoint r7 = r13.f21634a
            android.content.Context r7 = r7.getContext()
            if (r7 != 0) goto L_0x0042
            r7 = r5
            goto L_0x0046
        L_0x0042:
            java.lang.String r7 = r7.getPackageName()
        L_0x0046:
            java.lang.String r0 = com.plaid.internal.g9.a(r6, r0, r7, r3, r2)
            if (r0 != 0) goto L_0x004d
            goto L_0x004e
        L_0x004d:
            r4 = r0
        L_0x004e:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$RenderedAssetAppearance r14 = r14.getIcon()
            com.plaid.internal.core.ui_components.PlaidSellingPoint r0 = r13.f21634a
            r0.setTitle(r1)
            com.plaid.internal.core.ui_components.PlaidSellingPoint r0 = r13.f21634a
            r0.setSubtitle(r4)
            ln.m0 r6 = ln.n0.b()
            com.plaid.internal.bf r9 = new com.plaid.internal.bf
            r9.<init>(r14, r13, r5)
            r7 = 0
            r8 = 0
            r10 = 3
            r11 = 0
            ln.y1 unused = ln.k.d(r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.cf.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$f0, int):void");
    }

    public RecyclerView.f0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.plaid_selling_point_item, viewGroup, false);
        if (inflate != null) {
            return new a((PlaidSellingPoint) inflate);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.plaid.internal.core.ui_components.PlaidSellingPoint");
    }
}
