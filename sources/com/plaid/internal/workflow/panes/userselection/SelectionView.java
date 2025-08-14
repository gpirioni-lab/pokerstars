package com.plaid.internal.workflow.panes.userselection;

import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$AttributedLocalizedString;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalAction;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SelectionListItem;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.UserSelectionPaneOuterClass$UserSelectionPane;
import com.plaid.internal.g9;
import com.plaid.internal.jf;
import com.plaid.internal.n2;
import com.plaid.internal.qc;
import com.plaid.internal.qf;
import com.plaid.link.R;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.m;

@Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005R\u001b\u0010\u000b\u001a\u00020\u00018BX\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR8\u0010\u0015\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\r0\fj\u0002`\u000e8\u0000@\u0000X.¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001e"}, d2 = {"Lcom/plaid/internal/workflow/panes/userselection/SelectionView;", "Landroid/widget/LinearLayout;", "", "", "getResponses$link_sdk_release", "()Ljava/util/List;", "getResponses", "a", "Lsk/m;", "getSelectionsLayout", "()Landroid/widget/LinearLayout;", "selectionsLayout", "Lkotlin/Function1;", "", "Lcom/plaid/internal/workflow/panes/userselection/OnSubmitListener;", "e", "Lkotlin/jvm/functions/Function1;", "getOnSubmitListener$link_sdk_release", "()Lkotlin/jvm/functions/Function1;", "setOnSubmitListener$link_sdk_release", "(Lkotlin/jvm/functions/Function1;)V", "onSubmitListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "link-sdk_release"}, k = 1, mv = {1, 6, 0})
public final class SelectionView extends LinearLayout {

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ int f23578f = 0;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final m f23579a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final List<Pair<String, qc>> f23580b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public Set<String> f23581c;

    /* renamed from: d  reason: collision with root package name */
    public n2 f23582d;

    /* renamed from: e  reason: collision with root package name */
    public Function1<? super List<String>, Unit> f23583e;

    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f23584a;

        static {
            int[] iArr = new int[n2.values().length];
            iArr[n2.SELECTION_LIST_BEHAVIOR_SINGLE_SELECT.ordinal()] = 1;
            iArr[n2.SELECTION_LIST_BEHAVIOR_SINGLE_SELECT_IMMEDIATE.ordinal()] = 2;
            iArr[n2.SELECTION_LIST_BEHAVIOR_MULTI_SELECT.ordinal()] = 3;
            iArr[n2.SELECTION_LIST_BEHAVIOR_MULTI_SELECT_NO_RESPONSES_REQUIRED.ordinal()] = 4;
            f23584a = iArr;
        }
    }

    public static final class b extends t implements Function0<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ SelectionView f23585a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Common$SelectionListItem f23586b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(SelectionView selectionView, Common$SelectionListItem common$SelectionListItem) {
            super(0);
            this.f23585a = selectionView;
            this.f23586b = common$SelectionListItem;
        }

        public Object invoke() {
            SelectionView selectionView = this.f23585a;
            String id2 = this.f23586b.getId();
            int i10 = SelectionView.f23578f;
            selectionView.getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.addAll(selectionView.f23581c);
            linkedHashSet.remove(id2);
            selectionView.f23581c = z.X0(linkedHashSet);
            return Unit.f39065a;
        }
    }

    public static final class c extends t implements Function0<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ SelectionView f23587a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Common$SelectionListItem f23588b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(SelectionView selectionView, Common$SelectionListItem common$SelectionListItem) {
            super(0);
            this.f23587a = selectionView;
            this.f23588b = common$SelectionListItem;
        }

        public Object invoke() {
            SelectionView selectionView = this.f23587a;
            String id2 = this.f23588b.getId();
            int i10 = SelectionView.f23578f;
            selectionView.a(id2);
            this.f23587a.a();
            return Unit.f39065a;
        }
    }

    public static final class d extends t implements Function0<LinearLayout> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ SelectionView f23589a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(SelectionView selectionView) {
            super(0);
            this.f23589a = selectionView;
        }

        public Object invoke() {
            return (LinearLayout) this.f23589a.findViewById(R.id.selectionViewSelections);
        }
    }

    public SelectionView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
    }

    public SelectionView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SelectionView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    private final LinearLayout getSelectionsLayout() {
        return (LinearLayout) this.f23579a.getValue();
    }

    public final void a(@NotNull UserSelectionPaneOuterClass$UserSelectionPane.Rendering.Selection selection, @NotNull jf jfVar, List<String> list, @NotNull Function1<? super Common$LocalAction, Unit> function1) {
        Common$LocalizedString prompt;
        this.f23580b.clear();
        getSelectionsLayout().removeAllViews();
        this.f23581c = t0.e();
        if (selection.hasAttributedPrompt()) {
            Common$AttributedLocalizedString attributedPrompt = selection.getAttributedPrompt();
            if (attributedPrompt != null) {
                TextView b10 = b();
                qf.a(b10, attributedPrompt, function1);
                getSelectionsLayout().addView(b10);
            }
        } else if (selection.hasPrompt() && (prompt = selection.getPrompt()) != null) {
            String a10 = g9.a(prompt, getContext().getResources(), (String) null, 0, 6);
            LinearLayout selectionsLayout = getSelectionsLayout();
            TextView b11 = b();
            b11.setText(a10);
            selectionsLayout.addView(b11);
        }
        this.f23582d = selection.getBehavior();
        for (Common$SelectionListItem next : selection.getResponsesList()) {
            if (next.getPreselected()) {
                a(next.getId());
            }
            a(next, jfVar, list, selection.getBehavior());
        }
    }

    public final TextView b() {
        TextView textView = new TextView(getContext(), (AttributeSet) null, 0, R.style.PlaidText_H5_Regular);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        textView.setEnabled(true);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setClickable(true);
        textView.setFocusable(true);
        return textView;
    }

    @NotNull
    public final Function1<List<String>, Unit> getOnSubmitListener$link_sdk_release() {
        Function1<? super List<String>, Unit> function1 = this.f23583e;
        if (function1 != null) {
            return function1;
        }
        return null;
    }

    @NotNull
    public final List<String> getResponses$link_sdk_release() {
        List<Pair<String, qc>> list = this.f23580b;
        ArrayList<Pair> arrayList = new ArrayList<>();
        for (T next : list) {
            if (((qc) ((Pair) next).d()).getPlaidCompoundButton().isChecked()) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(s.u(arrayList, 10));
        for (Pair c10 : arrayList) {
            arrayList2.add((String) c10.c());
        }
        return arrayList2;
    }

    public final void setOnSubmitListener$link_sdk_release(@NotNull Function1<? super List<String>, Unit> function1) {
        this.f23583e = function1;
    }

    public SelectionView(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f23579a = o.a(new d(this));
        this.f23580b = new ArrayList();
        this.f23581c = t0.e();
        LayoutInflater.from(context).inflate(R.layout.plaid_selection_view, this, true);
        setOrientation(1);
    }

    public static final void a(SelectionView selectionView, Common$SelectionListItem common$SelectionListItem, jf jfVar, CompoundButton compoundButton, boolean z10) {
        if (!selectionView.f23581c.contains(common$SelectionListItem.getId()) || !common$SelectionListItem.getPreselected() || z10) {
            n2 n2Var = selectionView.f23582d;
            if (n2Var == null) {
                n2Var = null;
            }
            int i10 = a.f23584a[n2Var.ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    if (z10) {
                        selectionView.f23581c = s0.d(common$SelectionListItem.getId());
                        selectionView.a();
                    }
                    selectionView.getOnSubmitListener$link_sdk_release().invoke(selectionView.getResponses$link_sdk_release());
                } else if (i10 == 3) {
                    selectionView.a(common$SelectionListItem, z10);
                } else if (i10 == 4) {
                    selectionView.a(common$SelectionListItem, z10);
                }
            } else if (z10) {
                selectionView.f23581c = s0.d(common$SelectionListItem.getId());
                selectionView.a();
            }
            selectionView.a();
            return;
        }
        jfVar.a(new b(selectionView, common$SelectionListItem), new c(selectionView, common$SelectionListItem));
    }

    public final void a(Common$SelectionListItem common$SelectionListItem, boolean z10) {
        if (z10) {
            a(common$SelectionListItem.getId());
            return;
        }
        String id2 = common$SelectionListItem.getId();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(this.f23581c);
        linkedHashSet.remove(id2);
        this.f23581c = z.X0(linkedHashSet);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0049, code lost:
        if (r3 == null) goto L_0x004b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x006a, code lost:
        if (r3 == null) goto L_0x006c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SelectionListItem r9, com.plaid.internal.jf r10, java.util.List<java.lang.String> r11, com.plaid.internal.n2 r12) {
        /*
            r8 = this;
            com.plaid.internal.n2 r0 = com.plaid.internal.n2.SELECTION_LIST_BEHAVIOR_MULTI_SELECT
            r1 = 1
            r2 = 0
            if (r12 == r0) goto L_0x000d
            com.plaid.internal.n2 r0 = com.plaid.internal.n2.SELECTION_LIST_BEHAVIOR_MULTI_SELECT_NO_RESPONSES_REQUIRED
            if (r12 != r0) goto L_0x000b
            goto L_0x000d
        L_0x000b:
            r12 = 0
            goto L_0x000e
        L_0x000d:
            r12 = 1
        L_0x000e:
            r0 = 0
            if (r12 == 0) goto L_0x001b
            com.plaid.internal.oc r12 = new com.plaid.internal.oc
            android.content.Context r3 = r8.getContext()
            r12.<init>(r3, r0, r2)
            goto L_0x0024
        L_0x001b:
            com.plaid.internal.pc r12 = new com.plaid.internal.pc
            android.content.Context r3 = r8.getContext()
            r12.<init>(r3, r0, r2)
        L_0x0024:
            boolean r3 = r9.getPreselected()
            r12.setChecked(r3)
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString r3 = r9.getTitle()
            r4 = 4
            java.lang.String r5 = ""
            if (r3 != 0) goto L_0x0035
            goto L_0x004b
        L_0x0035:
            android.content.res.Resources r6 = r12.getResources()
            android.content.Context r7 = r12.getContext()
            if (r7 != 0) goto L_0x0041
            r7 = r0
            goto L_0x0045
        L_0x0041:
            java.lang.String r7 = r7.getPackageName()
        L_0x0045:
            java.lang.String r3 = com.plaid.internal.g9.a(r3, r6, r7, r2, r4)
            if (r3 != 0) goto L_0x004c
        L_0x004b:
            r3 = r5
        L_0x004c:
            r12.setValue(r3)
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString r3 = r9.getSubtitle()
            if (r3 != 0) goto L_0x0056
            goto L_0x006c
        L_0x0056:
            android.content.res.Resources r6 = r12.getResources()
            android.content.Context r7 = r12.getContext()
            if (r7 != 0) goto L_0x0062
            r7 = r0
            goto L_0x0066
        L_0x0062:
            java.lang.String r7 = r7.getPackageName()
        L_0x0066:
            java.lang.String r3 = com.plaid.internal.g9.a(r3, r6, r7, r2, r4)
            if (r3 != 0) goto L_0x006d
        L_0x006c:
            r3 = r5
        L_0x006d:
            r12.setDescriptor(r3)
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString r3 = r9.getDetail()
            if (r3 != 0) goto L_0x0077
            goto L_0x008e
        L_0x0077:
            android.content.res.Resources r6 = r12.getResources()
            android.content.Context r7 = r12.getContext()
            if (r7 != 0) goto L_0x0082
            goto L_0x0086
        L_0x0082:
            java.lang.String r0 = r7.getPackageName()
        L_0x0086:
            java.lang.String r0 = com.plaid.internal.g9.a(r3, r6, r0, r2, r4)
            if (r0 != 0) goto L_0x008d
            goto L_0x008e
        L_0x008d:
            r5 = r0
        L_0x008e:
            r12.setMeta(r5)
            if (r11 != 0) goto L_0x0094
            goto L_0x009f
        L_0x0094:
            java.lang.String r0 = r9.getId()
            boolean r11 = r11.contains(r0)
            if (r11 != r1) goto L_0x009f
            r2 = 1
        L_0x009f:
            if (r2 == 0) goto L_0x00ab
            java.lang.String r11 = r9.getId()
            r8.a(r11)
            r12.setChecked(r1)
        L_0x00ab:
            kd.a r11 = new kd.a
            r11.<init>(r8, r9, r10)
            r12.setOnCheckedChangeListener(r11)
            java.util.List<kotlin.Pair<java.lang.String, com.plaid.internal.qc>> r10 = r8.f23580b
            kotlin.Pair r11 = new kotlin.Pair
            java.lang.String r9 = r9.getId()
            r11.<init>(r9, r12)
            r10.add(r11)
            android.widget.LinearLayout r9 = r8.getSelectionsLayout()
            r9.addView(r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.workflow.panes.userselection.SelectionView.a(com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SelectionListItem, com.plaid.internal.jf, java.util.List, com.plaid.internal.n2):void");
    }

    public final void a() {
        for (Pair pair : this.f23580b) {
            ((qc) pair.d()).setChecked(this.f23581c.contains(pair.c()));
        }
    }

    public final void a(String str) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(this.f23581c);
        linkedHashSet.add(str);
        this.f23581c = z.X0(linkedHashSet);
    }
}
