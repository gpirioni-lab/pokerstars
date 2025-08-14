package com.urbanairship;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Handler;
import androidx.annotation.NonNull;
import com.urbanairship.app.ActivityMonitor;
import com.urbanairship.app.ApplicationListener;
import com.urbanairship.app.SimpleApplicationListener;
import com.urbanairship.channel.AirshipChannel;
import com.urbanairship.util.UAStringUtil;
import java.util.Calendar;

public class ChannelCapture extends AirshipComponent {

    /* renamed from: e  reason: collision with root package name */
    private final Context f36232e;

    /* renamed from: f  reason: collision with root package name */
    private final AirshipConfigOptions f36233f;

    /* renamed from: g  reason: collision with root package name */
    private final AirshipChannel f36234g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public ClipboardManager f36235h;

    /* renamed from: i  reason: collision with root package name */
    private final ApplicationListener f36236i = new a();

    /* renamed from: j  reason: collision with root package name */
    private final ActivityMonitor f36237j;

    /* renamed from: k  reason: collision with root package name */
    private int f36238k;

    /* renamed from: l  reason: collision with root package name */
    private long[] f36239l = new long[6];

    /* renamed from: m  reason: collision with root package name */
    private boolean f36240m;

    class a extends SimpleApplicationListener {
        a() {
        }

        public void onForeground(long j10) {
            ChannelCapture.this.i(j10);
        }
    }

    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f36242a;

        b(String str) {
            this.f36242a = str;
        }

        public void run() {
            ChannelCapture.this.f36235h.setPrimaryClip(ClipData.newPlainText("UA Channel ID", this.f36242a));
            UALog.d("Channel ID copied to clipboard", new Object[0]);
        }
    }

    ChannelCapture(@NonNull Context context, @NonNull AirshipConfigOptions airshipConfigOptions, @NonNull AirshipChannel airshipChannel, @NonNull PreferenceDataStore preferenceDataStore, @NonNull ActivityMonitor activityMonitor) {
        super(context, preferenceDataStore);
        this.f36232e = context.getApplicationContext();
        this.f36233f = airshipConfigOptions;
        this.f36234g = airshipChannel;
        this.f36237j = activityMonitor;
    }

    private boolean h() {
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        for (long j10 : this.f36239l) {
            if (j10 + 30000 < timeInMillis) {
                return false;
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public void i(long j10) {
        if (isEnabled()) {
            if (this.f36238k >= 6) {
                this.f36238k = 0;
            }
            long[] jArr = this.f36239l;
            int i10 = this.f36238k;
            jArr[i10] = j10;
            this.f36238k = i10 + 1;
            if (h()) {
                j();
            }
        }
    }

    private void j() {
        if (this.f36235h == null) {
            try {
                this.f36235h = (ClipboardManager) this.f36232e.getSystemService("clipboard");
            } catch (Exception e10) {
                UALog.e(e10, "Unable to initialize clipboard manager: ", new Object[0]);
            }
        }
        if (this.f36235h == null) {
            UALog.d("Unable to attempt channel capture, clipboard manager uninitialized", new Object[0]);
            return;
        }
        this.f36239l = new long[6];
        this.f36238k = 0;
        String id2 = this.f36234g.getId();
        String str = "ua:";
        if (!UAStringUtil.isEmpty(id2)) {
            str = str + id2;
        }
        try {
            new Handler(AirshipLoopers.getBackgroundLooper()).post(new b(str));
        } catch (Exception e11) {
            UALog.w(e11, "Channel capture failed! Unable to copy Channel ID to clipboard.", new Object[0]);
        }
    }

    /* access modifiers changed from: protected */
    public void d() {
        super.d();
        this.f36240m = this.f36233f.channelCaptureEnabled;
        this.f36237j.addApplicationListener(this.f36236i);
    }

    public boolean isEnabled() {
        return this.f36240m;
    }

    public void setEnabled(boolean z10) {
        this.f36240m = z10;
    }

    /* access modifiers changed from: protected */
    public void tearDown() {
        this.f36237j.removeApplicationListener(this.f36236i);
    }
}
