package com.appsflyer.internal;

import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.AFc1tSDK;
import com.appsflyer.internal.AFf1bSDK;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public final class AFf1dSDK implements AFf1cSDK {
    private static final BitSet AFLogger;
    final Runnable AFInAppEventParameterName;
    final Handler AFInAppEventType;
    boolean AFKeystoreWrapper;
    private long AFLogger$LogLevel;
    private Runnable AFVersionDeclaration;
    /* access modifiers changed from: private */
    public final Map<AFf1fSDK, AFf1fSDK> afDebugLog;
    /* access modifiers changed from: private */
    public final Map<AFf1fSDK, Map<String, Object>> afErrorLog;
    /* access modifiers changed from: private */
    public final SensorManager afInfoLog;
    /* access modifiers changed from: private */
    public boolean afRDLog;
    /* access modifiers changed from: private */
    public int afWarnLog;
    /* access modifiers changed from: private */
    public final Runnable getLevel;
    final Object valueOf;
    final Runnable values;

    static {
        BitSet bitSet = new BitSet(6);
        AFLogger = bitSet;
        bitSet.set(1);
        bitSet.set(2);
        bitSet.set(4);
    }

    @VisibleForTesting
    private AFf1dSDK(@NonNull SensorManager sensorManager, Handler handler) {
        this.valueOf = new Object();
        BitSet bitSet = AFLogger;
        this.afDebugLog = new HashMap(bitSet.size());
        this.afErrorLog = new ConcurrentHashMap(bitSet.size());
        this.values = new Runnable() {
            public final void run() {
                synchronized (AFf1dSDK.this.valueOf) {
                    AFf1dSDK aFf1dSDK = AFf1dSDK.this;
                    aFf1dSDK.AFInAppEventType.post(new Runnable() {
                        public final void run() {
                            try {
                                for (Sensor next : AFf1dSDK.this.afInfoLog.getSensorList(-1)) {
                                    if (AFf1dSDK.AFInAppEventType(next.getType())) {
                                        AFf1fSDK aFf1fSDK = new AFf1fSDK(next);
                                        if (!AFf1dSDK.this.afDebugLog.containsKey(aFf1fSDK)) {
                                            AFf1dSDK.this.afDebugLog.put(aFf1fSDK, aFf1fSDK);
                                        }
                                        AFf1dSDK.this.afInfoLog.registerListener((SensorEventListener) AFf1dSDK.this.afDebugLog.get(aFf1fSDK), next, 0, AFf1dSDK.this.AFInAppEventType);
                                    }
                                }
                            } catch (Throwable th2) {
                                AFLogger.afErrorLogForExcManagerOnly("registerListeners error", th2);
                            }
                            boolean unused = AFf1dSDK.this.afRDLog = true;
                        }
                    });
                    AFf1dSDK aFf1dSDK2 = AFf1dSDK.this;
                    aFf1dSDK2.AFInAppEventType.postDelayed(aFf1dSDK2.getLevel, 100);
                    AFf1dSDK.this.AFKeystoreWrapper = true;
                }
            }
        };
        this.AFInAppEventParameterName = new r(this);
        this.AFVersionDeclaration = new Runnable() {
            public final void run() {
                synchronized (AFf1dSDK.this.valueOf) {
                    AFf1dSDK aFf1dSDK = AFf1dSDK.this;
                    if (aFf1dSDK.AFKeystoreWrapper) {
                        aFf1dSDK.AFInAppEventType.removeCallbacks(aFf1dSDK.values);
                        AFf1dSDK aFf1dSDK2 = AFf1dSDK.this;
                        aFf1dSDK2.AFInAppEventType.removeCallbacks(aFf1dSDK2.AFInAppEventParameterName);
                        AFf1dSDK aFf1dSDK3 = AFf1dSDK.this;
                        aFf1dSDK3.AFInAppEventType.post(new Runnable() {
                            public final void run() {
                                try {
                                    if (!AFf1dSDK.this.afDebugLog.isEmpty()) {
                                        for (AFf1fSDK aFf1fSDK : AFf1dSDK.this.afDebugLog.values()) {
                                            AFf1dSDK.this.afInfoLog.unregisterListener(aFf1fSDK);
                                            aFf1fSDK.AFInAppEventParameterName(AFf1dSDK.this.afErrorLog, true);
                                        }
                                    }
                                } catch (Throwable th2) {
                                    AFLogger.afErrorLogForExcManagerOnly("error while unregistering listeners", th2);
                                }
                                int unused = AFf1dSDK.this.afWarnLog = 0;
                                boolean unused2 = AFf1dSDK.this.afRDLog = false;
                            }
                        });
                        AFf1dSDK.this.AFKeystoreWrapper = false;
                    }
                }
            }
        };
        this.afWarnLog = 1;
        this.AFLogger$LogLevel = 0;
        this.getLevel = new Runnable() {
            public final void run() {
                synchronized (AFf1dSDK.this.valueOf) {
                    if (AFf1dSDK.this.afWarnLog == 0) {
                        int unused = AFf1dSDK.this.afWarnLog = 1;
                    }
                    AFf1dSDK aFf1dSDK = AFf1dSDK.this;
                    aFf1dSDK.AFInAppEventType.postDelayed(aFf1dSDK.AFInAppEventParameterName, ((long) aFf1dSDK.afWarnLog) * 500);
                }
            }
        };
        this.afInfoLog = sensorManager;
        this.AFInAppEventType = handler;
    }

    @VisibleForTesting
    @NonNull
    private List<Map<String, Object>> afDebugLog() {
        synchronized (this.valueOf) {
            if (!this.afDebugLog.isEmpty() && this.afRDLog) {
                for (AFf1fSDK AFInAppEventParameterName2 : this.afDebugLog.values()) {
                    AFInAppEventParameterName2.AFInAppEventParameterName(this.afErrorLog, false);
                }
            }
            if (this.afErrorLog.isEmpty()) {
                CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(Collections.emptyList());
                return copyOnWriteArrayList;
            }
            CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList(this.afErrorLog.values());
            return copyOnWriteArrayList2;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void afInfoLog() {
        synchronized (this.valueOf) {
            this.AFInAppEventType.post(new Runnable() {
                public final void run() {
                    try {
                        if (!AFf1dSDK.this.afDebugLog.isEmpty()) {
                            for (AFf1fSDK aFf1fSDK : AFf1dSDK.this.afDebugLog.values()) {
                                AFf1dSDK.this.afInfoLog.unregisterListener(aFf1fSDK);
                                aFf1fSDK.AFInAppEventParameterName(AFf1dSDK.this.afErrorLog, true);
                            }
                        }
                    } catch (Throwable th2) {
                        AFLogger.afErrorLogForExcManagerOnly("error while unregistering listeners", th2);
                    }
                    int unused = AFf1dSDK.this.afWarnLog = 0;
                    boolean unused2 = AFf1dSDK.this.afRDLog = false;
                }
            });
        }
    }

    @VisibleForTesting
    private List<Map<String, Object>> valueOf() {
        for (AFf1fSDK AFInAppEventParameterName2 : this.afDebugLog.values()) {
            AFInAppEventParameterName2.AFInAppEventParameterName(this.afErrorLog, true);
        }
        Map<AFf1fSDK, Map<String, Object>> map = this.afErrorLog;
        if (map == null || map.isEmpty()) {
            return new CopyOnWriteArrayList(Collections.emptyList());
        }
        return new CopyOnWriteArrayList(this.afErrorLog.values());
    }

    @NonNull
    public final Map<String, Object> AFInAppEventParameterName() throws ParseException {
        String str;
        AFf1bSDK.AFa1vSDK aFa1vSDK;
        String str2;
        String str3;
        Iterator<Map<String, Object>> it;
        String str4;
        AFf1bSDK.AFa1vSDK aFa1vSDK2;
        ArrayList arrayList;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        List<Map<String, Object>> valueOf2 = valueOf();
        String str5 = "na";
        String str6 = "sensors";
        if (!valueOf2.isEmpty()) {
            new AFf1bSDK();
            String str7 = "n";
            HashMap hashMap = new HashMap();
            Iterator<Map<String, Object>> it2 = valueOf2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    str = str6;
                    break;
                }
                Map next = it2.next();
                HashMap hashMap2 = new HashMap();
                boolean z10 = next.get("sVS") != null;
                boolean z11 = next.get("sVE") != null;
                if (z10 && z11) {
                    aFa1vSDK = AFf1bSDK.AFa1vSDK.ALL;
                } else if (z10) {
                    aFa1vSDK = AFf1bSDK.AFa1vSDK.FIRST;
                } else {
                    aFa1vSDK = AFf1bSDK.AFa1vSDK.NONE;
                }
                if (aFa1vSDK == AFf1bSDK.AFa1vSDK.NONE) {
                    hashMap = new HashMap();
                    hashMap.put("er", str5);
                    str = str6;
                    break;
                }
                Integer num = (Integer) next.get("sT");
                String str8 = (String) next.get("sN");
                if (str8 != null) {
                    hashMap2.put(str7, str8);
                } else {
                    hashMap2.put(str7, "uk");
                }
                AFf1bSDK.AFa1wSDK aFa1wSDK = AFf1bSDK.AFa1wSDK.values()[num.intValue()];
                ArrayList arrayList2 = new ArrayList(AFf1bSDK.values(next.get("sVS")));
                if (aFa1vSDK == AFf1bSDK.AFa1vSDK.ALL) {
                    arrayList2.addAll(AFf1bSDK.values(next.get("sVE")));
                }
                if (aFa1wSDK == AFf1bSDK.AFa1wSDK.MAGNETOMETER) {
                    ArrayList arrayList3 = new ArrayList();
                    aFa1vSDK2 = aFa1vSDK;
                    it = it2;
                    str4 = str7;
                    BigDecimal valueOf3 = BigDecimal.valueOf(Math.atan2(((BigDecimal) arrayList2.get(1)).doubleValue(), ((BigDecimal) arrayList2.get(0)).doubleValue()) * 57.29577951308232d);
                    DecimalFormat decimalFormat = new DecimalFormat("##.#");
                    decimalFormat.setRoundingMode(RoundingMode.DOWN);
                    arrayList3.add(Double.valueOf(AFc1tSDK.AFa1wSDK.AFInAppEventType(decimalFormat.format(valueOf3))));
                    DecimalFormat decimalFormat2 = new DecimalFormat("##.#");
                    decimalFormat2.setRoundingMode(RoundingMode.DOWN);
                    arrayList3.add(Double.valueOf(AFc1tSDK.AFa1wSDK.AFInAppEventType(decimalFormat2.format((BigDecimal) arrayList2.get(2)))));
                    ArrayList arrayList4 = new ArrayList();
                    if (arrayList2.size() > 5) {
                        str3 = str5;
                        str2 = str6;
                        BigDecimal subtract = BigDecimal.valueOf(Math.atan2(((BigDecimal) arrayList2.get(4)).doubleValue(), ((BigDecimal) arrayList2.get(3)).doubleValue()) * 57.29577951308232d).subtract(valueOf3);
                        DecimalFormat decimalFormat3 = new DecimalFormat("##.#");
                        decimalFormat3.setRoundingMode(RoundingMode.DOWN);
                        arrayList4.add(Double.valueOf(AFc1tSDK.AFa1wSDK.AFInAppEventType(decimalFormat3.format(subtract))));
                        BigDecimal subtract2 = ((BigDecimal) arrayList2.get(5)).subtract((BigDecimal) arrayList2.get(2));
                        DecimalFormat decimalFormat4 = new DecimalFormat("##.#");
                        decimalFormat4.setRoundingMode(RoundingMode.DOWN);
                        arrayList4.add(Double.valueOf(AFc1tSDK.AFa1wSDK.AFInAppEventType(decimalFormat4.format(subtract2))));
                    } else {
                        str3 = str5;
                        str2 = str6;
                    }
                    arrayList = new ArrayList();
                    arrayList.add(arrayList3);
                    arrayList.add(arrayList4);
                } else {
                    it = it2;
                    str4 = str7;
                    str3 = str5;
                    str2 = str6;
                    aFa1vSDK2 = aFa1vSDK;
                    ArrayList arrayList5 = new ArrayList();
                    if (arrayList2.size() > 5) {
                        BigDecimal subtract3 = ((BigDecimal) arrayList2.get(3)).subtract((BigDecimal) arrayList2.get(0));
                        DecimalFormat decimalFormat5 = new DecimalFormat("##.#");
                        decimalFormat5.setRoundingMode(RoundingMode.DOWN);
                        arrayList5.add(Double.valueOf(AFc1tSDK.AFa1wSDK.AFInAppEventType(decimalFormat5.format(subtract3))));
                        BigDecimal subtract4 = ((BigDecimal) arrayList2.get(4)).subtract((BigDecimal) arrayList2.get(1));
                        DecimalFormat decimalFormat6 = new DecimalFormat("##.#");
                        decimalFormat6.setRoundingMode(RoundingMode.DOWN);
                        arrayList5.add(Double.valueOf(AFc1tSDK.AFa1wSDK.AFInAppEventType(decimalFormat6.format(subtract4))));
                        BigDecimal subtract5 = ((BigDecimal) arrayList2.get(5)).subtract((BigDecimal) arrayList2.get(2));
                        DecimalFormat decimalFormat7 = new DecimalFormat("##.#");
                        decimalFormat7.setRoundingMode(RoundingMode.DOWN);
                        arrayList5.add(Double.valueOf(AFc1tSDK.AFa1wSDK.AFInAppEventType(decimalFormat7.format(subtract5))));
                    }
                    ArrayList arrayList6 = new ArrayList();
                    DecimalFormat decimalFormat8 = new DecimalFormat("##.#");
                    decimalFormat8.setRoundingMode(RoundingMode.DOWN);
                    arrayList6.add(Double.valueOf(AFc1tSDK.AFa1wSDK.AFInAppEventType(decimalFormat8.format((BigDecimal) arrayList2.get(0)))));
                    DecimalFormat decimalFormat9 = new DecimalFormat("##.#");
                    decimalFormat9.setRoundingMode(RoundingMode.DOWN);
                    arrayList6.add(Double.valueOf(AFc1tSDK.AFa1wSDK.AFInAppEventType(decimalFormat9.format((BigDecimal) arrayList2.get(1)))));
                    DecimalFormat decimalFormat10 = new DecimalFormat("##.#");
                    decimalFormat10.setRoundingMode(RoundingMode.DOWN);
                    arrayList6.add(Double.valueOf(AFc1tSDK.AFa1wSDK.AFInAppEventType(decimalFormat10.format((BigDecimal) arrayList2.get(2)))));
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(arrayList6);
                    arrayList7.add(arrayList5);
                    arrayList = arrayList7;
                }
                hashMap2.put("v", arrayList);
                hashMap.put(AFf1bSDK.AFa1xSDK.values()[num.intValue()].AFKeystoreWrapper, hashMap2);
                if (aFa1vSDK2 == AFf1bSDK.AFa1vSDK.FIRST) {
                    hashMap.put("er", "no_svs");
                }
                str7 = str4;
                it2 = it;
                str5 = str3;
                str6 = str2;
            }
            concurrentHashMap.put(str, hashMap);
        } else {
            concurrentHashMap.put(str6, str5);
        }
        return concurrentHashMap;
    }

    /* access modifiers changed from: private */
    public static boolean AFInAppEventType(int i10) {
        return i10 >= 0 && AFLogger.get(i10);
    }

    public final synchronized void AFKeystoreWrapper() {
        this.AFInAppEventType.post(this.AFVersionDeclaration);
    }

    @NonNull
    public final Map<String, Object> values() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        List<Map<String, Object>> afDebugLog2 = afDebugLog();
        if (!afDebugLog2.isEmpty()) {
            concurrentHashMap.put("sensors", afDebugLog2);
        } else {
            List<Map<String, Object>> valueOf2 = valueOf();
            if (!valueOf2.isEmpty()) {
                concurrentHashMap.put("sensors", valueOf2);
            }
        }
        return concurrentHashMap;
    }

    public final void AFInAppEventType() {
        this.AFInAppEventType.post(this.AFVersionDeclaration);
        this.AFInAppEventType.post(this.values);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public AFf1dSDK(@androidx.annotation.NonNull android.content.Context r3) {
        /*
            r2 = this;
            android.content.Context r3 = r3.getApplicationContext()
            java.lang.String r0 = "sensor"
            java.lang.Object r3 = r3.getSystemService(r0)
            android.hardware.SensorManager r3 = (android.hardware.SensorManager) r3
            android.os.HandlerThread r0 = new android.os.HandlerThread
            java.lang.String r1 = "internal"
            r0.<init>(r1)
            r0.start()
            android.os.Handler r1 = new android.os.Handler
            android.os.Looper r0 = r0.getLooper()
            r1.<init>(r0)
            r2.<init>(r3, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFf1dSDK.<init>(android.content.Context):void");
    }
}
