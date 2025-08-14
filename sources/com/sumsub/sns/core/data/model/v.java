package com.sumsub.sns.core.data.model;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b\r\b\b\u0018\u0000 \u00102\u00020\u0001:\u0001\nB1\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\t\u0012\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R#\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR.\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010\u000b\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0010\u0010\r¨\u0006\u0016"}, d2 = {"Lcom/sumsub/sns/core/data/model/v;", "", "", "toString", "", "hashCode", "other", "", "equals", "", "a", "Ljava/util/Map;", "e", "()Ljava/util/Map;", "values", "b", "c", "getFields$annotations", "()V", "fields", "<init>", "(Ljava/util/Map;Ljava/util/Map;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class v {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f34127c = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, String> f34128a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, String> f34129b;

    @Metadata(bv = {}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u001c\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0002H\u0002J*\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00022\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0002¨\u0006\u000b"}, d2 = {"Lcom/sumsub/sns/core/data/model/v$a;", "", "", "", "map", "Lcom/sumsub/sns/core/data/model/v;", "a", "sdkDict", "b", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARNING: type inference failed for: r3v4, types: [kotlin.Pair] */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:43:0x00bd  */
        /* JADX WARNING: Removed duplicated region for block: B:57:0x008e A[SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private final com.sumsub.sns.core.data.model.v a(java.util.Map<java.lang.String, ? extends java.lang.Object> r7) {
            /*
                r6 = this;
                java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
                r0.<init>()
                java.util.Set r1 = r7.entrySet()
                java.util.Iterator r1 = r1.iterator()
            L_0x000d:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L_0x002d
                java.lang.Object r2 = r1.next()
                java.util.Map$Entry r2 = (java.util.Map.Entry) r2
                java.lang.Object r3 = r2.getValue()
                boolean r3 = r3 instanceof java.lang.String
                if (r3 == 0) goto L_0x000d
                java.lang.Object r3 = r2.getKey()
                java.lang.Object r2 = r2.getValue()
                r0.put(r3, r2)
                goto L_0x000d
            L_0x002d:
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                java.util.Set r0 = r0.entrySet()
                java.util.Iterator r0 = r0.iterator()
            L_0x003a:
                boolean r2 = r0.hasNext()
                r3 = 0
                if (r2 == 0) goto L_0x006d
                java.lang.Object r2 = r0.next()
                java.util.Map$Entry r2 = (java.util.Map.Entry) r2
                java.lang.Object r4 = r2.getKey()
                boolean r5 = r4 instanceof java.lang.String
                if (r5 != 0) goto L_0x0050
                r4 = r3
            L_0x0050:
                java.lang.String r4 = (java.lang.String) r4
                if (r4 != 0) goto L_0x0055
                goto L_0x0067
            L_0x0055:
                java.lang.Object r2 = r2.getValue()
                boolean r5 = r2 instanceof java.lang.String
                if (r5 != 0) goto L_0x005e
                r2 = r3
            L_0x005e:
                java.lang.String r2 = (java.lang.String) r2
                if (r2 != 0) goto L_0x0063
                goto L_0x0067
            L_0x0063:
                kotlin.Pair r3 = sk.y.a(r4, r2)
            L_0x0067:
                if (r3 == 0) goto L_0x003a
                r1.add(r3)
                goto L_0x003a
            L_0x006d:
                java.util.Map r0 = kotlin.collections.n0.t(r1)
                java.lang.String r1 = "fields"
                java.lang.Object r7 = r7.get(r1)
                boolean r1 = r7 instanceof java.util.Map
                if (r1 == 0) goto L_0x007e
                java.util.Map r7 = (java.util.Map) r7
                goto L_0x007f
            L_0x007e:
                r7 = r3
            L_0x007f:
                if (r7 == 0) goto L_0x00c5
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                java.util.Set r7 = r7.entrySet()
                java.util.Iterator r7 = r7.iterator()
            L_0x008e:
                boolean r2 = r7.hasNext()
                if (r2 == 0) goto L_0x00c1
                java.lang.Object r2 = r7.next()
                java.util.Map$Entry r2 = (java.util.Map.Entry) r2
                java.lang.Object r4 = r2.getKey()
                boolean r5 = r4 instanceof java.lang.String
                if (r5 != 0) goto L_0x00a3
                r4 = r3
            L_0x00a3:
                java.lang.String r4 = (java.lang.String) r4
                if (r4 != 0) goto L_0x00a8
                goto L_0x00b5
            L_0x00a8:
                java.lang.Object r2 = r2.getValue()
                boolean r5 = r2 instanceof java.lang.String
                if (r5 != 0) goto L_0x00b1
                r2 = r3
            L_0x00b1:
                java.lang.String r2 = (java.lang.String) r2
                if (r2 != 0) goto L_0x00b7
            L_0x00b5:
                r2 = r3
                goto L_0x00bb
            L_0x00b7:
                kotlin.Pair r2 = sk.y.a(r4, r2)
            L_0x00bb:
                if (r2 == 0) goto L_0x008e
                r1.add(r2)
                goto L_0x008e
            L_0x00c1:
                java.util.Map r3 = kotlin.collections.n0.t(r1)
            L_0x00c5:
                com.sumsub.sns.core.data.model.v r7 = new com.sumsub.sns.core.data.model.v
                r7.<init>(r0, r3)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.v.a.a(java.util.Map):com.sumsub.sns.core.data.model.v");
        }

        /* JADX WARNING: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:24:0x004f  */
        /* JADX WARNING: Removed duplicated region for block: B:31:0x0065  */
        /* JADX WARNING: Removed duplicated region for block: B:32:0x0068  */
        /* JADX WARNING: Removed duplicated region for block: B:34:0x006b  */
        /* JADX WARNING: Removed duplicated region for block: B:49:0x00a5  */
        /* JADX WARNING: Removed duplicated region for block: B:75:0x0116  */
        /* JADX WARNING: Removed duplicated region for block: B:81:0x012e  */
        /* JADX WARNING: Removed duplicated region for block: B:85:0x0022 A[SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:89:0x0078 A[SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:93:0x00bc A[SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:97:0x00e9 A[SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.util.Map<java.lang.String, com.sumsub.sns.core.data.model.v> b(java.util.Map<java.lang.Object, ? extends java.lang.Object> r9) {
            /*
                r8 = this;
                r0 = 0
                if (r9 == 0) goto L_0x000a
                java.lang.String r1 = "ekyc"
                java.lang.Object r9 = r9.get(r1)
                goto L_0x000b
            L_0x000a:
                r9 = r0
            L_0x000b:
                boolean r1 = r9 instanceof java.util.Map
                if (r1 == 0) goto L_0x0012
                java.util.Map r9 = (java.util.Map) r9
                goto L_0x0013
            L_0x0012:
                r9 = r0
            L_0x0013:
                if (r9 == 0) goto L_0x0060
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                java.util.Set r9 = r9.entrySet()
                java.util.Iterator r9 = r9.iterator()
            L_0x0022:
                boolean r2 = r9.hasNext()
                if (r2 == 0) goto L_0x0053
                java.lang.Object r2 = r9.next()
                java.util.Map$Entry r2 = (java.util.Map.Entry) r2
                java.lang.Object r3 = r2.getKey()
                boolean r4 = r3 instanceof java.lang.String
                if (r4 != 0) goto L_0x0037
                r3 = r0
            L_0x0037:
                java.lang.String r3 = (java.lang.String) r3
                if (r3 != 0) goto L_0x003c
                goto L_0x0047
            L_0x003c:
                java.lang.Object r2 = r2.getValue()
                boolean r4 = r2 instanceof java.lang.Object
                if (r4 != 0) goto L_0x0045
                r2 = r0
            L_0x0045:
                if (r2 != 0) goto L_0x0049
            L_0x0047:
                r2 = r0
                goto L_0x004d
            L_0x0049:
                kotlin.Pair r2 = sk.y.a(r3, r2)
            L_0x004d:
                if (r2 == 0) goto L_0x0022
                r1.add(r2)
                goto L_0x0022
            L_0x0053:
                java.util.Map r9 = kotlin.collections.n0.t(r1)
                if (r9 == 0) goto L_0x0060
                java.lang.String r1 = "sources"
                java.lang.Object r9 = r9.get(r1)
                goto L_0x0061
            L_0x0060:
                r9 = r0
            L_0x0061:
                boolean r1 = r9 instanceof java.util.Map
                if (r1 == 0) goto L_0x0068
                java.util.Map r9 = (java.util.Map) r9
                goto L_0x0069
            L_0x0068:
                r9 = r0
            L_0x0069:
                if (r9 == 0) goto L_0x0136
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                java.util.Set r9 = r9.entrySet()
                java.util.Iterator r9 = r9.iterator()
            L_0x0078:
                boolean r2 = r9.hasNext()
                if (r2 == 0) goto L_0x00a9
                java.lang.Object r2 = r9.next()
                java.util.Map$Entry r2 = (java.util.Map.Entry) r2
                java.lang.Object r3 = r2.getKey()
                boolean r4 = r3 instanceof java.lang.String
                if (r4 != 0) goto L_0x008d
                r3 = r0
            L_0x008d:
                java.lang.String r3 = (java.lang.String) r3
                if (r3 != 0) goto L_0x0092
                goto L_0x009d
            L_0x0092:
                java.lang.Object r2 = r2.getValue()
                boolean r4 = r2 instanceof java.lang.Object
                if (r4 != 0) goto L_0x009b
                r2 = r0
            L_0x009b:
                if (r2 != 0) goto L_0x009f
            L_0x009d:
                r2 = r0
                goto L_0x00a3
            L_0x009f:
                kotlin.Pair r2 = sk.y.a(r3, r2)
            L_0x00a3:
                if (r2 == 0) goto L_0x0078
                r1.add(r2)
                goto L_0x0078
            L_0x00a9:
                java.util.Map r9 = kotlin.collections.n0.t(r1)
                if (r9 == 0) goto L_0x0136
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                java.util.Set r9 = r9.entrySet()
                java.util.Iterator r9 = r9.iterator()
            L_0x00bc:
                boolean r2 = r9.hasNext()
                if (r2 == 0) goto L_0x0132
                java.lang.Object r2 = r9.next()
                java.util.Map$Entry r2 = (java.util.Map.Entry) r2
                java.lang.Object r3 = r2.getKey()
                java.lang.String r3 = (java.lang.String) r3
                java.lang.Object r2 = r2.getValue()
                boolean r4 = r2 instanceof java.util.Map
                if (r4 == 0) goto L_0x00d9
                java.util.Map r2 = (java.util.Map) r2
                goto L_0x00da
            L_0x00d9:
                r2 = r0
            L_0x00da:
                if (r2 == 0) goto L_0x012b
                java.util.ArrayList r4 = new java.util.ArrayList
                r4.<init>()
                java.util.Set r2 = r2.entrySet()
                java.util.Iterator r2 = r2.iterator()
            L_0x00e9:
                boolean r5 = r2.hasNext()
                if (r5 == 0) goto L_0x011a
                java.lang.Object r5 = r2.next()
                java.util.Map$Entry r5 = (java.util.Map.Entry) r5
                java.lang.Object r6 = r5.getKey()
                boolean r7 = r6 instanceof java.lang.String
                if (r7 != 0) goto L_0x00fe
                r6 = r0
            L_0x00fe:
                java.lang.String r6 = (java.lang.String) r6
                if (r6 != 0) goto L_0x0103
                goto L_0x010e
            L_0x0103:
                java.lang.Object r5 = r5.getValue()
                boolean r7 = r5 instanceof java.lang.Object
                if (r7 != 0) goto L_0x010c
                r5 = r0
            L_0x010c:
                if (r5 != 0) goto L_0x0110
            L_0x010e:
                r5 = r0
                goto L_0x0114
            L_0x0110:
                kotlin.Pair r5 = sk.y.a(r6, r5)
            L_0x0114:
                if (r5 == 0) goto L_0x00e9
                r4.add(r5)
                goto L_0x00e9
            L_0x011a:
                java.util.Map r2 = kotlin.collections.n0.t(r4)
                if (r2 == 0) goto L_0x012b
                com.sumsub.sns.core.data.model.v$a r4 = com.sumsub.sns.core.data.model.v.f34127c
                com.sumsub.sns.core.data.model.v r2 = r4.a(r2)
                kotlin.Pair r2 = sk.y.a(r3, r2)
                goto L_0x012c
            L_0x012b:
                r2 = r0
            L_0x012c:
                if (r2 == 0) goto L_0x00bc
                r1.add(r2)
                goto L_0x00bc
            L_0x0132:
                java.util.Map r0 = kotlin.collections.n0.t(r1)
            L_0x0136:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.v.a.b(java.util.Map):java.util.Map");
        }
    }

    public v(@NotNull Map<String, String> map, Map<String, String> map2) {
        this.f34128a = map;
        this.f34129b = map2;
    }

    public final Map<String, String> c() {
        return this.f34129b;
    }

    @NotNull
    public final Map<String, String> e() {
        return this.f34128a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return Intrinsics.a(this.f34128a, vVar.f34128a) && Intrinsics.a(this.f34129b, vVar.f34129b);
    }

    public int hashCode() {
        int hashCode = this.f34128a.hashCode() * 31;
        Map<String, String> map = this.f34129b;
        return hashCode + (map == null ? 0 : map.hashCode());
    }

    @NotNull
    public String toString() {
        return "SdkDictEkyc(values=" + this.f34128a + ", fields=" + this.f34129b + ')';
    }
}
