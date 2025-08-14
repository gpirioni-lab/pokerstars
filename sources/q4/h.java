package q4;

public class h {

    /* renamed from: a  reason: collision with root package name */
    private final String f13914a;

    /* renamed from: b  reason: collision with root package name */
    public final float f13915b;

    /* renamed from: c  reason: collision with root package name */
    public final float f13916c;

    public h(String str, float f10, float f11) {
        this.f13914a = str;
        this.f13916c = f11;
        this.f13915b = f10;
    }

    public boolean a(String str) {
        if (this.f13914a.equalsIgnoreCase(str)) {
            return true;
        }
        if (this.f13914a.endsWith("\r")) {
            String str2 = this.f13914a;
            if (str2.substring(0, str2.length() - 1).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
}
