package androidx.datastore.preferences.protobuf;

final class e1 implements p0 {

    /* renamed from: a  reason: collision with root package name */
    private final r0 f5023a;

    /* renamed from: b  reason: collision with root package name */
    private final String f5024b;

    /* renamed from: c  reason: collision with root package name */
    private final Object[] f5025c;

    /* renamed from: d  reason: collision with root package name */
    private final int f5026d;

    e1(r0 r0Var, String str, Object[] objArr) {
        this.f5023a = r0Var;
        this.f5024b = str;
        this.f5025c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f5026d = charAt;
            return;
        }
        char c10 = charAt & 8191;
        int i10 = 13;
        int i11 = 1;
        while (true) {
            int i12 = i11 + 1;
            char charAt2 = str.charAt(i11);
            if (charAt2 >= 55296) {
                c10 |= (charAt2 & 8191) << i10;
                i10 += 13;
                i11 = i12;
            } else {
                this.f5026d = c10 | (charAt2 << i10);
                return;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public Object[] a() {
        return this.f5025c;
    }

    /* access modifiers changed from: package-private */
    public String b() {
        return this.f5024b;
    }

    public r0 getDefaultInstance() {
        return this.f5023a;
    }

    public b1 getSyntax() {
        return (this.f5026d & 1) == 1 ? b1.PROTO2 : b1.PROTO3;
    }

    public boolean isMessageSetWireFormat() {
        return (this.f5026d & 2) == 2;
    }
}
