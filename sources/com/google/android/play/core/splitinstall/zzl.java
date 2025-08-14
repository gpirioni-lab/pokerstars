package com.google.android.play.core.splitinstall;

import android.app.Activity;
import android.content.IntentSender;
import androidx.annotation.NonNull;
import com.google.android.play.core.common.IntentSenderForResultStarter;
import com.google.android.play.core.internal.zzco;
import com.google.android.play.core.tasks.Task;
import java.util.List;
import java.util.Locale;
import java.util.Set;

final class zzl implements SplitInstallManager {
    private final zzco zza;
    private final zzco zzb;
    private final zzco zzc;

    zzl(zzco zzco, zzco zzco2, zzco zzco3) {
        this.zza = zzco;
        this.zzb = zzco2;
        this.zzc = zzco3;
    }

    private final SplitInstallManager zzc() {
        if (this.zzc.zza() == null) {
            return (SplitInstallManager) this.zza.zza();
        }
        return (SplitInstallManager) this.zzb.zza();
    }

    @NonNull
    public final Task<Void> cancelInstall(int i10) {
        return zzc().cancelInstall(i10);
    }

    @NonNull
    public final Task<Void> deferredInstall(List<String> list) {
        return zzc().deferredInstall(list);
    }

    @NonNull
    public final Task<Void> deferredLanguageInstall(List<Locale> list) {
        return zzc().deferredLanguageInstall(list);
    }

    @NonNull
    public final Task<Void> deferredLanguageUninstall(List<Locale> list) {
        return zzc().deferredLanguageUninstall(list);
    }

    @NonNull
    public final Task<Void> deferredUninstall(List<String> list) {
        return zzc().deferredUninstall(list);
    }

    @NonNull
    public final Set<String> getInstalledLanguages() {
        return zzc().getInstalledLanguages();
    }

    @NonNull
    public final Set<String> getInstalledModules() {
        return zzc().getInstalledModules();
    }

    @NonNull
    public final Task<SplitInstallSessionState> getSessionState(int i10) {
        return zzc().getSessionState(i10);
    }

    @NonNull
    public final Task<List<SplitInstallSessionState>> getSessionStates() {
        return zzc().getSessionStates();
    }

    public final void registerListener(@NonNull SplitInstallStateUpdatedListener splitInstallStateUpdatedListener) {
        zzc().registerListener(splitInstallStateUpdatedListener);
    }

    public final boolean startConfirmationDialogForResult(@NonNull SplitInstallSessionState splitInstallSessionState, @NonNull Activity activity, int i10) throws IntentSender.SendIntentException {
        return zzc().startConfirmationDialogForResult(splitInstallSessionState, activity, i10);
    }

    public final Task<Integer> startInstall(@NonNull SplitInstallRequest splitInstallRequest) {
        return zzc().startInstall(splitInstallRequest);
    }

    public final void unregisterListener(@NonNull SplitInstallStateUpdatedListener splitInstallStateUpdatedListener) {
        zzc().unregisterListener(splitInstallStateUpdatedListener);
    }

    public final void zza(@NonNull SplitInstallStateUpdatedListener splitInstallStateUpdatedListener) {
        zzc().zza(splitInstallStateUpdatedListener);
    }

    public final void zzb(@NonNull SplitInstallStateUpdatedListener splitInstallStateUpdatedListener) {
        zzc().zzb(splitInstallStateUpdatedListener);
    }

    public final boolean startConfirmationDialogForResult(@NonNull SplitInstallSessionState splitInstallSessionState, @NonNull IntentSenderForResultStarter intentSenderForResultStarter, int i10) throws IntentSender.SendIntentException {
        return zzc().startConfirmationDialogForResult(splitInstallSessionState, intentSenderForResultStarter, i10);
    }
}
