package af;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mpbba.impl.components.BaseWebViewContainer;
import com.pokerstars.mpbba.impl.components.WebComponentVisualInterface;
import com.pokerstars.mpbba.impl.utils.DisplayUtils;
import com.pokerstars.mpbba.impl.views.BaseWebViewHolderView;
import org.jetbrains.annotations.NotNull;
import zd.f;

public abstract class a extends BaseWebViewHolderView {
    public a(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @NotNull
    public abstract f.a.C0459a a();

    public Context getVisualInterfaceContext() {
        return getContext();
    }

    @NotNull
    public BaseWebViewContainer getWebViewContainer() {
        return f.f29143b.a(a());
    }

    public void onSetSize(@NotNull WebComponentVisualInterface.SetSizeData setSizeData) {
        super.onSetSize(setSizeData);
        float f10 = setSizeData.requestedHeight;
        if (f10 > 0.0f) {
            int R = MfLobbyService.n1().R((int) f10);
            if (R > 0) {
                f10 = (float) R;
            }
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            layoutParams.height = (int) DisplayUtils.webPointsToDp(getContext(), f10);
            setLayoutParams(layoutParams);
            requestLayout();
        }
    }
}
