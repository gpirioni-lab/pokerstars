package kd;

import android.widget.CompoundButton;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SelectionListItem;
import com.plaid.internal.jf;
import com.plaid.internal.workflow.panes.userselection.SelectionView;

public final /* synthetic */ class a implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SelectionView f26471a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Common$SelectionListItem f26472b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ jf f26473c;

    public /* synthetic */ a(SelectionView selectionView, Common$SelectionListItem common$SelectionListItem, jf jfVar) {
        this.f26471a = selectionView;
        this.f26472b = common$SelectionListItem;
        this.f26473c = jfVar;
    }

    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        SelectionView.a(this.f26471a, this.f26472b, this.f26473c, compoundButton, z10);
    }
}
