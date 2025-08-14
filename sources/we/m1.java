package we;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.pokerstars.mpbba.impl.utils.HtmlCompat;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

public final class m1 extends HtmlCompat.CustomURLSpan {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f28731a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Function0<Unit> f28732b;

    public m1(@NotNull String str, @NotNull String str2, Fragment fragment, @NotNull Function0<Unit> function0) {
        super(str, fragment);
        this.f28731a = str2;
        this.f28732b = function0;
    }

    public void onClick(@NotNull View view) {
        if (s.W(UrlUtils.safeParseUri("SpanUrlInterceptor", getURL()).toString(), this.f28731a, false, 2, (Object) null)) {
            this.f28732b.invoke();
        } else {
            super.onClick(view);
        }
    }
}
