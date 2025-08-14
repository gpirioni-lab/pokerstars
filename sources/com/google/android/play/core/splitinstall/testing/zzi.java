package com.google.android.play.core.splitinstall.testing;

import com.google.android.play.core.splitinstall.SplitInstallSessionState;
import java.util.ArrayList;
import java.util.List;

public final /* synthetic */ class zzi implements zzp {
    public final /* synthetic */ Integer zza;
    public final /* synthetic */ int zzb;
    public final /* synthetic */ int zzc;
    public final /* synthetic */ Long zzd;
    public final /* synthetic */ Long zze;
    public final /* synthetic */ List zzf;
    public final /* synthetic */ List zzg;

    public /* synthetic */ zzi(Integer num, int i10, int i11, Long l10, Long l11, List list, List list2) {
        this.zza = num;
        this.zzb = i10;
        this.zzc = i11;
        this.zzd = l10;
        this.zze = l11;
        this.zzf = list;
        this.zzg = list2;
    }

    public final SplitInstallSessionState zza(SplitInstallSessionState splitInstallSessionState) {
        SplitInstallSessionState splitInstallSessionState2;
        int i10;
        long j10;
        long j11;
        List<String> list;
        List<String> list2;
        Integer num = this.zza;
        int i11 = this.zzb;
        int i12 = this.zzc;
        Long l10 = this.zzd;
        Long l11 = this.zze;
        List<String> list3 = this.zzf;
        List<String> list4 = this.zzg;
        int i13 = FakeSplitInstallManager.zza;
        if (splitInstallSessionState == null) {
            splitInstallSessionState2 = SplitInstallSessionState.create(0, 0, 0, 0, 0, new ArrayList(), new ArrayList());
        } else {
            splitInstallSessionState2 = splitInstallSessionState;
        }
        if (num == null) {
            i10 = splitInstallSessionState2.sessionId();
        } else {
            i10 = num.intValue();
        }
        if (l10 == null) {
            j10 = splitInstallSessionState2.bytesDownloaded();
        } else {
            j10 = l10.longValue();
        }
        if (l11 == null) {
            j11 = splitInstallSessionState2.totalBytesToDownload();
        } else {
            j11 = l11.longValue();
        }
        if (list3 == null) {
            list = splitInstallSessionState2.moduleNames();
        } else {
            list = list3;
        }
        if (list4 == null) {
            list2 = splitInstallSessionState2.languages();
        } else {
            list2 = list4;
        }
        return SplitInstallSessionState.create(i10, i11, i12, j10, j11, list, list2);
    }
}
