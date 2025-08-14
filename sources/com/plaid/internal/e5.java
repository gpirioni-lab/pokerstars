package com.plaid.internal;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$GridSelectionImageItem;
import com.plaid.internal.xd;
import com.plaid.link.R;
import id.i;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class e5 extends RecyclerView.h<a> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final List<Common$GridSelectionImageItem> f22081a = new ArrayList();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public Set<String> f22082b = t0.e();
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public e2 f22083c = e2.GRID_SELECTION_BEHAVIOR_SINGLE_SELECT;

    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f22087a;

        static {
            int[] iArr = new int[e2.values().length];
            iArr[e2.GRID_SELECTION_BEHAVIOR_SINGLE_SELECT.ordinal()] = 1;
            iArr[e2.GRID_SELECTION_BEHAVIOR_UNKNOWN.ordinal()] = 2;
            iArr[e2.UNRECOGNIZED.ordinal()] = 3;
            f22087a = iArr;
        }
    }

    public int getItemCount() {
        return this.f22081a.size();
    }

    public void onBindViewHolder(RecyclerView.f0 f0Var, int i10) {
        a aVar = (a) f0Var;
        Common$GridSelectionImageItem common$GridSelectionImageItem = this.f22081a.get(i10);
        boolean z10 = true;
        if (!this.f22082b.contains(common$GridSelectionImageItem.getId())) {
            z10 = false;
        }
        aVar.a(common$GridSelectionImageItem, z10);
    }

    public RecyclerView.f0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new a(ig.a(viewGroup).inflate(R.layout.plaid_grid_selection_item, viewGroup, false));
    }

    public final class a extends RecyclerView.f0 {

        /* renamed from: a  reason: collision with root package name */
        public final View f22084a;

        /* renamed from: b  reason: collision with root package name */
        public final ImageView f22085b;

        public a(View view) {
            super(view);
            this.f22084a = view.findViewById(R.id.plaid_item_root);
            this.f22085b = (ImageView) view.findViewById(R.id.plaid_image);
        }

        public final void a(@NotNull Common$GridSelectionImageItem common$GridSelectionImageItem, boolean z10) {
            p5.a(this.f22085b, common$GridSelectionImageItem.getImage());
            this.f22085b.setTag(common$GridSelectionImageItem.getId());
            if (z10) {
                this.f22084a.setBackgroundResource(R.drawable.plaid_selection_border);
            } else {
                this.f22084a.setBackground((Drawable) null);
            }
            this.f22084a.setOnClickListener(new i(e5.this, common$GridSelectionImageItem));
        }

        public static final void a(e5 e5Var, Common$GridSelectionImageItem common$GridSelectionImageItem, View view) {
            String id2 = common$GridSelectionImageItem.getId();
            int i10 = b.f22087a[e5Var.f22083c.ordinal()];
            if (i10 == 1) {
                e5Var.f22082b = s0.d(id2);
            } else if (i10 == 2) {
                xd.a aVar = xd.f23627a;
                StringBuilder a10 = da.a("Got unexpected gridSelectionBehavior: ");
                a10.append(e5Var.f22083c);
                a10.append(", defaulting to single-select");
                xd.a.c(aVar, a10.toString(), false, 2);
                e5Var.f22082b = s0.d(id2);
            } else if (i10 == 3) {
                xd.a aVar2 = xd.f23627a;
                StringBuilder a11 = da.a("Got unexpected gridSelectionBehavior: ");
                a11.append(e5Var.f22083c);
                a11.append(", defaulting to single-select");
                xd.a.c(aVar2, a11.toString(), false, 2);
                e5Var.f22082b = s0.d(id2);
            } else {
                throw new u7(Intrinsics.i("Received unexpected gridSelectionBehavior ", e5Var.f22083c));
            }
            e5Var.notifyDataSetChanged();
        }
    }
}
