package zd;

import com.pokerstars.mpbba.impl.components.StarsWebViewContainer;
import com.pokerstars.mpsrv.PYRWebTokenType;
import org.jetbrains.annotations.NotNull;
import yf.d;

public final class i extends StarsWebViewContainer {
    @NotNull
    public PYRWebTokenType getTokenType() {
        return PYRWebTokenType.PYRT_RationalWebServices;
    }

    /* access modifiers changed from: protected */
    public void initStarsWebModules() {
        super.initStarsWebModules();
        addStarsWebModule(new d());
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:1:0x0002, code lost:
        r0 = r2.uri;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean processURL(com.pokerstars.mpbba.impl.components.WebViewScreenUtils.UriDetails r2) {
        /*
            r1 = this;
            if (r2 == 0) goto L_0x000b
            android.net.Uri r0 = r2.uri
            if (r0 == 0) goto L_0x000b
            java.lang.String r0 = r0.toString()
            goto L_0x000c
        L_0x000b:
            r0 = 0
        L_0x000c:
            boolean r0 = nf.d.k(r0)
            if (r0 != 0) goto L_0x001b
            boolean r2 = super.processURL(r2)
            if (r2 == 0) goto L_0x0019
            goto L_0x001b
        L_0x0019:
            r2 = 0
            goto L_0x001c
        L_0x001b:
            r2 = 1
        L_0x001c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: zd.i.processURL(com.pokerstars.mpbba.impl.components.WebViewScreenUtils$UriDetails):boolean");
    }
}
