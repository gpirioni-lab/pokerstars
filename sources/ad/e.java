package ad;

import com.nimbusds.jose.shaded.gson.u;
import com.nimbusds.jose.shaded.gson.v;
import dd.a;
import yc.b;
import zc.c;

public final class e implements v {

    /* renamed from: a  reason: collision with root package name */
    private final c f19063a;

    public e(c cVar) {
        this.f19063a = cVar;
    }

    public <T> u<T> a(com.nimbusds.jose.shaded.gson.e eVar, a<T> aVar) {
        b bVar = (b) aVar.c().getAnnotation(b.class);
        if (bVar == null) {
            return null;
        }
        return b(this.f19063a, eVar, aVar, bVar);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v14, resolved type: com.nimbusds.jose.shaded.gson.u<?>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v15, resolved type: com.nimbusds.jose.shaded.gson.u} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v6, resolved type: ad.l} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v16, resolved type: ad.l} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v17, resolved type: ad.l} */
    /* JADX WARNING: type inference failed for: r8v3, types: [com.nimbusds.jose.shaded.gson.u, com.nimbusds.jose.shaded.gson.u<?>] */
    /* access modifiers changed from: package-private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.nimbusds.jose.shaded.gson.u<?> b(zc.c r8, com.nimbusds.jose.shaded.gson.e r9, dd.a<?> r10, yc.b r11) {
        /*
            r7 = this;
            java.lang.Class r0 = r11.value()
            dd.a r0 = dd.a.a(r0)
            zc.h r8 = r8.b(r0)
            java.lang.Object r8 = r8.construct()
            boolean r6 = r11.nullSafe()
            boolean r11 = r8 instanceof com.nimbusds.jose.shaded.gson.u
            if (r11 == 0) goto L_0x001b
            com.nimbusds.jose.shaded.gson.u r8 = (com.nimbusds.jose.shaded.gson.u) r8
            goto L_0x007b
        L_0x001b:
            boolean r11 = r8 instanceof com.nimbusds.jose.shaded.gson.v
            if (r11 == 0) goto L_0x0026
            com.nimbusds.jose.shaded.gson.v r8 = (com.nimbusds.jose.shaded.gson.v) r8
            com.nimbusds.jose.shaded.gson.u r8 = r8.a(r9, r10)
            goto L_0x007b
        L_0x0026:
            boolean r11 = r8 instanceof com.nimbusds.jose.shaded.gson.p
            if (r11 != 0) goto L_0x005f
            boolean r0 = r8 instanceof com.nimbusds.jose.shaded.gson.h
            if (r0 == 0) goto L_0x002f
            goto L_0x005f
        L_0x002f:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r0 = "Invalid attempt to bind an instance of "
            r11.append(r0)
            java.lang.Class r8 = r8.getClass()
            java.lang.String r8 = r8.getName()
            r11.append(r8)
            java.lang.String r8 = " as a @JsonAdapter for "
            r11.append(r8)
            java.lang.String r8 = r10.toString()
            r11.append(r8)
            java.lang.String r8 = ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer."
            r11.append(r8)
            java.lang.String r8 = r11.toString()
            r9.<init>(r8)
            throw r9
        L_0x005f:
            r0 = 0
            if (r11 == 0) goto L_0x0067
            r11 = r8
            com.nimbusds.jose.shaded.gson.p r11 = (com.nimbusds.jose.shaded.gson.p) r11
            r1 = r11
            goto L_0x0068
        L_0x0067:
            r1 = r0
        L_0x0068:
            boolean r11 = r8 instanceof com.nimbusds.jose.shaded.gson.h
            if (r11 == 0) goto L_0x0070
            com.nimbusds.jose.shaded.gson.h r8 = (com.nimbusds.jose.shaded.gson.h) r8
            r2 = r8
            goto L_0x0071
        L_0x0070:
            r2 = r0
        L_0x0071:
            ad.l r8 = new ad.l
            r5 = 0
            r0 = r8
            r3 = r9
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r6 = 0
        L_0x007b:
            if (r8 == 0) goto L_0x0083
            if (r6 == 0) goto L_0x0083
            com.nimbusds.jose.shaded.gson.u r8 = r8.a()
        L_0x0083:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ad.e.b(zc.c, com.nimbusds.jose.shaded.gson.e, dd.a, yc.b):com.nimbusds.jose.shaded.gson.u");
    }
}
