package com.sumsub.sns.core.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.remoteconfig.RemoteConfigComponent;
import com.sumsub.sns.core.data.source.dynamic.b;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.s0;
import kotlinx.serialization.descriptors.e;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.descriptors.h;
import org.jetbrains.annotations.NotNull;
import wn.c;
import wn.j;

@Metadata(bv = {}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\"\b\b\u0018\u0000 42\u00020\u0001:\u0003\u000656B\u000f\u0012\u0006\u0010\u001a\u001a\u00020\u0003¢\u0006\u0004\b2\u00103J\u001c\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007J\u001c\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003J\t\u0010\n\u001a\u00020\u0003HÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u0011\u001a\u00020\u000bHÖ\u0001J\u0019\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000bHÖ\u0001R\u0017\u0010\u001a\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001d\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001f\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001cR\u0011\u0010!\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b \u0010\u001cR\u0011\u0010#\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\"\u0010\u001cR\u0011\u0010%\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b$\u0010\u001cR\u0011\u0010'\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b&\u0010\u001cR\u0011\u0010)\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b(\u0010\u001cR\u0011\u0010+\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b*\u0010\u001cR\u0011\u0010-\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b,\u0010\u001cR\u0011\u0010/\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b.\u0010\u001cR\u0011\u00101\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b0\u0010\u0019¨\u00067"}, d2 = {"Lcom/sumsub/sns/core/data/model/DocumentType;", "Landroid/os/Parcelable;", "", "", "map", "", "a", "Lcom/sumsub/sns/core/data/source/dynamic/b$c;", "strings", "scene", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "value", "e", "()Z", "isEKyc", "g", "isIdentity", "k", "isSelfie", "h", "isPOA", "d", "isApplicantData", "i", "isPhoneVerification", "f", "isEmailVerification", "j", "isQuestionnaireVerification", "m", "isVideoIdent", "l", "isSupported", "b", "iconName", "<init>", "(Ljava/lang/String;)V", "Companion", "DocSetType", "IdentityDocItemType", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j(with = a.C0543a.class)
public final class DocumentType implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<DocumentType> CREATOR = new b();
    @NotNull
    public static final a Companion = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f33612a;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/sumsub/sns/core/data/model/DocumentType$DocSetType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "IDENTITY", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum DocSetType {
        IDENTITY("IDENTITY");
        
        @NotNull
        private final String value;

        private DocSetType(String str) {
            this.value = str;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/sumsub/sns/core/data/model/DocumentType$IdentityDocItemType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "PASSPORT", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum IdentityDocItemType {
        PASSPORT("PASSPORT");
        
        @NotNull
        private final String value;

        private IdentityDocItemType(String str) {
            this.value = str;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u000f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006HÆ\u0001R\u0014\u0010\b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\tR\u0014\u0010\r\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\r\u0010\tR\u0014\u0010\u000e\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u000e\u0010\tR\u0014\u0010\u000f\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u000f\u0010\tR\u0014\u0010\u0010\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0010\u0010\tR\u0014\u0010\u0011\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0011\u0010\tR\u0014\u0010\u0012\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0012\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/sumsub/sns/core/data/model/DocumentType$a;", "", "", "value", "Lcom/sumsub/sns/core/data/model/DocumentType;", "a", "Lwn/c;", "serializer", "TYPE_APPLICANT_DATA", "Ljava/lang/String;", "TYPE_EMAIL_VERIFICATION", "TYPE_E_KYC", "TYPE_IDENTITY", "TYPE_INVESTABILITY", "TYPE_PHONE_VERIFICATION", "TYPE_POA", "TYPE_QUESTIONNAIRE_VERIFICATION", "TYPE_SELFIE", "TYPE_VIDEOIDENT", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {

        @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016R\u001a\u0010\u000f\u001a\u00020\n8\u0016X\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/sumsub/sns/core/data/model/DocumentType$a$a;", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/DocumentType;", "Lyn/f;", "encoder", "value", "", "a", "Lyn/e;", "decoder", "Lkotlinx/serialization/descriptors/f;", "b", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        /* renamed from: com.sumsub.sns.core.data.model.DocumentType$a$a  reason: collision with other inner class name */
        public static final class C0543a implements c<DocumentType> {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            public static final C0543a f33613a = new C0543a();
            @NotNull

            /* renamed from: b  reason: collision with root package name */
            private static final f f33614b = h.a("DocumentType", e.i.f43434a);

            private C0543a() {
            }

            /* renamed from: a */
            public void serialize(@NotNull yn.f fVar, @NotNull DocumentType documentType) {
                fVar.G(documentType.c());
            }

            @NotNull
            public f getDescriptor() {
                return f33614b;
            }

            @NotNull
            /* renamed from: a */
            public DocumentType deserialize(@NotNull yn.e eVar) {
                return DocumentType.Companion.a(eVar.A());
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DocumentType a(String str) {
            boolean z10;
            boolean z11;
            boolean z12;
            boolean z13;
            boolean z14;
            boolean z15;
            boolean z16;
            boolean z17 = true;
            if (str == null || !r.R(str, "SELFIE", false, 2, (Object) null)) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!z10) {
                if (str == null || !r.R(str, "IDENTITY", false, 2, (Object) null)) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (!z11) {
                    if (str == null || !r.R(str, "APPLICANT_DATA", false, 2, (Object) null)) {
                        z12 = false;
                    } else {
                        z12 = true;
                    }
                    if (!z12) {
                        if (str == null || !r.R(str, "PROOF_OF_RESIDENCE", false, 2, (Object) null)) {
                            z13 = false;
                        } else {
                            z13 = true;
                        }
                        if (!z13) {
                            if (str == null || !r.R(str, "INVESTABILITY", false, 2, (Object) null)) {
                                z14 = false;
                            } else {
                                z14 = true;
                            }
                            if (!z14) {
                                if (str == null || !r.R(str, "EMAIL_VERIFICATION", false, 2, (Object) null)) {
                                    z15 = false;
                                } else {
                                    z15 = true;
                                }
                                if (!z15) {
                                    if (str == null || !r.R(str, "PHONE_VERIFICATION", false, 2, (Object) null)) {
                                        z16 = false;
                                    } else {
                                        z16 = true;
                                    }
                                    if (!z16) {
                                        if (str == null || !r.R(str, "QUESTIONNAIRE", false, 2, (Object) null)) {
                                            z17 = false;
                                        }
                                        if (!z17) {
                                            if (str != null) {
                                                return new DocumentType(str);
                                            }
                                            throw new IllegalArgumentException("Null document type");
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return new DocumentType(str);
        }

        @NotNull
        public final c<DocumentType> serializer() {
            return C0543a.f33613a;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class b implements Parcelable.Creator<DocumentType> {
        @NotNull
        /* renamed from: a */
        public final DocumentType createFromParcel(@NotNull Parcel parcel) {
            return new DocumentType(parcel.readString());
        }

        @NotNull
        /* renamed from: a */
        public final DocumentType[] newArray(int i10) {
            return new DocumentType[i10];
        }
    }

    public DocumentType(@NotNull String str) {
        this.f33612a = str;
    }

    @NotNull
    public final CharSequence a(b.c cVar) {
        return cVar == null ? "" : a(cVar.d());
    }

    @NotNull
    public final String b() {
        return "DocType/" + this.f33612a;
    }

    @NotNull
    public final String c() {
        return this.f33612a;
    }

    public final boolean d() {
        return r.R(this.f33612a, "APPLICANT_DATA", false, 2, (Object) null);
    }

    public int describeContents() {
        return 0;
    }

    public final boolean e() {
        return r.R(this.f33612a, "E_KYC", false, 2, (Object) null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DocumentType) && Intrinsics.a(this.f33612a, ((DocumentType) obj).f33612a);
    }

    public final boolean f() {
        return r.R(this.f33612a, "EMAIL_VERIFICATION", false, 2, (Object) null);
    }

    public final boolean g() {
        return r.R(this.f33612a, "IDENTITY", false, 2, (Object) null);
    }

    public final boolean h() {
        return r.R(this.f33612a, "PROOF_OF_RESIDENCE", false, 2, (Object) null);
    }

    public int hashCode() {
        return this.f33612a.hashCode();
    }

    public final boolean i() {
        return r.R(this.f33612a, "PHONE_VERIFICATION", false, 2, (Object) null);
    }

    public final boolean j() {
        return r.R(this.f33612a, "QUESTIONNAIRE", false, 2, (Object) null);
    }

    public final boolean k() {
        return r.R(this.f33612a, "SELFIE", false, 2, (Object) null);
    }

    public final boolean l() {
        if (g() || k() || h() || d() || i() || f() || j() || e()) {
            return true;
        }
        return false;
    }

    public final boolean m() {
        return r.R(this.f33612a, "VIDEO_IDENT", false, 2, (Object) null);
    }

    @NotNull
    public String toString() {
        return "DocumentType(value=" + this.f33612a + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        parcel.writeString(this.f33612a);
    }

    private final CharSequence a(Map<String, String> map) {
        s0 s0Var = s0.f39155a;
        String str = map.get(String.format("sns_step_%s_title", Arrays.copyOf(new Object[]{this.f33612a}, 1)));
        if (str == null || str.length() == 0) {
            if (g()) {
                str = map.get(String.format("sns_step_%s_title", Arrays.copyOf(new Object[]{"IDENTITY"}, 1)));
            } else if (k()) {
                str = map.get(String.format("sns_step_%s_title", Arrays.copyOf(new Object[]{"SELFIE"}, 1)));
            } else if (d()) {
                str = map.get(String.format("sns_step_%s_title", Arrays.copyOf(new Object[]{"APPLICANT_DATA"}, 1)));
            } else {
                str = this.f33612a;
            }
        }
        return str != null ? str : this.f33612a;
    }

    @NotNull
    public final CharSequence a(b.c cVar, String str) {
        String str2;
        String str3;
        String str4;
        if (cVar == null) {
            return "";
        }
        boolean z10 = false;
        if (str != null) {
            s0 s0Var = s0.f39155a;
            str2 = String.format("sns_step_%s_%s_prompt", Arrays.copyOf(new Object[]{this.f33612a, str}, 2));
            str3 = String.format("sns_step_%s_prompt", Arrays.copyOf(new Object[]{this.f33612a}, 1));
            str4 = String.format("sns_step_%s_prompt", Arrays.copyOf(new Object[]{RemoteConfigComponent.DEFAULTS_FILE_NAME}, 1));
        } else {
            s0 s0Var2 = s0.f39155a;
            str2 = String.format("sns_step_%s_prompt", Arrays.copyOf(new Object[]{this.f33612a}, 1));
            str3 = String.format("sns_step_%s_prompt", Arrays.copyOf(new Object[]{this.f33612a}, 1));
            str4 = String.format("sns_step_%s_prompt", Arrays.copyOf(new Object[]{RemoteConfigComponent.DEFAULTS_FILE_NAME}, 1));
        }
        String a10 = cVar.a(str2, str3, str4);
        if (a10.length() > 0) {
            z10 = true;
        }
        if (!z10) {
            a10 = null;
        }
        return a10 != null ? a10 : this.f33612a;
    }
}
