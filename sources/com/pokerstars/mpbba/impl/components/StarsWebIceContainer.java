package com.pokerstars.mpbba.impl.components;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.PYRWebTokenType;
import org.json.JSONObject;

public class StarsWebIceContainer extends StarsWebViewContainer {
    public static final String STARSREWARDS_ICE_2_HOME_TAG = "ice-home2";
    private final String params;

    public StarsWebIceContainer(String str) {
        this.params = str;
    }

    public static StarsWebIceContainer getWebIceContainer(String str) {
        return new StarsWebIceContainer(str);
    }

    /* access modifiers changed from: protected */
    public void didFinishNavigation() {
        super.didFinishNavigation();
        Authentication.clearIceNumChanges();
    }

    /* access modifiers changed from: protected */
    public String getPayload() {
        JSONObject createSimpleJsonObject = createSimpleJsonObject("icecontext", Configuration.getIceContext());
        if (!TextUtils.isEmpty(this.params)) {
            Uri safeParseUri = UrlUtils.safeParseUri("StarsWebIceContainer.getPayload()", "https://host?" + this.params);
            if (UrlUtils.isNotAboutBlank(safeParseUri)) {
                for (String next : safeParseUri.getQueryParameterNames()) {
                    addValueToJsonObject(createSimpleJsonObject, next, safeParseUri.getQueryParameter(next));
                }
            }
        }
        return createSimpleJsonObject.toString();
    }

    @Nullable
    public PYRWebTokenType getTokenType() {
        return PYRWebTokenType.PYRT_RationalWebServices;
    }

    /* access modifiers changed from: protected */
    public String getWebTag() {
        return STARSREWARDS_ICE_2_HOME_TAG;
    }

    /* access modifiers changed from: protected */
    public boolean isScreenLoadedOnBridgeReady() {
        return false;
    }
}
