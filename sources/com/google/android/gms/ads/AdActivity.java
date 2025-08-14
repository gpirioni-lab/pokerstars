package com.google.android.gms.ads;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbsc;
import com.google.android.gms.internal.ads.zzcaa;

@KeepForSdk
public final class AdActivity extends Activity {
    @NonNull
    @KeepForSdk
    public static final String CLASS_NAME = "com.google.android.gms.ads.AdActivity";
    @Nullable
    private zzbsc zza;

    private final void zza() {
        zzbsc zzbsc = this.zza;
        if (zzbsc != null) {
            try {
                zzbsc.zzx();
            } catch (RemoteException e10) {
                zzcaa.zzl("#007 Could not call remote method.", e10);
            }
        }
    }

    /* access modifiers changed from: protected */
    public final void onActivityResult(int i10, int i11, @NonNull Intent intent) {
        try {
            zzbsc zzbsc = this.zza;
            if (zzbsc != null) {
                zzbsc.zzh(i10, i11, intent);
            }
        } catch (Exception e10) {
            zzcaa.zzl("#007 Could not call remote method.", e10);
        }
        super.onActivityResult(i10, i11, intent);
    }

    public final void onBackPressed() {
        try {
            zzbsc zzbsc = this.zza;
            if (zzbsc != null && !zzbsc.zzG()) {
                return;
            }
        } catch (RemoteException e10) {
            zzcaa.zzl("#007 Could not call remote method.", e10);
        }
        super.onBackPressed();
        try {
            zzbsc zzbsc2 = this.zza;
            if (zzbsc2 != null) {
                zzbsc2.zzi();
            }
        } catch (RemoteException e11) {
            zzcaa.zzl("#007 Could not call remote method.", e11);
        }
    }

    public final void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        try {
            zzbsc zzbsc = this.zza;
            if (zzbsc != null) {
                zzbsc.zzk(ObjectWrapper.wrap(configuration));
            }
        } catch (RemoteException e10) {
            zzcaa.zzl("#007 Could not call remote method.", e10);
        }
    }

    /* access modifiers changed from: protected */
    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        zzbsc zzo = zzay.zza().zzo(this);
        this.zza = zzo;
        if (zzo != null) {
            try {
                zzo.zzl(bundle);
            } catch (RemoteException e10) {
                zzcaa.zzl("#007 Could not call remote method.", e10);
                finish();
            }
        } else {
            zzcaa.zzl("#007 Could not call remote method.", (Throwable) null);
            finish();
        }
    }

    /* access modifiers changed from: protected */
    public final void onDestroy() {
        try {
            zzbsc zzbsc = this.zza;
            if (zzbsc != null) {
                zzbsc.zzm();
            }
        } catch (RemoteException e10) {
            zzcaa.zzl("#007 Could not call remote method.", e10);
        }
        super.onDestroy();
    }

    /* access modifiers changed from: protected */
    public final void onPause() {
        try {
            zzbsc zzbsc = this.zza;
            if (zzbsc != null) {
                zzbsc.zzo();
            }
        } catch (RemoteException e10) {
            zzcaa.zzl("#007 Could not call remote method.", e10);
            finish();
        }
        super.onPause();
    }

    public final void onRequestPermissionsResult(int i10, @NonNull String[] strArr, @NonNull int[] iArr) {
        try {
            zzbsc zzbsc = this.zza;
            if (zzbsc != null) {
                zzbsc.zzp(i10, strArr, iArr);
            }
        } catch (RemoteException e10) {
            zzcaa.zzl("#007 Could not call remote method.", e10);
        }
    }

    /* access modifiers changed from: protected */
    public final void onRestart() {
        super.onRestart();
        try {
            zzbsc zzbsc = this.zza;
            if (zzbsc != null) {
                zzbsc.zzq();
            }
        } catch (RemoteException e10) {
            zzcaa.zzl("#007 Could not call remote method.", e10);
            finish();
        }
    }

    /* access modifiers changed from: protected */
    public final void onResume() {
        super.onResume();
        try {
            zzbsc zzbsc = this.zza;
            if (zzbsc != null) {
                zzbsc.zzr();
            }
        } catch (RemoteException e10) {
            zzcaa.zzl("#007 Could not call remote method.", e10);
            finish();
        }
    }

    /* access modifiers changed from: protected */
    public final void onSaveInstanceState(@NonNull Bundle bundle) {
        try {
            zzbsc zzbsc = this.zza;
            if (zzbsc != null) {
                zzbsc.zzs(bundle);
            }
        } catch (RemoteException e10) {
            zzcaa.zzl("#007 Could not call remote method.", e10);
            finish();
        }
        super.onSaveInstanceState(bundle);
    }

    /* access modifiers changed from: protected */
    public final void onStart() {
        super.onStart();
        try {
            zzbsc zzbsc = this.zza;
            if (zzbsc != null) {
                zzbsc.zzt();
            }
        } catch (RemoteException e10) {
            zzcaa.zzl("#007 Could not call remote method.", e10);
            finish();
        }
    }

    /* access modifiers changed from: protected */
    public final void onStop() {
        try {
            zzbsc zzbsc = this.zza;
            if (zzbsc != null) {
                zzbsc.zzu();
            }
        } catch (RemoteException e10) {
            zzcaa.zzl("#007 Could not call remote method.", e10);
            finish();
        }
        super.onStop();
    }

    /* access modifiers changed from: protected */
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        try {
            zzbsc zzbsc = this.zza;
            if (zzbsc != null) {
                zzbsc.zzv();
            }
        } catch (RemoteException e10) {
            zzcaa.zzl("#007 Could not call remote method.", e10);
        }
    }

    public final void setContentView(int i10) {
        super.setContentView(i10);
        zza();
    }

    public final void setContentView(@NonNull View view) {
        super.setContentView(view);
        zza();
    }

    public final void setContentView(@NonNull View view, @NonNull ViewGroup.LayoutParams layoutParams) {
        super.setContentView(view, layoutParams);
        zza();
    }
}
