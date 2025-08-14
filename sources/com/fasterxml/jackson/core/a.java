package com.fasterxml.jackson.core;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final Base64Variant f9043a;

    /* renamed from: b  reason: collision with root package name */
    public static final Base64Variant f9044b;

    /* renamed from: c  reason: collision with root package name */
    public static final Base64Variant f9045c;

    /* renamed from: d  reason: collision with root package name */
    public static final Base64Variant f9046d;

    static {
        Base64Variant base64Variant = new Base64Variant("MIME", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", true, '=', 76);
        f9043a = base64Variant;
        f9044b = new Base64Variant(base64Variant, "MIME-NO-LINEFEEDS", Integer.MAX_VALUE);
        f9045c = new Base64Variant(base64Variant, "PEM", true, '=', 64);
        StringBuilder sb2 = new StringBuilder("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        sb2.setCharAt(sb2.indexOf("+"), '-');
        sb2.setCharAt(sb2.indexOf("/"), '_');
        f9046d = new Base64Variant("MODIFIED-FOR-URL", sb2.toString(), false, 0, Integer.MAX_VALUE);
    }

    public static Base64Variant a() {
        return f9044b;
    }

    public static Base64Variant b(String str) throws IllegalArgumentException {
        String str2;
        Base64Variant base64Variant = f9043a;
        if (base64Variant.f9014d.equals(str)) {
            return base64Variant;
        }
        Base64Variant base64Variant2 = f9044b;
        if (base64Variant2.f9014d.equals(str)) {
            return base64Variant2;
        }
        Base64Variant base64Variant3 = f9045c;
        if (base64Variant3.f9014d.equals(str)) {
            return base64Variant3;
        }
        Base64Variant base64Variant4 = f9046d;
        if (base64Variant4.f9014d.equals(str)) {
            return base64Variant4;
        }
        if (str == null) {
            str2 = "<null>";
        } else {
            str2 = "'" + str + "'";
        }
        throw new IllegalArgumentException("No Base64Variant with name " + str2);
    }
}
