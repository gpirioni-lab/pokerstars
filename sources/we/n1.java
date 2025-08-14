package we;

import android.view.View;
import android.webkit.URLUtil;
import androidx.fragment.app.Fragment;
import com.pokerstars.mpbba.impl.utils.HtmlCompat;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.Regex;
import ld.f0;
import org.jetbrains.annotations.NotNull;

public final class n1 extends HtmlCompat.CustomURLSpan {

    /* renamed from: a  reason: collision with root package name */
    private final Regex f28738a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Function0<Unit> f28739b;

    public n1(@NotNull String str, Fragment fragment, Regex regex, @NotNull Function0<Unit> function0) {
        super(str, fragment);
        this.f28738a = regex;
        this.f28739b = function0;
    }

    public void onClick(@NotNull View view) {
        if (this.f28738a != null) {
            if (this.f28738a.g(getURL())) {
                this.f28739b.invoke();
                return;
            }
        }
        if (URLUtil.isValidUrl(getURL())) {
            f0.A0().openExternalUrl(getURL());
        } else {
            super.onClick(view);
        }
    }
}
