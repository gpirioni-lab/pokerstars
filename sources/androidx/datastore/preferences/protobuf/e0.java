package androidx.datastore.preferences.protobuf;

public class e0 {

    /* renamed from: e  reason: collision with root package name */
    private static final p f5018e = p.b();

    /* renamed from: a  reason: collision with root package name */
    private h f5019a;

    /* renamed from: b  reason: collision with root package name */
    private p f5020b;

    /* renamed from: c  reason: collision with root package name */
    protected volatile r0 f5021c;

    /* renamed from: d  reason: collision with root package name */
    private volatile h f5022d;

    /* access modifiers changed from: protected */
    /* JADX WARNING: Can't wrap try/catch for region: R(2:14|15) */
    /* JADX WARNING: Code restructure failed: missing block: B:15:?, code lost:
        r3.f5021c = r4;
        r3.f5022d = androidx.datastore.preferences.protobuf.h.f5033b;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:14:0x002c */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(androidx.datastore.preferences.protobuf.r0 r4) {
        /*
            r3 = this;
            androidx.datastore.preferences.protobuf.r0 r0 = r3.f5021c
            if (r0 == 0) goto L_0x0005
            return
        L_0x0005:
            monitor-enter(r3)
            androidx.datastore.preferences.protobuf.r0 r0 = r3.f5021c     // Catch:{ all -> 0x0034 }
            if (r0 == 0) goto L_0x000c
            monitor-exit(r3)     // Catch:{ all -> 0x0034 }
            return
        L_0x000c:
            androidx.datastore.preferences.protobuf.h r0 = r3.f5019a     // Catch:{ b0 -> 0x002c }
            if (r0 == 0) goto L_0x0025
            androidx.datastore.preferences.protobuf.z0 r0 = r4.getParserForType()     // Catch:{ b0 -> 0x002c }
            androidx.datastore.preferences.protobuf.h r1 = r3.f5019a     // Catch:{ b0 -> 0x002c }
            androidx.datastore.preferences.protobuf.p r2 = r3.f5020b     // Catch:{ b0 -> 0x002c }
            java.lang.Object r0 = r0.a(r1, r2)     // Catch:{ b0 -> 0x002c }
            androidx.datastore.preferences.protobuf.r0 r0 = (androidx.datastore.preferences.protobuf.r0) r0     // Catch:{ b0 -> 0x002c }
            r3.f5021c = r0     // Catch:{ b0 -> 0x002c }
            androidx.datastore.preferences.protobuf.h r0 = r3.f5019a     // Catch:{ b0 -> 0x002c }
            r3.f5022d = r0     // Catch:{ b0 -> 0x002c }
            goto L_0x0032
        L_0x0025:
            r3.f5021c = r4     // Catch:{ b0 -> 0x002c }
            androidx.datastore.preferences.protobuf.h r0 = androidx.datastore.preferences.protobuf.h.f5033b     // Catch:{ b0 -> 0x002c }
            r3.f5022d = r0     // Catch:{ b0 -> 0x002c }
            goto L_0x0032
        L_0x002c:
            r3.f5021c = r4     // Catch:{ all -> 0x0034 }
            androidx.datastore.preferences.protobuf.h r4 = androidx.datastore.preferences.protobuf.h.f5033b     // Catch:{ all -> 0x0034 }
            r3.f5022d = r4     // Catch:{ all -> 0x0034 }
        L_0x0032:
            monitor-exit(r3)     // Catch:{ all -> 0x0034 }
            return
        L_0x0034:
            r4 = move-exception
            monitor-exit(r3)     // Catch:{ all -> 0x0034 }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.e0.a(androidx.datastore.preferences.protobuf.r0):void");
    }

    public int b() {
        if (this.f5022d != null) {
            return this.f5022d.size();
        }
        h hVar = this.f5019a;
        if (hVar != null) {
            return hVar.size();
        }
        if (this.f5021c != null) {
            return this.f5021c.getSerializedSize();
        }
        return 0;
    }

    public r0 c(r0 r0Var) {
        a(r0Var);
        return this.f5021c;
    }

    public r0 d(r0 r0Var) {
        r0 r0Var2 = this.f5021c;
        this.f5019a = null;
        this.f5022d = null;
        this.f5021c = r0Var;
        return r0Var2;
    }

    public h e() {
        if (this.f5022d != null) {
            return this.f5022d;
        }
        h hVar = this.f5019a;
        if (hVar != null) {
            return hVar;
        }
        synchronized (this) {
            if (this.f5022d != null) {
                h hVar2 = this.f5022d;
                return hVar2;
            }
            if (this.f5021c == null) {
                this.f5022d = h.f5033b;
            } else {
                this.f5022d = this.f5021c.toByteString();
            }
            h hVar3 = this.f5022d;
            return hVar3;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        r0 r0Var = this.f5021c;
        r0 r0Var2 = e0Var.f5021c;
        if (r0Var == null && r0Var2 == null) {
            return e().equals(e0Var.e());
        }
        if (r0Var != null && r0Var2 != null) {
            return r0Var.equals(r0Var2);
        }
        if (r0Var != null) {
            return r0Var.equals(e0Var.c(r0Var.getDefaultInstanceForType()));
        }
        return c(r0Var2.getDefaultInstanceForType()).equals(r0Var2);
    }

    public int hashCode() {
        return 1;
    }
}
