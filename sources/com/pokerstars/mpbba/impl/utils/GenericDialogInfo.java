package com.pokerstars.mpbba.impl.utils;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class GenericDialogInfo {
    private final boolean rebootOnCancel;
    @NotNull
    private final String screenId;
    @NotNull
    private final String screenIdForSettings;
    private final boolean sendCustomCloseMsg;
    private final boolean updateUserInfo;

    public GenericDialogInfo(@NotNull String str, @NotNull String str2, boolean z10, boolean z11, boolean z12) {
        this.screenId = str;
        this.screenIdForSettings = str2;
        this.rebootOnCancel = z10;
        this.sendCustomCloseMsg = z11;
        this.updateUserInfo = z12;
    }

    public static /* synthetic */ GenericDialogInfo copy$default(GenericDialogInfo genericDialogInfo, String str, String str2, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = genericDialogInfo.screenId;
        }
        if ((i10 & 2) != 0) {
            str2 = genericDialogInfo.screenIdForSettings;
        }
        String str3 = str2;
        if ((i10 & 4) != 0) {
            z10 = genericDialogInfo.rebootOnCancel;
        }
        boolean z13 = z10;
        if ((i10 & 8) != 0) {
            z11 = genericDialogInfo.sendCustomCloseMsg;
        }
        boolean z14 = z11;
        if ((i10 & 16) != 0) {
            z12 = genericDialogInfo.updateUserInfo;
        }
        return genericDialogInfo.copy(str, str3, z13, z14, z12);
    }

    @NotNull
    public final String component1() {
        return this.screenId;
    }

    @NotNull
    public final String component2() {
        return this.screenIdForSettings;
    }

    public final boolean component3() {
        return this.rebootOnCancel;
    }

    public final boolean component4() {
        return this.sendCustomCloseMsg;
    }

    public final boolean component5() {
        return this.updateUserInfo;
    }

    @NotNull
    public final GenericDialogInfo copy(@NotNull String str, @NotNull String str2, boolean z10, boolean z11, boolean z12) {
        return new GenericDialogInfo(str, str2, z10, z11, z12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GenericDialogInfo)) {
            return false;
        }
        GenericDialogInfo genericDialogInfo = (GenericDialogInfo) obj;
        return Intrinsics.a(this.screenId, genericDialogInfo.screenId) && Intrinsics.a(this.screenIdForSettings, genericDialogInfo.screenIdForSettings) && this.rebootOnCancel == genericDialogInfo.rebootOnCancel && this.sendCustomCloseMsg == genericDialogInfo.sendCustomCloseMsg && this.updateUserInfo == genericDialogInfo.updateUserInfo;
    }

    public final boolean getRebootOnCancel() {
        return this.rebootOnCancel;
    }

    @NotNull
    public final String getScreenId() {
        return this.screenId;
    }

    @NotNull
    public final String getScreenIdForSettings() {
        return this.screenIdForSettings;
    }

    public final boolean getSendCustomCloseMsg() {
        return this.sendCustomCloseMsg;
    }

    public final boolean getUpdateUserInfo() {
        return this.updateUserInfo;
    }

    public int hashCode() {
        int hashCode = ((this.screenId.hashCode() * 31) + this.screenIdForSettings.hashCode()) * 31;
        boolean z10 = this.rebootOnCancel;
        boolean z11 = true;
        if (z10) {
            z10 = true;
        }
        int i10 = (hashCode + (z10 ? 1 : 0)) * 31;
        boolean z12 = this.sendCustomCloseMsg;
        if (z12) {
            z12 = true;
        }
        int i11 = (i10 + (z12 ? 1 : 0)) * 31;
        boolean z13 = this.updateUserInfo;
        if (!z13) {
            z11 = z13;
        }
        return i11 + (z11 ? 1 : 0);
    }

    @NotNull
    public String toString() {
        String str = this.screenId;
        String str2 = this.screenIdForSettings;
        boolean z10 = this.rebootOnCancel;
        boolean z11 = this.sendCustomCloseMsg;
        boolean z12 = this.updateUserInfo;
        return "GenericDialogInfo(screenId=" + str + ", screenIdForSettings=" + str2 + ", rebootOnCancel=" + z10 + ", sendCustomCloseMsg=" + z11 + ", updateUserInfo=" + z12 + ")";
    }
}
