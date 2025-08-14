package com.geocomply.internal;

import android.content.Context;
import android.graphics.Color;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.geocomply.client.Error;
import com.geocomply.client.fromCode;
import com.geocomply.client.getCode;
import com.geocomply.internal.startMyIpService;
import com.geocomply.provider.base.BaseFinalStageWorker;
import com.geocomply.provider.base.valueOf;
import com.geocomply.provider.base.values;
import com.geocomply.provider.carbon.implworker.worker.CreateCarbonGeoPackageWorker;
import com.geocomply.provider.carbon.implworker.worker.RequestGeolocationByCarbonAPIWorker;
import com.geocomply.workmanager.OneTimeWorkRequest;
import com.geocomply.workmanager.WorkContinuation;
import com.geocomply.workmanager.WorkManager;
import com.geocomply.workmanager.datatypes.Data;
import com.geocomply.workmanager.datatypes.ExistingWorkPolicy;
import com.geocomply.workmanager.datatypes.Pair;
import com.geocomply.workmanager.datatypes.WorkInfo;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.sf.scuba.smartcards.ISO7816;
import org.w3c.dom.Document;

public class ackMyIpSuccess extends valueOf<isGeolocationInProgress> implements startMyIpService {
    private static int fromCode;
    private static ackMyIpSuccess values;
    private Object BuildConfig$1db9d19d = null;
    private Document CancelReason = null;
    private long ClientDeviceConfigListenerNotFoundException = 0;
    /* access modifiers changed from: private */
    public final String valueOf = ackMyIpSuccess.class.getSimpleName();

    private ackMyIpSuccess(@NonNull Context context) {
        super(context);
    }

    private static boolean values(@NonNull isGeolocationInProgress isgeolocationinprogress) {
        return !TextUtils.isEmpty(isgeolocationinprogress.valueOf()) && !TextUtils.isEmpty(isgeolocationinprogress.CancelReason());
    }

    public final boolean CancelReason(@NonNull final UUID uuid, @NonNull final startMyIpService.BuildConfig buildConfig) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.valueOf);
        sb2.append(" registerCallBackWithJobID : ");
        sb2.append(uuid);
        try {
            ((Class) getCode.CancelReason((ViewConfiguration.getWindowTouchSlop() >> 8) + 41, ((byte) KeyEvent.getModifierMetaStateMask()) + 10025, (char) ((SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)) + 12277))).getMethod("values", new Class[]{String.class}).invoke((Object) null, new Object[]{sb2.toString()});
            return super.getCode(uuid.toString(), new values<WorkInfo>() {
                public final /* synthetic */ void CancelReason(Object obj) {
                    WorkInfo workInfo = (WorkInfo) obj;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(ackMyIpSuccess.this.valueOf);
                    sb2.append(" onFinished registerCallBackWithJobID : ");
                    sb2.append(uuid);
                    try {
                        Object[] objArr = {sb2.toString()};
                        Method method = ((Class) getCode.CancelReason(((byte) KeyEvent.getModifierMetaStateMask()) + ISO7816.INS_PSO, 10024 - (ViewConfiguration.getLongPressTimeout() >> 16), (char) (12278 - (ViewConfiguration.getFadingEdgeLength() >> 16)))).getMethod("values", new Class[]{String.class});
                        HashMap hashMap = null;
                        method.invoke((Object) null, objArr);
                        HashMap hashMap2 = new HashMap();
                        Data outputData = workInfo.getOutputData();
                        int i10 = outputData.getInt("carbon_error_code", Error.SERVER_COMMUNICATION.getCode());
                        int i11 = outputData.getInt("carbon_sub_category", fromCode.NONE.getCode());
                        for (Map.Entry next : outputData.getKeyValueMap().entrySet()) {
                            if (!"carbon_error_code".equals(next.getKey()) && !"carbon_sub_category".equals(next.getKey())) {
                                hashMap2.put((String) next.getKey(), next.getValue().toString());
                            }
                        }
                        if (!hashMap2.isEmpty()) {
                            hashMap = hashMap2;
                        }
                        buildConfig.values(hashMap, i10, i11);
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause != null) {
                            throw cause;
                        }
                        throw th2;
                    }
                }
            });
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    public final void valueOf$33398682(Object obj) {
        this.BuildConfig$1db9d19d = obj;
    }

    public static ackMyIpSuccess getCode(@NonNull Context context) {
        if (values == null) {
            values = new ackMyIpSuccess(context);
        }
        return values;
    }

    public final boolean CancelReason() {
        return super.a_();
    }

    public final void getCode(Document document) {
        this.CancelReason = document;
    }

    @Nullable
    public final UUID getCode(@NonNull isGeolocationInProgress isgeolocationinprogress, long j10) {
        Pair pair;
        Class<String> cls = String.class;
        if (values(isgeolocationinprogress)) {
            this.ClientDeviceConfigListenerNotFoundException = j10;
            if (this.BuildConfig$1db9d19d == null) {
                pair = null;
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.valueOf);
                sb2.append(" prepare WorkContinuation");
                try {
                    ((Class) getCode.CancelReason(Color.alpha(0) + 41, TextUtils.indexOf("", "", 0, 0) + 10024, (char) (MotionEvent.axisFromString("") + 12279))).getMethod("values", new Class[]{cls}).invoke((Object) null, new Object[]{sb2.toString()});
                    OneTimeWorkRequest code$d4bb801 = CreateCarbonGeoPackageWorker.getCode$d4bb801(this.CancelReason, this.BuildConfig$1db9d19d, this.ClientDeviceConfigListenerNotFoundException);
                    OneTimeWorkRequest valueOf2 = RequestGeolocationByCarbonAPIWorker.valueOf(isgeolocationinprogress);
                    OneTimeWorkRequest code = BaseFinalStageWorker.getCode();
                    pair = new Pair(code.getId(), WorkManager.getInstance(this.getCode.get()).beginUniqueWork(this.valueOf, ExistingWorkPolicy.KEEP, code$d4bb801).then(valueOf2).then(code));
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause != null) {
                        throw cause;
                    }
                    throw th2;
                }
            }
            if (!(pair == null || pair.first == null || pair.second == null)) {
                fromCode++;
                StringBuilder sb3 = new StringBuilder();
                sb3.append(this.valueOf);
                sb3.append(" startCarbonService with JobID : ");
                sb3.append(pair.first);
                sb3.append(", attempt: ");
                sb3.append(fromCode);
                try {
                    ((Class) getCode.CancelReason(40 - TextUtils.indexOf("", '0', 0, 0), TextUtils.indexOf("", "", 0, 0) + 10024, (char) (KeyEvent.getDeadChar(0, 0) + 12278))).getMethod("values", new Class[]{cls}).invoke((Object) null, new Object[]{sb3.toString()});
                    ((WorkContinuation) pair.second).enqueue();
                    return (UUID) pair.first;
                } catch (Throwable th3) {
                    Throwable cause2 = th3.getCause();
                    if (cause2 != null) {
                        throw cause2;
                    }
                    throw th3;
                }
            }
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.valueOf);
        sb4.append(" start CarbonService failed because of validation ");
        try {
            ((Class) getCode.CancelReason(View.MeasureSpec.makeMeasureSpec(0, 0) + 41, 10024 - Color.blue(0), (char) (12278 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)))).getMethod("values", new Class[]{cls}).invoke((Object) null, new Object[]{sb4.toString()});
            return null;
        } catch (Throwable th4) {
            Throwable cause3 = th4.getCause();
            if (cause3 != null) {
                throw cause3;
            }
            throw th4;
        }
    }
}
