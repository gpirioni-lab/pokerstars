package com.geocomply.internal;

import androidx.annotation.NonNull;
import com.geocomply.workmanager.datatypes.Data;
import com.geocomply.workmanager.datatypes.Pair;
import com.geocomply.workmanager.datatypes.WorkInfo;
import com.geocomply.workmanager.datatypes.WorkSpec;
import java.util.ArrayList;
import java.util.List;
import java.util.Observable;
import java.util.Observer;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

public final class onCreate {
    private final values BuildConfig = new values((byte) 0);
    private final ConcurrentHashMap<String, List<String>> CancelReason = new ConcurrentHashMap<>();
    private final List<Pair<String, String>> getCode = new ArrayList();
    private final List<Pair<String, String>> valueOf = new ArrayList();
    /* access modifiers changed from: private */
    public final ConcurrentHashMap<String, WorkSpec> values = new ConcurrentHashMap<>();

    public static class valueOf<T> extends Observable {
        private T BuildConfig = null;

        public final void getCode(final T t10, Executor executor) {
            this.BuildConfig = t10;
            if (countObservers() <= 0) {
                return;
            }
            if (executor != null) {
                executor.execute(new Runnable() {
                    public final void run() {
                        valueOf.this.setChanged();
                        valueOf.this.notifyObservers(t10);
                    }
                });
                return;
            }
            setChanged();
            notifyObservers(t10);
        }

        public final T values() {
            return this.BuildConfig;
        }

        public final void valueOf(Observer observer) {
            addObserver(observer);
            T t10 = this.BuildConfig;
            if (t10 != null) {
                observer.update(this, t10);
            }
        }
    }

    static class values extends Observable {
        private values() {
        }

        public final void valueOf(WorkSpec workSpec) {
            setChanged();
            notifyObservers(workSpec);
        }

        /* synthetic */ values(byte b10) {
            this();
        }
    }

    protected onCreate() {
    }

    @NonNull
    private List<String> fromCode(@NonNull String str) {
        ArrayList arrayList = new ArrayList();
        for (Pair pair : new CopyOnWriteArrayList(this.valueOf)) {
            if (((String) pair.second).equals(str)) {
                arrayList.add((String) pair.first);
            }
        }
        return arrayList;
    }

    public final void BuildConfig(@NonNull WorkInfo.State state, @NonNull String str) {
        WorkSpec workSpec = this.values.get(str);
        if (workSpec != null && workSpec.state != state) {
            workSpec.state = state;
            this.BuildConfig.valueOf(workSpec);
        }
    }

    public final void CancelReason(WorkSpec workSpec) {
        this.values.put(workSpec.f10660id, workSpec);
    }

    public final void ClientDeviceConfigListenerNotFoundException(@NonNull String str) {
        this.CancelReason.remove(str);
    }

    @NonNull
    public final List<String> CustomFields(String str) {
        ArrayList arrayList = new ArrayList();
        for (Pair pair : new CopyOnWriteArrayList(this.getCode)) {
            if (((String) pair.first).equals(str)) {
                arrayList.add((String) pair.second);
            }
        }
        return arrayList;
    }

    @NonNull
    public final List<String> getCode() {
        ArrayList arrayList = new ArrayList();
        for (WorkSpec workSpec : new CopyOnWriteArrayList(this.values.values())) {
            if (!workSpec.state.isFinished()) {
                arrayList.add(workSpec.f10660id);
            }
        }
        return arrayList;
    }

    @NonNull
    public final List<String> getMessage(@NonNull String str) {
        synchronized (this.CancelReason) {
            List list = this.CancelReason.get(str);
            if (list == null) {
                ArrayList arrayList = new ArrayList();
                return arrayList;
            }
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(list);
            return copyOnWriteArrayList;
        }
    }

    @NonNull
    public final List<String> put(@NonNull String str) {
        ArrayList arrayList = new ArrayList();
        for (Pair pair : new CopyOnWriteArrayList(this.getCode)) {
            if (((String) pair.second).equals(str)) {
                arrayList.add((String) pair.first);
            }
        }
        return arrayList;
    }

    public final WorkSpec values(String str) {
        return this.values.get(str);
    }

    public final boolean CancelReason(@NonNull String str) {
        for (String str2 : fromCode(str)) {
            WorkSpec workSpec = this.values.get(str2);
            if (workSpec != null && !workSpec.state.isFinished()) {
                return false;
            }
        }
        return true;
    }

    @NonNull
    public final List<String> valueOf(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            WorkSpec workSpec = this.values.get(str);
            if (workSpec != null && !workSpec.state.isFinished()) {
                arrayList.add(workSpec.f10660id);
            }
        }
        return arrayList;
    }

    public final void values(@NonNull String str, @NonNull WorkInfo.State state, @NonNull Data data) {
        WorkSpec workSpec = this.values.get(str);
        if (workSpec == null) {
            return;
        }
        if (workSpec.state != state || workSpec.output != data) {
            workSpec.state = state;
            workSpec.output = data;
            this.BuildConfig.valueOf(workSpec);
        }
    }

    public final WorkInfo.State BuildConfig(@NonNull String str) {
        WorkSpec workSpec = this.values.get(str);
        if (workSpec != null) {
            return workSpec.state;
        }
        return null;
    }

    @NonNull
    public final List<Data> getCode(@NonNull String str) {
        List<String> fromCode = fromCode(str);
        ArrayList arrayList = new ArrayList();
        for (String str2 : fromCode) {
            WorkSpec workSpec = this.values.get(str2);
            if (workSpec != null) {
                arrayList.add(workSpec.output);
            }
        }
        return arrayList;
    }

    public final void BuildConfig(@NonNull String str, @NonNull String str2) {
        this.getCode.add(Pair.create(str, str2));
    }

    @NonNull
    public final List<String> valueOf(@NonNull String str) {
        ArrayList arrayList = new ArrayList();
        for (Pair pair : new CopyOnWriteArrayList(this.valueOf)) {
            if (((String) pair.first).equals(str)) {
                arrayList.add((String) pair.second);
            }
        }
        return arrayList;
    }

    public final void values(@NonNull String str, @NonNull String str2) {
        synchronized (this.CancelReason) {
            List list = this.CancelReason.get(str);
            if (list == null) {
                list = new ArrayList();
            }
            list.add(str2);
            this.CancelReason.put(str, list);
        }
    }

    public final valueOf<List<WorkInfo>> BuildConfig(@NonNull final List<String> list, final Executor executor) {
        final valueOf<List<WorkInfo>> valueof = new valueOf<>();
        this.BuildConfig.addObserver(new Observer() {
            /* JADX WARNING: Removed duplicated region for block: B:19:0x0056  */
            /* JADX WARNING: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final void update(java.util.Observable r6, java.lang.Object r7) {
                /*
                    r5 = this;
                    boolean r6 = r7 instanceof com.geocomply.workmanager.datatypes.WorkSpec
                    if (r6 == 0) goto L_0x0093
                    java.util.List r6 = r4
                    com.geocomply.workmanager.datatypes.WorkSpec r7 = (com.geocomply.workmanager.datatypes.WorkSpec) r7
                    java.lang.String r0 = r7.f10660id
                    boolean r6 = r6.contains(r0)
                    if (r6 == 0) goto L_0x0093
                    r6 = 0
                    com.geocomply.internal.onCreate$valueOf r0 = r0
                    java.lang.Object r0 = r0.values()
                    java.util.List r0 = (java.util.List) r0
                    r1 = 1
                    if (r0 == 0) goto L_0x0053
                    boolean r2 = r0.isEmpty()
                    if (r2 == 0) goto L_0x0023
                    goto L_0x0053
                L_0x0023:
                    java.util.Iterator r0 = r0.iterator()
                L_0x0027:
                    boolean r2 = r0.hasNext()
                    if (r2 == 0) goto L_0x0054
                    java.lang.Object r2 = r0.next()
                    com.geocomply.workmanager.datatypes.WorkInfo r2 = (com.geocomply.workmanager.datatypes.WorkInfo) r2
                    java.lang.String r3 = r7.f10660id
                    java.util.UUID r4 = r2.getId()
                    java.lang.String r4 = r4.toString()
                    boolean r3 = r3.equals(r4)
                    if (r3 == 0) goto L_0x0027
                    com.geocomply.workmanager.datatypes.WorkInfo$State r3 = r7.state
                    com.geocomply.workmanager.datatypes.WorkInfo$State r4 = r2.getState()
                    if (r3 != r4) goto L_0x0053
                    com.geocomply.workmanager.datatypes.Data r3 = r7.output
                    com.geocomply.workmanager.datatypes.Data r2 = r2.getOutputData()
                    if (r3 == r2) goto L_0x0027
                L_0x0053:
                    r6 = 1
                L_0x0054:
                    if (r6 == 0) goto L_0x0093
                    java.util.ArrayList r6 = new java.util.ArrayList
                    r6.<init>()
                    java.util.List r7 = r4
                    java.util.Iterator r7 = r7.iterator()
                L_0x0061:
                    boolean r0 = r7.hasNext()
                    if (r0 == 0) goto L_0x008c
                    java.lang.Object r0 = r7.next()
                    java.lang.String r0 = (java.lang.String) r0
                    com.geocomply.internal.onCreate r1 = com.geocomply.internal.onCreate.this
                    java.util.concurrent.ConcurrentHashMap r1 = r1.values
                    java.lang.Object r1 = r1.get(r0)
                    com.geocomply.workmanager.datatypes.WorkSpec r1 = (com.geocomply.workmanager.datatypes.WorkSpec) r1
                    if (r1 == 0) goto L_0x0061
                    com.geocomply.workmanager.datatypes.WorkInfo r2 = new com.geocomply.workmanager.datatypes.WorkInfo
                    java.util.UUID r0 = java.util.UUID.fromString(r0)
                    com.geocomply.workmanager.datatypes.WorkInfo$State r3 = r1.state
                    com.geocomply.workmanager.datatypes.Data r1 = r1.output
                    r2.<init>(r0, r3, r1)
                    r6.add(r2)
                    goto L_0x0061
                L_0x008c:
                    com.geocomply.internal.onCreate$valueOf r7 = r0
                    java.util.concurrent.Executor r0 = r5
                    r7.getCode(r6, r0)
                L_0x0093:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.onCreate.AnonymousClass1.update(java.util.Observable, java.lang.Object):void");
            }
        });
        return valueof;
    }

    public final void valueOf(@NonNull String str, @NonNull String str2) {
        this.valueOf.add(Pair.create(str, str2));
    }

    public final valueOf<WorkInfo> values(final String str, final Executor executor) {
        final valueOf<WorkInfo> valueof = new valueOf<>();
        this.BuildConfig.addObserver(new Observer() {
            public final void update(Observable observable, Object obj) {
                if (obj instanceof WorkSpec) {
                    WorkSpec workSpec = (WorkSpec) obj;
                    if (str.equals(workSpec.f10660id)) {
                        valueof.getCode(new WorkInfo(UUID.fromString(workSpec.f10660id), workSpec.state, workSpec.output), executor);
                    }
                }
            }
        });
        return valueof;
    }
}
