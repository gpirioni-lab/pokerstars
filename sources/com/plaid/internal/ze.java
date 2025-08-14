package com.plaid.internal;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h;
import androidx.recyclerview.widget.o;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$AttributedLocalizedString;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$ButtonContent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$ListItem;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalAction;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString;
import com.plaid.internal.core.ui_components.PlaidListItemInstitution;
import com.plaid.internal.core.ui_components.PlaidSecondaryButton;
import com.plaid.link.R;
import id.o0;
import id.q0;
import id.r0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

public final class ze extends o<Common$ListItem, RecyclerView.f0> {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final h.f<Common$ListItem> f23697e = new a();
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final List<Common$ListItem> f23698a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public d f23699b;

    /* renamed from: c  reason: collision with root package name */
    public Pair<Common$LocalizedString, Common$ButtonContent> f23700c;

    /* renamed from: d  reason: collision with root package name */
    public Pair<Common$AttributedLocalizedString, Common$ButtonContent> f23701d;

    public static final class a extends h.f<Common$ListItem> {
        public boolean areContentsTheSame(Object obj, Object obj2) {
            boolean z10;
            Common$ListItem common$ListItem = (Common$ListItem) obj;
            Common$ListItem common$ListItem2 = (Common$ListItem) obj2;
            if (common$ListItem.getImage() == null && common$ListItem2.getImage() == null) {
                z10 = Intrinsics.a(common$ListItem.getImageMissingColor(), common$ListItem2.getImageMissingColor());
            } else {
                z10 = Intrinsics.a(common$ListItem.getImage(), common$ListItem2.getImage());
            }
            if (!z10 || !Intrinsics.a(common$ListItem.getSubtitle(), common$ListItem2.getSubtitle()) || !Intrinsics.a(common$ListItem.getTitle(), common$ListItem2.getTitle())) {
                return false;
            }
            return true;
        }

        public boolean areItemsTheSame(Object obj, Object obj2) {
            return Intrinsics.a(((Common$ListItem) obj).getId(), ((Common$ListItem) obj2).getId());
        }
    }

    public static final class b extends RecyclerView.f0 {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public final lc f23702a;

        /* renamed from: b  reason: collision with root package name */
        public final d f23703b;

        public static final class a extends t implements Function1<Common$LocalAction, Unit> {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ b f23704a;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public a(b bVar) {
                super(1);
                this.f23704a = bVar;
            }

            public Object invoke(Object obj) {
                Common$LocalAction common$LocalAction = (Common$LocalAction) obj;
                d dVar = this.f23704a.f23703b;
                if (dVar != null) {
                    dVar.a(common$LocalAction);
                }
                return Unit.f39065a;
            }
        }

        public b(@NotNull lc lcVar, d dVar) {
            super(lcVar.a());
            this.f23702a = lcVar;
            this.f23703b = dVar;
            lcVar.f22766b.setOnClickListener(new q0(this));
        }

        public static final void a(b bVar, View view) {
            d dVar = bVar.f23703b;
            if (dVar != null) {
                dVar.b((Common$ButtonContent) null);
            }
        }

        public static final void b(b bVar, Pair pair, View view) {
            d dVar = bVar.f23703b;
            if (dVar != null) {
                dVar.a((Common$ButtonContent) pair.d());
            }
        }

        public final void a(boolean z10, Pair<Common$LocalizedString, Common$ButtonContent> pair, Pair<Common$AttributedLocalizedString, Common$ButtonContent> pair2) {
            Common$LocalizedString title;
            Resources resources = this.f23702a.f22765a.getResources();
            if (z10) {
                a(pair);
            } else if (pair2 == null) {
                lc lcVar = this.f23702a;
                rf.a(lcVar.f22767c, resources.getString(R.string.plaid_dont_see_your_bank));
                rf.a(lcVar.f22766b, resources.getString(R.string.plaid_exit));
            } else {
                this.f23702a.f22766b.setOnClickListener(new o0(this, pair2));
                qf.a(this.f23702a.f22767c, pair2.c(), (Function1<? super Common$LocalAction, Unit>) new a(this));
                PlaidSecondaryButton plaidSecondaryButton = this.f23702a.f22766b;
                Common$ButtonContent d10 = pair2.d();
                String str = null;
                if (!(d10 == null || (title = d10.getTitle()) == null)) {
                    Context context = this.f23702a.f22765a.getContext();
                    if (context != null) {
                        str = context.getPackageName();
                    }
                    str = g9.a(title, resources, str, 0, 4);
                }
                rf.a(plaidSecondaryButton, str);
            }
        }

        /* JADX WARNING: Code restructure failed: missing block: B:2:0x000e, code lost:
            r4 = r8.c();
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void a(kotlin.Pair<com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString, com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$ButtonContent> r8) {
            /*
                r7 = this;
                com.plaid.internal.lc r0 = r7.f23702a
                android.widget.LinearLayout r0 = r0.f22765a
                android.content.res.Resources r0 = r0.getResources()
                r1 = 4
                r2 = 0
                r3 = 0
                if (r8 != 0) goto L_0x000e
                goto L_0x0016
            L_0x000e:
                java.lang.Object r4 = r8.c()
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString r4 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString) r4
                if (r4 != 0) goto L_0x0018
            L_0x0016:
                r4 = r3
                goto L_0x0022
            L_0x0018:
                int r5 = com.plaid.link.R.string.plaid_dont_see_your_bank
                java.lang.String r5 = r0.getString(r5)
                java.lang.String r4 = com.plaid.internal.g9.a(r4, r0, r5, r2, r1)
            L_0x0022:
                com.plaid.internal.lc r5 = r7.f23702a
                android.widget.TextView r5 = r5.f22767c
                r5.setText(r4)
                com.plaid.internal.lc r4 = r7.f23702a
                com.plaid.internal.core.ui_components.PlaidSecondaryButton r4 = r4.f22766b
                if (r8 != 0) goto L_0x0030
                goto L_0x0053
            L_0x0030:
                java.lang.Object r5 = r8.d()
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$ButtonContent r5 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$ButtonContent) r5
                if (r5 != 0) goto L_0x0039
                goto L_0x0053
            L_0x0039:
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString r5 = r5.getTitle()
                if (r5 != 0) goto L_0x0040
                goto L_0x0053
            L_0x0040:
                com.plaid.internal.lc r6 = r7.f23702a
                android.widget.LinearLayout r6 = r6.f22765a
                android.content.Context r6 = r6.getContext()
                if (r6 != 0) goto L_0x004b
                goto L_0x004f
            L_0x004b:
                java.lang.String r3 = r6.getPackageName()
            L_0x004f:
                java.lang.String r3 = com.plaid.internal.g9.a(r5, r0, r3, r2, r1)
            L_0x0053:
                com.plaid.internal.rf.a(r4, r3)
                com.plaid.internal.lc r0 = r7.f23702a
                com.plaid.internal.core.ui_components.PlaidSecondaryButton r0 = r0.f22766b
                id.p0 r1 = new id.p0
                r1.<init>(r7, r8)
                r0.setOnClickListener(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.ze.b.a(kotlin.Pair):void");
        }

        public static final void a(b bVar, Pair pair, View view) {
            d dVar = bVar.f23703b;
            if (dVar != null) {
                dVar.b(pair == null ? null : (Common$ButtonContent) pair.d());
            }
        }
    }

    public static final class c extends RecyclerView.f0 {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public final mc f23705a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public final ShapeDrawable f23706b;

        public c(@NotNull mc mcVar) {
            super(mcVar.a());
            this.f23705a = mcVar;
            ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
            int dimension = (int) a().a().getResources().getDimension(R.dimen.plaid_space_2x);
            shapeDrawable.setIntrinsicHeight(dimension);
            shapeDrawable.setIntrinsicWidth(dimension);
            this.f23706b = shapeDrawable;
        }

        @NotNull
        public final mc a() {
            return this.f23705a;
        }

        public final void a(@NotNull Common$ListItem common$ListItem, d dVar) {
            String str;
            String str2 = null;
            this.f23705a.f22857b.setOnClickListener(new r0(dVar, common$ListItem, common$ListItem.hasActionOverride() ? common$ListItem.getActionOverride() : null));
            PlaidListItemInstitution plaidListItemInstitution = this.f23705a.f22857b;
            Common$LocalizedString title = common$ListItem.getTitle();
            boolean z10 = false;
            if (title == null) {
                str = null;
            } else {
                str = g9.a(title, this.f23705a.f22856a.getResources(), this.f23705a.f22856a.getContext().getPackageName(), 0, 4);
            }
            plaidListItemInstitution.setTitle(str);
            PlaidListItemInstitution plaidListItemInstitution2 = this.f23705a.f22857b;
            Common$LocalizedString subtitle = common$ListItem.getSubtitle();
            if (subtitle != null) {
                str2 = g9.a(subtitle, this.f23705a.f22856a.getResources(), this.f23705a.f22856a.getContext().getPackageName(), 0, 4);
            }
            plaidListItemInstitution2.setSubtitle(str2);
            p5.a(this.f23705a.f22857b.getPlaidListItemCta(), common$ListItem.getIcon());
            if (common$ListItem.getImageMissingColor().length() > 0) {
                z10 = true;
            }
            if (z10) {
                this.f23706b.getPaint().setColor(Color.parseColor(common$ListItem.getImageMissingColor()));
                this.f23705a.f22857b.setImage(this.f23706b);
            }
            if (common$ListItem.hasImage()) {
                p5.a(this.f23705a.f22857b.getPlaidListItemImage(), common$ListItem.getImage());
            }
        }

        public static final void a(d dVar, Common$ListItem common$ListItem, Common$LocalAction common$LocalAction, View view) {
            if (dVar != null) {
                dVar.a(common$ListItem.getId(), common$LocalAction);
            }
        }
    }

    public interface d {
        void a(Common$ButtonContent common$ButtonContent);

        void a(@NotNull Common$LocalAction common$LocalAction);

        void a(@NotNull String str, Common$LocalAction common$LocalAction);

        void b(Common$ButtonContent common$ButtonContent);
    }

    public ze() {
        super(f23697e);
    }

    public final void a(@NotNull List<Common$ListItem> list) {
        this.f23698a.clear();
        this.f23698a.addAll(list);
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.f23698a.size() + 1;
    }

    public int getItemViewType(int i10) {
        return i10 == this.f23698a.size() ? 1 : 0;
    }

    public void onBindViewHolder(@NotNull RecyclerView.f0 f0Var, int i10) {
        if (f0Var instanceof c) {
            Common$ListItem common$ListItem = this.f23698a.get(i10);
            if (common$ListItem != null) {
                ((c) f0Var).a(common$ListItem, this.f23699b);
            }
        } else if (f0Var instanceof b) {
            b bVar = (b) f0Var;
            boolean z10 = true;
            if (getItemCount() != 1) {
                z10 = false;
            }
            bVar.a(z10, this.f23700c, this.f23701d);
        }
    }

    @NotNull
    public RecyclerView.f0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        RecyclerView.f0 f0Var;
        if (i10 == 0) {
            View inflate = ig.a(viewGroup).inflate(R.layout.plaid_item_search_select_institution, viewGroup, false);
            if (inflate != null) {
                PlaidListItemInstitution plaidListItemInstitution = (PlaidListItemInstitution) inflate;
                f0Var = new c(new mc(plaidListItemInstitution, plaidListItemInstitution));
            } else {
                throw new NullPointerException("rootView");
            }
        } else if (i10 == 1) {
            View inflate2 = ig.a(viewGroup).inflate(R.layout.plaid_item_search_select_exit, viewGroup, false);
            int i11 = R.id.no_results_button;
            PlaidSecondaryButton plaidSecondaryButton = (PlaidSecondaryButton) j3.b.a(inflate2, i11);
            if (plaidSecondaryButton != null) {
                i11 = R.id.no_results_text;
                TextView textView = (TextView) j3.b.a(inflate2, i11);
                if (textView != null) {
                    f0Var = new b(new lc((LinearLayout) inflate2, plaidSecondaryButton, textView), this.f23699b);
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(inflate2.getResources().getResourceName(i11)));
        } else {
            throw new w7(Intrinsics.i("View type is not supported: ", Integer.valueOf(i10)), (String) null, (String) null);
        }
        return f0Var;
    }

    public final void a(@NotNull d dVar) {
        this.f23699b = dVar;
    }
}
