package androidx.datastore.preferences.protobuf;

final class o0 {

    /* renamed from: a  reason: collision with root package name */
    private static final m0 f5142a = c();

    /* renamed from: b  reason: collision with root package name */
    private static final m0 f5143b = new n0();

    static m0 a() {
        return f5142a;
    }

    static m0 b() {
        return f5143b;
    }

    private static m0 c() {
        try {
            return (m0) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
