package com.google.android.play.core.splitinstall;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.google.android.play.core.common.IntentSenderForResultStarter;
import com.google.android.play.core.tasks.Task;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

final class zzaa implements SplitInstallManager {
    private final zzbc zza;
    /* access modifiers changed from: private */
    public final zzx zzb;
    private final zzs zzc;
    private final zzbe zzd;
    private final Handler zze = new Handler(Looper.getMainLooper());

    zzaa(zzbc zzbc, zzx zzx, zzs zzs, zzbe zzbe) {
        this.zza = zzbc;
        this.zzb = zzx;
        this.zzc = zzs;
        this.zzd = zzbe;
    }

    /* access modifiers changed from: private */
    public static List zze(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Locale) it.next()).toLanguageTag());
        }
        return arrayList;
    }

    public final Task<Void> cancelInstall(int i10) {
        return this.zza.zzc(i10);
    }

    public final Task<Void> deferredInstall(List<String> list) {
        return this.zza.zzd(list);
    }

    public final Task<Void> deferredLanguageInstall(List<Locale> list) {
        return this.zza.zze(zze(list));
    }

    public final Task<Void> deferredLanguageUninstall(List<Locale> list) {
        return this.zza.zzf(zze(list));
    }

    public final Task<Void> deferredUninstall(List<String> list) {
        this.zzd.zzc(list);
        return this.zza.zzg(list);
    }

    public final Set<String> getInstalledLanguages() {
        Set<String> zzd2 = this.zzc.zzd();
        if (zzd2 == null) {
            return Collections.emptySet();
        }
        return zzd2;
    }

    public final Set<String> getInstalledModules() {
        return this.zzc.zzc();
    }

    public final Task<SplitInstallSessionState> getSessionState(int i10) {
        return this.zza.zzh(i10);
    }

    public final Task<List<SplitInstallSessionState>> getSessionStates() {
        return this.zza.zzi();
    }

    public final synchronized void registerListener(SplitInstallStateUpdatedListener splitInstallStateUpdatedListener) {
        this.zzb.zzf(splitInstallStateUpdatedListener);
    }

    public final boolean startConfirmationDialogForResult(SplitInstallSessionState splitInstallSessionState, Activity activity, int i10) throws IntentSender.SendIntentException {
        return startConfirmationDialogForResult(splitInstallSessionState, (IntentSenderForResultStarter) new zzz(this, activity), i10);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0036, code lost:
        if (r1.containsAll(r2) != false) goto L_0x0038;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.google.android.play.core.tasks.Task<java.lang.Integer> startInstall(com.google.android.play.core.splitinstall.SplitInstallRequest r5) {
        /*
            r4 = this;
            java.util.List r0 = r5.getLanguages()
            boolean r0 = r0.isEmpty()
            java.util.List r0 = r5.getLanguages()
            com.google.android.play.core.splitinstall.zzs r1 = r4.zzc
            java.util.Set r1 = r1.zzd()
            if (r1 != 0) goto L_0x0015
            goto L_0x0038
        L_0x0015:
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            java.util.Iterator r0 = r0.iterator()
        L_0x001e:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x0032
            java.lang.Object r3 = r0.next()
            java.util.Locale r3 = (java.util.Locale) r3
            java.lang.String r3 = r3.getLanguage()
            r2.add(r3)
            goto L_0x001e
        L_0x0032:
            boolean r0 = r1.containsAll(r2)
            if (r0 == 0) goto L_0x006d
        L_0x0038:
            java.util.List r0 = r5.getModuleNames()
            com.google.android.play.core.splitinstall.zzs r1 = r4.zzc
            java.util.Set r1 = r1.zzc()
            boolean r0 = r1.containsAll(r0)
            if (r0 == 0) goto L_0x006d
            java.util.List r0 = r5.getModuleNames()
            com.google.android.play.core.splitinstall.zzbe r1 = r4.zzd
            java.util.Set r1 = r1.zza()
            boolean r0 = java.util.Collections.disjoint(r0, r1)
            if (r0 != 0) goto L_0x0059
            goto L_0x006d
        L_0x0059:
            android.os.Handler r0 = r4.zze
            com.google.android.play.core.splitinstall.zzy r1 = new com.google.android.play.core.splitinstall.zzy
            r1.<init>(r4, r5)
            r0.post(r1)
            r5 = 0
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            com.google.android.play.core.tasks.Task r5 = com.google.android.play.core.tasks.Tasks.zzb(r5)
            return r5
        L_0x006d:
            com.google.android.play.core.splitinstall.zzbe r0 = r4.zzd
            java.util.List r1 = r5.getModuleNames()
            r0.zzd(r1)
            com.google.android.play.core.splitinstall.zzbc r0 = r4.zza
            java.util.List r1 = r5.getModuleNames()
            java.util.List r5 = r5.getLanguages()
            java.util.List r5 = zze(r5)
            com.google.android.play.core.tasks.Task r5 = r0.zzj(r1, r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.play.core.splitinstall.zzaa.startInstall(com.google.android.play.core.splitinstall.SplitInstallRequest):com.google.android.play.core.tasks.Task");
    }

    public final synchronized void unregisterListener(SplitInstallStateUpdatedListener splitInstallStateUpdatedListener) {
        this.zzb.zzh(splitInstallStateUpdatedListener);
    }

    public final synchronized void zza(SplitInstallStateUpdatedListener splitInstallStateUpdatedListener) {
        this.zzb.zzk(splitInstallStateUpdatedListener);
    }

    public final synchronized void zzb(SplitInstallStateUpdatedListener splitInstallStateUpdatedListener) {
        this.zzb.zzl(splitInstallStateUpdatedListener);
    }

    public final boolean startConfirmationDialogForResult(SplitInstallSessionState splitInstallSessionState, IntentSenderForResultStarter intentSenderForResultStarter, int i10) throws IntentSender.SendIntentException {
        if (splitInstallSessionState.status() != 8 || splitInstallSessionState.resolutionIntent() == null) {
            return false;
        }
        intentSenderForResultStarter.startIntentSenderForResult(splitInstallSessionState.resolutionIntent().getIntentSender(), i10, (Intent) null, 0, 0, 0, (Bundle) null);
        return true;
    }
}
