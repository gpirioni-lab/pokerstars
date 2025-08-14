package androidx.datastore.preferences.protobuf;

final class o {

    /* renamed from: a  reason: collision with root package name */
    static final Class<?> f5141a = c();

    public static p a() {
        if (f5141a != null) {
            try {
                return b("getEmptyRegistry");
            } catch (Exception unused) {
            }
        }
        return p.f5153e;
    }

    private static final p b(String str) throws Exception {
        return (p) f5141a.getDeclaredMethod(str, new Class[0]).invoke((Object) null, new Object[0]);
    }

    static Class<?> c() {
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.ExtensionRegistry");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
