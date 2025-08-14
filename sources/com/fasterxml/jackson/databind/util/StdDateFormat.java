package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.core.io.NumberInput;
import com.pokerstars.mpsrv.impl.SrvAppDelegateImpl;
import java.text.DateFormat;
import java.text.FieldPosition;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StdDateFormat extends DateFormat {

    /* renamed from: g  reason: collision with root package name */
    protected static final Pattern f10571g = Pattern.compile("\\d\\d\\d\\d[-]\\d\\d[-]\\d\\d");

    /* renamed from: h  reason: collision with root package name */
    protected static final Pattern f10572h = Pattern.compile("\\d\\d\\d\\d[-]\\d\\d[-]\\d\\d[T]\\d\\d[:]\\d\\d(?:[:]\\d\\d)?(\\.\\d+)?(Z|[+-]\\d\\d(?:[:]?\\d\\d)?)?");

    /* renamed from: i  reason: collision with root package name */
    protected static final String[] f10573i = {"yyyy-MM-dd'T'HH:mm:ss.SSSZ", "yyyy-MM-dd'T'HH:mm:ss.SSS", "EEE, dd MMM yyyy HH:mm:ss zzz", "yyyy-MM-dd"};

    /* renamed from: j  reason: collision with root package name */
    protected static final TimeZone f10574j;

    /* renamed from: k  reason: collision with root package name */
    protected static final Locale f10575k;

    /* renamed from: l  reason: collision with root package name */
    protected static final DateFormat f10576l;

    /* renamed from: m  reason: collision with root package name */
    protected static final DateFormat f10577m;

    /* renamed from: n  reason: collision with root package name */
    public static final StdDateFormat f10578n = new StdDateFormat();

    /* renamed from: o  reason: collision with root package name */
    protected static final Calendar f10579o;

    /* renamed from: a  reason: collision with root package name */
    protected transient TimeZone f10580a;

    /* renamed from: b  reason: collision with root package name */
    protected final Locale f10581b;

    /* renamed from: c  reason: collision with root package name */
    protected Boolean f10582c;

    /* renamed from: d  reason: collision with root package name */
    private transient Calendar f10583d;

    /* renamed from: e  reason: collision with root package name */
    private transient DateFormat f10584e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f10585f;

    static {
        try {
            TimeZone timeZone = TimeZone.getTimeZone("UTC");
            f10574j = timeZone;
            Locale locale = Locale.US;
            f10575k = locale;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", locale);
            f10576l = simpleDateFormat;
            simpleDateFormat.setTimeZone(timeZone);
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", locale);
            f10577m = simpleDateFormat2;
            simpleDateFormat2.setTimeZone(timeZone);
            f10579o = new GregorianCalendar(timeZone, locale);
        } catch (Throwable th2) {
            throw new RuntimeException(th2);
        }
    }

    public StdDateFormat() {
        this.f10585f = false;
        this.f10581b = f10575k;
    }

    private static final DateFormat _cloneFormat(DateFormat dateFormat, String str, TimeZone timeZone, Locale locale, Boolean bool) {
        DateFormat dateFormat2;
        if (!locale.equals(f10575k)) {
            dateFormat2 = new SimpleDateFormat(str, locale);
            if (timeZone == null) {
                timeZone = f10574j;
            }
            dateFormat2.setTimeZone(timeZone);
        } else {
            dateFormat2 = (DateFormat) dateFormat.clone();
            if (timeZone != null) {
                dateFormat2.setTimeZone(timeZone);
            }
        }
        if (bool != null) {
            dateFormat2.setLenient(bool.booleanValue());
        }
        return dateFormat2;
    }

    protected static <T> boolean _equals(T t10, T t11) {
        if (t10 == t11) {
            return true;
        }
        return t10 != null && t10.equals(t11);
    }

    private static int _parse2D(String str, int i10) {
        return ((str.charAt(i10) - '0') * 10) + (str.charAt(i10 + 1) - '0');
    }

    private static int _parse4D(String str, int i10) {
        return ((str.charAt(i10) - '0') * 1000) + ((str.charAt(i10 + 1) - '0') * 100) + ((str.charAt(i10 + 2) - '0') * 10) + (str.charAt(i10 + 3) - '0');
    }

    private Date _parseDateFromLong(String str, ParsePosition parsePosition) throws ParseException {
        try {
            return new Date(NumberInput.k(str));
        } catch (NumberFormatException unused) {
            throw new ParseException(String.format("Timestamp value %s out of 64-bit value range", new Object[]{str}), parsePosition.getErrorIndex());
        }
    }

    private static void c(StringBuffer stringBuffer, int i10) {
        int i11 = i10 / 10;
        if (i11 == 0) {
            stringBuffer.append('0');
        } else {
            stringBuffer.append((char) (i11 + 48));
            i10 -= i11 * 10;
        }
        stringBuffer.append((char) (i10 + 48));
    }

    private static void e(StringBuffer stringBuffer, int i10) {
        int i11 = i10 / 100;
        if (i11 == 0) {
            stringBuffer.append('0');
        } else {
            stringBuffer.append((char) (i11 + 48));
            i10 -= i11 * 100;
        }
        c(stringBuffer, i10);
    }

    private static void f(StringBuffer stringBuffer, int i10) {
        int i11 = i10 / 100;
        if (i11 == 0) {
            stringBuffer.append('0');
            stringBuffer.append('0');
        } else {
            if (i11 > 99) {
                stringBuffer.append(i11);
            } else {
                c(stringBuffer, i11);
            }
            i10 -= i11 * 100;
        }
        c(stringBuffer, i10);
    }

    /* access modifiers changed from: protected */
    public void _clearFormats() {
        this.f10584e = null;
    }

    /* access modifiers changed from: protected */
    public void _format(TimeZone timeZone, Locale locale, Date date, StringBuffer stringBuffer) {
        Calendar _getCalendar = _getCalendar(timeZone);
        _getCalendar.setTime(date);
        int i10 = _getCalendar.get(1);
        char c10 = '+';
        if (_getCalendar.get(0) == 0) {
            _formatBCEYear(stringBuffer, i10);
        } else {
            if (i10 > 9999) {
                stringBuffer.append('+');
            }
            f(stringBuffer, i10);
        }
        stringBuffer.append('-');
        c(stringBuffer, _getCalendar.get(2) + 1);
        stringBuffer.append('-');
        c(stringBuffer, _getCalendar.get(5));
        stringBuffer.append('T');
        c(stringBuffer, _getCalendar.get(11));
        stringBuffer.append(':');
        c(stringBuffer, _getCalendar.get(12));
        stringBuffer.append(':');
        c(stringBuffer, _getCalendar.get(13));
        stringBuffer.append('.');
        e(stringBuffer, _getCalendar.get(14));
        int offset = timeZone.getOffset(_getCalendar.getTimeInMillis());
        if (offset != 0) {
            int i11 = offset / SrvAppDelegateImpl.MILLIS_IN_MINUTE;
            int abs = Math.abs(i11 / 60);
            int abs2 = Math.abs(i11 % 60);
            if (offset < 0) {
                c10 = '-';
            }
            stringBuffer.append(c10);
            c(stringBuffer, abs);
            if (this.f10585f) {
                stringBuffer.append(':');
            }
            c(stringBuffer, abs2);
        } else if (this.f10585f) {
            stringBuffer.append("+00:00");
        } else {
            stringBuffer.append("+0000");
        }
    }

    /* access modifiers changed from: protected */
    public void _formatBCEYear(StringBuffer stringBuffer, int i10) {
        if (i10 == 1) {
            stringBuffer.append("+0000");
            return;
        }
        stringBuffer.append('-');
        f(stringBuffer, i10 - 1);
    }

    /* access modifiers changed from: protected */
    public Calendar _getCalendar(TimeZone timeZone) {
        Calendar calendar = this.f10583d;
        if (calendar == null) {
            calendar = (Calendar) f10579o.clone();
            this.f10583d = calendar;
        }
        if (!calendar.getTimeZone().equals(timeZone)) {
            calendar.setTimeZone(timeZone);
        }
        calendar.setLenient(isLenient());
        return calendar;
    }

    /* access modifiers changed from: protected */
    public Date _parseAsISO8601(String str, ParsePosition parsePosition) throws IllegalArgumentException, ParseException {
        char c10;
        String str2;
        int i10;
        int i11;
        String str3 = str;
        int length = str.length();
        TimeZone timeZone = f10574j;
        if (!(this.f10580a == null || 'Z' == str3.charAt(length - 1))) {
            timeZone = this.f10580a;
        }
        Calendar _getCalendar = _getCalendar(timeZone);
        _getCalendar.clear();
        int i12 = 0;
        if (length > 10) {
            Matcher matcher = f10572h.matcher(str3);
            if (matcher.matches()) {
                int start = matcher.start(2);
                int end = matcher.end(2);
                int i13 = end - start;
                if (i13 > 1) {
                    int _parse2D = _parse2D(str3, start + 1) * 3600;
                    if (i13 >= 5) {
                        _parse2D += _parse2D(str3, end - 2) * 60;
                    }
                    if (str3.charAt(start) == '-') {
                        i11 = _parse2D * -1000;
                    } else {
                        i11 = _parse2D * 1000;
                    }
                    _getCalendar.set(15, i11);
                    _getCalendar.set(16, 0);
                }
                int _parse4D = _parse4D(str3, 0);
                int _parse2D2 = _parse2D(str3, 5) - 1;
                int _parse2D3 = _parse2D(str3, 8);
                int _parse2D4 = _parse2D(str3, 11);
                int _parse2D5 = _parse2D(str3, 14);
                if (length <= 16 || str3.charAt(16) != ':') {
                    i10 = 0;
                } else {
                    i10 = _parse2D(str3, 17);
                }
                int i14 = _parse4D;
                int i15 = _parse2D2;
                int i16 = _parse2D3;
                int i17 = _parse2D4;
                Matcher matcher2 = matcher;
                _getCalendar.set(i14, i15, i16, i17, _parse2D5, i10);
                int start2 = matcher2.start(1) + 1;
                int end2 = matcher2.end(1);
                if (start2 >= end2) {
                    _getCalendar.set(14, 0);
                } else {
                    int i18 = end2 - start2;
                    if (i18 != 0) {
                        if (i18 != 1) {
                            if (i18 != 2) {
                                if (i18 == 3 || i18 <= 9) {
                                    i12 = 0 + (str3.charAt(start2 + 2) - '0');
                                } else {
                                    throw new ParseException(String.format("Cannot parse date \"%s\": invalid fractional seconds '%s'; can use at most 9 digits", new Object[]{str3, matcher2.group(1).substring(1)}), start2);
                                }
                            }
                            i12 += (str3.charAt(start2 + 1) - '0') * 10;
                        }
                        i12 += (str3.charAt(start2) - '0') * 100;
                    }
                    _getCalendar.set(14, i12);
                }
                return _getCalendar.getTime();
            }
            c10 = 1;
            str2 = "yyyy-MM-dd'T'HH:mm:ss.SSSZ";
        } else if (f10571g.matcher(str3).matches()) {
            _getCalendar.set(_parse4D(str3, 0), _parse2D(str3, 5) - 1, _parse2D(str3, 8), 0, 0, 0);
            _getCalendar.set(14, 0);
            return _getCalendar.getTime();
        } else {
            str2 = "yyyy-MM-dd";
            c10 = 1;
        }
        Object[] objArr = new Object[3];
        objArr[0] = str3;
        objArr[c10] = str2;
        objArr[2] = this.f10582c;
        throw new ParseException(String.format("Cannot parse date \"%s\": while it seems to fit format '%s', parsing fails (leniency? %s)", objArr), 0);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0039  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.Date _parseDate(java.lang.String r5, java.text.ParsePosition r6) throws java.text.ParseException {
        /*
            r4 = this;
            boolean r0 = r4.b(r5)
            if (r0 == 0) goto L_0x000b
            java.util.Date r5 = r4.h(r5, r6)
            return r5
        L_0x000b:
            int r0 = r5.length()
        L_0x000f:
            int r0 = r0 + -1
            r1 = 45
            if (r0 < 0) goto L_0x0025
            char r2 = r5.charAt(r0)
            r3 = 48
            if (r2 < r3) goto L_0x0021
            r3 = 57
            if (r2 <= r3) goto L_0x000f
        L_0x0021:
            if (r0 > 0) goto L_0x0025
            if (r2 == r1) goto L_0x000f
        L_0x0025:
            if (r0 >= 0) goto L_0x0039
            r0 = 0
            char r2 = r5.charAt(r0)
            if (r2 == r1) goto L_0x0034
            boolean r0 = com.fasterxml.jackson.core.io.NumberInput.a(r5, r0)
            if (r0 == 0) goto L_0x0039
        L_0x0034:
            java.util.Date r5 = r4._parseDateFromLong(r5, r6)
            return r5
        L_0x0039:
            java.util.Date r5 = r4.i(r5, r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.util.StdDateFormat._parseDate(java.lang.String, java.text.ParsePosition):java.util.Date");
    }

    /* renamed from: a */
    public StdDateFormat clone() {
        return new StdDateFormat(this.f10580a, this.f10581b, this.f10582c, this.f10585f);
    }

    /* access modifiers changed from: protected */
    public boolean b(String str) {
        if (str.length() < 7 || !Character.isDigit(str.charAt(0)) || !Character.isDigit(str.charAt(3)) || str.charAt(4) != '-' || !Character.isDigit(str.charAt(5))) {
            return false;
        }
        return true;
    }

    public boolean equals(Object obj) {
        return obj == this;
    }

    public StringBuffer format(Date date, StringBuffer stringBuffer, FieldPosition fieldPosition) {
        TimeZone timeZone = this.f10580a;
        if (timeZone == null) {
            timeZone = f10574j;
        }
        _format(timeZone, this.f10581b, date, stringBuffer);
        return stringBuffer;
    }

    public TimeZone getTimeZone() {
        return this.f10580a;
    }

    /* access modifiers changed from: protected */
    public Date h(String str, ParsePosition parsePosition) throws ParseException {
        try {
            return _parseAsISO8601(str, parsePosition);
        } catch (IllegalArgumentException e10) {
            throw new ParseException(String.format("Cannot parse date \"%s\", problem: %s", new Object[]{str, e10.getMessage()}), parsePosition.getErrorIndex());
        }
    }

    public int hashCode() {
        return System.identityHashCode(this);
    }

    /* access modifiers changed from: protected */
    public Date i(String str, ParsePosition parsePosition) {
        if (this.f10584e == null) {
            this.f10584e = _cloneFormat(f10576l, "EEE, dd MMM yyyy HH:mm:ss zzz", this.f10580a, this.f10581b, this.f10582c);
        }
        return this.f10584e.parse(str, parsePosition);
    }

    public boolean isLenient() {
        Boolean bool = this.f10582c;
        return bool == null || bool.booleanValue();
    }

    public String j() {
        String str;
        StringBuilder sb2 = new StringBuilder(100);
        sb2.append("[one of: '");
        sb2.append("yyyy-MM-dd'T'HH:mm:ss.SSSZ");
        sb2.append("', '");
        sb2.append("EEE, dd MMM yyyy HH:mm:ss zzz");
        sb2.append("' (");
        if (Boolean.FALSE.equals(this.f10582c)) {
            str = "strict";
        } else {
            str = "lenient";
        }
        sb2.append(str);
        sb2.append(")]");
        return sb2.toString();
    }

    public StdDateFormat k(Boolean bool) {
        if (_equals(bool, this.f10582c)) {
            return this;
        }
        return new StdDateFormat(this.f10580a, this.f10581b, bool, this.f10585f);
    }

    public StdDateFormat l(Locale locale) {
        if (locale.equals(this.f10581b)) {
            return this;
        }
        return new StdDateFormat(this.f10580a, locale, this.f10582c, this.f10585f);
    }

    public StdDateFormat m(TimeZone timeZone) {
        if (timeZone == null) {
            timeZone = f10574j;
        }
        TimeZone timeZone2 = this.f10580a;
        if (timeZone == timeZone2 || timeZone.equals(timeZone2)) {
            return this;
        }
        return new StdDateFormat(timeZone, this.f10581b, this.f10582c, this.f10585f);
    }

    public Date parse(String str) throws ParseException {
        String trim = str.trim();
        ParsePosition parsePosition = new ParsePosition(0);
        Date _parseDate = _parseDate(trim, parsePosition);
        if (_parseDate != null) {
            return _parseDate;
        }
        StringBuilder sb2 = new StringBuilder();
        for (String str2 : f10573i) {
            if (sb2.length() > 0) {
                sb2.append("\", \"");
            } else {
                sb2.append('\"');
            }
            sb2.append(str2);
        }
        sb2.append('\"');
        throw new ParseException(String.format("Cannot parse date \"%s\": not compatible with any of standard forms (%s)", new Object[]{trim, sb2.toString()}), parsePosition.getErrorIndex());
    }

    public void setLenient(boolean z10) {
        Boolean valueOf = Boolean.valueOf(z10);
        if (!_equals(valueOf, this.f10582c)) {
            this.f10582c = valueOf;
            _clearFormats();
        }
    }

    public void setTimeZone(TimeZone timeZone) {
        if (!timeZone.equals(this.f10580a)) {
            _clearFormats();
            this.f10580a = timeZone;
        }
    }

    public String toString() {
        return String.format("DateFormat %s: (timezone: %s, locale: %s, lenient: %s)", new Object[]{getClass().getName(), this.f10580a, this.f10581b, this.f10582c});
    }

    protected StdDateFormat(TimeZone timeZone, Locale locale, Boolean bool, boolean z10) {
        this.f10580a = timeZone;
        this.f10581b = locale;
        this.f10582c = bool;
        this.f10585f = z10;
    }

    public Date parse(String str, ParsePosition parsePosition) {
        try {
            return _parseDate(str, parsePosition);
        } catch (ParseException unused) {
            return null;
        }
    }
}
