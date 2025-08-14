package com.sumsub.sns.core.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.descriptors.e;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00042\u00020\u0001:\r\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0001\f\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d¨\u0006\u001e"}, d2 = {"Lcom/sumsub/sns/core/data/model/o;", "Landroid/os/Parcelable;", "<init>", "()V", "Companion", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "Lcom/sumsub/sns/core/data/model/o$a;", "Lcom/sumsub/sns/core/data/model/o$b;", "Lcom/sumsub/sns/core/data/model/o$c;", "Lcom/sumsub/sns/core/data/model/o$d;", "Lcom/sumsub/sns/core/data/model/o$f;", "Lcom/sumsub/sns/core/data/model/o$g;", "Lcom/sumsub/sns/core/data/model/o$h;", "Lcom/sumsub/sns/core/data/model/o$i;", "Lcom/sumsub/sns/core/data/model/o$j;", "Lcom/sumsub/sns/core/data/model/o$k;", "Lcom/sumsub/sns/core/data/model/o$l;", "Lcom/sumsub/sns/core/data/model/o$m;", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@wn.j(with = e.a.class)
public abstract class o implements Parcelable {
    @NotNull
    public static final e Companion = new e((DefaultConstructorMarker) null);

    @Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\u0019\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002HÖ\u0001¨\u0006\u000b"}, d2 = {"Lcom/sumsub/sns/core/data/model/o$a;", "Lcom/sumsub/sns/core/data/model/o;", "", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends o {
        @NotNull
        public static final Parcelable.Creator<a> CREATOR = new C0553a();
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        public static final a f33874e = new a();

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        /* renamed from: com.sumsub.sns.core.data.model.o$a$a  reason: collision with other inner class name */
        public static final class C0553a implements Parcelable.Creator<a> {
            @NotNull
            /* renamed from: a */
            public final a createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return a.f33874e;
            }

            @NotNull
            /* renamed from: a */
            public final a[] newArray(int i10) {
                return new a[i10];
            }
        }

        private a() {
            super((DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\u0019\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002HÖ\u0001¨\u0006\u000b"}, d2 = {"Lcom/sumsub/sns/core/data/model/o$b;", "Lcom/sumsub/sns/core/data/model/o;", "", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends o {
        @NotNull
        public static final Parcelable.Creator<b> CREATOR = new a();
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        public static final b f33875e = new b();

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class a implements Parcelable.Creator<b> {
            @NotNull
            /* renamed from: a */
            public final b createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return b.f33875e;
            }

            @NotNull
            /* renamed from: a */
            public final b[] newArray(int i10) {
                return new b[i10];
            }
        }

        private b() {
            super((DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\u0019\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002HÖ\u0001¨\u0006\u000b"}, d2 = {"Lcom/sumsub/sns/core/data/model/o$c;", "Lcom/sumsub/sns/core/data/model/o;", "", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class c extends o {
        @NotNull
        public static final Parcelable.Creator<c> CREATOR = new a();
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        public static final c f33876e = new c();

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class a implements Parcelable.Creator<c> {
            @NotNull
            /* renamed from: a */
            public final c createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return c.f33876e;
            }

            @NotNull
            /* renamed from: a */
            public final c[] newArray(int i10) {
                return new c[i10];
            }
        }

        private c() {
            super((DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\u0019\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002HÖ\u0001R\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/sumsub/sns/core/data/model/o$d;", "Lcom/sumsub/sns/core/data/model/o;", "", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "Lcom/sumsub/sns/core/data/source/applicant/remote/f;", "e", "Lcom/sumsub/sns/core/data/source/applicant/remote/f;", "a", "()Lcom/sumsub/sns/core/data/source/applicant/remote/f;", "value", "<init>", "(Lcom/sumsub/sns/core/data/source/applicant/remote/f;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class d extends o {
        @NotNull
        public static final Parcelable.Creator<d> CREATOR = new a();
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        private final com.sumsub.sns.core.data.source.applicant.remote.f f33877e;

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class a implements Parcelable.Creator<d> {
            @NotNull
            /* renamed from: a */
            public final d createFromParcel(@NotNull Parcel parcel) {
                return new d(com.sumsub.sns.core.data.source.applicant.remote.f.CREATOR.createFromParcel(parcel));
            }

            @NotNull
            /* renamed from: a */
            public final d[] newArray(int i10) {
                return new d[i10];
            }
        }

        public d(@NotNull com.sumsub.sns.core.data.source.applicant.remote.f fVar) {
            super((DefaultConstructorMarker) null);
            this.f33877e = fVar;
        }

        @NotNull
        public final com.sumsub.sns.core.data.source.applicant.remote.f a() {
            return this.f33877e;
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            this.f33877e.writeToParcel(parcel, i10);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u000f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006HÆ\u0001R\u0014\u0010\b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/sumsub/sns/core/data/model/o$e;", "", "", "format", "Lcom/sumsub/sns/core/data/model/o;", "a", "Lwn/c;", "serializer", "ANDROID_TEXT_VARIATION_EMAIL_ADDRESS", "Ljava/lang/String;", "ANDROID_TEXT_WITH_CAP_WORDS", "FORMAT_MIN_VALUE", "FORMAT_VALUE_DELIMITER", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class e {

        @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\bH\u0016R\u001a\u0010\u000f\u001a\u00020\n8\u0016X\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/sumsub/sns/core/data/model/o$e$a;", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/o;", "Lyn/f;", "encoder", "value", "", "a", "Lyn/e;", "decoder", "Lkotlinx/serialization/descriptors/f;", "b", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        public static final class a implements wn.c<o> {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            public static final a f33878a = new a();
            @NotNull

            /* renamed from: b  reason: collision with root package name */
            private static final kotlinx.serialization.descriptors.f f33879b = kotlinx.serialization.descriptors.h.a("FieldFormat", e.i.f43434a);

            private a() {
            }

            /* renamed from: a */
            public o deserialize(@NotNull yn.e eVar) {
                return o.Companion.a(eVar.A());
            }

            /* renamed from: a */
            public void serialize(@NotNull yn.f fVar, o oVar) {
            }

            @NotNull
            public kotlinx.serialization.descriptors.f getDescriptor() {
                return f33879b;
            }
        }

        private e() {
        }

        public /* synthetic */ e(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final o a(String str) {
            List O0;
            int i10;
            int i11;
            if (str == null || (O0 = s.O0(str, new String[]{":"}, false, 0, 6, (Object) null)) == null) {
                return null;
            }
            if (O0.size() == 1) {
                String str2 = (String) O0.get(0);
                switch (str2.hashCode()) {
                    case -2000413939:
                        if (!str2.equals("numeric")) {
                            return null;
                        }
                        return k.f33885e;
                    case -1626286546:
                        if (!str2.equals("alpha_spaces")) {
                            return null;
                        }
                        return a.f33874e;
                    case -59614510:
                        if (!str2.equals("validPhone")) {
                            return null;
                        }
                        return m.f33887e;
                    case 96619420:
                        if (!str2.equals("email")) {
                            return null;
                        }
                        return b.f33875e;
                    case 572016716:
                        if (!str2.equals("android_tetxt_cap_words")) {
                            return null;
                        }
                        return c.f33876e;
                    default:
                        return null;
                }
            } else if (O0.size() != 2) {
                return null;
            } else {
                String str3 = (String) O0.get(0);
                String str4 = (String) O0.get(1);
                double d10 = Double.MIN_VALUE;
                double d11 = Double.MAX_VALUE;
                switch (str3.hashCode()) {
                    case -232128810:
                        if (!str3.equals("max_value")) {
                            return null;
                        }
                        Double n10 = p.n(str4);
                        if (n10 != null) {
                            d11 = n10.doubleValue();
                        }
                        return new h(d11);
                    case -216634360:
                        if (!str3.equals("between")) {
                            return null;
                        }
                        List O02 = s.O0(str4, new String[]{","}, false, 0, 6, (Object) null);
                        Double n11 = p.n((String) O02.get(0));
                        if (n11 != null) {
                            d10 = n11.doubleValue();
                        }
                        Double n12 = p.n((String) O02.get(1));
                        if (n12 != null) {
                            d11 = n12.doubleValue();
                        }
                        return new d(new com.sumsub.sns.core.data.source.applicant.remote.f(d10, d11));
                    case 107876:
                        if (!str3.equals("max")) {
                            return null;
                        }
                        Integer q10 = q.q(str4);
                        if (q10 != null) {
                            i10 = q10.intValue();
                        } else {
                            i10 = Integer.MAX_VALUE;
                        }
                        return new g(i10);
                    case 108114:
                        if (!str3.equals("min")) {
                            return null;
                        }
                        Integer q11 = q.q(str4);
                        if (q11 != null) {
                            i11 = q11.intValue();
                        } else {
                            i11 = Integer.MIN_VALUE;
                        }
                        return new i(i11);
                    case 108392519:
                        if (!str3.equals("regex")) {
                            return null;
                        }
                        return new l(str4);
                    case 540349764:
                        if (!str3.equals("min_value")) {
                            return null;
                        }
                        Double n13 = p.n(str4);
                        if (n13 != null) {
                            d10 = n13.doubleValue();
                        }
                        return new j(d10);
                    default:
                        return null;
                }
            }
        }

        @NotNull
        public final wn.c<o> serializer() {
            return a.f33878a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\u0019\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002HÖ\u0001¨\u0006\u000b"}, d2 = {"Lcom/sumsub/sns/core/data/model/o$f;", "Lcom/sumsub/sns/core/data/model/o;", "", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class f extends o {
        @NotNull
        public static final Parcelable.Creator<f> CREATOR = new a();
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        public static final f f33880e = new f();

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class a implements Parcelable.Creator<f> {
            @NotNull
            /* renamed from: a */
            public final f createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return f.f33880e;
            }

            @NotNull
            /* renamed from: a */
            public final f[] newArray(int i10) {
                return new f[i10];
            }
        }

        private f() {
            super((DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\u0019\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002HÖ\u0001R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/sumsub/sns/core/data/model/o$g;", "Lcom/sumsub/sns/core/data/model/o;", "", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "e", "I", "a", "()I", "value", "<init>", "(I)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class g extends o {
        @NotNull
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* renamed from: e  reason: collision with root package name */
        private final int f33881e;

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class a implements Parcelable.Creator<g> {
            @NotNull
            /* renamed from: a */
            public final g createFromParcel(@NotNull Parcel parcel) {
                return new g(parcel.readInt());
            }

            @NotNull
            /* renamed from: a */
            public final g[] newArray(int i10) {
                return new g[i10];
            }
        }

        public g(int i10) {
            super((DefaultConstructorMarker) null);
            this.f33881e = i10;
        }

        public final int a() {
            return this.f33881e;
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(this.f33881e);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\u0019\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002HÖ\u0001R\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/sumsub/sns/core/data/model/o$h;", "Lcom/sumsub/sns/core/data/model/o;", "", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "", "e", "D", "a", "()D", "value", "<init>", "(D)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class h extends o {
        @NotNull
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* renamed from: e  reason: collision with root package name */
        private final double f33882e;

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class a implements Parcelable.Creator<h> {
            @NotNull
            /* renamed from: a */
            public final h createFromParcel(@NotNull Parcel parcel) {
                return new h(parcel.readDouble());
            }

            @NotNull
            /* renamed from: a */
            public final h[] newArray(int i10) {
                return new h[i10];
            }
        }

        public h(double d10) {
            super((DefaultConstructorMarker) null);
            this.f33882e = d10;
        }

        public final double a() {
            return this.f33882e;
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeDouble(this.f33882e);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\u0019\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002HÖ\u0001R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/sumsub/sns/core/data/model/o$i;", "Lcom/sumsub/sns/core/data/model/o;", "", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "e", "I", "a", "()I", "value", "<init>", "(I)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class i extends o {
        @NotNull
        public static final Parcelable.Creator<i> CREATOR = new a();

        /* renamed from: e  reason: collision with root package name */
        private final int f33883e;

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class a implements Parcelable.Creator<i> {
            @NotNull
            /* renamed from: a */
            public final i createFromParcel(@NotNull Parcel parcel) {
                return new i(parcel.readInt());
            }

            @NotNull
            /* renamed from: a */
            public final i[] newArray(int i10) {
                return new i[i10];
            }
        }

        public i(int i10) {
            super((DefaultConstructorMarker) null);
            this.f33883e = i10;
        }

        public final int a() {
            return this.f33883e;
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(this.f33883e);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\u0019\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002HÖ\u0001R\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/sumsub/sns/core/data/model/o$j;", "Lcom/sumsub/sns/core/data/model/o;", "", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "", "e", "D", "a", "()D", "value", "<init>", "(D)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class j extends o {
        @NotNull
        public static final Parcelable.Creator<j> CREATOR = new a();

        /* renamed from: e  reason: collision with root package name */
        private final double f33884e;

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class a implements Parcelable.Creator<j> {
            @NotNull
            /* renamed from: a */
            public final j createFromParcel(@NotNull Parcel parcel) {
                return new j(parcel.readDouble());
            }

            @NotNull
            /* renamed from: a */
            public final j[] newArray(int i10) {
                return new j[i10];
            }
        }

        public j(double d10) {
            super((DefaultConstructorMarker) null);
            this.f33884e = d10;
        }

        public final double a() {
            return this.f33884e;
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeDouble(this.f33884e);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\u0019\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002HÖ\u0001¨\u0006\u000b"}, d2 = {"Lcom/sumsub/sns/core/data/model/o$k;", "Lcom/sumsub/sns/core/data/model/o;", "", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class k extends o {
        @NotNull
        public static final Parcelable.Creator<k> CREATOR = new a();
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        public static final k f33885e = new k();

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class a implements Parcelable.Creator<k> {
            @NotNull
            /* renamed from: a */
            public final k createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return k.f33885e;
            }

            @NotNull
            /* renamed from: a */
            public final k[] newArray(int i10) {
                return new k[i10];
            }
        }

        private k() {
            super((DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\u0019\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002HÖ\u0001R\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/sumsub/sns/core/data/model/o$l;", "Lcom/sumsub/sns/core/data/model/o;", "", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "", "e", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "value", "<init>", "(Ljava/lang/String;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class l extends o {
        @NotNull
        public static final Parcelable.Creator<l> CREATOR = new a();
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        private final String f33886e;

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class a implements Parcelable.Creator<l> {
            @NotNull
            /* renamed from: a */
            public final l createFromParcel(@NotNull Parcel parcel) {
                return new l(parcel.readString());
            }

            @NotNull
            /* renamed from: a */
            public final l[] newArray(int i10) {
                return new l[i10];
            }
        }

        public l(@NotNull String str) {
            super((DefaultConstructorMarker) null);
            this.f33886e = str;
        }

        @NotNull
        public final String a() {
            return this.f33886e;
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeString(this.f33886e);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\u0019\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002HÖ\u0001¨\u0006\u000b"}, d2 = {"Lcom/sumsub/sns/core/data/model/o$m;", "Lcom/sumsub/sns/core/data/model/o;", "", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class m extends o {
        @NotNull
        public static final Parcelable.Creator<m> CREATOR = new a();
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        public static final m f33887e = new m();

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class a implements Parcelable.Creator<m> {
            @NotNull
            /* renamed from: a */
            public final m createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return m.f33887e;
            }

            @NotNull
            /* renamed from: a */
            public final m[] newArray(int i10) {
                return new m[i10];
            }
        }

        private m() {
            super((DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    private o() {
    }

    public /* synthetic */ o(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
