package xc;

import com.pokerstars.mf.f4;
import com.pokerstars.mpsrv.UserInfo;
import com.urbanairship.UAirship;
import com.urbanairship.channel.TagGroupsEditor;
import com.urbanairship.contacts.Contact;
import gf.r;
import java.util.HashSet;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import we.p1;

public final class d implements r {
    /* access modifiers changed from: private */
    public static final void d(UAirship uAirship) {
        uAirship.getPushManager().setUserNotificationsEnabled(true);
    }

    public void a(@NotNull UserInfo userInfo) {
        Contact contact = UAirship.shared().getContact();
        contact.identify(userInfo.getWebId());
        f4 a10 = f4.f31157e.a();
        String userId = userInfo.getUserId();
        Locale locale = Locale.ROOT;
        String str = "mfprefs_apn_first_login_set_" + userId.toLowerCase(locale);
        TagGroupsEditor editTagGroups = contact.editTagGroups();
        if (!Intrinsics.a("first_login_set", a10.r(str))) {
            a10.C(str, "first_login_set");
            editTagGroups.removeTag("CRM", "First_Login").addTag("CRM", "First_Login");
        }
        String upperCase = p1.E(userInfo.getEmailLocaleCode(), f0.E0()).toUpperCase(locale);
        String str2 = "AccCountry_" + userInfo.getCountryCode().toUpperCase(locale);
        editTagGroups.setTags("Locale", new HashSet(q.e(r.K(upperCase, '_', '-', false, 4, (Object) null)))).removeTag("CRM", str2).addTag("CRM", str2).apply();
    }

    public void b() {
        UAirship.shared(new c());
    }
}
