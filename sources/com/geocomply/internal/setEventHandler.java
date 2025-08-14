package com.geocomply.internal;

import androidx.annotation.NonNull;
import com.geocomply.internal.onCreate;
import com.geocomply.workmanager.CombineContinuationsWorker;
import com.geocomply.workmanager.OneTimeWorkRequest;
import com.geocomply.workmanager.WorkContinuation;
import com.geocomply.workmanager.WorkRequest;
import com.geocomply.workmanager.datatypes.ExistingWorkPolicy;
import com.geocomply.workmanager.datatypes.ObserversOnOpt;
import com.geocomply.workmanager.datatypes.WorkInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;

public final class setEventHandler extends WorkContinuation {
    private final String BuildConfig;
    private final ExistingWorkPolicy CancelReason;
    private boolean CustomFields;
    private final List<String> fromCode;
    private final onBind getCode;
    private final List<setEventHandler> put;
    private final List<? extends WorkRequest> valueOf;
    private final List<String> values;

    setEventHandler(@NonNull onBind onbind, @NonNull List<? extends WorkRequest> list) {
        this(onbind, (String) null, ExistingWorkPolicy.KEEP, list, (List<setEventHandler>) null);
    }

    public final onBind BuildConfig() {
        return this.getCode;
    }

    public final List<? extends WorkRequest> CancelReason() {
        return this.valueOf;
    }

    public final boolean ClientDeviceConfigListenerNotFoundException() {
        return getCode(this, new HashSet());
    }

    public final List<setEventHandler> CustomFields() {
        return this.put;
    }

    public final boolean cancelWorkContinuation() {
        try {
            for (String fromString : this.fromCode) {
                this.getCode.cancelWorkById(UUID.fromString(fromString));
            }
            return true;
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }

    public final void enqueue() {
        if (!this.CustomFields) {
            this.getCode.BuildConfig().valueOf(new IntervalWarmUpLocationProvidersWorker(this));
        }
    }

    public final void fromCode() {
        this.CustomFields = true;
    }

    public final String getCode() {
        return this.BuildConfig;
    }

    public final onCreate.valueOf<List<WorkInfo>> getWorkInfosLiveData() {
        return this.getCode.values(this.fromCode, ObserversOnOpt.IO);
    }

    public final boolean put() {
        return this.CustomFields;
    }

    public final boolean startWorkContinuation() {
        try {
            for (String next : this.fromCode) {
                if (this.getCode.getCode().BuildConfig(next) == WorkInfo.State.ENQUEUED) {
                    this.getCode.CancelReason(next);
                }
            }
            return true;
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }

    public final boolean stopWorkContinuation() {
        try {
            for (String code : this.fromCode) {
                this.getCode.getCode(code);
            }
            return true;
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }

    public final WorkContinuation then(@NonNull List<OneTimeWorkRequest> list) {
        return new setEventHandler(this.getCode, this.BuildConfig, this.CancelReason, list, Collections.singletonList(this));
    }

    public final List<String> valueOf() {
        return this.fromCode;
    }

    public final ExistingWorkPolicy values() {
        return this.CancelReason;
    }

    setEventHandler(@NonNull onBind onbind, String str, @NonNull ExistingWorkPolicy existingWorkPolicy, @NonNull List<? extends WorkRequest> list) {
        this(onbind, str, existingWorkPolicy, list, (List<setEventHandler>) null);
    }

    private static boolean getCode(@NonNull setEventHandler seteventhandler, @NonNull Set<String> set) {
        set.addAll(seteventhandler.values);
        Set<String> values2 = values(seteventhandler);
        for (String contains : set) {
            if (values2.contains(contains)) {
                return true;
            }
        }
        List<setEventHandler> list = seteventhandler.put;
        if (list != null && !list.isEmpty()) {
            for (setEventHandler code : list) {
                if (getCode(code, set)) {
                    return true;
                }
            }
        }
        set.removeAll(seteventhandler.values);
        return false;
    }

    public static Set<String> values(@NonNull setEventHandler seteventhandler) {
        HashSet hashSet = new HashSet();
        List<setEventHandler> list = seteventhandler.put;
        if (list != null && !list.isEmpty()) {
            for (setEventHandler seteventhandler2 : list) {
                hashSet.addAll(seteventhandler2.values);
            }
        }
        return hashSet;
    }

    /* access modifiers changed from: protected */
    public final WorkContinuation valueOf(@NonNull List<WorkContinuation> list) {
        OneTimeWorkRequest oneTimeWorkRequest = (OneTimeWorkRequest) new OneTimeWorkRequest.Builder(CombineContinuationsWorker.class).build();
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<WorkContinuation> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((setEventHandler) it.next());
        }
        return new setEventHandler(this.getCode, this.BuildConfig, this.CancelReason, Collections.singletonList(oneTimeWorkRequest), arrayList);
    }

    private setEventHandler(@NonNull onBind onbind, String str, @NonNull ExistingWorkPolicy existingWorkPolicy, @NonNull List<? extends WorkRequest> list, List<setEventHandler> list2) {
        this.getCode = onbind;
        this.BuildConfig = str;
        this.CancelReason = existingWorkPolicy;
        this.valueOf = list;
        this.put = list2;
        this.values = new ArrayList(list.size());
        this.fromCode = new ArrayList();
        if (list2 != null) {
            for (setEventHandler seteventhandler : list2) {
                this.fromCode.addAll(seteventhandler.fromCode);
            }
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            String stringId = ((WorkRequest) list.get(i10)).getStringId();
            this.values.add(stringId);
            this.fromCode.add(stringId);
        }
    }
}
