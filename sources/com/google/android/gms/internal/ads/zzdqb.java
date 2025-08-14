package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zza;
import com.google.android.gms.ads.internal.client.zze;
import io.agora.rtc.internal.RtcEngineEvent;

public final class zzdqb implements zzczd, zzcxw, zzcwl, zzcxc, zza, zzdbp {
    private final zzaxe zza;
    private boolean zzb = false;

    public zzdqb(zzaxe zzaxe, zzeyz zzeyz) {
        this.zza = zzaxe;
        zzaxe.zzc(2);
        if (zzeyz != null) {
            zzaxe.zzc(RtcEngineEvent.EvtType.EVT_TRANSPORT_QUALITY);
        }
    }

    public final synchronized void onAdClicked() {
        if (!this.zzb) {
            this.zza.zzc(7);
            this.zzb = true;
            return;
        }
        this.zza.zzc(8);
    }

    public final void zzbF(zze zze) {
        switch (zze.zza) {
            case 1:
                this.zza.zzc(101);
                return;
            case 2:
                this.zza.zzc(102);
                return;
            case 3:
                this.zza.zzc(5);
                return;
            case 4:
                this.zza.zzc(103);
                return;
            case 5:
                this.zza.zzc(104);
                return;
            case 6:
                this.zza.zzc(105);
                return;
            case 7:
                this.zza.zzc(106);
                return;
            default:
                this.zza.zzc(4);
                return;
        }
    }

    public final void zzbr(zzbun zzbun) {
    }

    public final void zzbs(zzfbr zzfbr) {
        this.zza.zzb(new zzdpx(zzfbr));
    }

    public final void zzh() {
        this.zza.zzc(RtcEngineEvent.EvtType.EVT_CLIENT_ROLE_CHANGED);
    }

    public final void zzi(zzaxz zzaxz) {
        this.zza.zzb(new zzdqa(zzaxz));
        this.zza.zzc(1103);
    }

    public final void zzj(zzaxz zzaxz) {
        this.zza.zzb(new zzdpz(zzaxz));
        this.zza.zzc(RtcEngineEvent.EvtType.EVT_AUDIO_QUALITY);
    }

    public final void zzl(boolean z10) {
        this.zza.zzc(true != z10 ? RtcEngineEvent.EvtType.EVT_REQUEST_TOKEN : RtcEngineEvent.EvtType.EVT_VIDEO_DEVICE_STATE_CHANGED);
    }

    public final void zzm(zzaxz zzaxz) {
        this.zza.zzb(new zzdpy(zzaxz));
        this.zza.zzc(RtcEngineEvent.EvtType.EVT_MEDIA_ENGINE_EVENT);
    }

    public final void zzn(boolean z10) {
        this.zza.zzc(true != z10 ? RtcEngineEvent.EvtType.EVT_API_CALL_EXECUTED : RtcEngineEvent.EvtType.EVT_AUDIO_DEVICE_STATE_CHANGED);
    }

    public final synchronized void zzq() {
        this.zza.zzc(6);
    }

    public final void zzr() {
        this.zza.zzc(3);
    }
}
