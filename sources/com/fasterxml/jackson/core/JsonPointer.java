package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.io.NumberInput;

public class JsonPointer {

    /* renamed from: e  reason: collision with root package name */
    protected static final JsonPointer f9038e = new JsonPointer();

    /* renamed from: a  reason: collision with root package name */
    protected final JsonPointer f9039a;

    /* renamed from: b  reason: collision with root package name */
    protected final String f9040b;

    /* renamed from: c  reason: collision with root package name */
    protected final String f9041c;

    /* renamed from: d  reason: collision with root package name */
    protected final int f9042d;

    protected JsonPointer() {
        this.f9039a = null;
        this.f9041c = "";
        this.f9042d = -1;
        this.f9040b = "";
    }

    private static void _appendEscape(StringBuilder sb2, char c10) {
        if (c10 == '0') {
            c10 = '~';
        } else if (c10 == '1') {
            c10 = '/';
        } else {
            sb2.append('~');
        }
        sb2.append(c10);
    }

    private static void _appendEscaped(StringBuilder sb2, String str) {
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char charAt = str.charAt(i10);
            if (charAt == '/') {
                sb2.append("~1");
            } else if (charAt == '~') {
                sb2.append("~0");
            } else {
                sb2.append(charAt);
            }
        }
    }

    private static String _fullPath(JsonPointer jsonPointer, String str) {
        if (jsonPointer == null) {
            StringBuilder sb2 = new StringBuilder(str.length() + 1);
            sb2.append('/');
            _appendEscaped(sb2, str);
            return sb2.toString();
        }
        String str2 = jsonPointer.f9040b;
        StringBuilder sb3 = new StringBuilder(str.length() + 1 + str2.length());
        sb3.append('/');
        _appendEscaped(sb3, str);
        sb3.append(str2);
        return sb3.toString();
    }

    private static final int _parseIndex(String str) {
        int length = str.length();
        if (length == 0 || length > 10) {
            return -1;
        }
        char charAt = str.charAt(0);
        if (charAt <= '0') {
            if (length == 1 && charAt == '0') {
                return 0;
            }
            return -1;
        } else if (charAt > '9') {
            return -1;
        } else {
            for (int i10 = 1; i10 < length; i10++) {
                char charAt2 = str.charAt(i10);
                if (charAt2 > '9' || charAt2 < '0') {
                    return -1;
                }
            }
            if (length != 10 || NumberInput.k(str) <= 2147483647L) {
                return NumberInput.i(str);
            }
            return -1;
        }
    }

    protected static JsonPointer _parseQuotedTail(String str, int i10) {
        int length = str.length();
        StringBuilder sb2 = new StringBuilder(Math.max(16, length));
        if (i10 > 2) {
            sb2.append(str, 1, i10 - 1);
        }
        int i11 = i10 + 1;
        _appendEscape(sb2, str.charAt(i10));
        while (i11 < length) {
            char charAt = str.charAt(i11);
            if (charAt == '/') {
                return new JsonPointer(str, sb2.toString(), _parseTail(str.substring(i11)));
            }
            i11++;
            if (charAt != '~' || i11 >= length) {
                sb2.append(charAt);
            } else {
                _appendEscape(sb2, str.charAt(i11));
                i11++;
            }
        }
        return new JsonPointer(str, sb2.toString(), f9038e);
    }

    protected static JsonPointer _parseTail(String str) {
        int length = str.length();
        int i10 = 1;
        while (i10 < length) {
            char charAt = str.charAt(i10);
            if (charAt == '/') {
                return new JsonPointer(str, str.substring(1, i10), _parseTail(str.substring(i10)));
            }
            i10++;
            if (charAt == '~' && i10 < length) {
                return _parseQuotedTail(str, i10);
            }
        }
        return new JsonPointer(str, str.substring(1), f9038e);
    }

    /* access modifiers changed from: protected */
    public JsonPointer _constructHead() {
        JsonPointer c10 = c();
        if (c10 == this) {
            return f9038e;
        }
        int length = c10.f9040b.length();
        JsonPointer jsonPointer = this.f9039a;
        String str = this.f9040b;
        return new JsonPointer(str.substring(0, str.length() - length), this.f9041c, this.f9042d, jsonPointer._constructHead(length, c10));
    }

    public int a() {
        return this.f9042d;
    }

    public String b() {
        return this.f9041c;
    }

    public JsonPointer c() {
        if (this == f9038e) {
            return null;
        }
        JsonPointer jsonPointer = this;
        while (true) {
            JsonPointer jsonPointer2 = jsonPointer.f9039a;
            if (jsonPointer2 == f9038e) {
                return jsonPointer;
            }
            jsonPointer = jsonPointer2;
        }
    }

    public JsonPointer d(int i10) {
        if (i10 != this.f9042d || i10 < 0) {
            return null;
        }
        return this.f9039a;
    }

    public JsonPointer e(String str) {
        if (this.f9039a == null || !this.f9041c.equals(str)) {
            return null;
        }
        return this.f9039a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof JsonPointer)) {
            return this.f9040b.equals(((JsonPointer) obj).f9040b);
        }
        return false;
    }

    public boolean f() {
        return this.f9039a == null;
    }

    public int hashCode() {
        return this.f9040b.hashCode();
    }

    public String toString() {
        return this.f9040b;
    }

    protected JsonPointer(String str, String str2, JsonPointer jsonPointer) {
        this.f9040b = str;
        this.f9039a = jsonPointer;
        this.f9041c = str2;
        this.f9042d = _parseIndex(str2);
    }

    /* access modifiers changed from: protected */
    public JsonPointer _constructHead(int i10, JsonPointer jsonPointer) {
        if (this == jsonPointer) {
            return f9038e;
        }
        JsonPointer jsonPointer2 = this.f9039a;
        String str = this.f9040b;
        return new JsonPointer(str.substring(0, str.length() - i10), this.f9041c, this.f9042d, jsonPointer2._constructHead(i10, jsonPointer));
    }

    protected JsonPointer(String str, String str2, int i10, JsonPointer jsonPointer) {
        this.f9040b = str;
        this.f9039a = jsonPointer;
        this.f9041c = str2;
        this.f9042d = i10;
    }
}
