package m3;

import androidx.annotation.NonNull;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

public class s {

    /* renamed from: a  reason: collision with root package name */
    private final WebSettingsBoundaryInterface f12328a;

    public s(@NonNull WebSettingsBoundaryInterface webSettingsBoundaryInterface) {
        this.f12328a = webSettingsBoundaryInterface;
    }

    public boolean a() {
        return this.f12328a.getSafeBrowsingEnabled();
    }
}
