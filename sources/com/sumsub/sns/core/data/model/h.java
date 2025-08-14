package com.sumsub.sns.core.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.sumsub.sns.core.data.model.FieldName;
import com.sumsub.sns.core.data.model.o;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.e0;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.i0;
import kotlinx.serialization.internal.p1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import sk.m;
import sk.q;
import wn.j;
import wn.r;

@Metadata(bv = {}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00152\u00020\u0001:\u0004\u000b\n\u0016\u0017B\t\b\u0004¢\u0006\u0004\b\u000e\u0010\u000fB\u001b\b\u0017\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u000e\u0010\u0014J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\b\u0010\n\u001a\u00020\tH\u0016R\u0014\u0010\r\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\u0001\u0003\u0018\u0019\u001a¨\u0006\u001b"}, d2 = {"Lcom/sumsub/sns/core/data/model/h;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "c", "b", "()Ljava/lang/String;", "formItemId", "<init>", "()V", "", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILkotlinx/serialization/internal/z1;)V", "Companion", "d", "e", "Lcom/sumsub/sns/core/data/model/h$c;", "Lcom/sumsub/sns/core/data/model/h$d;", "Lcom/sumsub/sns/core/data/model/h$e;", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public abstract class h {
    @NotNull
    public static final b Companion = new b((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final m<wn.c<Object>> f33834a = o.b(q.PUBLICATION, a.f33835a);

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    static final class a extends t implements Function0<wn.c<Object>> {

        /* renamed from: a  reason: collision with root package name */
        public static final a f33835a = new a();

        a() {
            super(0);
        }

        @NotNull
        /* renamed from: a */
        public final wn.c<Object> invoke() {
            return new wn.h("com.sumsub.sns.core.data.model.ApplicantDataField", n0.b(h.class), new kotlin.reflect.d[]{n0.b(c.class), n0.b(d.class)}, new wn.c[]{c.a.f33839a, d.a.f33848a}, new Annotation[0]);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/h$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/h;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final /* synthetic */ m a() {
            return h.f33834a;
        }

        @NotNull
        public final wn.c<h> serializer() {
            return (wn.c) a().getValue();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 /2\u00020\u00012\u00020\u0002:\u0002\t\u0017B\u001f\u0012\u0006\u0010\u001d\u001a\u00020\n\u0012\u0006\u0010!\u001a\u00020\n\u0012\u0006\u0010'\u001a\u00020\u0010¢\u0006\u0004\b)\u0010*B=\b\u0017\u0012\u0006\u0010+\u001a\u00020\f\u0012\n\b\u0001\u0010\u001d\u001a\u0004\u0018\u00010\n\u0012\n\b\u0001\u0010!\u001a\u0004\u0018\u00010\n\u0012\b\b\u0001\u0010'\u001a\u00020\u0010\u0012\b\u0010-\u001a\u0004\u0018\u00010,¢\u0006\u0004\b)\u0010.J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006HÇ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\t\u0010\r\u001a\u00020\fHÖ\u0001J\u0013\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u0012\u001a\u00020\fHÖ\u0001J\u0019\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\fHÖ\u0001R \u0010\u001d\u001a\u00020\n8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001aR \u0010!\u001a\u00020\n8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u0018\u0012\u0004\b \u0010\u001c\u001a\u0004\b\u001f\u0010\u001aR \u0010'\u001a\u00020\u00108\u0006X\u0004¢\u0006\u0012\n\u0004\b\"\u0010#\u0012\u0004\b&\u0010\u001c\u001a\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020\n8VX\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u001a¨\u00060"}, d2 = {"Lcom/sumsub/sns/core/data/model/h$c;", "Lcom/sumsub/sns/core/data/model/h;", "Landroid/os/Parcelable;", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "writeToParcel", "b", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "getName$annotations", "()V", "name", "c", "g", "getDisplayName$annotations", "displayName", "d", "Z", "k", "()Z", "isRequired$annotations", "isRequired", "formItemId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;ZLkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    @j
    public static final class c extends h implements Parcelable {
        @NotNull
        public static final Parcelable.Creator<c> CREATOR = new C0550c();
        @NotNull
        public static final b Companion = new b((DefaultConstructorMarker) null);
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final String f33836b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final String f33837c;

        /* renamed from: d  reason: collision with root package name */
        private final boolean f33838d;

        @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/ApplicantDataField.CustomField.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/h$c;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        public static final class a implements i0<c> {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            public static final a f33839a;

            /* renamed from: b  reason: collision with root package name */
            public static final /* synthetic */ f f33840b;

            static {
                a aVar = new a();
                f33839a = aVar;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.ApplicantDataField.CustomField", aVar, 3);
                pluginGeneratedSerialDescriptor.k(AppMeasurementSdk.ConditionalUserProperty.NAME, false);
                pluginGeneratedSerialDescriptor.k("displayName", false);
                pluginGeneratedSerialDescriptor.k("required", false);
                f33840b = pluginGeneratedSerialDescriptor;
            }

            private a() {
            }

            @NotNull
            /* renamed from: a */
            public c deserialize(@NotNull yn.e eVar) {
                boolean z10;
                String str;
                String str2;
                int i10;
                f descriptor = getDescriptor();
                yn.c b10 = eVar.b(descriptor);
                if (b10.o()) {
                    String m10 = b10.m(descriptor, 0);
                    String m11 = b10.m(descriptor, 1);
                    str2 = m10;
                    z10 = b10.D(descriptor, 2);
                    str = m11;
                    i10 = 7;
                } else {
                    String str3 = null;
                    String str4 = null;
                    boolean z11 = false;
                    int i11 = 0;
                    boolean z12 = true;
                    while (z12) {
                        int n10 = b10.n(descriptor);
                        if (n10 == -1) {
                            z12 = false;
                        } else if (n10 == 0) {
                            str3 = b10.m(descriptor, 0);
                            i11 |= 1;
                        } else if (n10 == 1) {
                            str4 = b10.m(descriptor, 1);
                            i11 |= 2;
                        } else if (n10 == 2) {
                            z11 = b10.D(descriptor, 2);
                            i11 |= 4;
                        } else {
                            throw new r(n10);
                        }
                    }
                    str2 = str3;
                    z10 = z11;
                    str = str4;
                    i10 = i11;
                }
                b10.c(descriptor);
                return new c(i10, str2, str, z10, (z1) null);
            }

            @NotNull
            public wn.c<?>[] childSerializers() {
                e2 e2Var = e2.f43502a;
                return new wn.c[]{e2Var, e2Var, i.f43529a};
            }

            @NotNull
            public f getDescriptor() {
                return f33840b;
            }

            @NotNull
            public wn.c<?>[] typeParametersSerializers() {
                return i0.a.a(this);
            }

            /* renamed from: a */
            public void serialize(@NotNull yn.f fVar, @NotNull c cVar) {
                f descriptor = getDescriptor();
                yn.d b10 = fVar.b(descriptor);
                c.a(cVar, b10, descriptor);
                b10.c(descriptor);
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/h$c$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/h$c;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        public static final class b {
            private b() {
            }

            public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final wn.c<c> serializer() {
                return a.f33839a;
            }
        }

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        /* renamed from: com.sumsub.sns.core.data.model.h$c$c  reason: collision with other inner class name */
        public static final class C0550c implements Parcelable.Creator<c> {
            @NotNull
            /* renamed from: a */
            public final c createFromParcel(@NotNull Parcel parcel) {
                return new c(parcel.readString(), parcel.readString(), parcel.readInt() != 0);
            }

            @NotNull
            /* renamed from: a */
            public final c[] newArray(int i10) {
                return new c[i10];
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public /* synthetic */ c(int i10, String str, String str2, boolean z10, z1 z1Var) {
            super(i10, z1Var);
            if (7 != (i10 & 7)) {
                p1.a(i10, 7, a.f33839a.getDescriptor());
            }
            this.f33836b = str;
            this.f33837c = str2;
            this.f33838d = z10;
        }

        public static final void a(@NotNull c cVar, @NotNull yn.d dVar, @NotNull f fVar) {
            h.a(cVar, dVar, fVar);
            dVar.y(fVar, 0, cVar.f33836b);
            dVar.y(fVar, 1, cVar.f33837c);
            dVar.x(fVar, 2, cVar.f33838d);
        }

        @NotNull
        public String b() {
            return this.f33836b;
        }

        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.a(this.f33836b, cVar.f33836b) && Intrinsics.a(this.f33837c, cVar.f33837c) && this.f33838d == cVar.f33838d;
        }

        @NotNull
        public final String g() {
            return this.f33837c;
        }

        public int hashCode() {
            int hashCode = ((this.f33836b.hashCode() * 31) + this.f33837c.hashCode()) * 31;
            boolean z10 = this.f33838d;
            if (z10) {
                z10 = true;
            }
            return hashCode + (z10 ? 1 : 0);
        }

        @NotNull
        public final String i() {
            return this.f33836b;
        }

        public final boolean k() {
            return this.f33838d;
        }

        @NotNull
        public String toString() {
            return "CustomField(name=" + this.f33836b + ", displayName=" + this.f33837c + ", isRequired=" + this.f33838d + ')';
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeString(this.f33836b);
            parcel.writeString(this.f33837c);
            parcel.writeInt(this.f33838d ? 1 : 0);
        }

        public c(@NotNull String str, @NotNull String str2, boolean z10) {
            super((DefaultConstructorMarker) null);
            this.f33836b = str;
            this.f33837c = str2;
            this.f33838d = z10;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 S2\u00020\u00012\u00020\u0002:\u0002\t#BY\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\n¢\u0006\u0004\bM\u0010NBs\b\u0017\u0012\u0006\u0010O\u001a\u00020\u0019\u0012\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\n\u0012\u0010\b\u0001\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0013\u0012\n\b\u0001\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0001\u0010\u0017\u001a\u0004\u0018\u00010\n\u0012\b\u0010Q\u001a\u0004\u0018\u00010P¢\u0006\u0004\bM\u0010RJ!\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006HÇ\u0001J\b\u0010\u000b\u001a\u00020\nH\u0016J_\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\nHÆ\u0001J\t\u0010\u0018\u001a\u00020\nHÖ\u0001J\t\u0010\u001a\u001a\u00020\u0019HÖ\u0001J\u0013\u0010\u001d\u001a\u00020\u000e2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001e\u001a\u00020\u0019HÖ\u0001J\u0019\u0010\"\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u0019HÖ\u0001R \u0010\r\u001a\u00020\f8\u0006X\u0004¢\u0006\u0012\n\u0004\b#\u0010$\u0012\u0004\b'\u0010(\u001a\u0004\b%\u0010&R \u0010\u000f\u001a\u00020\u000e8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010)\u0012\u0004\b,\u0010(\u001a\u0004\b*\u0010+R\"\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0004¢\u0006\u0012\n\u0004\b-\u0010.\u0012\u0004\b1\u0010(\u001a\u0004\b/\u00100R\"\u0010\u0012\u001a\u0004\u0018\u00010\n8\u0006X\u0004¢\u0006\u0012\n\u0004\b2\u00103\u0012\u0004\b6\u0010(\u001a\u0004\b4\u00105R(\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00138\u0006X\u0004¢\u0006\u0012\n\u0004\b7\u00108\u0012\u0004\b;\u0010(\u001a\u0004\b9\u0010:R\"\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0004¢\u0006\u0012\n\u0004\b<\u0010=\u0012\u0004\b@\u0010(\u001a\u0004\b>\u0010?R\"\u0010\u0017\u001a\u0004\u0018\u00010\n8\u0006X\u0004¢\u0006\u0012\n\u0004\bA\u00103\u0012\u0004\bC\u0010(\u001a\u0004\bB\u00105R\u0011\u0010E\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\bD\u0010+R\u0011\u0010G\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\bF\u0010+R\u0011\u0010I\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\bH\u0010+R\u0011\u0010K\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\bJ\u0010+R\u0014\u0010L\u001a\u00020\n8VX\u0004¢\u0006\u0006\u001a\u0004\b#\u00105¨\u0006T"}, d2 = {"Lcom/sumsub/sns/core/data/model/h$d;", "Lcom/sumsub/sns/core/data/model/h;", "Landroid/os/Parcelable;", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "c", "Lcom/sumsub/sns/core/data/model/FieldName;", "name", "", "isRequired", "Lcom/sumsub/sns/core/data/model/FieldType;", "type", "mask", "", "masks", "Lcom/sumsub/sns/core/data/model/o;", "format", "placeholder", "toString", "", "hashCode", "", "other", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "writeToParcel", "b", "Lcom/sumsub/sns/core/data/model/FieldName;", "q", "()Lcom/sumsub/sns/core/data/model/FieldName;", "getName$annotations", "()V", "Z", "A", "()Z", "isRequired$annotations", "d", "Lcom/sumsub/sns/core/data/model/FieldType;", "u", "()Lcom/sumsub/sns/core/data/model/FieldType;", "getType$annotations", "e", "Ljava/lang/String;", "m", "()Ljava/lang/String;", "getMask$annotations", "f", "Ljava/util/List;", "o", "()Ljava/util/List;", "getMasks$annotations", "g", "Lcom/sumsub/sns/core/data/model/o;", "k", "()Lcom/sumsub/sns/core/data/model/o;", "getFormat$annotations", "h", "s", "getPlaceholder$annotations", "x", "isCoreRelated", "w", "isAddressRelated", "z", "isInfoRelated", "y", "isDateRelated", "formItemId", "<init>", "(Lcom/sumsub/sns/core/data/model/FieldName;ZLcom/sumsub/sns/core/data/model/FieldType;Ljava/lang/String;Ljava/util/List;Lcom/sumsub/sns/core/data/model/o;Ljava/lang/String;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILcom/sumsub/sns/core/data/model/FieldName;ZLcom/sumsub/sns/core/data/model/FieldType;Ljava/lang/String;Ljava/util/List;Lcom/sumsub/sns/core/data/model/o;Ljava/lang/String;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    @j
    public static final class d extends h implements Parcelable {
        @NotNull
        public static final Parcelable.Creator<d> CREATOR = new c();
        @NotNull
        public static final b Companion = new b((DefaultConstructorMarker) null);
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final FieldName f33841b;

        /* renamed from: c  reason: collision with root package name */
        private final boolean f33842c;

        /* renamed from: d  reason: collision with root package name */
        private final FieldType f33843d;

        /* renamed from: e  reason: collision with root package name */
        private final String f33844e;

        /* renamed from: f  reason: collision with root package name */
        private final List<String> f33845f;

        /* renamed from: g  reason: collision with root package name */
        private final o f33846g;

        /* renamed from: h  reason: collision with root package name */
        private final String f33847h;

        @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/ApplicantDataField.Field.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/h$d;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        public static final class a implements i0<d> {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            public static final a f33848a;

            /* renamed from: b  reason: collision with root package name */
            public static final /* synthetic */ f f33849b;

            static {
                a aVar = new a();
                f33848a = aVar;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.ApplicantDataField.Field", aVar, 7);
                pluginGeneratedSerialDescriptor.k(AppMeasurementSdk.ConditionalUserProperty.NAME, false);
                pluginGeneratedSerialDescriptor.k("required", false);
                pluginGeneratedSerialDescriptor.k(SessionDescription.ATTR_TYPE, true);
                pluginGeneratedSerialDescriptor.k("mask", true);
                pluginGeneratedSerialDescriptor.k("masks", true);
                pluginGeneratedSerialDescriptor.k("format", true);
                pluginGeneratedSerialDescriptor.k("placeholder", true);
                f33849b = pluginGeneratedSerialDescriptor;
            }

            private a() {
            }

            /* JADX WARNING: Code restructure failed: missing block: B:13:0x0092, code lost:
                r3 = 6;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:17:0x00ae, code lost:
                r3 = 6;
             */
            /* JADX WARNING: Multi-variable type inference failed */
            @org.jetbrains.annotations.NotNull
            /* renamed from: a */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public com.sumsub.sns.core.data.model.h.d deserialize(@org.jetbrains.annotations.NotNull yn.e r19) {
                /*
                    r18 = this;
                    kotlinx.serialization.descriptors.f r0 = r18.getDescriptor()
                    r1 = r19
                    yn.c r1 = r1.b(r0)
                    boolean r2 = r1.o()
                    r3 = 6
                    r4 = 5
                    r5 = 3
                    java.lang.String r6 = "com.sumsub.sns.core.data.model.FieldType"
                    r7 = 4
                    r8 = 2
                    r9 = 1
                    r10 = 0
                    r11 = 0
                    if (r2 == 0) goto L_0x0051
                    com.sumsub.sns.core.data.model.FieldName$a$a r2 = com.sumsub.sns.core.data.model.FieldName.a.C0544a.f33615a
                    java.lang.Object r2 = r1.z(r0, r10, r2, r11)
                    boolean r9 = r1.D(r0, r9)
                    kotlinx.serialization.internal.e0 r10 = new kotlinx.serialization.internal.e0
                    com.sumsub.sns.core.data.model.FieldType[] r12 = com.sumsub.sns.core.data.model.FieldType.values()
                    r10.<init>(r6, r12)
                    java.lang.Object r6 = r1.p(r0, r8, r10, r11)
                    kotlinx.serialization.internal.e2 r8 = kotlinx.serialization.internal.e2.f43502a
                    java.lang.Object r5 = r1.p(r0, r5, r8, r11)
                    kotlinx.serialization.internal.f r10 = new kotlinx.serialization.internal.f
                    r10.<init>(r8)
                    java.lang.Object r7 = r1.p(r0, r7, r10, r11)
                    com.sumsub.sns.core.data.model.o$e$a r10 = com.sumsub.sns.core.data.model.o.e.a.f33878a
                    java.lang.Object r4 = r1.p(r0, r4, r10, r11)
                    java.lang.Object r3 = r1.p(r0, r3, r8, r11)
                    r8 = 127(0x7f, float:1.78E-43)
                    r11 = r9
                    r9 = 127(0x7f, float:1.78E-43)
                    goto L_0x00ca
                L_0x0051:
                    r9 = r11
                    r10 = r9
                    r12 = r10
                    r13 = r12
                    r14 = r13
                    r15 = r14
                    r2 = 0
                    r11 = 0
                    r17 = 1
                L_0x005b:
                    if (r17 == 0) goto L_0x00c3
                    int r8 = r1.n(r0)
                    switch(r8) {
                        case -1: goto L_0x00bd;
                        case 0: goto L_0x00b0;
                        case 1: goto L_0x00a6;
                        case 2: goto L_0x0095;
                        case 3: goto L_0x008a;
                        case 4: goto L_0x007c;
                        case 5: goto L_0x0073;
                        case 6: goto L_0x006a;
                        default: goto L_0x0064;
                    }
                L_0x0064:
                    wn.r r0 = new wn.r
                    r0.<init>((int) r8)
                    throw r0
                L_0x006a:
                    kotlinx.serialization.internal.e2 r8 = kotlinx.serialization.internal.e2.f43502a
                    java.lang.Object r9 = r1.p(r0, r3, r8, r9)
                    r2 = r2 | 64
                    goto L_0x0093
                L_0x0073:
                    com.sumsub.sns.core.data.model.o$e$a r8 = com.sumsub.sns.core.data.model.o.e.a.f33878a
                    java.lang.Object r10 = r1.p(r0, r4, r8, r10)
                    r2 = r2 | 32
                    goto L_0x0093
                L_0x007c:
                    kotlinx.serialization.internal.f r8 = new kotlinx.serialization.internal.f
                    kotlinx.serialization.internal.e2 r3 = kotlinx.serialization.internal.e2.f43502a
                    r8.<init>(r3)
                    java.lang.Object r15 = r1.p(r0, r7, r8, r15)
                    r2 = r2 | 16
                    goto L_0x0092
                L_0x008a:
                    kotlinx.serialization.internal.e2 r3 = kotlinx.serialization.internal.e2.f43502a
                    java.lang.Object r14 = r1.p(r0, r5, r3, r14)
                    r2 = r2 | 8
                L_0x0092:
                    r3 = 6
                L_0x0093:
                    r8 = 2
                    goto L_0x005b
                L_0x0095:
                    kotlinx.serialization.internal.e0 r3 = new kotlinx.serialization.internal.e0
                    com.sumsub.sns.core.data.model.FieldType[] r8 = com.sumsub.sns.core.data.model.FieldType.values()
                    r3.<init>(r6, r8)
                    r8 = 2
                    java.lang.Object r13 = r1.p(r0, r8, r3, r13)
                    r2 = r2 | 4
                    goto L_0x00ae
                L_0x00a6:
                    r3 = 1
                    r8 = 2
                    boolean r11 = r1.D(r0, r3)
                    r2 = r2 | 2
                L_0x00ae:
                    r3 = 6
                    goto L_0x005b
                L_0x00b0:
                    r8 = 2
                    com.sumsub.sns.core.data.model.FieldName$a$a r3 = com.sumsub.sns.core.data.model.FieldName.a.C0544a.f33615a
                    r4 = 0
                    java.lang.Object r12 = r1.z(r0, r4, r3, r12)
                    r2 = r2 | 1
                    r3 = 6
                    r4 = 5
                    goto L_0x005b
                L_0x00bd:
                    r4 = 0
                    r8 = 2
                    r4 = 5
                    r17 = 0
                    goto L_0x005b
                L_0x00c3:
                    r3 = r9
                    r4 = r10
                    r6 = r13
                    r5 = r14
                    r7 = r15
                    r9 = r2
                    r2 = r12
                L_0x00ca:
                    r1.c(r0)
                    com.sumsub.sns.core.data.model.h$d r0 = new com.sumsub.sns.core.data.model.h$d
                    r10 = r2
                    com.sumsub.sns.core.data.model.FieldName r10 = (com.sumsub.sns.core.data.model.FieldName) r10
                    r12 = r6
                    com.sumsub.sns.core.data.model.FieldType r12 = (com.sumsub.sns.core.data.model.FieldType) r12
                    r13 = r5
                    java.lang.String r13 = (java.lang.String) r13
                    r14 = r7
                    java.util.List r14 = (java.util.List) r14
                    r15 = r4
                    com.sumsub.sns.core.data.model.o r15 = (com.sumsub.sns.core.data.model.o) r15
                    r16 = r3
                    java.lang.String r16 = (java.lang.String) r16
                    r17 = 0
                    r8 = r0
                    r8.<init>((int) r9, (com.sumsub.sns.core.data.model.FieldName) r10, (boolean) r11, (com.sumsub.sns.core.data.model.FieldType) r12, (java.lang.String) r13, (java.util.List) r14, (com.sumsub.sns.core.data.model.o) r15, (java.lang.String) r16, (kotlinx.serialization.internal.z1) r17)
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.h.d.a.deserialize(yn.e):com.sumsub.sns.core.data.model.h$d");
            }

            @NotNull
            public wn.c<?>[] childSerializers() {
                e2 e2Var = e2.f43502a;
                return new wn.c[]{FieldName.a.C0544a.f33615a, i.f43529a, xn.a.t(new e0("com.sumsub.sns.core.data.model.FieldType", FieldType.values())), xn.a.t(e2Var), xn.a.t(new kotlinx.serialization.internal.f(e2Var)), xn.a.t(o.e.a.f33878a), xn.a.t(e2Var)};
            }

            @NotNull
            public f getDescriptor() {
                return f33849b;
            }

            @NotNull
            public wn.c<?>[] typeParametersSerializers() {
                return i0.a.a(this);
            }

            /* renamed from: a */
            public void serialize(@NotNull yn.f fVar, @NotNull d dVar) {
                f descriptor = getDescriptor();
                yn.d b10 = fVar.b(descriptor);
                d.a(dVar, b10, descriptor);
                b10.c(descriptor);
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/h$d$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/h$d;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        public static final class b {
            private b() {
            }

            public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final wn.c<d> serializer() {
                return a.f33848a;
            }
        }

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class c implements Parcelable.Creator<d> {
            @NotNull
            /* renamed from: a */
            public final d createFromParcel(@NotNull Parcel parcel) {
                return new d(FieldName.valueOf(parcel.readString()), parcel.readInt() != 0, parcel.readInt() == 0 ? null : FieldType.valueOf(parcel.readString()), parcel.readString(), parcel.createStringArrayList(), (o) parcel.readParcelable(d.class.getClassLoader()), parcel.readString());
            }

            @NotNull
            /* renamed from: a */
            public final d[] newArray(int i10) {
                return new d[i10];
            }
        }

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        /* renamed from: com.sumsub.sns.core.data.model.h$d$d  reason: collision with other inner class name */
        public /* synthetic */ class C0551d {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f33850a;

            static {
                int[] iArr = new int[FieldName.values().length];
                iArr[FieldName.country.ordinal()] = 1;
                iArr[FieldName.street.ordinal()] = 2;
                iArr[FieldName.subStreet.ordinal()] = 3;
                iArr[FieldName.buildingNumber.ordinal()] = 4;
                iArr[FieldName.flatNumber.ordinal()] = 5;
                iArr[FieldName.town.ordinal()] = 6;
                iArr[FieldName.state.ordinal()] = 7;
                iArr[FieldName.postCode.ordinal()] = 8;
                f33850a = iArr;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public /* synthetic */ d(int i10, FieldName fieldName, boolean z10, FieldType fieldType, String str, List list, o oVar, String str2, z1 z1Var) {
            super(i10, z1Var);
            if (3 != (i10 & 3)) {
                p1.a(i10, 3, a.f33848a.getDescriptor());
            }
            this.f33841b = fieldName;
            this.f33842c = z10;
            if ((i10 & 4) == 0) {
                this.f33843d = null;
            } else {
                this.f33843d = fieldType;
            }
            if ((i10 & 8) == 0) {
                this.f33844e = null;
            } else {
                this.f33844e = str;
            }
            if ((i10 & 16) == 0) {
                this.f33845f = null;
            } else {
                this.f33845f = list;
            }
            if ((i10 & 32) == 0) {
                this.f33846g = null;
            } else {
                this.f33846g = oVar;
            }
            if ((i10 & 64) == 0) {
                this.f33847h = null;
            } else {
                this.f33847h = str2;
            }
        }

        public static /* synthetic */ d a(d dVar, FieldName fieldName, boolean z10, FieldType fieldType, String str, List<String> list, o oVar, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                fieldName = dVar.f33841b;
            }
            if ((i10 & 2) != 0) {
                z10 = dVar.f33842c;
            }
            boolean z11 = z10;
            if ((i10 & 4) != 0) {
                fieldType = dVar.f33843d;
            }
            FieldType fieldType2 = fieldType;
            if ((i10 & 8) != 0) {
                str = dVar.f33844e;
            }
            String str3 = str;
            if ((i10 & 16) != 0) {
                list = dVar.f33845f;
            }
            List<String> list2 = list;
            if ((i10 & 32) != 0) {
                oVar = dVar.f33846g;
            }
            o oVar2 = oVar;
            if ((i10 & 64) != 0) {
                str2 = dVar.f33847h;
            }
            return dVar.a(fieldName, z11, fieldType2, str3, list2, oVar2, str2);
        }

        public static final void a(@NotNull d dVar, @NotNull yn.d dVar2, @NotNull f fVar) {
            h.a(dVar, dVar2, fVar);
            boolean z10 = false;
            dVar2.e(fVar, 0, FieldName.a.C0544a.f33615a, dVar.f33841b);
            dVar2.x(fVar, 1, dVar.f33842c);
            if (dVar2.z(fVar, 2) || dVar.f33843d != null) {
                dVar2.i(fVar, 2, new e0("com.sumsub.sns.core.data.model.FieldType", FieldType.values()), dVar.f33843d);
            }
            if (dVar2.z(fVar, 3) || dVar.f33844e != null) {
                dVar2.i(fVar, 3, e2.f43502a, dVar.f33844e);
            }
            if (dVar2.z(fVar, 4) || dVar.f33845f != null) {
                dVar2.i(fVar, 4, new kotlinx.serialization.internal.f(e2.f43502a), dVar.f33845f);
            }
            if (dVar2.z(fVar, 5) || dVar.f33846g != null) {
                dVar2.i(fVar, 5, o.e.a.f33878a, dVar.f33846g);
            }
            if (dVar2.z(fVar, 6) || dVar.f33847h != null) {
                z10 = true;
            }
            if (z10) {
                dVar2.i(fVar, 6, e2.f43502a, dVar.f33847h);
            }
        }

        public final boolean A() {
            return this.f33842c;
        }

        @NotNull
        public final d a(@NotNull FieldName fieldName, boolean z10, FieldType fieldType, String str, List<String> list, o oVar, String str2) {
            return new d(fieldName, z10, fieldType, str, list, oVar, str2);
        }

        @NotNull
        public String b() {
            return this.f33841b.getValue();
        }

        @NotNull
        public String c() {
            return com.sumsub.sns.core.common.h.a((Object) this) + ", name=" + this.f33841b + ", type=" + this.f33843d;
        }

        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f33841b == dVar.f33841b && this.f33842c == dVar.f33842c && this.f33843d == dVar.f33843d && Intrinsics.a(this.f33844e, dVar.f33844e) && Intrinsics.a(this.f33845f, dVar.f33845f) && Intrinsics.a(this.f33846g, dVar.f33846g) && Intrinsics.a(this.f33847h, dVar.f33847h);
        }

        public int hashCode() {
            int hashCode = this.f33841b.hashCode() * 31;
            boolean z10 = this.f33842c;
            if (z10) {
                z10 = true;
            }
            int i10 = (hashCode + (z10 ? 1 : 0)) * 31;
            FieldType fieldType = this.f33843d;
            int i11 = 0;
            int hashCode2 = (i10 + (fieldType == null ? 0 : fieldType.hashCode())) * 31;
            String str = this.f33844e;
            int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            List<String> list = this.f33845f;
            int hashCode4 = (hashCode3 + (list == null ? 0 : list.hashCode())) * 31;
            o oVar = this.f33846g;
            int hashCode5 = (hashCode4 + (oVar == null ? 0 : oVar.hashCode())) * 31;
            String str2 = this.f33847h;
            if (str2 != null) {
                i11 = str2.hashCode();
            }
            return hashCode5 + i11;
        }

        public final o k() {
            return this.f33846g;
        }

        public final String m() {
            return this.f33844e;
        }

        public final List<String> o() {
            return this.f33845f;
        }

        @NotNull
        public final FieldName q() {
            return this.f33841b;
        }

        public final String s() {
            return this.f33847h;
        }

        @NotNull
        public String toString() {
            return "Field(name=" + this.f33841b + ", isRequired=" + this.f33842c + ", type=" + this.f33843d + ", mask=" + this.f33844e + ", masks=" + this.f33845f + ", format=" + this.f33846g + ", placeholder=" + this.f33847h + ')';
        }

        public final boolean w() {
            switch (C0551d.f33850a[this.f33841b.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    return true;
                default:
                    return false;
            }
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeString(this.f33841b.name());
            parcel.writeInt(this.f33842c ? 1 : 0);
            FieldType fieldType = this.f33843d;
            if (fieldType == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeString(fieldType.name());
            }
            parcel.writeString(this.f33844e);
            parcel.writeStringList(this.f33845f);
            parcel.writeParcelable(this.f33846g, i10);
            parcel.writeString(this.f33847h);
        }

        public final boolean x() {
            return i.a(this.f33841b.getValue());
        }

        public final boolean y() {
            FieldName fieldName = this.f33841b;
            if (fieldName == FieldName.dob || fieldName == FieldName.issuedDate || this.f33843d == FieldType.date) {
                return true;
            }
            return false;
        }

        public final boolean z() {
            return !x() && !w();
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ d(FieldName fieldName, boolean z10, FieldType fieldType, String str, List list, o oVar, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(fieldName, z10, (i10 & 4) != 0 ? null : fieldType, (i10 & 8) != 0 ? null : str, (i10 & 16) != 0 ? null : list, (i10 & 32) != 0 ? null : oVar, (i10 & 64) != 0 ? null : str2);
        }

        public d(@NotNull FieldName fieldName, boolean z10, FieldType fieldType, String str, List<String> list, o oVar, String str2) {
            super((DefaultConstructorMarker) null);
            this.f33841b = fieldName;
            this.f33842c = z10;
            this.f33843d = fieldType;
            this.f33844e = str;
            this.f33845f = list;
            this.f33846g = oVar;
            this.f33847h = str2;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\b\u0003B\t\b\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\u0001\u0002\t\n¨\u0006\u000b"}, d2 = {"Lcom/sumsub/sns/core/data/model/h$e;", "Lcom/sumsub/sns/core/data/model/h;", "", "b", "()Ljava/lang/String;", "formItemId", "<init>", "()V", "a", "Lcom/sumsub/sns/core/data/model/h$e$a;", "Lcom/sumsub/sns/core/data/model/h$e$b;", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static abstract class e extends h {

        @Metadata(bv = {}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\b\b\u0018\u00002\u00020\u0001:\u0001\u001dB+\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001e"}, d2 = {"Lcom/sumsub/sns/core/data/model/h$e$a;", "Lcom/sumsub/sns/core/data/model/h$e;", "", "toString", "", "hashCode", "", "other", "", "equals", "b", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "label", "c", "I", "g", "()I", "currentSelectedItem", "", "Lcom/sumsub/sns/core/data/model/h$e$a$a;", "d", "Ljava/util/List;", "h", "()Ljava/util/List;", "items", "<init>", "(Ljava/lang/String;ILjava/util/List;)V", "a", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        public static final class a extends e {

            /* renamed from: b  reason: collision with root package name */
            private final String f33851b;

            /* renamed from: c  reason: collision with root package name */
            private final int f33852c;
            @NotNull

            /* renamed from: d  reason: collision with root package name */
            private final List<C0552a> f33853d;

            @Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/sumsub/sns/core/data/model/h$e$a$a;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "id", "b", "d", "label", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            /* renamed from: com.sumsub.sns.core.data.model.h$e$a$a  reason: collision with other inner class name */
            public static final class C0552a {
                @NotNull

                /* renamed from: a  reason: collision with root package name */
                private final String f33854a;
                @NotNull

                /* renamed from: b  reason: collision with root package name */
                private final String f33855b;

                public C0552a(@NotNull String str, @NotNull String str2) {
                    this.f33854a = str;
                    this.f33855b = str2;
                }

                @NotNull
                public final String c() {
                    return this.f33854a;
                }

                @NotNull
                public final String d() {
                    return this.f33855b;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C0552a)) {
                        return false;
                    }
                    C0552a aVar = (C0552a) obj;
                    return Intrinsics.a(this.f33854a, aVar.f33854a) && Intrinsics.a(this.f33855b, aVar.f33855b);
                }

                public int hashCode() {
                    return (this.f33854a.hashCode() * 31) + this.f33855b.hashCode();
                }

                @NotNull
                public String toString() {
                    return "DropDownItem(id=" + this.f33854a + ", label=" + this.f33855b + ')';
                }
            }

            public a(String str, int i10, @NotNull List<C0552a> list) {
                super((DefaultConstructorMarker) null);
                this.f33851b = str;
                this.f33852c = i10;
                this.f33853d = list;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return Intrinsics.a(this.f33851b, aVar.f33851b) && this.f33852c == aVar.f33852c && Intrinsics.a(this.f33853d, aVar.f33853d);
            }

            public final int g() {
                return this.f33852c;
            }

            @NotNull
            public final List<C0552a> h() {
                return this.f33853d;
            }

            public int hashCode() {
                String str = this.f33851b;
                return ((((str == null ? 0 : str.hashCode()) * 31) + this.f33852c) * 31) + this.f33853d.hashCode();
            }

            public final String i() {
                return this.f33851b;
            }

            @NotNull
            public String toString() {
                return "Dropdown(label=" + this.f33851b + ", currentSelectedItem=" + this.f33852c + ", items=" + this.f33853d + ')';
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/sumsub/sns/core/data/model/h$e$b;", "Lcom/sumsub/sns/core/data/model/h$e;", "", "toString", "", "hashCode", "", "other", "", "equals", "", "b", "Ljava/lang/CharSequence;", "e", "()Ljava/lang/CharSequence;", "text", "<init>", "(Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        public static final class b extends e {
            @NotNull

            /* renamed from: b  reason: collision with root package name */
            private final CharSequence f33856b;

            public b(@NotNull CharSequence charSequence) {
                super((DefaultConstructorMarker) null);
                this.f33856b = charSequence;
            }

            @NotNull
            public final CharSequence e() {
                return this.f33856b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.a(this.f33856b, ((b) obj).f33856b);
            }

            public int hashCode() {
                return this.f33856b.hashCode();
            }

            @NotNull
            public String toString() {
                return "Text(text=" + this.f33856b + ')';
            }
        }

        private e() {
            super((DefaultConstructorMarker) null);
        }

        public /* synthetic */ e(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public String b() {
            return c();
        }
    }

    private h() {
    }

    public /* synthetic */ h(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static final void a(@NotNull h hVar, @NotNull yn.d dVar, @NotNull f fVar) {
    }

    @NotNull
    public abstract String b();

    @NotNull
    public String c() {
        return com.sumsub.sns.core.common.h.a((Object) this);
    }

    public /* synthetic */ h(int i10, z1 z1Var) {
    }
}
