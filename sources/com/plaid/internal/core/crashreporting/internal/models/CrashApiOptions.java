package com.plaid.internal.core.crashreporting.internal.models;

import com.google.gson.annotations.SerializedName;
import com.plaid.internal.b0;
import com.plaid.internal.da;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/plaid/internal/core/crashreporting/internal/models/CrashApiOptions;", "", "projectId", "", "apiKey", "", "release", "(ILjava/lang/String;Ljava/lang/String;)V", "getApiKey", "()Ljava/lang/String;", "getProjectId", "()I", "getRelease", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "crash-reporting_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CrashApiOptions {
    @SerializedName("apiKey")
    @NotNull
    private final String apiKey;
    @SerializedName("projectName")
    private final int projectId;
    @SerializedName("release")
    private final String release;

    public CrashApiOptions(int i10, @NotNull String str, String str2) {
        this.projectId = i10;
        this.apiKey = str;
        this.release = str2;
    }

    public static /* synthetic */ CrashApiOptions copy$default(CrashApiOptions crashApiOptions, int i10, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = crashApiOptions.projectId;
        }
        if ((i11 & 2) != 0) {
            str = crashApiOptions.apiKey;
        }
        if ((i11 & 4) != 0) {
            str2 = crashApiOptions.release;
        }
        return crashApiOptions.copy(i10, str, str2);
    }

    public final int component1() {
        return this.projectId;
    }

    @NotNull
    public final String component2() {
        return this.apiKey;
    }

    public final String component3() {
        return this.release;
    }

    @NotNull
    public final CrashApiOptions copy(int i10, @NotNull String str, String str2) {
        return new CrashApiOptions(i10, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CrashApiOptions)) {
            return false;
        }
        CrashApiOptions crashApiOptions = (CrashApiOptions) obj;
        return this.projectId == crashApiOptions.projectId && Intrinsics.a(this.apiKey, crashApiOptions.apiKey) && Intrinsics.a(this.release, crashApiOptions.release);
    }

    @NotNull
    public final String getApiKey() {
        return this.apiKey;
    }

    public final int getProjectId() {
        return this.projectId;
    }

    public final String getRelease() {
        return this.release;
    }

    public int hashCode() {
        int a10 = b0.a(this.apiKey, this.projectId * 31, 31);
        String str = this.release;
        return a10 + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        StringBuilder a10 = da.a("CrashApiOptions(projectId=");
        a10.append(this.projectId);
        a10.append(", apiKey=");
        a10.append(this.apiKey);
        a10.append(", release=");
        a10.append(this.release);
        a10.append(')');
        return a10.toString();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CrashApiOptions(int i10, String str, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, str, (i11 & 4) != 0 ? null : str2);
    }
}
