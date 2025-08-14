package e5;

import b5.d;
import b5.g;
import b5.i;
import b5.l;
import b5.s;
import f5.f;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u0002H\u0002J\f\u0010\u0006\u001a\u00020\u0004*\u00020\u0002H\u0002J\u0014\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003*\u00020\u0002H\u0002J\u0014\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003*\u00020\u0002H\u0002J\f\u0010\n\u001a\u00020\b*\u00020\u0002H\u0002J4\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\"\b\b\u0000\u0010\f*\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¨\u0006\u0016"}, d2 = {"Le5/a;", "", "Lf5/f;", "", "Lb5/l;", "e", "b", "f", "Lb5/l$a;", "d", "c", "Lb5/s$a;", "D", "jsonReader", "Lb5/s;", "operation", "Lb5/i;", "customScalarAdapters", "Lb5/g;", "a", "<init>", "()V", "apollo-api"}, k = 1, mv = {1, 5, 1})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f11115a = new a();

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    /* renamed from: e5.a$a  reason: collision with other inner class name */
    public /* synthetic */ class C0141a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f11116a;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        static {
            /*
                f5.f$a[] r0 = f5.f.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f5.f$a r1 = f5.f.a.NUMBER     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                f5.f$a r1 = f5.f.a.LONG     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                f11116a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: e5.a.C0141a.<clinit>():void");
        }
    }

    private a() {
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final b5.l b(f5.f r10) {
        /*
            r9 = this;
            r10.f()
            java.lang.String r0 = ""
            r1 = 0
            r3 = r0
            r4 = r1
            r5 = r4
            r6 = r5
            r7 = r6
        L_0x000b:
            boolean r2 = r10.hasNext()
            if (r2 == 0) goto L_0x0071
            java.lang.String r2 = r10.nextName()
            int r8 = r2.hashCode()
            switch(r8) {
                case -1809421292: goto L_0x004b;
                case -1197189282: goto L_0x003d;
                case 3433509: goto L_0x002f;
                case 954925063: goto L_0x001d;
                default: goto L_0x001c;
            }
        L_0x001c:
            goto L_0x0062
        L_0x001d:
            java.lang.String r8 = "message"
            boolean r8 = r2.equals(r8)
            if (r8 == 0) goto L_0x0062
            java.lang.String r2 = r10.nextString()
            if (r2 != 0) goto L_0x002d
            r3 = r0
            goto L_0x000b
        L_0x002d:
            r3 = r2
            goto L_0x000b
        L_0x002f:
            java.lang.String r8 = "path"
            boolean r8 = r2.equals(r8)
            if (r8 != 0) goto L_0x0038
            goto L_0x0062
        L_0x0038:
            java.util.List r5 = r9.f(r10)
            goto L_0x000b
        L_0x003d:
            java.lang.String r8 = "locations"
            boolean r8 = r2.equals(r8)
            if (r8 != 0) goto L_0x0046
            goto L_0x0062
        L_0x0046:
            java.util.List r4 = r9.d(r10)
            goto L_0x000b
        L_0x004b:
            java.lang.String r8 = "extensions"
            boolean r8 = r2.equals(r8)
            if (r8 != 0) goto L_0x0054
            goto L_0x0062
        L_0x0054:
            java.lang.Object r2 = f5.a.d(r10)
            boolean r6 = r2 instanceof java.util.Map
            if (r6 == 0) goto L_0x0060
            java.util.Map r2 = (java.util.Map) r2
            r6 = r2
            goto L_0x000b
        L_0x0060:
            r6 = r1
            goto L_0x000b
        L_0x0062:
            if (r7 != 0) goto L_0x0069
            java.util.LinkedHashMap r7 = new java.util.LinkedHashMap
            r7.<init>()
        L_0x0069:
            java.lang.Object r8 = f5.a.d(r10)
            r7.put(r2, r8)
            goto L_0x000b
        L_0x0071:
            r10.j()
            b5.l r10 = new b5.l
            r2 = r10
            r2.<init>(r3, r4, r5, r6, r7)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: e5.a.b(f5.f):b5.l");
    }

    private final l.a c(f fVar) {
        fVar.f();
        int i10 = -1;
        int i11 = -1;
        while (fVar.hasNext()) {
            String nextName = fVar.nextName();
            if (Intrinsics.a(nextName, "line")) {
                i10 = fVar.nextInt();
            } else if (Intrinsics.a(nextName, "column")) {
                i11 = fVar.nextInt();
            } else {
                fVar.skipValue();
            }
        }
        fVar.j();
        return new l.a(i10, i11);
    }

    private final List<l.a> d(f fVar) {
        if (fVar.peek() == f.a.NULL) {
            return (List) fVar.C0();
        }
        ArrayList arrayList = new ArrayList();
        fVar.i();
        while (fVar.hasNext()) {
            arrayList.add(c(fVar));
        }
        fVar.h();
        return arrayList;
    }

    private final List<l> e(f fVar) {
        if (fVar.peek() == f.a.NULL) {
            fVar.C0();
            return r.j();
        }
        fVar.i();
        ArrayList arrayList = new ArrayList();
        while (fVar.hasNext()) {
            arrayList.add(b(fVar));
        }
        fVar.h();
        return arrayList;
    }

    private final List<Object> f(f fVar) {
        if (fVar.peek() == f.a.NULL) {
            return (List) fVar.C0();
        }
        ArrayList arrayList = new ArrayList();
        fVar.i();
        while (fVar.hasNext()) {
            int i10 = C0141a.f11116a[fVar.peek().ordinal()];
            if (i10 == 1 || i10 == 2) {
                arrayList.add(Integer.valueOf(fVar.nextInt()));
            } else {
                arrayList.add(fVar.nextString());
            }
        }
        fVar.h();
        return arrayList;
    }

    @NotNull
    public final <D extends s.a> g<D> a(@NotNull f fVar, @NotNull s<D> sVar, @NotNull i iVar) {
        g<D> gVar;
        Throwable th2 = null;
        try {
            fVar.f();
            s.a aVar = null;
            List<l> list = null;
            Map map = null;
            while (fVar.hasNext()) {
                String nextName = fVar.nextName();
                int hashCode = nextName.hashCode();
                if (hashCode != -1809421292) {
                    if (hashCode != -1294635157) {
                        if (hashCode == 3076010) {
                            if (nextName.equals("data")) {
                                aVar = (s.a) d.b(sVar.b()).a(fVar, iVar);
                            }
                        }
                    } else if (nextName.equals("errors")) {
                        list = f11115a.e(fVar);
                    }
                } else if (nextName.equals("extensions")) {
                    Object d10 = f5.a.d(fVar);
                    if (d10 instanceof Map) {
                        map = (Map) d10;
                    } else {
                        map = null;
                    }
                }
                fVar.skipValue();
            }
            fVar.j();
            gVar = new g.a(sVar, UUID.randomUUID(), aVar).c(list).d(map).b();
        } catch (Throwable th3) {
            th2 = th3;
            gVar = null;
        }
        try {
            fVar.close();
        } catch (Throwable th4) {
            if (th2 == null) {
                th2 = th4;
            } else {
                f.a(th2, th4);
            }
        }
        if (th2 == null) {
            return gVar;
        }
        throw th2;
    }
}
