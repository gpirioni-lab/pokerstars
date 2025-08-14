package id;

import android.view.View;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$ListItem;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalAction;
import com.plaid.internal.ze;

public final /* synthetic */ class r0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ze.d f26233a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Common$ListItem f26234b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Common$LocalAction f26235c;

    public /* synthetic */ r0(ze.d dVar, Common$ListItem common$ListItem, Common$LocalAction common$LocalAction) {
        this.f26233a = dVar;
        this.f26234b = common$ListItem;
        this.f26235c = common$LocalAction;
    }

    public final void onClick(View view) {
        ze.c.a(this.f26233a, this.f26234b, this.f26235c, view);
    }
}
