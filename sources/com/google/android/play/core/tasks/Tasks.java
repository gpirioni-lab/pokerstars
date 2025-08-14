package com.google.android.play.core.tasks;

import androidx.annotation.NonNull;
import com.google.android.play.core.internal.zzci;
import java.util.Collection;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public final class Tasks {
    private Tasks() {
    }

    public static <ResultT> ResultT await(@NonNull Task<ResultT> task) throws ExecutionException, InterruptedException {
        zzci.zza(task, "Task must not be null");
        if (task.isComplete()) {
            return zzc(task);
        }
        zzo zzo = new zzo((zzn) null);
        zzd(task, zzo);
        zzo.zza();
        return zzc(task);
    }

    public static Task<Void> whenAll(Collection<? extends Task<?>> collection) {
        if (collection.isEmpty()) {
            return zzb((Object) null);
        }
        for (Task task : collection) {
            if (task == null) {
                throw new NullPointerException("null tasks are not accepted");
            }
        }
        zzm zzm = new zzm();
        zzq zzq = new zzq(collection.size(), zzm);
        for (Task zzd : collection) {
            zzd(zzd, zzq);
        }
        return zzm;
    }

    public static Task zza(Exception exc) {
        zzm zzm = new zzm();
        zzm.zza(exc);
        return zzm;
    }

    public static Task zzb(Object obj) {
        zzm zzm = new zzm();
        zzm.zzb(obj);
        return zzm;
    }

    private static Object zzc(Task task) throws ExecutionException {
        if (task.isSuccessful()) {
            return task.getResult();
        }
        throw new ExecutionException(task.getException());
    }

    private static void zzd(Task task, zzp zzp) {
        Executor executor = TaskExecutors.zza;
        task.addOnSuccessListener(executor, zzp);
        task.addOnFailureListener(executor, zzp);
    }

    public static <ResultT> ResultT await(@NonNull Task<ResultT> task, long j10, @NonNull TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        zzci.zza(task, "Task must not be null");
        zzci.zza(timeUnit, "TimeUnit must not be null");
        if (task.isComplete()) {
            return zzc(task);
        }
        zzo zzo = new zzo((zzn) null);
        zzd(task, zzo);
        if (zzo.zzb(j10, timeUnit)) {
            return zzc(task);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }
}
