package mc;

import com.appsflyer.deeplink.DeepLinkListener;
import com.appsflyer.deeplink.DeepLinkResult;

public final /* synthetic */ class a implements DeepLinkListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b f27074a;

    public /* synthetic */ a(b bVar) {
        this.f27074a = bVar;
    }

    public final void onDeepLinking(DeepLinkResult deepLinkResult) {
        b.h(this.f27074a, deepLinkResult);
    }
}
