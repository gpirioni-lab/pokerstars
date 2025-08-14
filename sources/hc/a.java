package hc;

import android.content.Context;
import android.text.TextUtils;
import u7.c;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private static String f26066a = "adminlogin.liveperson.net";

    public static String a(Context context, String str) {
        String str2;
        if (context == null || TextUtils.isEmpty(str)) {
            c.f17176a.p("DomainBuilder", "getCsdsDomain: context or brandId is empty. Using default domain");
            return f26066a;
        }
        if (str.startsWith("qa") || str.startsWith("le")) {
            str2 = context.getResources().getString(q8.a.f18770a);
        } else {
            str2 = context.getResources().getString(q8.a.f18771b);
        }
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        c.f17176a.p("DomainBuilder", "getCsdsDomain: could not get domain from resources. Using default domain");
        return f26066a;
    }
}
