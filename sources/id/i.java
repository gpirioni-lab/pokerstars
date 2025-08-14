package id;

import android.view.View;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$GridSelectionImageItem;
import com.plaid.internal.e5;

public final /* synthetic */ class i implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e5 f26208a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Common$GridSelectionImageItem f26209b;

    public /* synthetic */ i(e5 e5Var, Common$GridSelectionImageItem common$GridSelectionImageItem) {
        this.f26208a = e5Var;
        this.f26209b = common$GridSelectionImageItem;
    }

    public final void onClick(View view) {
        e5.a.a(this.f26208a, this.f26209b, view);
    }
}
