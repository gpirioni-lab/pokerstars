package m3;

import android.webkit.WebSettings;
import androidx.annotation.NonNull;
import go.a;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

public class x {

    /* renamed from: a  reason: collision with root package name */
    private final WebkitToCompatConverterBoundaryInterface f12361a;

    public x(@NonNull WebkitToCompatConverterBoundaryInterface webkitToCompatConverterBoundaryInterface) {
        this.f12361a = webkitToCompatConverterBoundaryInterface;
    }

    @NonNull
    public s a(@NonNull WebSettings webSettings) {
        return new s((WebSettingsBoundaryInterface) a.a(WebSettingsBoundaryInterface.class, this.f12361a.convertSettings(webSettings)));
    }
}
