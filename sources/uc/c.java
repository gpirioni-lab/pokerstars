package uc;

import android.content.Intent;
import com.plaid.link.result.LinkResultHandler;
import com.pokerstars.mpbba.api.components.starsweb.PlaidResultCallback;

public final /* synthetic */ class c implements PlaidResultCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LinkResultHandler f28511a;

    public /* synthetic */ c(LinkResultHandler linkResultHandler) {
        this.f28511a = linkResultHandler;
    }

    public final boolean execute(int i10, int i11, Intent intent) {
        return this.f28511a.onActivityResult(i10, i11, intent);
    }
}
