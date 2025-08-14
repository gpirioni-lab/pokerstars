package i;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import b.c;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABCCPAKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import y.b;

public class a {

    /* renamed from: a  reason: collision with root package name */
    public final Context f11618a;

    public a(@NonNull Context context) {
        this.f11618a = context;
    }

    public final void a(@NonNull SharedPreferences sharedPreferences, @NonNull SharedPreferences.Editor editor, @Nullable SharedPreferences.Editor editor2) {
        if (sharedPreferences.contains(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING)) {
            editor.putString(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING, sharedPreferences.getString(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING, ""));
            if (editor2 != null) {
                editor2.remove(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING);
            }
        }
        if (sharedPreferences.contains(OTIABTCFKeys.IABTCF_CMPSDKID)) {
            editor.putInt(OTIABTCFKeys.IABTCF_CMPSDKID, sharedPreferences.getInt(OTIABTCFKeys.IABTCF_CMPSDKID, -1));
            if (editor2 != null) {
                editor2.remove(OTIABTCFKeys.IABTCF_CMPSDKID);
            }
        }
        if (sharedPreferences.contains(OTIABTCFKeys.IABTCF_CMPSDKVERSION)) {
            editor.putInt(OTIABTCFKeys.IABTCF_CMPSDKVERSION, sharedPreferences.getInt(OTIABTCFKeys.IABTCF_CMPSDKVERSION, -1));
            if (editor2 != null) {
                editor2.remove(OTIABTCFKeys.IABTCF_CMPSDKVERSION);
            }
        }
        if (sharedPreferences.contains(OTIABTCFKeys.IABTCF_POLICYVERSION)) {
            editor.putInt(OTIABTCFKeys.IABTCF_POLICYVERSION, sharedPreferences.getInt(OTIABTCFKeys.IABTCF_POLICYVERSION, -1));
            if (editor2 != null) {
                editor2.remove(OTIABTCFKeys.IABTCF_POLICYVERSION);
            }
        }
        if (sharedPreferences.contains(OTIABTCFKeys.IABTCF_GDPRAPPLIES)) {
            editor.putInt(OTIABTCFKeys.IABTCF_GDPRAPPLIES, sharedPreferences.getInt(OTIABTCFKeys.IABTCF_GDPRAPPLIES, -1));
            if (editor2 != null) {
                editor2.remove(OTIABTCFKeys.IABTCF_GDPRAPPLIES);
            }
        }
        if (sharedPreferences.contains(OTIABTCFKeys.IABTCF_PURPOSEONETREATMENT)) {
            editor.putInt(OTIABTCFKeys.IABTCF_PURPOSEONETREATMENT, sharedPreferences.getInt(OTIABTCFKeys.IABTCF_PURPOSEONETREATMENT, -1));
            if (editor2 != null) {
                editor2.remove(OTIABTCFKeys.IABTCF_PURPOSEONETREATMENT);
            }
        }
        if (sharedPreferences.contains(OTIABTCFKeys.IABTCF_PUBLISHERCC)) {
            editor.putString(OTIABTCFKeys.IABTCF_PUBLISHERCC, sharedPreferences.getString(OTIABTCFKeys.IABTCF_PUBLISHERCC, ""));
            if (editor2 != null) {
                editor2.remove(OTIABTCFKeys.IABTCF_PUBLISHERCC);
            }
        }
        if (sharedPreferences.contains(OTIABTCFKeys.IABTCF_PUBLISHERCC)) {
            editor.putString(OTIABTCFKeys.IABTCF_PUBLISHERCC, sharedPreferences.getString(OTIABTCFKeys.IABTCF_PUBLISHERCC, ""));
            if (editor2 != null) {
                editor2.remove(OTIABTCFKeys.IABTCF_PUBLISHERCC);
            }
        }
        if (sharedPreferences.contains(OTIABTCFKeys.IABTCF_TCSTRING)) {
            editor.putString(OTIABTCFKeys.IABTCF_TCSTRING, sharedPreferences.getString(OTIABTCFKeys.IABTCF_TCSTRING, ""));
            if (editor2 != null) {
                editor2.remove(OTIABTCFKeys.IABTCF_TCSTRING);
            }
        }
        if (sharedPreferences.contains(OTIABTCFKeys.IABTCF_VENDORCONSENTS)) {
            editor.putString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, sharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, ""));
            if (editor2 != null) {
                editor2.remove(OTIABTCFKeys.IABTCF_VENDORCONSENTS);
            }
        }
        if (sharedPreferences.contains(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS)) {
            editor.putString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, sharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, ""));
            if (editor2 != null) {
                editor2.remove(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS);
            }
        }
        if (sharedPreferences.contains(OTIABTCFKeys.IABTCF_PURPOSECONSENTS)) {
            editor.putString(OTIABTCFKeys.IABTCF_PURPOSECONSENTS, sharedPreferences.getString(OTIABTCFKeys.IABTCF_PURPOSECONSENTS, ""));
            if (editor2 != null) {
                editor2.remove(OTIABTCFKeys.IABTCF_PURPOSECONSENTS);
            }
        }
        if (sharedPreferences.contains(OTIABTCFKeys.IABTCF_PURPOSELEGITIMATEINTERESTS)) {
            editor.putString(OTIABTCFKeys.IABTCF_PURPOSELEGITIMATEINTERESTS, sharedPreferences.getString(OTIABTCFKeys.IABTCF_PURPOSELEGITIMATEINTERESTS, ""));
            if (editor2 != null) {
                editor2.remove(OTIABTCFKeys.IABTCF_PURPOSELEGITIMATEINTERESTS);
            }
        }
        if (sharedPreferences.contains(OTIABTCFKeys.IABTCF_SPECIALFEATURESOPTINS)) {
            editor.putString(OTIABTCFKeys.IABTCF_SPECIALFEATURESOPTINS, sharedPreferences.getString(OTIABTCFKeys.IABTCF_SPECIALFEATURESOPTINS, ""));
            if (editor2 != null) {
                editor2.remove(OTIABTCFKeys.IABTCF_SPECIALFEATURESOPTINS);
            }
        }
        if (sharedPreferences.contains(OTIABTCFKeys.IABTCF_PUBLISHERCONSENT)) {
            editor.putString(OTIABTCFKeys.IABTCF_PUBLISHERCONSENT, sharedPreferences.getString(OTIABTCFKeys.IABTCF_PUBLISHERCONSENT, ""));
            if (editor2 != null) {
                editor2.remove(OTIABTCFKeys.IABTCF_PUBLISHERCONSENT);
            }
        }
        if (sharedPreferences.contains(OTIABTCFKeys.IABTCF_PUBLISHERLEGITIMATEINTERESTS)) {
            editor.putString(OTIABTCFKeys.IABTCF_PUBLISHERLEGITIMATEINTERESTS, sharedPreferences.getString(OTIABTCFKeys.IABTCF_PUBLISHERLEGITIMATEINTERESTS, ""));
            if (editor2 != null) {
                editor2.remove(OTIABTCFKeys.IABTCF_PUBLISHERLEGITIMATEINTERESTS);
            }
        }
        if (sharedPreferences.contains(OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESCONSENTS)) {
            editor.putString(OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESCONSENTS, sharedPreferences.getString(OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESCONSENTS, ""));
            if (editor2 != null) {
                editor2.remove(OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESCONSENTS);
            }
        }
        if (sharedPreferences.contains(OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESLEGITIMATEINTERESTS)) {
            editor.putString(OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESLEGITIMATEINTERESTS, sharedPreferences.getString(OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESLEGITIMATEINTERESTS, ""));
            if (editor2 != null) {
                editor2.remove(OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESLEGITIMATEINTERESTS);
            }
        }
        if (sharedPreferences.contains(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT)) {
            editor.putString(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT, sharedPreferences.getString(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT, ""));
            if (editor2 != null) {
                editor2.remove(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT);
            }
        }
        for (int i10 = 1; i10 <= 11; i10++) {
            String str = OTIABTCFKeys.IABTCF_PUBLISHERRESTRICTIONS + String.valueOf(i10);
            if (sharedPreferences.contains(str)) {
                editor.putString(str, sharedPreferences.getString(str, ""));
                if (editor2 != null) {
                    editor2.remove(str);
                }
            }
        }
        d(sharedPreferences, editor, editor2);
        if (sharedPreferences.contains(OTIABTCFKeys.IABTCF_USENONSTANDARDSTACKS)) {
            editor.putInt(OTIABTCFKeys.IABTCF_USENONSTANDARDSTACKS, sharedPreferences.getInt(OTIABTCFKeys.IABTCF_USENONSTANDARDSTACKS, -1));
            if (editor2 != null) {
                editor2.remove(OTIABTCFKeys.IABTCF_USENONSTANDARDSTACKS);
            }
        }
        if (sharedPreferences.contains(OTIABTCFKeys.IABTCF_USENONSTANDARDTEXTS)) {
            editor.putInt(OTIABTCFKeys.IABTCF_USENONSTANDARDTEXTS, sharedPreferences.getInt(OTIABTCFKeys.IABTCF_USENONSTANDARDTEXTS, -1));
            if (editor2 != null) {
                editor2.remove(OTIABTCFKeys.IABTCF_USENONSTANDARDTEXTS);
            }
        }
    }

    @VisibleForTesting
    public void b(@NonNull String str, boolean z10) {
        if (z10) {
            OTLogger.a(3, "DefaultSPHelper", "Restore of default shared preference data, profile id = " + str);
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.f11618a);
            String lowerCase = str.toLowerCase(Locale.US);
            SharedPreferences sharedPreferences = this.f11618a.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OTT_USER_" + new e(this.f11618a).p(lowerCase), 0);
            SharedPreferences.Editor edit = defaultSharedPreferences.edit();
            a(sharedPreferences, edit, (SharedPreferences.Editor) null);
            d(sharedPreferences, edit, (SharedPreferences.Editor) null);
            edit.apply();
        }
    }

    @VisibleForTesting
    public void c(@Nullable String str, boolean z10, boolean z11) {
        if (str == null || c.o(str)) {
            OTLogger.a(3, "DefaultSPHelper", "backupData called with empty currentActiveProfileId, back up failed.");
        } else if (z10) {
            OTLogger.a(3, "DefaultSPHelper", "Taking backup of default shared preference data, profile id = " + str);
            OTLogger.a(3, "DefaultSPHelper", "Clearing default shared preference keys after the back up completes. Flag = " + z11);
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.f11618a);
            String lowerCase = str.toLowerCase(Locale.US);
            SharedPreferences.Editor edit = this.f11618a.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OTT_USER_" + new e(this.f11618a).p(lowerCase), 0).edit();
            SharedPreferences.Editor editor = null;
            if (z11) {
                editor = defaultSharedPreferences.edit();
            }
            a(defaultSharedPreferences, edit, editor);
            edit.apply();
            if (editor != null) {
                editor.apply();
            }
        }
    }

    public final void d(@NonNull SharedPreferences sharedPreferences, @NonNull SharedPreferences.Editor editor, @Nullable SharedPreferences.Editor editor2) {
        Map<String, Integer> map = new b(this.f11618a).f16180b;
        if (!map.keySet().isEmpty()) {
            for (String next : map.keySet()) {
                if (!c.o(next)) {
                    Integer num = map.get(next);
                    if (Objects.equals(num, b.f16177d)) {
                        if (sharedPreferences.contains(next)) {
                            editor.putInt(next, sharedPreferences.getInt(next, -1));
                            if (editor2 != null) {
                                editor2.remove(next);
                            }
                        }
                    } else if (Objects.equals(num, b.f16178e) && sharedPreferences.contains(next)) {
                        editor.putString(next, sharedPreferences.getString(next, ""));
                        if (editor2 != null) {
                            editor2.remove(next);
                        }
                    }
                }
            }
        }
    }

    public void e(@Nullable String str, boolean z10, boolean z11) {
        try {
            c(str, z10, z11);
        } catch (Exception e10) {
            OTLogger.a(6, "OTSDKExceptions", "Error on backupDataWithExceptionHandling,Error = " + e10.getMessage());
        }
    }
}
