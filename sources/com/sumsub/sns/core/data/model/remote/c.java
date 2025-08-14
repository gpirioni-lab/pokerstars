package com.sumsub.sns.core.data.model.remote;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.i0;
import kotlinx.serialization.internal.p1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import wn.j;
import wn.r;
import yn.d;
import yn.e;

@Metadata(bv = {}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 ,2\u00020\u0001:\u0002\b\u000fB!\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\f\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000e¢\u0006\u0004\b&\u0010'B9\b\u0017\u0012\u0006\u0010(\u001a\u00020\n\u0012\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\f\u0012\u0010\b\u0001\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000e\u0012\b\u0010*\u001a\u0004\u0018\u00010)¢\u0006\u0004\b&\u0010+J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\u0006\u0010\t\u001a\u00020\u0000J\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fJ\u000b\u0010\b\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000eHÆ\u0003J%\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\f2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000eHÆ\u0001J\t\u0010\u0012\u001a\u00020\fHÖ\u0001J\t\u0010\u0013\u001a\u00020\nHÖ\u0001J\u0013\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0018\u001a\u00020\nHÖ\u0001J\u0019\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\nHÖ\u0001R\"\u0010\u0010\u001a\u0004\u0018\u00010\f8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u001d\u0012\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001fR&\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000e8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010\"\u0012\u0004\b%\u0010!\u001a\u0004\b#\u0010$¨\u0006-"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/c;", "Landroid/os/Parcelable;", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "h", "", "g", "", "raw", "", "b", "countryCode", "masks", "toString", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "writeToParcel", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "getCountryCode$annotations", "()V", "Ljava/util/List;", "e", "()Ljava/util/List;", "getMasks$annotations", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/util/List;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public final class c implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<c> CREATOR = new C0556c();
    @NotNull
    public static final b Companion = new b((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final String f33912a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final List<String> f33913b;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/remote/Mask.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/remote/c;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<c> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f33914a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f33915b;

        static {
            a aVar = new a();
            f33914a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.remote.Mask", aVar, 2);
            pluginGeneratedSerialDescriptor.k(RemoteConfigConstants.RequestFieldKey.COUNTRY_CODE, true);
            pluginGeneratedSerialDescriptor.k("masks", false);
            f33915b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        @NotNull
        /* renamed from: a */
        public c deserialize(@NotNull e eVar) {
            int i10;
            Object obj;
            Object obj2;
            f descriptor = getDescriptor();
            yn.c b10 = eVar.b(descriptor);
            if (b10.o()) {
                e2 e2Var = e2.f43502a;
                obj = b10.p(descriptor, 0, e2Var, null);
                obj2 = b10.z(descriptor, 1, new kotlinx.serialization.internal.f(e2Var), null);
                i10 = 3;
            } else {
                obj2 = null;
                Object obj3 = null;
                int i11 = 0;
                boolean z10 = true;
                while (z10) {
                    int n10 = b10.n(descriptor);
                    if (n10 == -1) {
                        z10 = false;
                    } else if (n10 == 0) {
                        obj3 = b10.p(descriptor, 0, e2.f43502a, obj3);
                        i11 |= 1;
                    } else if (n10 == 1) {
                        obj2 = b10.z(descriptor, 1, new kotlinx.serialization.internal.f(e2.f43502a), obj2);
                        i11 |= 2;
                    } else {
                        throw new r(n10);
                    }
                }
                obj = obj3;
                i10 = i11;
            }
            b10.c(descriptor);
            return new c(i10, (String) obj, (List) obj2, (z1) null);
        }

        @NotNull
        public wn.c<?>[] childSerializers() {
            e2 e2Var = e2.f43502a;
            return new wn.c[]{xn.a.t(e2Var), new kotlinx.serialization.internal.f(e2Var)};
        }

        @NotNull
        public f getDescriptor() {
            return f33915b;
        }

        @NotNull
        public wn.c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull c cVar) {
            f descriptor = getDescriptor();
            d b10 = fVar.b(descriptor);
            c.a(cVar, b10, descriptor);
            b10.c(descriptor);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u0005\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0002J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001¨\u0006\u000b"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/c$b;", "", "", "countryCode", "raw", "a", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/remote/c;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String a(String str, @NotNull String str2) {
            StringBuilder sb2 = new StringBuilder();
            int length = str2.length();
            for (int i10 = 0; i10 < length; i10++) {
                char charAt = str2.charAt(i10);
                if (Character.isDigit(charAt)) {
                    sb2.append(charAt);
                }
            }
            String sb3 = sb2.toString();
            if (str == null) {
                str = "";
            }
            return s.C0(sb3, str);
        }

        @NotNull
        public final wn.c<c> serializer() {
            return a.f33914a;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* renamed from: com.sumsub.sns.core.data.model.remote.c$c  reason: collision with other inner class name */
    public static final class C0556c implements Parcelable.Creator<c> {
        @NotNull
        /* renamed from: a */
        public final c createFromParcel(@NotNull Parcel parcel) {
            return new c(parcel.readString(), parcel.createStringArrayList());
        }

        @NotNull
        /* renamed from: a */
        public final c[] newArray(int i10) {
            return new c[i10];
        }
    }

    public /* synthetic */ c(int i10, String str, List list, z1 z1Var) {
        if (2 != (i10 & 2)) {
            p1.a(i10, 2, a.f33914a.getDescriptor());
        }
        if ((i10 & 1) == 0) {
            this.f33912a = null;
        } else {
            this.f33912a = str;
        }
        this.f33913b = list;
    }

    public static /* synthetic */ c a(c cVar, String str, List<String> list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cVar.f33912a;
        }
        if ((i10 & 2) != 0) {
            list = cVar.f33913b;
        }
        return cVar.a(str, list);
    }

    public static final void a(@NotNull c cVar, @NotNull d dVar, @NotNull f fVar) {
        if (dVar.z(fVar, 0) || cVar.f33912a != null) {
            dVar.i(fVar, 0, e2.f43502a, cVar.f33912a);
        }
        dVar.e(fVar, 1, new kotlinx.serialization.internal.f(e2.f43502a), cVar.f33913b);
    }

    public static /* synthetic */ void d() {
    }

    public static /* synthetic */ void f() {
    }

    @NotNull
    public final c a(String str, @NotNull List<String> list) {
        return new c(str, list);
    }

    public final String a() {
        return this.f33912a;
    }

    @NotNull
    public final List<String> b() {
        return this.f33913b;
    }

    public final String c() {
        return this.f33912a;
    }

    public int describeContents() {
        return 0;
    }

    @NotNull
    public final List<String> e() {
        return this.f33913b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.a(this.f33912a, cVar.f33912a) && Intrinsics.a(this.f33913b, cVar.f33913b);
    }

    public final int g() {
        T t10;
        Iterator<T> it = this.f33913b.iterator();
        if (!it.hasNext()) {
            t10 = null;
        } else {
            T next = it.next();
            if (!it.hasNext()) {
                t10 = next;
            } else {
                int length = ((String) next).length();
                do {
                    T next2 = it.next();
                    int length2 = ((String) next2).length();
                    if (length < length2) {
                        next = next2;
                        length = length2;
                    }
                } while (it.hasNext());
            }
            t10 = next;
        }
        String str = (String) t10;
        if (str == null) {
            str = "###############";
        }
        StringBuilder sb2 = new StringBuilder();
        int length3 = str.length();
        int i10 = 0;
        while (true) {
            boolean z10 = true;
            if (i10 < length3) {
                char charAt = str.charAt(i10);
                if (charAt != '#' && !Character.isDigit(charAt)) {
                    z10 = false;
                }
                if (z10) {
                    sb2.append(charAt);
                }
                i10++;
            } else {
                return (str.length() - sb2.toString().length()) + 15 + 1 + 1;
            }
        }
    }

    @NotNull
    public final c h() {
        List<String> list = this.f33913b;
        ArrayList arrayList = new ArrayList(s.u(list, 10));
        for (String L : list) {
            arrayList.add(s.n1(r.L(r.L(r.L(r.L(r.L(r.L(L, "[^0-9]", StyleConstants.SpecialSymbols.STYLE_COLOR_PREFIX, false, 4, (Object) null), "(", StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX, false, 4, (Object) null), ")", StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX, false, 4, (Object) null), "-", StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX, false, 4, (Object) null), "+", StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX, false, 4, (Object) null), "  ", StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX, false, 4, (Object) null)).toString());
        }
        return a(this, (String) null, arrayList, 1, (Object) null);
    }

    public int hashCode() {
        String str = this.f33912a;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.f33913b.hashCode();
    }

    @NotNull
    public String toString() {
        return "Mask(countryCode=" + this.f33912a + ", masks=" + this.f33913b + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        parcel.writeString(this.f33912a);
        parcel.writeStringList(this.f33913b);
    }

    public c(String str, @NotNull List<String> list) {
        this.f33912a = str;
        this.f33913b = list;
    }

    @NotNull
    public final String a(@NotNull String str) {
        return Companion.a(this.f33912a, str);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(String str, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, list);
    }
}
