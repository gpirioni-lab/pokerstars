package e;

import android.content.Context;
import androidx.annotation.NonNull;
import b.c;
import com.onetrust.otpublishers.headless.Public.DataModel.OTUXParams;

public class y {
    public boolean a(@NonNull Context context, @NonNull OTUXParams oTUXParams) {
        boolean z10;
        if (oTUXParams.getUxParam() != null) {
            c.i(context, oTUXParams.getUxParam());
            z10 = true;
        } else {
            z10 = false;
        }
        if (oTUXParams.getOTSDKTheme() != null) {
            c.r(context, oTUXParams.getOTSDKTheme());
        }
        return z10;
    }
}
