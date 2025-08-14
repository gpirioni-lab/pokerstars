package s9;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import java.util.Locale;

public class c0 {

    /* renamed from: e  reason: collision with root package name */
    private static c0 f27859e;

    /* renamed from: a  reason: collision with root package name */
    private String f27860a;

    /* renamed from: b  reason: collision with root package name */
    private String f27861b;

    /* renamed from: c  reason: collision with root package name */
    private String f27862c;

    /* renamed from: d  reason: collision with root package name */
    private Locale f27863d;

    private c0() {
    }

    public static c0 b() {
        if (f27859e == null) {
            f27859e = new c0();
        }
        return f27859e;
    }

    private String d(String str) {
        if (str.equalsIgnoreCase("iw")) {
            return "he";
        }
        if (str.equalsIgnoreCase("in")) {
            return TtmlNode.ATTR_ID;
        }
        if (str.equalsIgnoreCase("ji")) {
            return "yi";
        }
        return str;
    }

    public void a() {
        this.f27860a = null;
    }

    public String c(Context context) {
        InputMethodSubtype currentInputMethodSubtype = ((InputMethodManager) context.getSystemService("input_method")).getCurrentInputMethodSubtype();
        if (currentInputMethodSubtype == null) {
            return Locale.getDefault().getLanguage();
        }
        if (Build.VERSION.SDK_INT >= 24) {
            return currentInputMethodSubtype.getLanguageTag();
        }
        return currentInputMethodSubtype.getLocale();
    }

    public Locale e() {
        return this.f27863d;
    }

    public String f() {
        if (!TextUtils.isEmpty(this.f27860a)) {
            return this.f27860a;
        }
        return this.f27861b + "-" + this.f27862c;
    }

    public void g(Context context) {
        Resources resources = context.getResources();
        this.f27862c = resources.getConfiguration().locale.getCountry();
        if (Build.VERSION.SDK_INT >= 24) {
            this.f27863d = resources.getConfiguration().getLocales().get(0);
        } else {
            this.f27863d = resources.getConfiguration().locale;
        }
        this.f27861b = d(this.f27863d.getLanguage());
    }

    public void h(String str) {
        this.f27860a = str;
    }
}
