package com.urbanairship.util;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.d;
import com.urbanairship.Autopilot;
import com.urbanairship.UALog;
import com.urbanairship.UAirship;
import java.util.ArrayList;
import java.util.List;

@Deprecated
public class HelperActivity extends d {
    @NonNull
    public static final String PERMISSIONS_EXTRA = "com.urbanairship.util.helperactivity.PERMISSIONS_EXTRA";
    @NonNull
    public static final String RESULT_INTENT_EXTRA = "com.urbanairship.util.helperactivity.RESULT_INTENT_EXTRA";
    @NonNull
    public static final String RESULT_RECEIVER_EXTRA = "com.urbanairship.util.helperactivity.RESULT_RECEIVER_EXTRA";
    @NonNull
    public static final String START_ACTIVITY_INTENT_EXTRA = "com.urbanairship.util.START_ACTIVITY_INTENT_EXTRA";

    /* renamed from: f  reason: collision with root package name */
    private List<Intent> f38020f = new ArrayList();

    public static class ActivityResult {

        /* renamed from: a  reason: collision with root package name */
        private int f38021a = 0;

        /* renamed from: b  reason: collision with root package name */
        private Intent f38022b;

        /* access modifiers changed from: private */
        public void b(int i10, @Nullable Intent intent) {
            this.f38021a = i10;
            this.f38022b = intent;
        }

        @Nullable
        public Intent getIntent() {
            return this.f38022b;
        }

        public int getResultCode() {
            return this.f38021a;
        }
    }

    class a extends ResultReceiver {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ androidx.core.util.a f38023a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(Handler handler, androidx.core.util.a aVar) {
            super(handler);
            this.f38023a = aVar;
        }

        public void onReceiveResult(int i10, Bundle bundle) {
            int[] intArray = bundle.getIntArray(HelperActivity.RESULT_INTENT_EXTRA);
            if (intArray == null) {
                intArray = new int[0];
            }
            androidx.core.util.a aVar = this.f38023a;
            if (aVar != null) {
                aVar.accept(intArray);
            }
        }
    }

    class b extends ResultReceiver {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ActivityResult f38024a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(Handler handler, ActivityResult activityResult) {
            super(handler);
            this.f38024a = activityResult;
        }

        public void onReceiveResult(int i10, Bundle bundle) {
            this.f38024a.b(i10, (Intent) bundle.getParcelable(HelperActivity.RESULT_INTENT_EXTRA));
            synchronized (this.f38024a) {
                this.f38024a.notify();
            }
        }
    }

    @NonNull
    public static int[] requestPermissions(@NonNull Context context, @NonNull String... strArr) {
        int[] iArr = new int[strArr.length];
        synchronized (iArr) {
            y(context, strArr, new yi.a(iArr));
            try {
                iArr.wait();
            } catch (InterruptedException e10) {
                UALog.e(e10, "Thread interrupted when waiting for result from activity.", new Object[0]);
                Thread.currentThread().interrupt();
            }
        }
        return iArr;
    }

    @NonNull
    public static ActivityResult startActivityForResult(@NonNull Context context, @NonNull Intent intent) {
        Context applicationContext = context.getApplicationContext();
        ActivityResult activityResult = new ActivityResult();
        Intent putExtra = new Intent(applicationContext, HelperActivity.class).addFlags(268435456).setPackage(UAirship.getPackageName()).putExtra(START_ACTIVITY_INTENT_EXTRA, intent).putExtra(RESULT_RECEIVER_EXTRA, new b(new Handler(Looper.getMainLooper()), activityResult));
        synchronized (activityResult) {
            applicationContext.startActivity(putExtra);
            try {
                activityResult.wait();
            } catch (InterruptedException e10) {
                UALog.e(e10, "Thread interrupted when waiting for result from activity.", new Object[0]);
                Thread.currentThread().interrupt();
                return new ActivityResult();
            }
        }
        return activityResult;
    }

    private void u(@Nullable Intent intent) {
        if (intent != null) {
            this.f38020f.add(intent);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void w(int[] iArr, int[] iArr2) {
        if (iArr2 != null && iArr2.length == iArr.length) {
            System.arraycopy(iArr2, 0, iArr, 0, iArr.length);
        }
        synchronized (iArr) {
            iArr.notify();
        }
    }

    private void x() {
        if (this.f38020f.isEmpty()) {
            finish();
            return;
        }
        Intent intent = this.f38020f.get(0);
        Intent intent2 = (Intent) intent.getParcelableExtra(START_ACTIVITY_INTENT_EXTRA);
        String[] stringArrayExtra = intent.getStringArrayExtra(PERMISSIONS_EXTRA);
        if (intent2 != null) {
            startActivityForResult(intent2, 0);
        } else if (Build.VERSION.SDK_INT < 23 || stringArrayExtra == null) {
            UALog.e("HelperActivity - Started without START_ACTIVITY_INTENT_EXTRA or PERMISSIONS_EXTRA extra.", new Object[0]);
            this.f38020f.remove(0);
            x();
        } else {
            requestPermissions(stringArrayExtra, 0);
        }
    }

    private static void y(@NonNull Context context, @NonNull String[] strArr, @Nullable androidx.core.util.a<int[]> aVar) {
        Context applicationContext = context.getApplicationContext();
        int length = strArr.length;
        int[] iArr = new int[length];
        boolean z10 = false;
        for (int i10 = 0; i10 < length; i10++) {
            int checkSelfPermission = androidx.core.content.a.checkSelfPermission(applicationContext, strArr[i10]);
            iArr[i10] = checkSelfPermission;
            if (checkSelfPermission == -1) {
                z10 = true;
            }
        }
        Handler handler = new Handler(Looper.getMainLooper());
        if (z10 && Build.VERSION.SDK_INT >= 23) {
            applicationContext.startActivity(new Intent(applicationContext, HelperActivity.class).addFlags(268435456).setPackage(UAirship.getPackageName()).putExtra(PERMISSIONS_EXTRA, strArr).putExtra(RESULT_RECEIVER_EXTRA, new a(handler, aVar)));
        } else if (aVar != null) {
            handler.post(new yi.b(aVar, iArr));
        }
    }

    /* access modifiers changed from: protected */
    public void onActivityResult(int i10, int i11, @Nullable Intent intent) {
        if (this.f38020f.isEmpty()) {
            finish();
            return;
        }
        ResultReceiver resultReceiver = (ResultReceiver) this.f38020f.remove(0).getParcelableExtra(RESULT_RECEIVER_EXTRA);
        if (resultReceiver != null) {
            Bundle bundle = new Bundle();
            bundle.putParcelable(RESULT_INTENT_EXTRA, intent);
            resultReceiver.send(i11, bundle);
        }
        super.onActivityResult(i10, i11, intent);
        x();
    }

    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        Autopilot.automaticTakeOff(getApplication());
        if (!UAirship.isTakingOff() && !UAirship.isFlying()) {
            UALog.e("HelperActivity - unable to create activity, takeOff not called.", new Object[0]);
            finish();
        } else if (bundle == null) {
            u(getIntent());
            x();
        }
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        for (Intent parcelableExtra : this.f38020f) {
            ResultReceiver resultReceiver = (ResultReceiver) parcelableExtra.getParcelableExtra(RESULT_RECEIVER_EXTRA);
            if (resultReceiver != null) {
                resultReceiver.send(0, new Bundle());
            }
        }
        this.f38020f.clear();
    }

    /* access modifiers changed from: protected */
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        this.f38020f.add(intent);
    }

    public void onRequestPermissionsResult(int i10, @NonNull String[] strArr, @NonNull int[] iArr) {
        if (this.f38020f.isEmpty()) {
            finish();
            return;
        }
        ResultReceiver resultReceiver = (ResultReceiver) this.f38020f.remove(0).getParcelableExtra(RESULT_RECEIVER_EXTRA);
        if (resultReceiver != null) {
            Bundle bundle = new Bundle();
            bundle.putIntArray(RESULT_INTENT_EXTRA, iArr);
            resultReceiver.send(-1, bundle);
        }
        super.onRequestPermissionsResult(i10, strArr, iArr);
        x();
    }
}
