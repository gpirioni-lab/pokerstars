package com.google.android.gms.wallet;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentTransaction;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ApiExceptionUtil;
import com.google.android.gms.internal.wallet.zzf;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class AutoResolveHelper {
    public static final int RESULT_ERROR = 1;
    /* access modifiers changed from: private */
    public static final long zzv = TimeUnit.MINUTES.toMillis(10);
    @VisibleForTesting
    static long zzw = SystemClock.elapsedRealtime();

    public static class zzb extends Fragment {
        private static String zzac = "resolveCallId";
        private static String zzad = "requestCode";
        private static String zzae = "initializationElapsedRealtime";
        private static String zzaf = "delivered";
        private int zzag;
        private zza<?> zzah;
        @VisibleForTesting
        private boolean zzai;

        /* access modifiers changed from: private */
        public static Fragment zza(int i10, int i11) {
            Bundle bundle = new Bundle();
            bundle.putInt(zzac, i10);
            bundle.putInt(zzad, i11);
            bundle.putLong(zzae, AutoResolveHelper.zzw);
            zzb zzb = new zzb();
            zzb.setArguments(bundle);
            return zzb;
        }

        /* access modifiers changed from: private */
        public final void zzb(@Nullable Task<? extends AutoResolvableResult> task) {
            if (!this.zzai) {
                this.zzai = true;
                Activity activity = getActivity();
                activity.getFragmentManager().beginTransaction().remove(this).commit();
                if (task != null) {
                    AutoResolveHelper.zza(activity, this.zzag, task);
                } else {
                    AutoResolveHelper.zza(activity, this.zzag, 0, new Intent());
                }
            }
        }

        private final void zzc() {
            zza<?> zza = this.zzah;
            if (zza != null) {
                zza.zzb(this);
            }
        }

        public final void onCreate(@Nullable Bundle bundle) {
            boolean z10;
            super.onCreate(bundle);
            this.zzag = getArguments().getInt(zzad);
            if (AutoResolveHelper.zzw != getArguments().getLong(zzae)) {
                this.zzah = null;
            } else {
                this.zzah = zza.zzq.get(getArguments().getInt(zzac));
            }
            if (bundle == null || !bundle.getBoolean(zzaf)) {
                z10 = false;
            } else {
                z10 = true;
            }
            this.zzai = z10;
        }

        public final void onPause() {
            super.onPause();
            zzc();
        }

        public final void onResume() {
            super.onResume();
            zza<?> zza = this.zzah;
            if (zza != null) {
                zza.zza(this);
                return;
            }
            if (Log.isLoggable("AutoResolveHelper", 5)) {
                Log.w("AutoResolveHelper", "Sending canceled result for garbage collected task!");
            }
            zzb((Task<? extends AutoResolvableResult>) null);
        }

        public final void onSaveInstanceState(Bundle bundle) {
            super.onSaveInstanceState(bundle);
            bundle.putBoolean(zzaf, this.zzai);
            zzc();
        }
    }

    private AutoResolveHelper() {
    }

    @Nullable
    public static Status getStatusFromIntent(@Nullable Intent intent) {
        if (intent == null) {
            return null;
        }
        return (Status) intent.getParcelableExtra("com.google.android.gms.common.api.AutoResolveHelper.status");
    }

    public static void putStatusIntoIntent(@NonNull Intent intent, @Nullable Status status) {
        if (status == null) {
            intent.removeExtra("com.google.android.gms.common.api.AutoResolveHelper.status");
        } else {
            intent.putExtra("com.google.android.gms.common.api.AutoResolveHelper.status", status);
        }
    }

    public static <TResult extends AutoResolvableResult> void resolveTask(@NonNull Task<TResult> task, @NonNull Activity activity, int i10) {
        zza<TResult> zza2 = zza.zza(task);
        FragmentTransaction beginTransaction = activity.getFragmentManager().beginTransaction();
        Fragment zzb2 = zzb.zza(zza2.zzs, i10);
        int i11 = zza2.zzs;
        StringBuilder sb2 = new StringBuilder(58);
        sb2.append("com.google.android.gms.wallet.AutoResolveHelper");
        sb2.append(i11);
        beginTransaction.add(zzb2, sb2.toString()).commit();
    }

    public static <TResult> void zza(Status status, TResult tresult, TaskCompletionSource<TResult> taskCompletionSource) {
        if (status.isSuccess()) {
            taskCompletionSource.setResult(tresult);
        } else {
            taskCompletionSource.setException(ApiExceptionUtil.fromStatus(status));
        }
    }

    /* access modifiers changed from: private */
    public static void zza(Activity activity, int i10, Task<? extends AutoResolvableResult> task) {
        if (activity.isFinishing()) {
            if (Log.isLoggable("AutoResolveHelper", 3)) {
                Log.d("AutoResolveHelper", "Ignoring task result for, Activity is finishing.");
            }
        } else if (task.getException() instanceof ResolvableApiException) {
            try {
                ((ResolvableApiException) task.getException()).startResolutionForResult(activity, i10);
            } catch (IntentSender.SendIntentException e10) {
                if (Log.isLoggable("AutoResolveHelper", 6)) {
                    Log.e("AutoResolveHelper", "Error starting pending intent!", e10);
                }
            }
        } else {
            Intent intent = new Intent();
            int i11 = 1;
            if (task.isSuccessful()) {
                i11 = -1;
                ((AutoResolvableResult) task.getResult()).putIntoIntent(intent);
            } else if (task.getException() instanceof ApiException) {
                ApiException apiException = (ApiException) task.getException();
                putStatusIntoIntent(intent, new Status(apiException.getStatusCode(), apiException.getMessage(), (PendingIntent) null));
            } else {
                if (Log.isLoggable("AutoResolveHelper", 6)) {
                    Log.e("AutoResolveHelper", "Unexpected non API exception!", task.getException());
                }
                putStatusIntoIntent(intent, new Status(8, "Unexpected non API exception when trying to deliver the task result to an activity!"));
            }
            zza(activity, i10, i11, intent);
        }
    }

    @VisibleForTesting
    static class zza<TResult extends AutoResolvableResult> implements OnCompleteListener<TResult>, Runnable {
        @VisibleForTesting
        private static final Handler zzp = new zzf(Looper.getMainLooper());
        @VisibleForTesting
        static final SparseArray<zza<?>> zzq = new SparseArray<>(2);
        private static final AtomicInteger zzr = new AtomicInteger();
        int zzs;
        private zzb zzt;
        private Task<TResult> zzu;

        zza() {
        }

        public static <TResult extends AutoResolvableResult> zza<TResult> zza(Task<TResult> task) {
            zza<TResult> zza = new zza<>();
            int incrementAndGet = zzr.incrementAndGet();
            zza.zzs = incrementAndGet;
            zzq.put(incrementAndGet, zza);
            zzp.postDelayed(zza, AutoResolveHelper.zzv);
            task.addOnCompleteListener(zza);
            return zza;
        }

        public final void onComplete(@NonNull Task<TResult> task) {
            this.zzu = task;
            zza();
        }

        public final void run() {
            zzq.delete(this.zzs);
        }

        public final void zzb(zzb zzb) {
            if (this.zzt == zzb) {
                this.zzt = null;
            }
        }

        public final void zza(zzb zzb) {
            this.zzt = zzb;
            zza();
        }

        private final void zza() {
            if (this.zzu != null && this.zzt != null) {
                zzq.delete(this.zzs);
                zzp.removeCallbacks(this);
                this.zzt.zzb(this.zzu);
            }
        }
    }

    /* access modifiers changed from: private */
    public static void zza(Activity activity, int i10, int i11, Intent intent) {
        PendingIntent createPendingResult = activity.createPendingResult(i10, intent, 1073741824);
        if (createPendingResult != null) {
            try {
                createPendingResult.send(i11);
            } catch (PendingIntent.CanceledException e10) {
                if (Log.isLoggable("AutoResolveHelper", 6)) {
                    Log.e("AutoResolveHelper", "Exception sending pending result", e10);
                }
            }
        } else if (Log.isLoggable("AutoResolveHelper", 5)) {
            Log.w("AutoResolveHelper", "Null pending result returned when trying to deliver task result!");
        }
    }
}
