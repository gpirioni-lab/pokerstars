package me;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class a {
    @SerializedName("uuid")

    /* renamed from: a  reason: collision with root package name */
    private String f27109a;
    @SerializedName("catId")

    /* renamed from: b  reason: collision with root package name */
    private String f27110b;
    @SerializedName("fractionalWidth")

    /* renamed from: c  reason: collision with root package name */
    private String f27111c;
    @SerializedName("fractionalHeight")

    /* renamed from: d  reason: collision with root package name */
    private String f27112d;
    @SerializedName("visibility")

    /* renamed from: e  reason: collision with root package name */
    private JsonElement f27113e;
    @SerializedName("style")

    /* renamed from: f  reason: collision with root package name */
    private String f27114f;
    @SerializedName("mosaicRules")

    /* renamed from: g  reason: collision with root package name */
    private JsonArray f27115g;
    @SerializedName("aspectRatio")

    /* renamed from: h  reason: collision with root package name */
    private String f27116h;
    @SerializedName("some")

    /* renamed from: i  reason: collision with root package name */
    private String f27117i;
    @SerializedName("iOS")

    /* renamed from: j  reason: collision with root package name */
    private String f27118j;
    @SerializedName("properties")

    /* renamed from: k  reason: collision with root package name */
    private String f27119k;
    @SerializedName("actionItems")

    /* renamed from: l  reason: collision with root package name */
    private ArrayList<c> f27120l;
    @SerializedName("lbl")

    /* renamed from: m  reason: collision with root package name */
    private String f27121m;
    @SerializedName("widgets")

    /* renamed from: n  reason: collision with root package name */
    private ArrayList<a> f27122n;
    @SerializedName("data")

    /* renamed from: o  reason: collision with root package name */
    private C0393a f27123o;
    @SerializedName("detail")

    /* renamed from: p  reason: collision with root package name */
    private b f27124p;
    @SerializedName("footerSublicense")

    /* renamed from: q  reason: collision with root package name */
    private String f27125q;

    public a() {
        this((String) null, (String) null, (String) null, (String) null, (JsonElement) null, (String) null, (JsonArray) null, (String) null, (String) null, (String) null, (String) null, (ArrayList) null, (String) null, (ArrayList) null, (C0393a) null, (b) null, (String) null, 131071, (DefaultConstructorMarker) null);
    }

    public a(String str, String str2, String str3, String str4, JsonElement jsonElement, String str5, JsonArray jsonArray, String str6, String str7, String str8, String str9, ArrayList<c> arrayList, String str10, ArrayList<a> arrayList2, C0393a aVar, b bVar, String str11) {
        this.f27109a = str;
        this.f27110b = str2;
        this.f27111c = str3;
        this.f27112d = str4;
        this.f27113e = jsonElement;
        this.f27114f = str5;
        this.f27115g = jsonArray;
        this.f27116h = str6;
        this.f27117i = str7;
        this.f27118j = str8;
        this.f27119k = str9;
        this.f27120l = arrayList;
        this.f27121m = str10;
        this.f27122n = arrayList2;
        this.f27123o = aVar;
        this.f27124p = bVar;
        this.f27125q = str11;
    }

    public final ArrayList<c> a() {
        return this.f27120l;
    }

    public final String b() {
        return this.f27116h;
    }

    public final String c() {
        return this.f27110b;
    }

    public final C0393a d() {
        return this.f27123o;
    }

    public final b e() {
        return this.f27124p;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.a(this.f27109a, aVar.f27109a) && Intrinsics.a(this.f27110b, aVar.f27110b) && Intrinsics.a(this.f27111c, aVar.f27111c) && Intrinsics.a(this.f27112d, aVar.f27112d) && Intrinsics.a(this.f27113e, aVar.f27113e) && Intrinsics.a(this.f27114f, aVar.f27114f) && Intrinsics.a(this.f27115g, aVar.f27115g) && Intrinsics.a(this.f27116h, aVar.f27116h) && Intrinsics.a(this.f27117i, aVar.f27117i) && Intrinsics.a(this.f27118j, aVar.f27118j) && Intrinsics.a(this.f27119k, aVar.f27119k) && Intrinsics.a(this.f27120l, aVar.f27120l) && Intrinsics.a(this.f27121m, aVar.f27121m) && Intrinsics.a(this.f27122n, aVar.f27122n) && Intrinsics.a(this.f27123o, aVar.f27123o) && Intrinsics.a(this.f27124p, aVar.f27124p) && Intrinsics.a(this.f27125q, aVar.f27125q);
    }

    public final String f() {
        return this.f27112d;
    }

    public final String g() {
        return this.f27111c;
    }

    public final String h() {
        return this.f27121m;
    }

    public int hashCode() {
        String str = this.f27109a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f27110b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f27111c;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f27112d;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        JsonElement jsonElement = this.f27113e;
        int hashCode5 = (hashCode4 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
        String str5 = this.f27114f;
        int hashCode6 = (hashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        JsonArray jsonArray = this.f27115g;
        int hashCode7 = (hashCode6 + (jsonArray == null ? 0 : jsonArray.hashCode())) * 31;
        String str6 = this.f27116h;
        int hashCode8 = (hashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f27117i;
        int hashCode9 = (hashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f27118j;
        int hashCode10 = (hashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.f27119k;
        int hashCode11 = (hashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        ArrayList<c> arrayList = this.f27120l;
        int hashCode12 = (hashCode11 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        String str10 = this.f27121m;
        int hashCode13 = (hashCode12 + (str10 == null ? 0 : str10.hashCode())) * 31;
        ArrayList<a> arrayList2 = this.f27122n;
        int hashCode14 = (hashCode13 + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31;
        C0393a aVar = this.f27123o;
        int hashCode15 = (hashCode14 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        b bVar = this.f27124p;
        int hashCode16 = (hashCode15 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        String str11 = this.f27125q;
        if (str11 != null) {
            i10 = str11.hashCode();
        }
        return hashCode16 + i10;
    }

    public final JsonArray i() {
        return this.f27115g;
    }

    public final String j() {
        return this.f27114f;
    }

    public final String k() {
        return this.f27109a;
    }

    public final JsonElement l() {
        return this.f27113e;
    }

    public final ArrayList<a> m() {
        return this.f27122n;
    }

    @NotNull
    public String toString() {
        String str = this.f27109a;
        String str2 = this.f27110b;
        String str3 = this.f27111c;
        String str4 = this.f27112d;
        JsonElement jsonElement = this.f27113e;
        String str5 = this.f27114f;
        JsonArray jsonArray = this.f27115g;
        String str6 = this.f27116h;
        String str7 = this.f27117i;
        String str8 = this.f27118j;
        String str9 = this.f27119k;
        ArrayList<c> arrayList = this.f27120l;
        String str10 = this.f27121m;
        ArrayList<a> arrayList2 = this.f27122n;
        C0393a aVar = this.f27123o;
        b bVar = this.f27124p;
        String str11 = this.f27125q;
        return "WidgetModel(uuid=" + str + ", catId=" + str2 + ", fractionalWidth=" + str3 + ", fractionalHeight=" + str4 + ", visibility=" + jsonElement + ", style=" + str5 + ", mosaicRules=" + jsonArray + ", aspectRatio=" + str6 + ", some=" + str7 + ", iOS=" + str8 + ", properties=" + str9 + ", actionItems=" + arrayList + ", lbl=" + str10 + ", widgets=" + arrayList2 + ", data=" + aVar + ", detail=" + bVar + ", footerSublicense=" + str11 + ")";
    }

    /* renamed from: me.a$a  reason: collision with other inner class name */
    public static final class C0393a {
        @SerializedName("zone")

        /* renamed from: a  reason: collision with root package name */
        private String f27126a;
        @SerializedName("topCell")

        /* renamed from: b  reason: collision with root package name */
        private Boolean f27127b;

        public C0393a() {
            this((String) null, (Boolean) null, 3, (DefaultConstructorMarker) null);
        }

        public C0393a(String str, Boolean bool) {
            this.f27126a = str;
            this.f27127b = bool;
        }

        public final Boolean a() {
            return this.f27127b;
        }

        public final String b() {
            return this.f27126a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0393a)) {
                return false;
            }
            C0393a aVar = (C0393a) obj;
            return Intrinsics.a(this.f27126a, aVar.f27126a) && Intrinsics.a(this.f27127b, aVar.f27127b);
        }

        public int hashCode() {
            String str = this.f27126a;
            int i10 = 0;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            Boolean bool = this.f27127b;
            if (bool != null) {
                i10 = bool.hashCode();
            }
            return hashCode + i10;
        }

        @NotNull
        public String toString() {
            String str = this.f27126a;
            Boolean bool = this.f27127b;
            return "Data(zone=" + str + ", topCell=" + bool + ")";
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ C0393a(String str, Boolean bool, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : bool);
        }
    }

    public static final class b {
        @SerializedName("title")

        /* renamed from: a  reason: collision with root package name */
        private String f27128a;
        @SerializedName("design")

        /* renamed from: b  reason: collision with root package name */
        private String f27129b;

        public b() {
            this((String) null, (String) null, 3, (DefaultConstructorMarker) null);
        }

        public b(String str, String str2) {
            this.f27128a = str;
            this.f27129b = str2;
        }

        public final String a() {
            return this.f27129b;
        }

        public final String b() {
            return this.f27128a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.a(this.f27128a, bVar.f27128a) && Intrinsics.a(this.f27129b, bVar.f27129b);
        }

        public int hashCode() {
            String str = this.f27128a;
            int i10 = 0;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f27129b;
            if (str2 != null) {
                i10 = str2.hashCode();
            }
            return hashCode + i10;
        }

        @NotNull
        public String toString() {
            String str = this.f27128a;
            String str2 = this.f27129b;
            return "Detail(title=" + str + ", design=" + str2 + ")";
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ b(String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2);
        }
    }

    public static final class c {
        @SerializedName("title")

        /* renamed from: a  reason: collision with root package name */
        private String f27130a;
        @SerializedName("action")

        /* renamed from: b  reason: collision with root package name */
        private JsonObject f27131b;
        @SerializedName("img")

        /* renamed from: c  reason: collision with root package name */
        private String f27132c;

        public c() {
            this((String) null, (JsonObject) null, (String) null, 7, (DefaultConstructorMarker) null);
        }

        public c(String str, JsonObject jsonObject, String str2) {
            this.f27130a = str;
            this.f27131b = jsonObject;
            this.f27132c = str2;
        }

        public final JsonObject a() {
            return this.f27131b;
        }

        public final String b() {
            return this.f27132c;
        }

        public final String c() {
            return this.f27130a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.a(this.f27130a, cVar.f27130a) && Intrinsics.a(this.f27131b, cVar.f27131b) && Intrinsics.a(this.f27132c, cVar.f27132c);
        }

        public int hashCode() {
            String str = this.f27130a;
            int i10 = 0;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            JsonObject jsonObject = this.f27131b;
            int hashCode2 = (hashCode + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
            String str2 = this.f27132c;
            if (str2 != null) {
                i10 = str2.hashCode();
            }
            return hashCode2 + i10;
        }

        @NotNull
        public String toString() {
            String str = this.f27130a;
            JsonObject jsonObject = this.f27131b;
            String str2 = this.f27132c;
            return "ImageWithAction(title=" + str + ", action=" + jsonObject + ", img=" + str2 + ")";
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ c(String str, JsonObject jsonObject, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : jsonObject, (i10 & 4) != 0 ? null : str2);
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ a(java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, com.google.gson.JsonElement r23, java.lang.String r24, com.google.gson.JsonArray r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, java.lang.String r29, java.util.ArrayList r30, java.lang.String r31, java.util.ArrayList r32, me.a.C0393a r33, me.a.b r34, java.lang.String r35, int r36, kotlin.jvm.internal.DefaultConstructorMarker r37) {
        /*
            r18 = this;
            r0 = r36
            r1 = r0 & 1
            if (r1 == 0) goto L_0x0008
            r1 = 0
            goto L_0x000a
        L_0x0008:
            r1 = r19
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = 0
            goto L_0x0012
        L_0x0010:
            r3 = r20
        L_0x0012:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0018
            r4 = 0
            goto L_0x001a
        L_0x0018:
            r4 = r21
        L_0x001a:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x0020
            r5 = 0
            goto L_0x0022
        L_0x0020:
            r5 = r22
        L_0x0022:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0028
            r6 = 0
            goto L_0x002a
        L_0x0028:
            r6 = r23
        L_0x002a:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x0030
            r7 = 0
            goto L_0x0032
        L_0x0030:
            r7 = r24
        L_0x0032:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0038
            r8 = 0
            goto L_0x003a
        L_0x0038:
            r8 = r25
        L_0x003a:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x0040
            r9 = 0
            goto L_0x0042
        L_0x0040:
            r9 = r26
        L_0x0042:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x0048
            r10 = 0
            goto L_0x004a
        L_0x0048:
            r10 = r27
        L_0x004a:
            r11 = r0 & 512(0x200, float:7.175E-43)
            if (r11 == 0) goto L_0x0050
            r11 = 0
            goto L_0x0052
        L_0x0050:
            r11 = r28
        L_0x0052:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L_0x0058
            r12 = 0
            goto L_0x005a
        L_0x0058:
            r12 = r29
        L_0x005a:
            r13 = r0 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L_0x0060
            r13 = 0
            goto L_0x0062
        L_0x0060:
            r13 = r30
        L_0x0062:
            r14 = r0 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L_0x0068
            r14 = 0
            goto L_0x006a
        L_0x0068:
            r14 = r31
        L_0x006a:
            r15 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r15 == 0) goto L_0x0070
            r15 = 0
            goto L_0x0072
        L_0x0070:
            r15 = r32
        L_0x0072:
            r2 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r2 == 0) goto L_0x0078
            r2 = 0
            goto L_0x007a
        L_0x0078:
            r2 = r33
        L_0x007a:
            r16 = 32768(0x8000, float:4.5918E-41)
            r16 = r0 & r16
            if (r16 == 0) goto L_0x0084
            r16 = 0
            goto L_0x0086
        L_0x0084:
            r16 = r34
        L_0x0086:
            r17 = 65536(0x10000, float:9.18355E-41)
            r0 = r0 & r17
            if (r0 == 0) goto L_0x008e
            r0 = 0
            goto L_0x0090
        L_0x008e:
            r0 = r35
        L_0x0090:
            r19 = r18
            r20 = r1
            r21 = r3
            r22 = r4
            r23 = r5
            r24 = r6
            r25 = r7
            r26 = r8
            r27 = r9
            r28 = r10
            r29 = r11
            r30 = r12
            r31 = r13
            r32 = r14
            r33 = r15
            r34 = r2
            r35 = r16
            r36 = r0
            r19.<init>(r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: me.a.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.google.gson.JsonElement, java.lang.String, com.google.gson.JsonArray, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.ArrayList, java.lang.String, java.util.ArrayList, me.a$a, me.a$b, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
