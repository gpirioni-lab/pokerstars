package he;

import com.pokerstars.mpbba.api.components.StarsWebFragment;
import com.pokerstars.mpbba.api.components.WebComponentsEnums;
import com.pokerstars.mpbba.impl.components.BaseWebViewContainer;
import com.pokerstars.mpbba.impl.components.StarsWebCashierWebViewContainer;
import org.jetbrains.annotations.NotNull;

public final class i extends StarsWebFragment {
    @NotNull
    private final WebComponentsEnums.WebCashierMode I;

    public i(@NotNull WebComponentsEnums.WebCashierMode webCashierMode) {
        this.I = webCashierMode;
    }

    @NotNull
    public String getScreenName() {
        return this.I.getScreenName();
    }

    @NotNull
    public BaseWebViewContainer getWebViewContainer() {
        return initStarsWebContainer(StarsWebCashierWebViewContainer.getCashierWebViewContainer(this.I, (String) null));
    }

    public void onPause() {
        StarsWebCashierWebViewContainer.tmpOverrideHideLoadingScreenWhenReady = false;
        super.onPause();
    }

    public void onResume() {
        super.onResume();
        StarsWebCashierWebViewContainer.tmpOverrideHideLoadingScreenWhenReady = true;
    }

    @NotNull
    public final i y0() {
        String swResolverTag = this.I.getSwResolverTag();
        if (swResolverTag == null) {
            swResolverTag = "";
        }
        initWebTag(swResolverTag, this.I.getScreenName(), true);
        return this;
    }
}
