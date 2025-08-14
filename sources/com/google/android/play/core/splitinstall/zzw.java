package com.google.android.play.core.splitinstall;

final class zzw implements Runnable {
    final /* synthetic */ SplitInstallSessionState zza;
    final /* synthetic */ int zzb;
    final /* synthetic */ int zzc;
    final /* synthetic */ zzx zzd;

    zzw(zzx zzx, SplitInstallSessionState splitInstallSessionState, int i10, int i11) {
        this.zzd = zzx;
        this.zza = splitInstallSessionState;
        this.zzb = i10;
        this.zzc = i11;
    }

    public final void run() {
        zzx zzx = this.zzd;
        SplitInstallSessionState splitInstallSessionState = this.zza;
        zzx.zzm(new zza(splitInstallSessionState.sessionId(), this.zzb, this.zzc, splitInstallSessionState.bytesDownloaded(), splitInstallSessionState.totalBytesToDownload(), splitInstallSessionState.zzb(), splitInstallSessionState.zza(), splitInstallSessionState.resolutionIntent(), splitInstallSessionState.zzc()));
    }
}
