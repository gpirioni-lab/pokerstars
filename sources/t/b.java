package t;

import android.content.Context;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.View;
import b.c;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/onetrust/otpublishers/headless/UI/extensions/StringKt$convertLinkToClickable$clickable$1", "Landroid/text/style/ClickableSpan;", "onClick", "", "view", "Landroid/view/View;", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class b extends ClickableSpan {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f14925a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ URLSpan f14926b;

    public b(Context context, URLSpan uRLSpan) {
        this.f14925a = context;
        this.f14926b = uRLSpan;
    }

    public void onClick(@NotNull View view) {
        c.n(this.f14925a, this.f14926b.getURL());
    }
}
