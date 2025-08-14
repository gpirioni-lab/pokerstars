package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.t1;
import androidx.datastore.preferences.protobuf.y;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

final class r extends q<y.d> {

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f5163a;

        /* JADX WARNING: Can't wrap try/catch for region: R(36:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|(3:35|36|38)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(38:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|38) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x006c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0078 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0084 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0090 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x009c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x00a8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x00b4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x00c0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x00cc */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                androidx.datastore.preferences.protobuf.t1$b[] r0 = androidx.datastore.preferences.protobuf.t1.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f5163a = r0
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.DOUBLE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f5163a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.FLOAT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f5163a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.INT64     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f5163a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.UINT64     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f5163a     // Catch:{ NoSuchFieldError -> 0x003e }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.INT32     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f5163a     // Catch:{ NoSuchFieldError -> 0x0049 }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.FIXED64     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f5163a     // Catch:{ NoSuchFieldError -> 0x0054 }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.FIXED32     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f5163a     // Catch:{ NoSuchFieldError -> 0x0060 }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.BOOL     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f5163a     // Catch:{ NoSuchFieldError -> 0x006c }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.UINT32     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = f5163a     // Catch:{ NoSuchFieldError -> 0x0078 }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.SFIXED32     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = f5163a     // Catch:{ NoSuchFieldError -> 0x0084 }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.SFIXED64     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r0 = f5163a     // Catch:{ NoSuchFieldError -> 0x0090 }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.SINT32     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                int[] r0 = f5163a     // Catch:{ NoSuchFieldError -> 0x009c }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.SINT64     // Catch:{ NoSuchFieldError -> 0x009c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                int[] r0 = f5163a     // Catch:{ NoSuchFieldError -> 0x00a8 }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.ENUM     // Catch:{ NoSuchFieldError -> 0x00a8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a8 }
                r2 = 14
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00a8 }
            L_0x00a8:
                int[] r0 = f5163a     // Catch:{ NoSuchFieldError -> 0x00b4 }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.BYTES     // Catch:{ NoSuchFieldError -> 0x00b4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b4 }
                r2 = 15
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00b4 }
            L_0x00b4:
                int[] r0 = f5163a     // Catch:{ NoSuchFieldError -> 0x00c0 }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.STRING     // Catch:{ NoSuchFieldError -> 0x00c0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c0 }
                r2 = 16
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00c0 }
            L_0x00c0:
                int[] r0 = f5163a     // Catch:{ NoSuchFieldError -> 0x00cc }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.GROUP     // Catch:{ NoSuchFieldError -> 0x00cc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00cc }
                r2 = 17
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00cc }
            L_0x00cc:
                int[] r0 = f5163a     // Catch:{ NoSuchFieldError -> 0x00d8 }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.MESSAGE     // Catch:{ NoSuchFieldError -> 0x00d8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00d8 }
                r2 = 18
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00d8 }
            L_0x00d8:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.r.a.<clinit>():void");
        }
    }

    r() {
    }

    /* access modifiers changed from: package-private */
    public int a(Map.Entry<?, ?> entry) {
        return ((y.d) entry.getKey()).getNumber();
    }

    /* access modifiers changed from: package-private */
    public Object b(p pVar, r0 r0Var, int i10) {
        return pVar.a(r0Var, i10);
    }

    /* access modifiers changed from: package-private */
    public u<y.d> c(Object obj) {
        return ((y.c) obj).extensions;
    }

    /* access modifiers changed from: package-private */
    public u<y.d> d(Object obj) {
        return ((y.c) obj).C();
    }

    /* access modifiers changed from: package-private */
    public boolean e(r0 r0Var) {
        return r0Var instanceof y.c;
    }

    /* access modifiers changed from: package-private */
    public void f(Object obj) {
        c(obj).t();
    }

    /* access modifiers changed from: package-private */
    public <UT, UB> UB g(f1 f1Var, Object obj, p pVar, u<y.d> uVar, UB ub2, n1<UT, UB> n1Var) throws IOException {
        Object i10;
        ArrayList arrayList;
        y.e eVar = (y.e) obj;
        int c10 = eVar.c();
        if (!eVar.f5242b.isRepeated() || !eVar.f5242b.isPacked()) {
            Object obj2 = null;
            if (eVar.a() != t1.b.ENUM) {
                switch (a.f5163a[eVar.a().ordinal()]) {
                    case 1:
                        obj2 = Double.valueOf(f1Var.readDouble());
                        break;
                    case 2:
                        obj2 = Float.valueOf(f1Var.readFloat());
                        break;
                    case 3:
                        obj2 = Long.valueOf(f1Var.readInt64());
                        break;
                    case 4:
                        obj2 = Long.valueOf(f1Var.readUInt64());
                        break;
                    case 5:
                        obj2 = Integer.valueOf(f1Var.readInt32());
                        break;
                    case 6:
                        obj2 = Long.valueOf(f1Var.readFixed64());
                        break;
                    case 7:
                        obj2 = Integer.valueOf(f1Var.readFixed32());
                        break;
                    case 8:
                        obj2 = Boolean.valueOf(f1Var.readBool());
                        break;
                    case 9:
                        obj2 = Integer.valueOf(f1Var.readUInt32());
                        break;
                    case 10:
                        obj2 = Integer.valueOf(f1Var.readSFixed32());
                        break;
                    case 11:
                        obj2 = Long.valueOf(f1Var.readSFixed64());
                        break;
                    case 12:
                        obj2 = Integer.valueOf(f1Var.readSInt32());
                        break;
                    case 13:
                        obj2 = Long.valueOf(f1Var.readSInt64());
                        break;
                    case 14:
                        throw new IllegalStateException("Shouldn't reach here.");
                    case 15:
                        obj2 = f1Var.readBytes();
                        break;
                    case 16:
                        obj2 = f1Var.readString();
                        break;
                    case 17:
                        obj2 = f1Var.e(eVar.b().getClass(), pVar);
                        break;
                    case 18:
                        obj2 = f1Var.d(eVar.b().getClass(), pVar);
                        break;
                }
            } else {
                int readInt32 = f1Var.readInt32();
                if (eVar.f5242b.c().findValueByNumber(readInt32) == null) {
                    return i1.L(c10, readInt32, ub2, n1Var);
                }
                obj2 = Integer.valueOf(readInt32);
            }
            if (eVar.d()) {
                uVar.a(eVar.f5242b, obj2);
            } else {
                int i11 = a.f5163a[eVar.a().ordinal()];
                if ((i11 == 17 || i11 == 18) && (i10 = uVar.i(eVar.f5242b)) != null) {
                    obj2 = a0.h(i10, obj2);
                }
                uVar.x(eVar.f5242b, obj2);
            }
        } else {
            switch (a.f5163a[eVar.a().ordinal()]) {
                case 1:
                    arrayList = new ArrayList();
                    f1Var.readDoubleList(arrayList);
                    break;
                case 2:
                    arrayList = new ArrayList();
                    f1Var.readFloatList(arrayList);
                    break;
                case 3:
                    arrayList = new ArrayList();
                    f1Var.readInt64List(arrayList);
                    break;
                case 4:
                    arrayList = new ArrayList();
                    f1Var.readUInt64List(arrayList);
                    break;
                case 5:
                    arrayList = new ArrayList();
                    f1Var.readInt32List(arrayList);
                    break;
                case 6:
                    arrayList = new ArrayList();
                    f1Var.readFixed64List(arrayList);
                    break;
                case 7:
                    arrayList = new ArrayList();
                    f1Var.readFixed32List(arrayList);
                    break;
                case 8:
                    arrayList = new ArrayList();
                    f1Var.readBoolList(arrayList);
                    break;
                case 9:
                    arrayList = new ArrayList();
                    f1Var.readUInt32List(arrayList);
                    break;
                case 10:
                    arrayList = new ArrayList();
                    f1Var.readSFixed32List(arrayList);
                    break;
                case 11:
                    arrayList = new ArrayList();
                    f1Var.readSFixed64List(arrayList);
                    break;
                case 12:
                    arrayList = new ArrayList();
                    f1Var.readSInt32List(arrayList);
                    break;
                case 13:
                    arrayList = new ArrayList();
                    f1Var.readSInt64List(arrayList);
                    break;
                case 14:
                    arrayList = new ArrayList();
                    f1Var.readEnumList(arrayList);
                    ub2 = i1.z(c10, arrayList, eVar.f5242b.c(), ub2, n1Var);
                    break;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + eVar.f5242b.getLiteType());
            }
            uVar.x(eVar.f5242b, arrayList);
        }
        return ub2;
    }

    /* access modifiers changed from: package-private */
    public void h(f1 f1Var, Object obj, p pVar, u<y.d> uVar) throws IOException {
        y.e eVar = (y.e) obj;
        uVar.x(eVar.f5242b, f1Var.d(eVar.b().getClass(), pVar));
    }

    /* access modifiers changed from: package-private */
    public void i(h hVar, Object obj, p pVar, u<y.d> uVar) throws IOException {
        y.e eVar = (y.e) obj;
        r0 buildPartial = eVar.b().newBuilderForType().buildPartial();
        e h10 = e.h(ByteBuffer.wrap(hVar.t()), true);
        c1.a().b(buildPartial, h10, pVar);
        uVar.x(eVar.f5242b, buildPartial);
        if (h10.getFieldNumber() != Integer.MAX_VALUE) {
            throw b0.a();
        }
    }

    /* access modifiers changed from: package-private */
    public void j(u1 u1Var, Map.Entry<?, ?> entry) throws IOException {
        y.d dVar = (y.d) entry.getKey();
        if (dVar.isRepeated()) {
            switch (a.f5163a[dVar.getLiteType().ordinal()]) {
                case 1:
                    i1.P(dVar.getNumber(), (List) entry.getValue(), u1Var, dVar.isPacked());
                    return;
                case 2:
                    i1.T(dVar.getNumber(), (List) entry.getValue(), u1Var, dVar.isPacked());
                    return;
                case 3:
                    i1.W(dVar.getNumber(), (List) entry.getValue(), u1Var, dVar.isPacked());
                    return;
                case 4:
                    i1.e0(dVar.getNumber(), (List) entry.getValue(), u1Var, dVar.isPacked());
                    return;
                case 5:
                    i1.V(dVar.getNumber(), (List) entry.getValue(), u1Var, dVar.isPacked());
                    return;
                case 6:
                    i1.S(dVar.getNumber(), (List) entry.getValue(), u1Var, dVar.isPacked());
                    return;
                case 7:
                    i1.R(dVar.getNumber(), (List) entry.getValue(), u1Var, dVar.isPacked());
                    return;
                case 8:
                    i1.N(dVar.getNumber(), (List) entry.getValue(), u1Var, dVar.isPacked());
                    return;
                case 9:
                    i1.d0(dVar.getNumber(), (List) entry.getValue(), u1Var, dVar.isPacked());
                    return;
                case 10:
                    i1.Y(dVar.getNumber(), (List) entry.getValue(), u1Var, dVar.isPacked());
                    return;
                case 11:
                    i1.Z(dVar.getNumber(), (List) entry.getValue(), u1Var, dVar.isPacked());
                    return;
                case 12:
                    i1.a0(dVar.getNumber(), (List) entry.getValue(), u1Var, dVar.isPacked());
                    return;
                case 13:
                    i1.b0(dVar.getNumber(), (List) entry.getValue(), u1Var, dVar.isPacked());
                    return;
                case 14:
                    i1.V(dVar.getNumber(), (List) entry.getValue(), u1Var, dVar.isPacked());
                    return;
                case 15:
                    i1.O(dVar.getNumber(), (List) entry.getValue(), u1Var);
                    return;
                case 16:
                    i1.c0(dVar.getNumber(), (List) entry.getValue(), u1Var);
                    return;
                case 17:
                    List list = (List) entry.getValue();
                    if (list != null && !list.isEmpty()) {
                        i1.U(dVar.getNumber(), (List) entry.getValue(), u1Var, c1.a().d(list.get(0).getClass()));
                        return;
                    }
                    return;
                case 18:
                    List list2 = (List) entry.getValue();
                    if (list2 != null && !list2.isEmpty()) {
                        i1.X(dVar.getNumber(), (List) entry.getValue(), u1Var, c1.a().d(list2.get(0).getClass()));
                        return;
                    }
                    return;
                default:
                    return;
            }
        } else {
            switch (a.f5163a[dVar.getLiteType().ordinal()]) {
                case 1:
                    u1Var.writeDouble(dVar.getNumber(), ((Double) entry.getValue()).doubleValue());
                    return;
                case 2:
                    u1Var.writeFloat(dVar.getNumber(), ((Float) entry.getValue()).floatValue());
                    return;
                case 3:
                    u1Var.writeInt64(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    return;
                case 4:
                    u1Var.writeUInt64(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    return;
                case 5:
                    u1Var.writeInt32(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    return;
                case 6:
                    u1Var.writeFixed64(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    return;
                case 7:
                    u1Var.writeFixed32(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    return;
                case 8:
                    u1Var.writeBool(dVar.getNumber(), ((Boolean) entry.getValue()).booleanValue());
                    return;
                case 9:
                    u1Var.writeUInt32(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    return;
                case 10:
                    u1Var.writeSFixed32(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    return;
                case 11:
                    u1Var.writeSFixed64(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    return;
                case 12:
                    u1Var.writeSInt32(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    return;
                case 13:
                    u1Var.writeSInt64(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    return;
                case 14:
                    u1Var.writeInt32(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    return;
                case 15:
                    u1Var.b(dVar.getNumber(), (h) entry.getValue());
                    return;
                case 16:
                    u1Var.writeString(dVar.getNumber(), (String) entry.getValue());
                    return;
                case 17:
                    u1Var.e(dVar.getNumber(), entry.getValue(), c1.a().d(entry.getValue().getClass()));
                    return;
                case 18:
                    u1Var.c(dVar.getNumber(), entry.getValue(), c1.a().d(entry.getValue().getClass()));
                    return;
                default:
                    return;
            }
        }
    }
}
