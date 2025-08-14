package com.sumsub.sns.core.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0014\b\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0017\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u001f\u001a\u00020\b¢\u0006\u0004\b \u0010!J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\n\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u0019\u0010\u0013R\u0017\u0010\u001f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lcom/sumsub/sns/core/domain/model/c;", "Landroid/os/Parcelable;", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "a", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "step", "b", "f", "scene", "c", "e", "idDocType", "d", "Z", "h", "()Z", "isAction", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class c implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<c> CREATOR = new a();
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f34571a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f34572b;

    /* renamed from: c  reason: collision with root package name */
    private final String f34573c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f34574d;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a implements Parcelable.Creator<c> {
        @NotNull
        /* renamed from: a */
        public final c createFromParcel(@NotNull Parcel parcel) {
            return new c(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0);
        }

        @NotNull
        /* renamed from: a */
        public final c[] newArray(int i10) {
            return new c[i10];
        }
    }

    public c(@NotNull String str, @NotNull String str2, String str3, boolean z10) {
        this.f34571a = str;
        this.f34572b = str2;
        this.f34573c = str3;
        this.f34574d = z10;
    }

    public int describeContents() {
        return 0;
    }

    public final String e() {
        return this.f34573c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.a(this.f34571a, cVar.f34571a) && Intrinsics.a(this.f34572b, cVar.f34572b) && Intrinsics.a(this.f34573c, cVar.f34573c) && this.f34574d == cVar.f34574d;
    }

    @NotNull
    public final String f() {
        return this.f34572b;
    }

    @NotNull
    public final String g() {
        return this.f34571a;
    }

    public final boolean h() {
        return this.f34574d;
    }

    public int hashCode() {
        int hashCode = ((this.f34571a.hashCode() * 31) + this.f34572b.hashCode()) * 31;
        String str = this.f34573c;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        boolean z10 = this.f34574d;
        if (z10) {
            z10 = true;
        }
        return hashCode2 + (z10 ? 1 : 0);
    }

    @NotNull
    public String toString() {
        return "IntroParams(step=" + this.f34571a + ", scene=" + this.f34572b + ", idDocType=" + this.f34573c + ", isAction=" + this.f34574d + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        parcel.writeString(this.f34571a);
        parcel.writeString(this.f34572b);
        parcel.writeString(this.f34573c);
        parcel.writeInt(this.f34574d ? 1 : 0);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(String str, String str2, String str3, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? false : z10);
    }
}
