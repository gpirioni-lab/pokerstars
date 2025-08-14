package com.sumsub.sns.core.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0019\b\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b.\u0010/J\b\u0010\u0003\u001a\u00020\u0002H\u0016JO\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001J\t\u0010\u000f\u001a\u00020\u000eHÖ\u0001J\u0013\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0013\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u000eHÖ\u0001R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010!R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0011\u0010-\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b,\u0010+¨\u00060"}, d2 = {"Lcom/sumsub/sns/core/data/model/m;", "Landroid/os/Parcelable;", "", "toString", "Ljava/io/File;", "document", "raw", "country", "type", "Lcom/sumsub/sns/core/data/model/IdentitySide;", "side", "", "sent", "a", "", "hashCode", "", "other", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "Ljava/io/File;", "h", "()Ljava/io/File;", "b", "i", "c", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "d", "l", "e", "Lcom/sumsub/sns/core/data/model/IdentitySide;", "k", "()Lcom/sumsub/sns/core/data/model/IdentitySide;", "f", "Z", "j", "()Z", "m", "isEmpty", "<init>", "(Ljava/io/File;Ljava/io/File;Ljava/lang/String;Ljava/lang/String;Lcom/sumsub/sns/core/data/model/IdentitySide;Z)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class m implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<m> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private final File f33865a;

    /* renamed from: b  reason: collision with root package name */
    private final File f33866b;

    /* renamed from: c  reason: collision with root package name */
    private final String f33867c;

    /* renamed from: d  reason: collision with root package name */
    private final String f33868d;

    /* renamed from: e  reason: collision with root package name */
    private final IdentitySide f33869e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f33870f;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a implements Parcelable.Creator<m> {
        @NotNull
        /* renamed from: a */
        public final m createFromParcel(@NotNull Parcel parcel) {
            return new m((File) parcel.readSerializable(), (File) parcel.readSerializable(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : IdentitySide.valueOf(parcel.readString()), parcel.readInt() != 0);
        }

        @NotNull
        /* renamed from: a */
        public final m[] newArray(int i10) {
            return new m[i10];
        }
    }

    public m() {
        this((File) null, (File) null, (String) null, (String) null, (IdentitySide) null, false, 63, (DefaultConstructorMarker) null);
    }

    public m(File file, File file2, String str, String str2, IdentitySide identitySide, boolean z10) {
        this.f33865a = file;
        this.f33866b = file2;
        this.f33867c = str;
        this.f33868d = str2;
        this.f33869e = identitySide;
        this.f33870f = z10;
    }

    public static /* synthetic */ m a(m mVar, File file, File file2, String str, String str2, IdentitySide identitySide, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            file = mVar.f33865a;
        }
        if ((i10 & 2) != 0) {
            file2 = mVar.f33866b;
        }
        File file3 = file2;
        if ((i10 & 4) != 0) {
            str = mVar.f33867c;
        }
        String str3 = str;
        if ((i10 & 8) != 0) {
            str2 = mVar.f33868d;
        }
        String str4 = str2;
        if ((i10 & 16) != 0) {
            identitySide = mVar.f33869e;
        }
        IdentitySide identitySide2 = identitySide;
        if ((i10 & 32) != 0) {
            z10 = mVar.f33870f;
        }
        return mVar.a(file, file3, str3, str4, identitySide2, z10);
    }

    @NotNull
    public final m a(File file, File file2, String str, String str2, IdentitySide identitySide, boolean z10) {
        return new m(file, file2, str, str2, identitySide, z10);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.a(this.f33865a, mVar.f33865a) && Intrinsics.a(this.f33866b, mVar.f33866b) && Intrinsics.a(this.f33867c, mVar.f33867c) && Intrinsics.a(this.f33868d, mVar.f33868d) && this.f33869e == mVar.f33869e && this.f33870f == mVar.f33870f;
    }

    public final File h() {
        return this.f33865a;
    }

    public int hashCode() {
        File file = this.f33865a;
        int i10 = 0;
        int hashCode = (file == null ? 0 : file.hashCode()) * 31;
        File file2 = this.f33866b;
        int hashCode2 = (hashCode + (file2 == null ? 0 : file2.hashCode())) * 31;
        String str = this.f33867c;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f33868d;
        int hashCode4 = (hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        IdentitySide identitySide = this.f33869e;
        if (identitySide != null) {
            i10 = identitySide.hashCode();
        }
        int i11 = (hashCode4 + i10) * 31;
        boolean z10 = this.f33870f;
        if (z10) {
            z10 = true;
        }
        return i11 + (z10 ? 1 : 0);
    }

    public final File i() {
        return this.f33866b;
    }

    public final boolean j() {
        return this.f33870f;
    }

    public final IdentitySide k() {
        return this.f33869e;
    }

    public final String l() {
        return this.f33868d;
    }

    public final boolean m() {
        return this.f33865a == null || this.f33866b == null;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("type=");
        sb2.append(this.f33868d);
        sb2.append(", document=");
        File file = this.f33865a;
        String str = null;
        sb2.append(file != null ? file.getAbsolutePath() : null);
        sb2.append(", raw=");
        File file2 = this.f33866b;
        sb2.append(file2 != null ? file2.getAbsolutePath() : null);
        sb2.append(", side=");
        IdentitySide identitySide = this.f33869e;
        if (identitySide != null) {
            str = identitySide.getValue();
        }
        sb2.append(str);
        return sb2.toString();
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        parcel.writeSerializable(this.f33865a);
        parcel.writeSerializable(this.f33866b);
        parcel.writeString(this.f33867c);
        parcel.writeString(this.f33868d);
        IdentitySide identitySide = this.f33869e;
        if (identitySide == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(identitySide.name());
        }
        parcel.writeInt(this.f33870f ? 1 : 0);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ m(java.io.File r5, java.io.File r6, java.lang.String r7, java.lang.String r8, com.sumsub.sns.core.data.model.IdentitySide r9, boolean r10, int r11, kotlin.jvm.internal.DefaultConstructorMarker r12) {
        /*
            r4 = this;
            r12 = r11 & 1
            r0 = 0
            if (r12 == 0) goto L_0x0007
            r12 = r0
            goto L_0x0008
        L_0x0007:
            r12 = r5
        L_0x0008:
            r5 = r11 & 2
            if (r5 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r6
        L_0x000f:
            r5 = r11 & 4
            if (r5 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r7
        L_0x0016:
            r5 = r11 & 8
            if (r5 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r8
        L_0x001d:
            r5 = r11 & 16
            if (r5 == 0) goto L_0x0022
            goto L_0x0023
        L_0x0022:
            r0 = r9
        L_0x0023:
            r5 = r11 & 32
            if (r5 == 0) goto L_0x002a
            r10 = 0
            r11 = 0
            goto L_0x002b
        L_0x002a:
            r11 = r10
        L_0x002b:
            r5 = r4
            r6 = r12
            r7 = r1
            r8 = r2
            r9 = r3
            r10 = r0
            r5.<init>(r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.m.<init>(java.io.File, java.io.File, java.lang.String, java.lang.String, com.sumsub.sns.core.data.model.IdentitySide, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
