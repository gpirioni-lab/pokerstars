package com.plaid.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ImagesContract;
import com.plaid.internal.aa;
import com.plaid.internal.lh;
import com.plaid.link.configuration.LinkPublicKeyConfiguration;
import com.plaid.link.result.LinkError;
import com.plaid.link.result.LinkExit;
import com.plaid.link.result.LinkExitMetadataStatus;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.i0;
import kotlinx.serialization.internal.j1;
import kotlinx.serialization.internal.p1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import sk.m;
import sk.q;
import wn.r;

@wn.j
@wn.e
public abstract class j8 implements Parcelable {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final c f22524a = new c();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final m<wn.c<Object>> f22525b = o.b(q.PUBLICATION, b.f22532a);

    public static final class b extends t implements Function0<wn.c<Object>> {

        /* renamed from: a  reason: collision with root package name */
        public static final b f22532a = new b();

        public b() {
            super(0);
        }

        public Object invoke() {
            return new wn.h("com.plaid.internal.workflow.model.LinkState", n0.b(j8.class), new kotlin.reflect.d[]{n0.b(j.class), n0.b(a.class), n0.b(l.class), n0.b(i.class), n0.b(e.class), n0.b(k.class), n0.b(d.class)}, new wn.c[]{new j1("com.plaid.internal.workflow.model.LinkState.NoLinkConfiguration", j.f22555c, new Annotation[0]), a.C0331a.f22530a, l.a.f22575a, i.a.f22553a, e.a.f22542a, k.a.f22565a, d.a.f22537a}, new Annotation[0]);
        }
    }

    public static final class c {
    }

    @wn.j
    public static final class d extends j8 implements h {
        @NotNull
        public static final Parcelable.Creator<d> CREATOR = new b();
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        public final String f22533c;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        public final String f22534d;
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        public final String f22535e;

        /* renamed from: f  reason: collision with root package name */
        public final boolean f22536f;

        public static final class a implements i0<d> {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            public static final a f22537a;

            /* renamed from: b  reason: collision with root package name */
            public static final /* synthetic */ kotlinx.serialization.descriptors.f f22538b;

            static {
                a aVar = new a();
                f22537a = aVar;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.plaid.internal.workflow.model.LinkState.CompleteOutOfProcess", aVar, 4);
                pluginGeneratedSerialDescriptor.k("linkOpenId", false);
                pluginGeneratedSerialDescriptor.k("workflowId", false);
                pluginGeneratedSerialDescriptor.k("requestId", false);
                pluginGeneratedSerialDescriptor.k("userClosedOutOfProcess", false);
                f22538b = pluginGeneratedSerialDescriptor;
            }

            @NotNull
            public wn.c<?>[] childSerializers() {
                e2 e2Var = e2.f43502a;
                return new wn.c[]{e2Var, e2Var, e2Var, kotlinx.serialization.internal.i.f43529a};
            }

            public Object deserialize(yn.e eVar) {
                boolean z10;
                String str;
                String str2;
                String str3;
                int i10;
                kotlinx.serialization.descriptors.f fVar = f22538b;
                yn.c b10 = eVar.b(fVar);
                if (b10.o()) {
                    String m10 = b10.m(fVar, 0);
                    String m11 = b10.m(fVar, 1);
                    String m12 = b10.m(fVar, 2);
                    str3 = m10;
                    z10 = b10.D(fVar, 3);
                    str = m12;
                    str2 = m11;
                    i10 = 15;
                } else {
                    String str4 = null;
                    String str5 = null;
                    String str6 = null;
                    boolean z11 = false;
                    int i11 = 0;
                    boolean z12 = true;
                    while (z12) {
                        int n10 = b10.n(fVar);
                        if (n10 == -1) {
                            z12 = false;
                        } else if (n10 == 0) {
                            str4 = b10.m(fVar, 0);
                            i11 |= 1;
                        } else if (n10 == 1) {
                            str6 = b10.m(fVar, 1);
                            i11 |= 2;
                        } else if (n10 == 2) {
                            str5 = b10.m(fVar, 2);
                            i11 |= 4;
                        } else if (n10 == 3) {
                            z11 = b10.D(fVar, 3);
                            i11 |= 8;
                        } else {
                            throw new r(n10);
                        }
                    }
                    str3 = str4;
                    z10 = z11;
                    str = str5;
                    str2 = str6;
                    i10 = i11;
                }
                b10.c(fVar);
                return new d(i10, str3, str2, str, z10, (z1) null);
            }

            @NotNull
            public kotlinx.serialization.descriptors.f getDescriptor() {
                return f22538b;
            }

            public void serialize(yn.f fVar, Object obj) {
                d dVar = (d) obj;
                kotlinx.serialization.descriptors.f fVar2 = f22538b;
                yn.d b10 = fVar.b(fVar2);
                Parcelable.Creator<d> creator = d.CREATOR;
                j8.a(dVar, b10, fVar2);
                b10.y(fVar2, 0, dVar.f22533c);
                b10.y(fVar2, 1, dVar.f22534d);
                b10.y(fVar2, 2, dVar.f22535e);
                b10.x(fVar2, 3, dVar.f22536f);
                b10.c(fVar2);
            }

            @NotNull
            public wn.c<?>[] typeParametersSerializers() {
                return i0.a.a(this);
            }
        }

        public static final class b implements Parcelable.Creator<d> {
            public Object createFromParcel(Parcel parcel) {
                return new d(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0);
            }

            public Object[] newArray(int i10) {
                return new d[i10];
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public /* synthetic */ d(int i10, String str, String str2, String str3, boolean z10, z1 z1Var) {
            super(i10, (z1) null);
            if (15 != (i10 & 15)) {
                p1.a(i10, 15, a.f22537a.getDescriptor());
            }
            this.f22533c = str;
            this.f22534d = str2;
            this.f22535e = str3;
            this.f22536f = z10;
        }

        @NotNull
        public String a() {
            return this.f22535e;
        }

        public int describeContents() {
            return 0;
        }

        @NotNull
        public String g() {
            return this.f22533c;
        }

        @NotNull
        public String h() {
            return this.f22534d;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeString(this.f22533c);
            parcel.writeString(this.f22534d);
            parcel.writeString(this.f22535e);
            parcel.writeInt(this.f22536f ? 1 : 0);
        }

        public d(@NotNull String str, @NotNull String str2, @NotNull String str3, boolean z10) {
            super((DefaultConstructorMarker) null);
            this.f22533c = str;
            this.f22534d = str2;
            this.f22535e = str3;
            this.f22536f = z10;
        }
    }

    public interface f {
        @NotNull
        List<lh> c();

        @NotNull
        String d();

        @NotNull
        lh e();
    }

    public interface g {
        @NotNull
        String b();
    }

    public interface h {
        @NotNull
        String a();
    }

    @wn.j
    public static final class i extends j8 implements f, g, h {
        @NotNull
        public static final Parcelable.Creator<i> CREATOR = new b();
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        public final String f22544c;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        public final lh f22545d;
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        public final String f22546e;
        @NotNull

        /* renamed from: f  reason: collision with root package name */
        public final String f22547f;
        @NotNull

        /* renamed from: g  reason: collision with root package name */
        public final String f22548g;
        @NotNull

        /* renamed from: h  reason: collision with root package name */
        public final List<lh> f22549h;
        @NotNull

        /* renamed from: i  reason: collision with root package name */
        public final String f22550i;
        @NotNull

        /* renamed from: j  reason: collision with root package name */
        public final String f22551j;
        @NotNull

        /* renamed from: k  reason: collision with root package name */
        public final String f22552k;

        public static final class a implements i0<i> {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            public static final a f22553a;

            /* renamed from: b  reason: collision with root package name */
            public static final /* synthetic */ kotlinx.serialization.descriptors.f f22554b;

            static {
                a aVar = new a();
                f22553a = aVar;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.plaid.internal.workflow.model.LinkState.LocalError", aVar, 9);
                pluginGeneratedSerialDescriptor.k("workflowId", false);
                pluginGeneratedSerialDescriptor.k("currentPane", false);
                pluginGeneratedSerialDescriptor.k("continuationToken", false);
                pluginGeneratedSerialDescriptor.k("errorMessage", false);
                pluginGeneratedSerialDescriptor.k("errorCode", false);
                pluginGeneratedSerialDescriptor.k("backstack", false);
                pluginGeneratedSerialDescriptor.k("requestId", false);
                pluginGeneratedSerialDescriptor.k("linkOpenId", true);
                pluginGeneratedSerialDescriptor.k("oauthNonce", true);
                f22554b = pluginGeneratedSerialDescriptor;
            }

            @NotNull
            public wn.c<?>[] childSerializers() {
                e2 e2Var = e2.f43502a;
                lh.a aVar = lh.a.f22778a;
                return new wn.c[]{e2Var, aVar, e2Var, e2Var, e2Var, new kotlinx.serialization.internal.f(aVar), e2Var, e2Var, e2Var};
            }

            /* JADX WARNING: Multi-variable type inference failed */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public java.lang.Object deserialize(yn.e r24) {
                /*
                    r23 = this;
                    kotlinx.serialization.descriptors.f r0 = f22554b
                    r1 = r24
                    yn.c r1 = r1.b(r0)
                    boolean r2 = r1.o()
                    r3 = 7
                    r4 = 6
                    r5 = 5
                    r6 = 3
                    r7 = 8
                    r8 = 4
                    r9 = 2
                    r10 = 0
                    r11 = 1
                    r12 = 0
                    if (r2 == 0) goto L_0x0056
                    java.lang.String r2 = r1.m(r0, r10)
                    com.plaid.internal.lh$a r10 = com.plaid.internal.lh.a.f22778a
                    java.lang.Object r11 = r1.z(r0, r11, r10, r12)
                    java.lang.String r9 = r1.m(r0, r9)
                    java.lang.String r6 = r1.m(r0, r6)
                    java.lang.String r8 = r1.m(r0, r8)
                    kotlinx.serialization.internal.f r13 = new kotlinx.serialization.internal.f
                    r13.<init>(r10)
                    java.lang.Object r5 = r1.z(r0, r5, r13, r12)
                    java.lang.String r4 = r1.m(r0, r4)
                    java.lang.String r3 = r1.m(r0, r3)
                    java.lang.String r7 = r1.m(r0, r7)
                    r10 = 511(0x1ff, float:7.16E-43)
                    r13 = r2
                    r20 = r3
                    r19 = r4
                    r16 = r6
                    r21 = r7
                    r17 = r8
                    r15 = r9
                    r12 = 511(0x1ff, float:7.16E-43)
                    goto L_0x00d0
                L_0x0056:
                    r13 = r12
                    r14 = r13
                    r15 = r14
                    r16 = r15
                    r17 = r16
                    r18 = r17
                    r19 = r18
                    r20 = r19
                    r2 = 0
                    r21 = 1
                L_0x0066:
                    if (r21 == 0) goto L_0x00c6
                    int r10 = r1.n(r0)
                    switch(r10) {
                        case -1: goto L_0x00c0;
                        case 0: goto L_0x00b6;
                        case 1: goto L_0x00ad;
                        case 2: goto L_0x00a6;
                        case 3: goto L_0x009f;
                        case 4: goto L_0x0098;
                        case 5: goto L_0x008a;
                        case 6: goto L_0x0083;
                        case 7: goto L_0x007c;
                        case 8: goto L_0x0075;
                        default: goto L_0x006f;
                    }
                L_0x006f:
                    wn.r r0 = new wn.r
                    r0.<init>((int) r10)
                    throw r0
                L_0x0075:
                    java.lang.String r20 = r1.m(r0, r7)
                    r2 = r2 | 256(0x100, float:3.59E-43)
                    goto L_0x00be
                L_0x007c:
                    java.lang.String r19 = r1.m(r0, r3)
                    r2 = r2 | 128(0x80, float:1.794E-43)
                    goto L_0x00be
                L_0x0083:
                    java.lang.String r18 = r1.m(r0, r4)
                    r2 = r2 | 64
                    goto L_0x00be
                L_0x008a:
                    kotlinx.serialization.internal.f r10 = new kotlinx.serialization.internal.f
                    com.plaid.internal.lh$a r3 = com.plaid.internal.lh.a.f22778a
                    r10.<init>(r3)
                    java.lang.Object r12 = r1.z(r0, r5, r10, r12)
                    r2 = r2 | 32
                    goto L_0x00bd
                L_0x0098:
                    java.lang.String r17 = r1.m(r0, r8)
                    r2 = r2 | 16
                    goto L_0x00bd
                L_0x009f:
                    java.lang.String r16 = r1.m(r0, r6)
                    r2 = r2 | 8
                    goto L_0x00bd
                L_0x00a6:
                    java.lang.String r15 = r1.m(r0, r9)
                    r2 = r2 | 4
                    goto L_0x00bd
                L_0x00ad:
                    com.plaid.internal.lh$a r3 = com.plaid.internal.lh.a.f22778a
                    java.lang.Object r13 = r1.z(r0, r11, r3, r13)
                    r2 = r2 | 2
                    goto L_0x00bd
                L_0x00b6:
                    r3 = 0
                    java.lang.String r14 = r1.m(r0, r3)
                    r2 = r2 | 1
                L_0x00bd:
                    r3 = 7
                L_0x00be:
                    r10 = 0
                    goto L_0x0066
                L_0x00c0:
                    r3 = 0
                    r3 = 7
                    r10 = 0
                    r21 = 0
                    goto L_0x0066
                L_0x00c6:
                    r5 = r12
                    r11 = r13
                    r13 = r14
                    r21 = r20
                    r12 = r2
                    r20 = r19
                    r19 = r18
                L_0x00d0:
                    r1.c(r0)
                    com.plaid.internal.j8$i r0 = new com.plaid.internal.j8$i
                    r14 = r11
                    com.plaid.internal.lh r14 = (com.plaid.internal.lh) r14
                    r18 = r5
                    java.util.List r18 = (java.util.List) r18
                    r22 = 0
                    r11 = r0
                    r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.j8.i.a.deserialize(yn.e):java.lang.Object");
            }

            @NotNull
            public kotlinx.serialization.descriptors.f getDescriptor() {
                return f22554b;
            }

            public void serialize(yn.f fVar, Object obj) {
                boolean z10;
                i iVar = (i) obj;
                kotlinx.serialization.descriptors.f fVar2 = f22554b;
                yn.d b10 = fVar.b(fVar2);
                Parcelable.Creator<i> creator = i.CREATOR;
                j8.a(iVar, b10, fVar2);
                boolean z11 = false;
                b10.y(fVar2, 0, iVar.f22544c);
                lh.a aVar = lh.a.f22778a;
                b10.e(fVar2, 1, aVar, iVar.f22545d);
                b10.y(fVar2, 2, iVar.f22546e);
                b10.y(fVar2, 3, iVar.f22547f);
                b10.y(fVar2, 4, iVar.f22548g);
                b10.e(fVar2, 5, new kotlinx.serialization.internal.f(aVar), iVar.f22549h);
                b10.y(fVar2, 6, iVar.f22550i);
                if (!b10.z(fVar2, 7) && Intrinsics.a(iVar.f22551j, "")) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10) {
                    b10.y(fVar2, 7, iVar.f22551j);
                }
                if (b10.z(fVar2, 8) || !Intrinsics.a(iVar.f22552k, "")) {
                    z11 = true;
                }
                if (z11) {
                    b10.y(fVar2, 8, iVar.f22552k);
                }
                b10.c(fVar2);
            }

            @NotNull
            public wn.c<?>[] typeParametersSerializers() {
                return i0.a.a(this);
            }
        }

        public static final class b implements Parcelable.Creator<i> {
            public Object createFromParcel(Parcel parcel) {
                String readString = parcel.readString();
                lh lhVar = (lh) parcel.readParcelable(i.class.getClassLoader());
                String readString2 = parcel.readString();
                String readString3 = parcel.readString();
                String readString4 = parcel.readString();
                int readInt = parcel.readInt();
                ArrayList arrayList = new ArrayList(readInt);
                for (int i10 = 0; i10 != readInt; i10++) {
                    arrayList.add(parcel.readParcelable(i.class.getClassLoader()));
                }
                return new i(readString, lhVar, readString2, readString3, readString4, arrayList, parcel.readString());
            }

            public Object[] newArray(int i10) {
                return new i[i10];
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public /* synthetic */ i(int i10, String str, lh lhVar, String str2, String str3, String str4, List list, String str5, String str6, String str7, z1 z1Var) {
            super(i10, (z1) null);
            if (127 != (i10 & 127)) {
                p1.a(i10, 127, a.f22553a.getDescriptor());
            }
            this.f22544c = str;
            this.f22545d = lhVar;
            this.f22546e = str2;
            this.f22547f = str3;
            this.f22548g = str4;
            this.f22549h = list;
            this.f22550i = str5;
            if ((i10 & 128) == 0) {
                this.f22551j = "";
            } else {
                this.f22551j = str6;
            }
            if ((i10 & 256) == 0) {
                this.f22552k = "";
            } else {
                this.f22552k = str7;
            }
        }

        @NotNull
        public String a() {
            return this.f22550i;
        }

        @NotNull
        public String b() {
            return this.f22552k;
        }

        @NotNull
        public List<lh> c() {
            return this.f22549h;
        }

        @NotNull
        public String d() {
            return this.f22546e;
        }

        public int describeContents() {
            return 0;
        }

        @NotNull
        public lh e() {
            return this.f22545d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            if (Intrinsics.a(this.f22544c, iVar.f22544c) && Intrinsics.a(this.f22545d, iVar.f22545d) && Intrinsics.a(this.f22546e, iVar.f22546e) && Intrinsics.a(this.f22547f, iVar.f22547f) && Intrinsics.a(this.f22548g, iVar.f22548g) && Intrinsics.a(this.f22549h, iVar.f22549h) && Intrinsics.a(this.f22550i, iVar.f22550i)) {
                return true;
            }
            return false;
        }

        @NotNull
        public String g() {
            return this.f22551j;
        }

        @NotNull
        public String h() {
            return this.f22544c;
        }

        public int hashCode() {
            int hashCode = this.f22545d.hashCode();
            int a10 = b0.a(this.f22548g, b0.a(this.f22547f, b0.a(this.f22546e, (hashCode + (this.f22544c.hashCode() * 31)) * 31, 31), 31), 31);
            return this.f22550i.hashCode() + ((this.f22549h.hashCode() + a10) * 31);
        }

        @NotNull
        public String toString() {
            StringBuilder a10 = da.a("LocalError(workflowId=");
            a10.append(this.f22544c);
            a10.append(", currentPane=");
            a10.append(this.f22545d);
            a10.append(", continuationToken=");
            a10.append(this.f22546e);
            a10.append(", errorMessage=");
            a10.append(this.f22547f);
            a10.append(", errorCode=");
            a10.append(this.f22548g);
            a10.append(", backstack=");
            a10.append(this.f22549h);
            a10.append(", requestId=");
            a10.append(this.f22550i);
            a10.append(')');
            return a10.toString();
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeString(this.f22544c);
            parcel.writeParcelable(this.f22545d, i10);
            parcel.writeString(this.f22546e);
            parcel.writeString(this.f22547f);
            parcel.writeString(this.f22548g);
            List<lh> list = this.f22549h;
            parcel.writeInt(list.size());
            for (lh writeParcelable : list) {
                parcel.writeParcelable(writeParcelable, i10);
            }
            parcel.writeString(this.f22550i);
        }

        public i(@NotNull String str, @NotNull lh lhVar, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull List<lh> list, @NotNull String str5) {
            super((DefaultConstructorMarker) null);
            this.f22544c = str;
            this.f22545d = lhVar;
            this.f22546e = str2;
            this.f22547f = str3;
            this.f22548g = str4;
            this.f22549h = list;
            this.f22550i = str5;
            this.f22551j = "";
            this.f22552k = "";
        }
    }

    @wn.j
    public static final class j extends j8 {
        @NotNull
        public static final Parcelable.Creator<j> CREATOR = new b();
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        public static final j f22555c = new j();

        public static final class a extends t implements Function0<wn.c<Object>> {

            /* renamed from: a  reason: collision with root package name */
            public static final a f22556a = new a();

            public a() {
                super(0);
            }

            public Object invoke() {
                return new j1("com.plaid.internal.workflow.model.LinkState.NoLinkConfiguration", j.f22555c, new Annotation[0]);
            }
        }

        public static final class b implements Parcelable.Creator<j> {
            public Object createFromParcel(Parcel parcel) {
                parcel.readInt();
                return j.f22555c;
            }

            public Object[] newArray(int i10) {
                return new j[i10];
            }
        }

        static {
            m unused = o.b(q.PUBLICATION, a.f22556a);
        }

        public j() {
            super((DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        @NotNull
        public String g() {
            return "";
        }

        @NotNull
        public String h() {
            return "";
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @wn.j
    public static final class k extends j8 implements h, g {
        @NotNull
        public static final Parcelable.Creator<k> CREATOR = new b();
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        public final String f22557c;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        public final String f22558d;
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        public final String f22559e;
        @NotNull

        /* renamed from: f  reason: collision with root package name */
        public final String f22560f;
        @NotNull

        /* renamed from: g  reason: collision with root package name */
        public final String f22561g;
        @NotNull

        /* renamed from: h  reason: collision with root package name */
        public final String f22562h;

        /* renamed from: i  reason: collision with root package name */
        public final aa f22563i;

        /* renamed from: j  reason: collision with root package name */
        public final boolean f22564j;

        public static final class a implements i0<k> {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            public static final a f22565a;

            /* renamed from: b  reason: collision with root package name */
            public static final /* synthetic */ kotlinx.serialization.descriptors.f f22566b;

            static {
                a aVar = new a();
                f22565a = aVar;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.plaid.internal.workflow.model.LinkState.WebviewFallback", aVar, 8);
                pluginGeneratedSerialDescriptor.k("linkOpenId", false);
                pluginGeneratedSerialDescriptor.k("workflowId", false);
                pluginGeneratedSerialDescriptor.k("requestId", false);
                pluginGeneratedSerialDescriptor.k("oauthNonce", false);
                pluginGeneratedSerialDescriptor.k(ImagesContract.URL, false);
                pluginGeneratedSerialDescriptor.k("webviewFallbackId", false);
                pluginGeneratedSerialDescriptor.k("outOfProcessChannelInfo", true);
                pluginGeneratedSerialDescriptor.k("hasTransparentBackground", true);
                f22566b = pluginGeneratedSerialDescriptor;
            }

            @NotNull
            public wn.c<?>[] childSerializers() {
                e2 e2Var = e2.f43502a;
                return new wn.c[]{e2Var, e2Var, e2Var, e2Var, e2Var, e2Var, xn.a.t(aa.a.f21492a), kotlinx.serialization.internal.i.f43529a};
            }

            /* JADX WARNING: Multi-variable type inference failed */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public java.lang.Object deserialize(yn.e r23) {
                /*
                    r22 = this;
                    kotlinx.serialization.descriptors.f r0 = f22566b
                    r1 = r23
                    yn.c r1 = r1.b(r0)
                    boolean r2 = r1.o()
                    r3 = 7
                    r4 = 6
                    r5 = 5
                    r6 = 3
                    r7 = 4
                    r8 = 2
                    r9 = 1
                    r10 = 0
                    r11 = 0
                    if (r2 == 0) goto L_0x004a
                    java.lang.String r2 = r1.m(r0, r10)
                    java.lang.String r9 = r1.m(r0, r9)
                    java.lang.String r8 = r1.m(r0, r8)
                    java.lang.String r6 = r1.m(r0, r6)
                    java.lang.String r7 = r1.m(r0, r7)
                    java.lang.String r5 = r1.m(r0, r5)
                    com.plaid.internal.aa$a r10 = com.plaid.internal.aa.a.f21492a
                    java.lang.Object r4 = r1.p(r0, r4, r10, r11)
                    boolean r3 = r1.D(r0, r3)
                    r10 = 255(0xff, float:3.57E-43)
                    r13 = r2
                    r20 = r3
                    r18 = r5
                    r16 = r6
                    r17 = r7
                    r15 = r8
                    r14 = r9
                    r12 = 255(0xff, float:3.57E-43)
                    goto L_0x00ab
                L_0x004a:
                    r12 = r11
                    r13 = r12
                    r14 = r13
                    r15 = r14
                    r16 = r15
                    r17 = r16
                    r18 = r17
                    r2 = 0
                    r11 = 0
                    r19 = 1
                L_0x0058:
                    if (r19 == 0) goto L_0x00a7
                    int r10 = r1.n(r0)
                    switch(r10) {
                        case -1: goto L_0x00a3;
                        case 0: goto L_0x009b;
                        case 1: goto L_0x0093;
                        case 2: goto L_0x008c;
                        case 3: goto L_0x0085;
                        case 4: goto L_0x007e;
                        case 5: goto L_0x0077;
                        case 6: goto L_0x006e;
                        case 7: goto L_0x0067;
                        default: goto L_0x0061;
                    }
                L_0x0061:
                    wn.r r0 = new wn.r
                    r0.<init>((int) r10)
                    throw r0
                L_0x0067:
                    boolean r2 = r1.D(r0, r3)
                    r11 = r11 | 128(0x80, float:1.794E-43)
                    goto L_0x0099
                L_0x006e:
                    com.plaid.internal.aa$a r10 = com.plaid.internal.aa.a.f21492a
                    java.lang.Object r12 = r1.p(r0, r4, r10, r12)
                    r11 = r11 | 64
                    goto L_0x0099
                L_0x0077:
                    java.lang.String r18 = r1.m(r0, r5)
                    r11 = r11 | 32
                    goto L_0x0099
                L_0x007e:
                    java.lang.String r17 = r1.m(r0, r7)
                    r11 = r11 | 16
                    goto L_0x0099
                L_0x0085:
                    java.lang.String r16 = r1.m(r0, r6)
                    r11 = r11 | 8
                    goto L_0x0099
                L_0x008c:
                    java.lang.String r15 = r1.m(r0, r8)
                    r11 = r11 | 4
                    goto L_0x0099
                L_0x0093:
                    java.lang.String r14 = r1.m(r0, r9)
                    r11 = r11 | 2
                L_0x0099:
                    r10 = 0
                    goto L_0x0058
                L_0x009b:
                    r10 = 0
                    java.lang.String r13 = r1.m(r0, r10)
                    r11 = r11 | 1
                    goto L_0x0058
                L_0x00a3:
                    r10 = 0
                    r19 = 0
                    goto L_0x0058
                L_0x00a7:
                    r20 = r2
                    r4 = r12
                    r12 = r11
                L_0x00ab:
                    r1.c(r0)
                    com.plaid.internal.j8$k r0 = new com.plaid.internal.j8$k
                    r19 = r4
                    com.plaid.internal.aa r19 = (com.plaid.internal.aa) r19
                    r21 = 0
                    r11 = r0
                    r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.j8.k.a.deserialize(yn.e):java.lang.Object");
            }

            @NotNull
            public kotlinx.serialization.descriptors.f getDescriptor() {
                return f22566b;
            }

            public void serialize(yn.f fVar, Object obj) {
                boolean z10;
                k kVar = (k) obj;
                kotlinx.serialization.descriptors.f fVar2 = f22566b;
                yn.d b10 = fVar.b(fVar2);
                Parcelable.Creator<k> creator = k.CREATOR;
                j8.a(kVar, b10, fVar2);
                boolean z11 = false;
                b10.y(fVar2, 0, kVar.f22557c);
                b10.y(fVar2, 1, kVar.f22558d);
                b10.y(fVar2, 2, kVar.f22559e);
                b10.y(fVar2, 3, kVar.f22560f);
                b10.y(fVar2, 4, kVar.f22561g);
                b10.y(fVar2, 5, kVar.f22562h);
                if (!b10.z(fVar2, 6) && kVar.f22563i == null) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10) {
                    b10.i(fVar2, 6, aa.a.f21492a, kVar.f22563i);
                }
                if (b10.z(fVar2, 7) || kVar.f22564j) {
                    z11 = true;
                }
                if (z11) {
                    b10.x(fVar2, 7, kVar.f22564j);
                }
                b10.c(fVar2);
            }

            @NotNull
            public wn.c<?>[] typeParametersSerializers() {
                return i0.a.a(this);
            }
        }

        public static final class b implements Parcelable.Creator<k> {
            public Object createFromParcel(Parcel parcel) {
                return new k(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : aa.CREATOR.createFromParcel(parcel), parcel.readInt() != 0);
            }

            public Object[] newArray(int i10) {
                return new k[i10];
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public /* synthetic */ k(int i10, String str, String str2, String str3, String str4, String str5, String str6, aa aaVar, boolean z10, z1 z1Var) {
            super(i10, (z1) null);
            if (63 != (i10 & 63)) {
                p1.a(i10, 63, a.f22565a.getDescriptor());
            }
            this.f22557c = str;
            this.f22558d = str2;
            this.f22559e = str3;
            this.f22560f = str4;
            this.f22561g = str5;
            this.f22562h = str6;
            if ((i10 & 64) == 0) {
                this.f22563i = null;
            } else {
                this.f22563i = aaVar;
            }
            if ((i10 & 128) == 0) {
                this.f22564j = false;
            } else {
                this.f22564j = z10;
            }
        }

        @NotNull
        public String a() {
            return this.f22559e;
        }

        @NotNull
        public String b() {
            return this.f22560f;
        }

        public int describeContents() {
            return 0;
        }

        @NotNull
        public String g() {
            return this.f22557c;
        }

        @NotNull
        public String h() {
            return this.f22558d;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeString(this.f22557c);
            parcel.writeString(this.f22558d);
            parcel.writeString(this.f22559e);
            parcel.writeString(this.f22560f);
            parcel.writeString(this.f22561g);
            parcel.writeString(this.f22562h);
            aa aaVar = this.f22563i;
            if (aaVar == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                aaVar.writeToParcel(parcel, i10);
            }
            parcel.writeInt(this.f22564j ? 1 : 0);
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public /* synthetic */ k(java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, com.plaid.internal.aa r18, boolean r19, int r20) {
            /*
                r11 = this;
                r0 = r20
                r1 = r0 & 64
                if (r1 == 0) goto L_0x0009
                r1 = 0
                r9 = r1
                goto L_0x000b
            L_0x0009:
                r9 = r18
            L_0x000b:
                r0 = r0 & 128(0x80, float:1.794E-43)
                if (r0 == 0) goto L_0x0012
                r0 = 0
                r10 = 0
                goto L_0x0014
            L_0x0012:
                r10 = r19
            L_0x0014:
                r2 = r11
                r3 = r12
                r4 = r13
                r5 = r14
                r6 = r15
                r7 = r16
                r8 = r17
                r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.j8.k.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.plaid.internal.aa, boolean, int):void");
        }

        public k(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, aa aaVar, boolean z10) {
            super((DefaultConstructorMarker) null);
            this.f22557c = str;
            this.f22558d = str2;
            this.f22559e = str3;
            this.f22560f = str4;
            this.f22561g = str5;
            this.f22562h = str6;
            this.f22563i = aaVar;
            this.f22564j = z10;
        }
    }

    @wn.j
    public static final class l extends j8 implements f, h, g {
        @NotNull
        public static final Parcelable.Creator<l> CREATOR = new b();
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        public final String f22567c;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        public final String f22568d;
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        public final String f22569e;
        @NotNull

        /* renamed from: f  reason: collision with root package name */
        public final String f22570f;
        @NotNull

        /* renamed from: g  reason: collision with root package name */
        public final lh f22571g;
        @NotNull

        /* renamed from: h  reason: collision with root package name */
        public final List<lh> f22572h;
        @NotNull

        /* renamed from: i  reason: collision with root package name */
        public final List<lh> f22573i;
        @NotNull

        /* renamed from: j  reason: collision with root package name */
        public final String f22574j;

        public static final class a implements i0<l> {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            public static final a f22575a;

            /* renamed from: b  reason: collision with root package name */
            public static final /* synthetic */ kotlinx.serialization.descriptors.f f22576b;

            static {
                a aVar = new a();
                f22575a = aVar;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.plaid.internal.workflow.model.LinkState.Workflow", aVar, 8);
                pluginGeneratedSerialDescriptor.k("linkOpenId", false);
                pluginGeneratedSerialDescriptor.k("workflowId", false);
                pluginGeneratedSerialDescriptor.k("continuationToken", false);
                pluginGeneratedSerialDescriptor.k("oauthNonce", false);
                pluginGeneratedSerialDescriptor.k("currentPane", false);
                pluginGeneratedSerialDescriptor.k("additionalPanes", false);
                pluginGeneratedSerialDescriptor.k("backstack", false);
                pluginGeneratedSerialDescriptor.k("requestId", false);
                f22576b = pluginGeneratedSerialDescriptor;
            }

            @NotNull
            public wn.c<?>[] childSerializers() {
                e2 e2Var = e2.f43502a;
                lh.a aVar = lh.a.f22778a;
                return new wn.c[]{e2Var, e2Var, e2Var, e2Var, aVar, new kotlinx.serialization.internal.f(aVar), new kotlinx.serialization.internal.f(aVar), e2Var};
            }

            /* JADX WARNING: Multi-variable type inference failed */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public java.lang.Object deserialize(yn.e r22) {
                /*
                    r21 = this;
                    kotlinx.serialization.descriptors.f r0 = f22576b
                    r1 = r22
                    yn.c r1 = r1.b(r0)
                    boolean r2 = r1.o()
                    r3 = 7
                    r4 = 6
                    r5 = 5
                    r6 = 3
                    r7 = 4
                    r8 = 2
                    r9 = 0
                    r10 = 1
                    r11 = 0
                    if (r2 == 0) goto L_0x004f
                    java.lang.String r2 = r1.m(r0, r9)
                    java.lang.String r9 = r1.m(r0, r10)
                    java.lang.String r8 = r1.m(r0, r8)
                    java.lang.String r6 = r1.m(r0, r6)
                    com.plaid.internal.lh$a r10 = com.plaid.internal.lh.a.f22778a
                    java.lang.Object r7 = r1.z(r0, r7, r10, r11)
                    kotlinx.serialization.internal.f r12 = new kotlinx.serialization.internal.f
                    r12.<init>(r10)
                    java.lang.Object r5 = r1.z(r0, r5, r12, r11)
                    kotlinx.serialization.internal.f r12 = new kotlinx.serialization.internal.f
                    r12.<init>(r10)
                    java.lang.Object r4 = r1.z(r0, r4, r12, r11)
                    java.lang.String r3 = r1.m(r0, r3)
                    r10 = 255(0xff, float:3.57E-43)
                    r12 = r2
                    r19 = r3
                    r15 = r6
                    r14 = r8
                    r13 = r9
                    r11 = 255(0xff, float:3.57E-43)
                    goto L_0x00c8
                L_0x004f:
                    r12 = r11
                    r13 = r12
                    r14 = r13
                    r15 = r14
                    r16 = r15
                    r17 = r16
                    r18 = r17
                    r2 = 0
                    r19 = 1
                L_0x005c:
                    if (r19 == 0) goto L_0x00bc
                    int r9 = r1.n(r0)
                    switch(r9) {
                        case -1: goto L_0x00b6;
                        case 0: goto L_0x00ac;
                        case 1: goto L_0x00a5;
                        case 2: goto L_0x009e;
                        case 3: goto L_0x0097;
                        case 4: goto L_0x008e;
                        case 5: goto L_0x0080;
                        case 6: goto L_0x0072;
                        case 7: goto L_0x006b;
                        default: goto L_0x0065;
                    }
                L_0x0065:
                    wn.r r0 = new wn.r
                    r0.<init>((int) r9)
                    throw r0
                L_0x006b:
                    java.lang.String r18 = r1.m(r0, r3)
                    r2 = r2 | 128(0x80, float:1.794E-43)
                    goto L_0x00b4
                L_0x0072:
                    kotlinx.serialization.internal.f r9 = new kotlinx.serialization.internal.f
                    com.plaid.internal.lh$a r3 = com.plaid.internal.lh.a.f22778a
                    r9.<init>(r3)
                    java.lang.Object r11 = r1.z(r0, r4, r9, r11)
                    r2 = r2 | 64
                    goto L_0x00b3
                L_0x0080:
                    kotlinx.serialization.internal.f r3 = new kotlinx.serialization.internal.f
                    com.plaid.internal.lh$a r9 = com.plaid.internal.lh.a.f22778a
                    r3.<init>(r9)
                    java.lang.Object r12 = r1.z(r0, r5, r3, r12)
                    r2 = r2 | 32
                    goto L_0x00b3
                L_0x008e:
                    com.plaid.internal.lh$a r3 = com.plaid.internal.lh.a.f22778a
                    java.lang.Object r13 = r1.z(r0, r7, r3, r13)
                    r2 = r2 | 16
                    goto L_0x00b3
                L_0x0097:
                    java.lang.String r17 = r1.m(r0, r6)
                    r2 = r2 | 8
                    goto L_0x00b3
                L_0x009e:
                    java.lang.String r16 = r1.m(r0, r8)
                    r2 = r2 | 4
                    goto L_0x00b3
                L_0x00a5:
                    java.lang.String r15 = r1.m(r0, r10)
                    r2 = r2 | 2
                    goto L_0x00b3
                L_0x00ac:
                    r3 = 0
                    java.lang.String r14 = r1.m(r0, r3)
                    r2 = r2 | 1
                L_0x00b3:
                    r3 = 7
                L_0x00b4:
                    r9 = 0
                    goto L_0x005c
                L_0x00b6:
                    r3 = 0
                    r3 = 7
                    r9 = 0
                    r19 = 0
                    goto L_0x005c
                L_0x00bc:
                    r4 = r11
                    r5 = r12
                    r7 = r13
                    r12 = r14
                    r13 = r15
                    r14 = r16
                    r15 = r17
                    r19 = r18
                    r11 = r2
                L_0x00c8:
                    r1.c(r0)
                    com.plaid.internal.j8$l r0 = new com.plaid.internal.j8$l
                    r16 = r7
                    com.plaid.internal.lh r16 = (com.plaid.internal.lh) r16
                    r17 = r5
                    java.util.List r17 = (java.util.List) r17
                    r18 = r4
                    java.util.List r18 = (java.util.List) r18
                    r20 = 0
                    r10 = r0
                    r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.j8.l.a.deserialize(yn.e):java.lang.Object");
            }

            @NotNull
            public kotlinx.serialization.descriptors.f getDescriptor() {
                return f22576b;
            }

            public void serialize(yn.f fVar, Object obj) {
                l lVar = (l) obj;
                kotlinx.serialization.descriptors.f fVar2 = f22576b;
                yn.d b10 = fVar.b(fVar2);
                Parcelable.Creator<l> creator = l.CREATOR;
                j8.a(lVar, b10, fVar2);
                b10.y(fVar2, 0, lVar.f22567c);
                b10.y(fVar2, 1, lVar.f22568d);
                b10.y(fVar2, 2, lVar.f22569e);
                b10.y(fVar2, 3, lVar.f22570f);
                lh.a aVar = lh.a.f22778a;
                b10.e(fVar2, 4, aVar, lVar.f22571g);
                b10.e(fVar2, 5, new kotlinx.serialization.internal.f(aVar), lVar.f22572h);
                b10.e(fVar2, 6, new kotlinx.serialization.internal.f(aVar), lVar.f22573i);
                b10.y(fVar2, 7, lVar.f22574j);
                b10.c(fVar2);
            }

            @NotNull
            public wn.c<?>[] typeParametersSerializers() {
                return i0.a.a(this);
            }
        }

        public static final class b implements Parcelable.Creator<l> {
            public Object createFromParcel(Parcel parcel) {
                String readString = parcel.readString();
                String readString2 = parcel.readString();
                String readString3 = parcel.readString();
                String readString4 = parcel.readString();
                lh lhVar = (lh) parcel.readParcelable(l.class.getClassLoader());
                int readInt = parcel.readInt();
                ArrayList arrayList = new ArrayList(readInt);
                for (int i10 = 0; i10 != readInt; i10++) {
                    arrayList.add(parcel.readParcelable(l.class.getClassLoader()));
                }
                int readInt2 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(readInt2);
                for (int i11 = 0; i11 != readInt2; i11++) {
                    arrayList2.add(parcel.readParcelable(l.class.getClassLoader()));
                }
                return new l(readString, readString2, readString3, readString4, lhVar, arrayList, arrayList2, parcel.readString());
            }

            public Object[] newArray(int i10) {
                return new l[i10];
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public /* synthetic */ l(int i10, String str, String str2, String str3, String str4, lh lhVar, List list, List list2, String str5, z1 z1Var) {
            super(i10, (z1) null);
            if (255 != (i10 & 255)) {
                p1.a(i10, 255, a.f22575a.getDescriptor());
            }
            this.f22567c = str;
            this.f22568d = str2;
            this.f22569e = str3;
            this.f22570f = str4;
            this.f22571g = lhVar;
            this.f22572h = list;
            this.f22573i = list2;
            this.f22574j = str5;
        }

        @NotNull
        public String a() {
            return this.f22574j;
        }

        @NotNull
        public String b() {
            return this.f22570f;
        }

        @NotNull
        public List<lh> c() {
            return this.f22573i;
        }

        @NotNull
        public String d() {
            return this.f22569e;
        }

        public int describeContents() {
            return 0;
        }

        @NotNull
        public lh e() {
            return this.f22571g;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof l)) {
                return false;
            }
            l lVar = (l) obj;
            if (Intrinsics.a(this.f22567c, lVar.f22567c) && Intrinsics.a(this.f22568d, lVar.f22568d) && Intrinsics.a(this.f22569e, lVar.f22569e) && Intrinsics.a(this.f22570f, lVar.f22570f) && Intrinsics.a(this.f22571g, lVar.f22571g) && Intrinsics.a(this.f22572h, lVar.f22572h) && Intrinsics.a(this.f22573i, lVar.f22573i) && Intrinsics.a(this.f22574j, lVar.f22574j)) {
                return true;
            }
            return false;
        }

        @NotNull
        public String g() {
            return this.f22567c;
        }

        @NotNull
        public String h() {
            return this.f22568d;
        }

        public int hashCode() {
            int a10 = b0.a(this.f22570f, b0.a(this.f22569e, b0.a(this.f22568d, this.f22567c.hashCode() * 31, 31), 31), 31);
            int hashCode = this.f22572h.hashCode();
            int hashCode2 = this.f22573i.hashCode();
            return this.f22574j.hashCode() + ((hashCode2 + ((hashCode + ((this.f22571g.hashCode() + a10) * 31)) * 31)) * 31);
        }

        @NotNull
        public String toString() {
            StringBuilder a10 = da.a("Workflow(linkOpenId=");
            a10.append(this.f22567c);
            a10.append(", workflowId=");
            a10.append(this.f22568d);
            a10.append(", continuationToken=");
            a10.append(this.f22569e);
            a10.append(", oauthNonce=");
            a10.append(this.f22570f);
            a10.append(", currentPane=");
            a10.append(this.f22571g);
            a10.append(", additionalPanes=");
            a10.append(this.f22572h);
            a10.append(", backstack=");
            a10.append(this.f22573i);
            a10.append(", requestId=");
            a10.append(this.f22574j);
            a10.append(')');
            return a10.toString();
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeString(this.f22567c);
            parcel.writeString(this.f22568d);
            parcel.writeString(this.f22569e);
            parcel.writeString(this.f22570f);
            parcel.writeParcelable(this.f22571g, i10);
            List<lh> list = this.f22572h;
            parcel.writeInt(list.size());
            for (lh writeParcelable : list) {
                parcel.writeParcelable(writeParcelable, i10);
            }
            List<lh> list2 = this.f22573i;
            parcel.writeInt(list2.size());
            for (lh writeParcelable2 : list2) {
                parcel.writeParcelable(writeParcelable2, i10);
            }
            parcel.writeString(this.f22574j);
        }

        public l(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull lh lhVar, @NotNull List<lh> list, @NotNull List<lh> list2, @NotNull String str5) {
            super((DefaultConstructorMarker) null);
            this.f22567c = str;
            this.f22568d = str2;
            this.f22569e = str3;
            this.f22570f = str4;
            this.f22571g = lhVar;
            this.f22572h = list;
            this.f22573i = list2;
            this.f22574j = str5;
        }
    }

    public j8() {
    }

    public /* synthetic */ j8(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static final void a(@NotNull j8 j8Var, @NotNull yn.d dVar, @NotNull kotlinx.serialization.descriptors.f fVar) {
    }

    @NotNull
    public final lh f() {
        if (this instanceof a) {
            lh.CREATOR.getClass();
            return lh.f22773e;
        } else if (this instanceof l) {
            return ((l) this).f22571g;
        } else {
            if (this instanceof i) {
                return ((i) this).f22545d;
            }
            if (Intrinsics.a(this, j.f22555c)) {
                lh.CREATOR.getClass();
                return lh.f22773e;
            } else if (this instanceof e) {
                lh.CREATOR.getClass();
                return lh.f22773e;
            } else if (this instanceof k) {
                lh.CREATOR.getClass();
                return lh.f22773e;
            } else if (this instanceof d) {
                lh.CREATOR.getClass();
                return lh.f22773e;
            } else {
                throw new sk.r();
            }
        }
    }

    @NotNull
    public abstract String g();

    @NotNull
    public abstract String h();

    public /* synthetic */ j8(int i10, z1 z1Var) {
    }

    @wn.j
    public static final class e extends j8 {
        @NotNull
        public static final Parcelable.Creator<e> CREATOR = new b();
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        public final String f22539c;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        public final LinkExit f22540d;
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        public final String f22541e;

        public static final class a implements i0<e> {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            public static final a f22542a;

            /* renamed from: b  reason: collision with root package name */
            public static final /* synthetic */ kotlinx.serialization.descriptors.f f22543b;

            static {
                a aVar = new a();
                f22542a = aVar;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.plaid.internal.workflow.model.LinkState.Exit", aVar, 2);
                pluginGeneratedSerialDescriptor.k("workflowId", false);
                pluginGeneratedSerialDescriptor.k("linkOpenId", true);
                f22543b = pluginGeneratedSerialDescriptor;
            }

            @NotNull
            public wn.c<?>[] childSerializers() {
                e2 e2Var = e2.f43502a;
                return new wn.c[]{e2Var, e2Var};
            }

            public Object deserialize(yn.e eVar) {
                int i10;
                String str;
                String str2;
                kotlinx.serialization.descriptors.f fVar = f22543b;
                yn.c b10 = eVar.b(fVar);
                if (b10.o()) {
                    str2 = b10.m(fVar, 0);
                    str = b10.m(fVar, 1);
                    i10 = 3;
                } else {
                    str2 = null;
                    String str3 = null;
                    int i11 = 0;
                    boolean z10 = true;
                    while (z10) {
                        int n10 = b10.n(fVar);
                        if (n10 == -1) {
                            z10 = false;
                        } else if (n10 == 0) {
                            str2 = b10.m(fVar, 0);
                            i11 |= 1;
                        } else if (n10 == 1) {
                            str3 = b10.m(fVar, 1);
                            i11 |= 2;
                        } else {
                            throw new r(n10);
                        }
                    }
                    str = str3;
                    i10 = i11;
                }
                b10.c(fVar);
                return new e(i10, str2, str, (z1) null);
            }

            @NotNull
            public kotlinx.serialization.descriptors.f getDescriptor() {
                return f22543b;
            }

            public void serialize(yn.f fVar, Object obj) {
                e eVar = (e) obj;
                kotlinx.serialization.descriptors.f fVar2 = f22543b;
                yn.d b10 = fVar.b(fVar2);
                Parcelable.Creator<e> creator = e.CREATOR;
                j8.a(eVar, b10, fVar2);
                boolean z10 = false;
                b10.y(fVar2, 0, eVar.f22539c);
                if (b10.z(fVar2, 1) || !Intrinsics.a(eVar.f22541e, "")) {
                    z10 = true;
                }
                if (z10) {
                    b10.y(fVar2, 1, eVar.f22541e);
                }
                b10.c(fVar2);
            }

            @NotNull
            public wn.c<?>[] typeParametersSerializers() {
                return i0.a.a(this);
            }
        }

        public static final class b implements Parcelable.Creator<e> {
            public Object createFromParcel(Parcel parcel) {
                return new e(parcel.readString(), LinkExit.CREATOR.createFromParcel(parcel));
            }

            public Object[] newArray(int i10) {
                return new e[i10];
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public /* synthetic */ e(int i10, String str, String str2, z1 z1Var) {
            super(i10, (z1) null);
            if (1 != (i10 & 1)) {
                p1.a(i10, 1, a.f22542a.getDescriptor());
            }
            this.f22539c = str;
            h8 h8Var = h8.f22245a;
            this.f22540d = h8Var.a((LinkError) null, h8.a(h8Var, (String) null, (String) null, (String) null, (String) null, (LinkExitMetadataStatus) null, (String) null, 31));
            if ((i10 & 2) == 0) {
                this.f22541e = "";
            } else {
                this.f22541e = str2;
            }
        }

        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            if (Intrinsics.a(this.f22539c, eVar.f22539c) && Intrinsics.a(this.f22540d, eVar.f22540d)) {
                return true;
            }
            return false;
        }

        @NotNull
        public String g() {
            return this.f22541e;
        }

        @NotNull
        public String h() {
            return this.f22539c;
        }

        public int hashCode() {
            return this.f22540d.hashCode() + (this.f22539c.hashCode() * 31);
        }

        @NotNull
        public String toString() {
            StringBuilder a10 = da.a("Exit(workflowId=");
            a10.append(this.f22539c);
            a10.append(", linkExit=");
            a10.append(this.f22540d);
            a10.append(')');
            return a10.toString();
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeString(this.f22539c);
            this.f22540d.writeToParcel(parcel, i10);
        }

        public e(@NotNull String str, @NotNull LinkExit linkExit) {
            super((DefaultConstructorMarker) null);
            this.f22539c = str;
            this.f22540d = linkExit;
            this.f22541e = "";
        }
    }

    @wn.j
    public static final class a extends j8 implements g {
        @NotNull
        public static final Parcelable.Creator<a> CREATOR = new b();
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        public final String f22526c;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        public final LinkPublicKeyConfiguration f22527d;
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        public final String f22528e;
        @NotNull

        /* renamed from: f  reason: collision with root package name */
        public final String f22529f;

        /* renamed from: com.plaid.internal.j8$a$a  reason: collision with other inner class name */
        public static final class C0331a implements i0<a> {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            public static final C0331a f22530a;

            /* renamed from: b  reason: collision with root package name */
            public static final /* synthetic */ kotlinx.serialization.descriptors.f f22531b;

            static {
                C0331a aVar = new C0331a();
                f22530a = aVar;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.plaid.internal.workflow.model.LinkState.BeforeLinkOpen", aVar, 3);
                pluginGeneratedSerialDescriptor.k("linkOpenId", false);
                pluginGeneratedSerialDescriptor.k("workflowId", true);
                pluginGeneratedSerialDescriptor.k("oauthNonce", true);
                f22531b = pluginGeneratedSerialDescriptor;
            }

            @NotNull
            public wn.c<?>[] childSerializers() {
                e2 e2Var = e2.f43502a;
                return new wn.c[]{e2Var, e2Var, e2Var};
            }

            public Object deserialize(yn.e eVar) {
                String str;
                String str2;
                String str3;
                int i10;
                kotlinx.serialization.descriptors.f fVar = f22531b;
                yn.c b10 = eVar.b(fVar);
                if (b10.o()) {
                    String m10 = b10.m(fVar, 0);
                    String m11 = b10.m(fVar, 1);
                    str3 = m10;
                    str = b10.m(fVar, 2);
                    str2 = m11;
                    i10 = 7;
                } else {
                    String str4 = null;
                    String str5 = null;
                    String str6 = null;
                    int i11 = 0;
                    boolean z10 = true;
                    while (z10) {
                        int n10 = b10.n(fVar);
                        if (n10 == -1) {
                            z10 = false;
                        } else if (n10 == 0) {
                            str4 = b10.m(fVar, 0);
                            i11 |= 1;
                        } else if (n10 == 1) {
                            str6 = b10.m(fVar, 1);
                            i11 |= 2;
                        } else if (n10 == 2) {
                            str5 = b10.m(fVar, 2);
                            i11 |= 4;
                        } else {
                            throw new r(n10);
                        }
                    }
                    str3 = str4;
                    str = str5;
                    str2 = str6;
                    i10 = i11;
                }
                b10.c(fVar);
                return new a(i10, str3, str2, str, (z1) null);
            }

            @NotNull
            public kotlinx.serialization.descriptors.f getDescriptor() {
                return f22531b;
            }

            public void serialize(yn.f fVar, Object obj) {
                boolean z10;
                a aVar = (a) obj;
                kotlinx.serialization.descriptors.f fVar2 = f22531b;
                yn.d b10 = fVar.b(fVar2);
                Parcelable.Creator<a> creator = a.CREATOR;
                j8.a(aVar, b10, fVar2);
                boolean z11 = false;
                b10.y(fVar2, 0, aVar.f22526c);
                if (!b10.z(fVar2, 1) && Intrinsics.a(aVar.f22528e, "")) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10) {
                    b10.y(fVar2, 1, aVar.f22528e);
                }
                if (b10.z(fVar2, 2) || !Intrinsics.a(aVar.f22529f, UUID.randomUUID().toString())) {
                    z11 = true;
                }
                if (z11) {
                    b10.y(fVar2, 2, aVar.f22529f);
                }
                b10.c(fVar2);
            }

            @NotNull
            public wn.c<?>[] typeParametersSerializers() {
                return i0.a.a(this);
            }
        }

        public static final class b implements Parcelable.Creator<a> {
            public Object createFromParcel(Parcel parcel) {
                return new a(parcel.readString(), LinkPublicKeyConfiguration.CREATOR.createFromParcel(parcel));
            }

            public Object[] newArray(int i10) {
                return new a[i10];
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public /* synthetic */ a(int i10, String str, String str2, String str3, z1 z1Var) {
            super(i10, (z1) null);
            if (1 != (i10 & 1)) {
                p1.a(i10, 1, C0331a.f22530a.getDescriptor());
            }
            this.f22526c = str;
            this.f22527d = new LinkPublicKeyConfiguration.Builder().build();
            if ((i10 & 2) == 0) {
                this.f22528e = "";
            } else {
                this.f22528e = str2;
            }
            if ((i10 & 4) == 0) {
                this.f22529f = UUID.randomUUID().toString();
            } else {
                this.f22529f = str3;
            }
        }

        @NotNull
        public String b() {
            return this.f22529f;
        }

        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.a(this.f22526c, aVar.f22526c) && Intrinsics.a(this.f22527d, aVar.f22527d)) {
                return true;
            }
            return false;
        }

        @NotNull
        public String g() {
            return this.f22526c;
        }

        @NotNull
        public String h() {
            return this.f22528e;
        }

        public int hashCode() {
            return this.f22527d.hashCode() + (this.f22526c.hashCode() * 31);
        }

        @NotNull
        public String toString() {
            StringBuilder a10 = da.a("BeforeLinkOpen(linkOpenId=");
            a10.append(this.f22526c);
            a10.append(", configuration=");
            a10.append(this.f22527d);
            a10.append(')');
            return a10.toString();
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeString(this.f22526c);
            this.f22527d.writeToParcel(parcel, i10);
        }

        public a(@NotNull String str, @NotNull LinkPublicKeyConfiguration linkPublicKeyConfiguration) {
            super((DefaultConstructorMarker) null);
            this.f22526c = str;
            this.f22527d = linkPublicKeyConfiguration;
            this.f22528e = "";
            this.f22529f = UUID.randomUUID().toString();
        }
    }
}
