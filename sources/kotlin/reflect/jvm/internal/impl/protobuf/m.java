package kotlin.reflect.jvm.internal.impl.protobuf;

public class m {

    /* renamed from: a  reason: collision with root package name */
    private d f42732a;

    /* renamed from: b  reason: collision with root package name */
    private g f42733b;

    /* renamed from: c  reason: collision with root package name */
    private volatile boolean f42734c;

    /* renamed from: d  reason: collision with root package name */
    protected volatile q f42735d;

    /* access modifiers changed from: protected */
    /* JADX WARNING: Can't wrap try/catch for region: R(6:9|10|(1:12)(1:13)|14|15|16) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:14:0x0023 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(kotlin.reflect.jvm.internal.impl.protobuf.q r3) {
        /*
            r2 = this;
            kotlin.reflect.jvm.internal.impl.protobuf.q r0 = r2.f42735d
            if (r0 == 0) goto L_0x0005
            return
        L_0x0005:
            monitor-enter(r2)
            kotlin.reflect.jvm.internal.impl.protobuf.q r0 = r2.f42735d     // Catch:{ all -> 0x0025 }
            if (r0 == 0) goto L_0x000c
            monitor-exit(r2)     // Catch:{ all -> 0x0025 }
            return
        L_0x000c:
            kotlin.reflect.jvm.internal.impl.protobuf.d r0 = r2.f42732a     // Catch:{ IOException -> 0x0023 }
            if (r0 == 0) goto L_0x0021
            kotlin.reflect.jvm.internal.impl.protobuf.s r3 = r3.getParserForType()     // Catch:{ IOException -> 0x0023 }
            kotlin.reflect.jvm.internal.impl.protobuf.d r0 = r2.f42732a     // Catch:{ IOException -> 0x0023 }
            kotlin.reflect.jvm.internal.impl.protobuf.g r1 = r2.f42733b     // Catch:{ IOException -> 0x0023 }
            java.lang.Object r3 = r3.b(r0, r1)     // Catch:{ IOException -> 0x0023 }
            kotlin.reflect.jvm.internal.impl.protobuf.q r3 = (kotlin.reflect.jvm.internal.impl.protobuf.q) r3     // Catch:{ IOException -> 0x0023 }
            r2.f42735d = r3     // Catch:{ IOException -> 0x0023 }
            goto L_0x0023
        L_0x0021:
            r2.f42735d = r3     // Catch:{ IOException -> 0x0023 }
        L_0x0023:
            monitor-exit(r2)     // Catch:{ all -> 0x0025 }
            return
        L_0x0025:
            r3 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x0025 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.protobuf.m.a(kotlin.reflect.jvm.internal.impl.protobuf.q):void");
    }

    public int b() {
        if (this.f42734c) {
            return this.f42735d.getSerializedSize();
        }
        return this.f42732a.size();
    }

    public q c(q qVar) {
        a(qVar);
        return this.f42735d;
    }

    public q d(q qVar) {
        q qVar2 = this.f42735d;
        this.f42735d = qVar;
        this.f42732a = null;
        this.f42734c = true;
        return qVar2;
    }
}
