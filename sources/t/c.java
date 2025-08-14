package t;

import android.view.View;
import androidx.core.view.a;
import androidx.core.view.accessibility.l;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"com/onetrust/otpublishers/headless/UI/extensions/TextViewKt$setCustomActionDescriptionForLink$1", "Landroidx/core/view/a;", "Landroid/view/View;", "host", "Landroidx/core/view/accessibility/l;", "info", "", "onInitializeAccessibilityNodeInfo", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0})
public final class c extends a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f14927a;

    public c(String str) {
        this.f14927a = str;
    }

    public void onInitializeAccessibilityNodeInfo(@NotNull View view, @NotNull l lVar) {
        super.onInitializeAccessibilityNodeInfo(view, lVar);
        lVar.b(new l.a(16, this.f14927a));
    }
}
