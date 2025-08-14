package k8;

import android.view.ContextMenu;
import android.view.View;
import gb.u3;
import l9.b;

public final /* synthetic */ class k implements View.OnCreateContextMenuListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o f18568a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ b f18569b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ u3 f18570c;

    public /* synthetic */ k(o oVar, b bVar, u3 u3Var) {
        this.f18568a = oVar;
        this.f18569b = bVar;
        this.f18570c = u3Var;
    }

    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.f18568a.w(this.f18569b, this.f18570c, contextMenu, view, contextMenuInfo);
    }
}
