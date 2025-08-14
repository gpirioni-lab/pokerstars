package com.urbanairship.permission;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import androidx.activity.result.c;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.d;
import b0.g;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ExoPlayer;
import com.urbanairship.Autopilot;
import com.urbanairship.UALog;
import com.urbanairship.UAirship;
import java.util.ArrayList;
import java.util.List;

public class PermissionsActivity extends d {

    /* renamed from: j  reason: collision with root package name */
    static boolean f37479j = false;

    /* renamed from: f  reason: collision with root package name */
    private List<Intent> f37480f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    private b f37481g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f37482h = false;

    /* renamed from: i  reason: collision with root package name */
    private final c<String> f37483i = registerForActivityResult(new g(), new ti.a(this));

    class a extends ResultReceiver {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ androidx.core.util.a f37484a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(Handler handler, androidx.core.util.a aVar) {
            super(handler);
            this.f37484a = aVar;
        }

        public void onReceiveResult(int i10, Bundle bundle) {
            PermissionsActivity.f37479j = false;
            if (i10 != -1) {
                this.f37484a.accept(PermissionRequestResult.denied(false));
            } else if (PermissionStatus.valueOf(bundle.getString("PERMISSION_STATUS")) == PermissionStatus.GRANTED) {
                this.f37484a.accept(PermissionRequestResult.granted());
            } else {
                this.f37484a.accept(PermissionRequestResult.denied(bundle.getBoolean("SILENTLY_DENIED", false)));
            }
        }
    }

    private static class b {

        /* renamed from: a  reason: collision with root package name */
        final String f37485a;

        /* renamed from: b  reason: collision with root package name */
        final boolean f37486b;

        /* renamed from: c  reason: collision with root package name */
        final long f37487c;

        /* renamed from: d  reason: collision with root package name */
        final ResultReceiver f37488d;

        public b(String str, boolean z10, long j10, ResultReceiver resultReceiver) {
            this.f37485a = str;
            this.f37486b = z10;
            this.f37487c = j10;
            this.f37488d = resultReceiver;
        }
    }

    public static void requestPermission(@NonNull Context context, @NonNull String str, @NonNull androidx.core.util.a<PermissionRequestResult> aVar) {
        Context applicationContext = context.getApplicationContext();
        Handler handler = new Handler(Looper.getMainLooper());
        if (androidx.core.content.a.checkSelfPermission(applicationContext, str) == 0) {
            handler.post(new ti.b(aVar));
            return;
        }
        applicationContext.startActivity(new Intent(applicationContext, PermissionsActivity.class).setFlags(C.ENCODING_PCM_32BIT).setPackage(UAirship.getPackageName()).putExtra("PERMISSION_EXTRA", str).putExtra("RESULT_RECEIVER_EXTRA", new a(handler, aVar)));
    }

    private void u(@Nullable Intent intent) {
        if (intent != null) {
            this.f37480f.add(intent);
        }
    }

    /* access modifiers changed from: private */
    public void w(Boolean bool) {
        b bVar = this.f37481g;
        if (bVar != null) {
            this.f37481g = null;
            boolean j10 = androidx.core.app.b.j(this, bVar.f37485a);
            long currentTimeMillis = System.currentTimeMillis() - bVar.f37487c;
            UALog.v("Received permission result: permission %s, shouldShowRequestPermissionRationale before: %s, shouldShowRequestPermissionRationale after: %s, granted: %s, time: %s", bVar.f37485a, Boolean.valueOf(bVar.f37486b), Boolean.valueOf(j10), bool, Long.valueOf(currentTimeMillis));
            Bundle bundle = new Bundle();
            if (bool.booleanValue()) {
                bundle.putString("PERMISSION_STATUS", PermissionStatus.GRANTED.name());
            } else {
                bundle.putString("PERMISSION_STATUS", PermissionStatus.DENIED.name());
                if (currentTimeMillis <= ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS && !j10 && !bVar.f37486b) {
                    bundle.putBoolean("SILENTLY_DENIED", true);
                }
            }
            bVar.f37488d.send(-1, bundle);
            x();
        }
    }

    private void x() {
        if (this.f37480f.isEmpty() && this.f37481g == null) {
            finish();
        } else if (this.f37482h && this.f37481g == null) {
            Intent remove = this.f37480f.remove(0);
            String stringExtra = remove.getStringExtra("PERMISSION_EXTRA");
            ResultReceiver resultReceiver = (ResultReceiver) remove.getParcelableExtra("RESULT_RECEIVER_EXTRA");
            if (stringExtra == null || resultReceiver == null) {
                x();
                return;
            }
            this.f37481g = new b(stringExtra, androidx.core.app.b.j(this, stringExtra), System.currentTimeMillis(), resultReceiver);
            UALog.v("Requesting permission %s", stringExtra);
            this.f37483i.a(stringExtra);
        }
    }

    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        Autopilot.automaticTakeOff(getApplication());
        if (bundle == null) {
            u(getIntent());
        }
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        b bVar = this.f37481g;
        if (bVar != null) {
            bVar.f37488d.send(0, new Bundle());
            this.f37481g = null;
        }
        for (Intent next : this.f37480f) {
            UALog.v("Permission request cancelled", next);
            ResultReceiver resultReceiver = (ResultReceiver) next.getParcelableExtra("RESULT_RECEIVER_EXTRA");
            if (resultReceiver != null) {
                resultReceiver.send(0, new Bundle());
            }
        }
        this.f37480f.clear();
        this.f37483i.c();
    }

    /* access modifiers changed from: protected */
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        this.f37480f.add(intent);
    }

    /* access modifiers changed from: protected */
    public void onPause() {
        super.onPause();
        this.f37482h = false;
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        this.f37482h = true;
        x();
    }
}
