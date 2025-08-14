package org.joda.time;

public class j extends IllegalArgumentException {
    private static final long serialVersionUID = 6305711765985447737L;

    /* renamed from: a  reason: collision with root package name */
    private final d f45445a;

    /* renamed from: b  reason: collision with root package name */
    private final i f45446b = null;

    /* renamed from: c  reason: collision with root package name */
    private final String f45447c;

    /* renamed from: d  reason: collision with root package name */
    private final Number f45448d;

    /* renamed from: e  reason: collision with root package name */
    private final String f45449e;

    /* renamed from: f  reason: collision with root package name */
    private final Number f45450f;

    /* renamed from: g  reason: collision with root package name */
    private final Number f45451g;

    /* renamed from: h  reason: collision with root package name */
    private String f45452h;

    public j(d dVar, Number number, Number number2, Number number3) {
        super(a(dVar.G(), number, number2, number3, (String) null));
        this.f45445a = dVar;
        this.f45447c = dVar.G();
        this.f45448d = number;
        this.f45449e = null;
        this.f45450f = number2;
        this.f45451g = number3;
        this.f45452h = super.getMessage();
    }

    private static String a(String str, Number number, Number number2, Number number3, String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Value ");
        sb2.append(number);
        sb2.append(" for ");
        sb2.append(str);
        sb2.append(' ');
        if (number2 == null) {
            if (number3 == null) {
                sb2.append("is not supported");
            } else {
                sb2.append("must not be larger than ");
                sb2.append(number3);
            }
        } else if (number3 == null) {
            sb2.append("must not be smaller than ");
            sb2.append(number2);
        } else {
            sb2.append("must be in the range [");
            sb2.append(number2);
            sb2.append(',');
            sb2.append(number3);
            sb2.append(']');
        }
        if (str2 != null) {
            sb2.append(": ");
            sb2.append(str2);
        }
        return sb2.toString();
    }

    private static String b(String str, String str2) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Value ");
        if (str2 == null) {
            stringBuffer.append("null");
        } else {
            stringBuffer.append('\"');
            stringBuffer.append(str2);
            stringBuffer.append('\"');
        }
        stringBuffer.append(" for ");
        stringBuffer.append(str);
        stringBuffer.append(' ');
        stringBuffer.append("is not supported");
        return stringBuffer.toString();
    }

    public void c(String str) {
        if (this.f45452h == null) {
            this.f45452h = str;
        } else if (str != null) {
            this.f45452h = str + ": " + this.f45452h;
        }
    }

    public String getMessage() {
        return this.f45452h;
    }

    public j(d dVar, Number number, Number number2, Number number3, String str) {
        super(a(dVar.G(), number, number2, number3, str));
        this.f45445a = dVar;
        this.f45447c = dVar.G();
        this.f45448d = number;
        this.f45449e = null;
        this.f45450f = number2;
        this.f45451g = number3;
        this.f45452h = super.getMessage();
    }

    public j(d dVar, Number number, String str) {
        super(a(dVar.G(), number, (Number) null, (Number) null, str));
        this.f45445a = dVar;
        this.f45447c = dVar.G();
        this.f45448d = number;
        this.f45449e = null;
        this.f45450f = null;
        this.f45451g = null;
        this.f45452h = super.getMessage();
    }

    public j(d dVar, String str) {
        super(b(dVar.G(), str));
        this.f45445a = dVar;
        this.f45447c = dVar.G();
        this.f45449e = str;
        this.f45448d = null;
        this.f45450f = null;
        this.f45451g = null;
        this.f45452h = super.getMessage();
    }
}
