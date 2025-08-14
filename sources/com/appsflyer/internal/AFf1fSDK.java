package com.appsflyer.internal;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public final class AFf1fSDK implements SensorEventListener {
    private final float[][] AFInAppEventParameterName = new float[2][];
    @NonNull
    private final String AFInAppEventType;
    private final long[] AFKeystoreWrapper = new long[2];
    @Nullable
    private Executor afDebugLog;
    private final int afErrorLog;
    private double afInfoLog;
    private long afRDLog;
    @NonNull
    private final String valueOf;
    private final int values;

    AFf1fSDK(Sensor sensor) {
        int type = sensor.getType();
        this.values = type;
        String name = sensor.getName();
        String str = "";
        name = name == null ? str : name;
        this.valueOf = name;
        String vendor = sensor.getVendor();
        str = vendor != null ? vendor : str;
        this.AFInAppEventType = str;
        this.afErrorLog = ((((type + 31) * 31) + name.hashCode()) * 31) + str.hashCode();
    }

    @NonNull
    private static List<Float> AFInAppEventParameterName(@NonNull float[] fArr) {
        ArrayList arrayList = new ArrayList(fArr.length);
        for (float valueOf2 : fArr) {
            arrayList.add(Float.valueOf(valueOf2));
        }
        return arrayList;
    }

    @NonNull
    private synchronized Executor AFInAppEventType() {
        if (this.afDebugLog == null) {
            this.afDebugLog = Executors.newSingleThreadExecutor();
        }
        return this.afDebugLog;
    }

    private boolean valueOf() {
        return this.AFInAppEventParameterName[0] != null;
    }

    private static double values(@NonNull float[] fArr, @NonNull float[] fArr2) {
        int min = Math.min(fArr.length, fArr2.length);
        double d10 = 0.0d;
        for (int i10 = 0; i10 < min; i10++) {
            d10 += StrictMath.pow((double) (fArr[i10] - fArr2[i10]), 2.0d);
        }
        return Math.sqrt(d10);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AFf1fSDK)) {
            return false;
        }
        AFf1fSDK aFf1fSDK = (AFf1fSDK) obj;
        return values(aFf1fSDK.values, aFf1fSDK.valueOf, aFf1fSDK.AFInAppEventType);
    }

    public final int hashCode() {
        return this.afErrorLog;
    }

    public final void onAccuracyChanged(Sensor sensor, int i10) {
    }

    public final void onSensorChanged(SensorEvent sensorEvent) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            AFInAppEventType().execute(new s(this, sensorEvent));
        } else {
            AFKeystoreWrapper(sensorEvent);
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: AFInAppEventParameterName */
    public void AFKeystoreWrapper(SensorEvent sensorEvent) {
        long j10 = sensorEvent.timestamp;
        float[] fArr = sensorEvent.values;
        long currentTimeMillis = System.currentTimeMillis();
        float[][] fArr2 = this.AFInAppEventParameterName;
        float[] fArr3 = fArr2[0];
        if (fArr3 == null) {
            fArr2[0] = Arrays.copyOf(fArr, fArr.length);
            this.AFKeystoreWrapper[0] = currentTimeMillis;
            return;
        }
        float[] fArr4 = fArr2[1];
        if (fArr4 == null) {
            float[] copyOf = Arrays.copyOf(fArr, fArr.length);
            this.AFInAppEventParameterName[1] = copyOf;
            this.AFKeystoreWrapper[1] = currentTimeMillis;
            this.afInfoLog = values(fArr3, copyOf);
        } else if (50000000 <= j10 - this.afRDLog) {
            this.afRDLog = j10;
            if (Arrays.equals(fArr4, fArr)) {
                this.AFKeystoreWrapper[1] = currentTimeMillis;
                return;
            }
            double values2 = values(fArr3, fArr);
            if (values2 > this.afInfoLog) {
                this.AFInAppEventParameterName[1] = Arrays.copyOf(fArr, fArr.length);
                this.AFKeystoreWrapper[1] = currentTimeMillis;
                this.afInfoLog = values2;
            }
        }
    }

    private boolean values(int i10, @NonNull String str, @NonNull String str2) {
        return this.values == i10 && this.valueOf.equals(str) && this.AFInAppEventType.equals(str2);
    }

    /* access modifiers changed from: package-private */
    public final void AFInAppEventParameterName(@NonNull Map<AFf1fSDK, Map<String, Object>> map, boolean z10) {
        if (valueOf()) {
            map.put(this, AFInAppEventParameterName());
            if (z10) {
                int length = this.AFInAppEventParameterName.length;
                for (int i10 = 0; i10 < length; i10++) {
                    this.AFInAppEventParameterName[i10] = null;
                }
                int length2 = this.AFKeystoreWrapper.length;
                for (int i11 = 0; i11 < length2; i11++) {
                    this.AFKeystoreWrapper[i11] = 0;
                }
                this.afInfoLog = 0.0d;
                this.afRDLog = 0;
            }
        } else if (!map.containsKey(this)) {
            map.put(this, AFInAppEventParameterName());
        }
    }

    @NonNull
    private Map<String, Object> AFInAppEventParameterName() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(7);
        concurrentHashMap.put("sT", Integer.valueOf(this.values));
        concurrentHashMap.put("sN", this.valueOf);
        concurrentHashMap.put("sV", this.AFInAppEventType);
        float[] fArr = this.AFInAppEventParameterName[0];
        if (fArr != null) {
            concurrentHashMap.put("sVS", AFInAppEventParameterName(fArr));
        }
        float[] fArr2 = this.AFInAppEventParameterName[1];
        if (fArr2 != null) {
            concurrentHashMap.put("sVE", AFInAppEventParameterName(fArr2));
        }
        return concurrentHashMap;
    }
}
