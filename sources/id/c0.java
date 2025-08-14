package id;

import android.view.View;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$HyperlinkContent;
import com.plaid.internal.qf;
import kotlin.jvm.functions.Function1;

public final /* synthetic */ class c0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Common$HyperlinkContent f26196a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Function1 f26197b;

    public /* synthetic */ c0(Common$HyperlinkContent common$HyperlinkContent, Function1 function1) {
        this.f26196a = common$HyperlinkContent;
        this.f26197b = function1;
    }

    public final void onClick(View view) {
        qf.a(this.f26196a, this.f26197b, view);
    }
}
