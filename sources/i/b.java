package i;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b.c;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import h.d;
import java.util.Locale;
import org.json.JSONException;

public class b {

    /* renamed from: a  reason: collision with root package name */
    public final d f11619a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f11620b;

    public b(@NonNull Context context) {
        this.f11620b = context;
        this.f11619a = new d(context, "OTT_DEFAULT_USER", false);
    }

    public b(Context context, @NonNull d dVar) {
        this.f11620b = context;
        this.f11619a = dVar;
    }

    public boolean a(@Nullable String str) {
        if (str == null || c.o(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase(Locale.US);
        this.f11619a.a().edit().putString("OT_ACTIVE_PROFILE_ID", lowerCase).apply();
        OTLogger.a(3, "MultiProfileFile", "Active profile set to = " + lowerCase);
        return true;
    }

    public boolean b(@Nullable String str, @Nullable String str2, boolean z10, boolean z11) {
        OTLogger.a(3, "MultiProfileFile", "setProfile called, currentActiveProfileId = " + str + " , newProfileID = " + str2 + " , backupDefaultSharedPreferenceData = " + z10 + ", restoreDefaultSharedPreferenceData = " + z11);
        if (str2 != null && !c.o(str2)) {
            String lowerCase = str2.toLowerCase(Locale.US);
            a aVar = new a(this.f11620b);
            if (lowerCase.equalsIgnoreCase(str)) {
                z10 = false;
                z11 = false;
            }
            aVar.e(str, z10, z10);
            a(lowerCase);
            try {
                if (e.i(str2, this.f11619a)) {
                    return true;
                }
                try {
                    aVar.b(lowerCase, z11);
                    return true;
                } catch (Exception e10) {
                    OTLogger.a(6, "OTSDKExceptions", "Error on restoreDataWithExceptionHandling,Error = " + e10.getMessage());
                    return true;
                }
            } catch (JSONException e11) {
                OTLogger.a(6, "MultiProfileFile", "Error on updating multi-profile id maps. Error = " + e11.getMessage());
            }
        }
        return false;
    }
}
