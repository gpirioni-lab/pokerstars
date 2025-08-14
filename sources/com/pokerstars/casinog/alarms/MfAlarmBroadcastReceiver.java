package com.pokerstars.casinog.alarms;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import com.google.android.exoplayer2.C;
import com.pokerstars.casinog.activities.DeepLinkActivity;
import com.pokerstars.mf.MfRAMService;
import jf.a;
import jf.l;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ld.f0;
import ld.k1;
import org.jetbrains.annotations.NotNull;
import rd.e;
import we.i2;

public final class MfAlarmBroadcastReceiver extends BroadcastReceiver {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f23735a = new a((DefaultConstructorMarker) null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void b(a aVar, Context context, String str, String str2, Uri uri, int i10, String str3, int i11, Object obj) {
            if ((i11 & 8) != 0) {
                uri = null;
            }
            Uri uri2 = uri;
            int i12 = (i11 & 16) != 0 ? 0 : i10;
            if ((i11 & 32) != 0) {
                str3 = "pn_default";
            }
            aVar.a(context, str, str2, uri2, i12, str3);
        }

        public final void a(@NotNull Context context, String str, String str2, Uri uri, int i10, @NotNull String str3) {
            NotificationManager notificationManager;
            int i11;
            Notification.Builder builder;
            Object systemService = context.getSystemService("notification");
            if (systemService instanceof NotificationManager) {
                notificationManager = (NotificationManager) systemService;
            } else {
                notificationManager = null;
            }
            if (notificationManager != null) {
                Intent intent = new Intent(context, DeepLinkActivity.class);
                if (uri != null) {
                    intent.setData(uri);
                }
                int i12 = Build.VERSION.SDK_INT;
                if (i12 >= 23) {
                    i11 = 201326592;
                } else {
                    i11 = C.BUFFER_FLAG_FIRST_SAMPLE;
                }
                boolean z10 = false;
                PendingIntent activity = PendingIntent.getActivity(context, 0, intent, i11);
                if (i12 >= 26) {
                    builder = new Notification.Builder(context, str3);
                } else {
                    builder = new Notification.Builder(context);
                }
                builder.setSmallIcon(k1.ic_statusbar).setContentText(str).setStyle(new Notification.BigTextStyle().bigText(str)).setAutoCancel(true).setContentIntent(activity);
                if (i12 >= 26) {
                    Notification.Builder unused = builder.setChannelId(str3);
                }
                if (str2 == null || str2.length() == 0) {
                    z10 = true;
                }
                if (!z10) {
                    builder.setContentTitle(str2);
                }
                notificationManager.notify(i10, builder.build());
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void b(View view) {
        if (!MfRAMService.R1().B3()) {
            l.H(l.f38944o.a(), (a.C0674a) null, 1, (Object) null);
        }
    }

    public void onReceive(@NotNull Context context, @NotNull Intent intent) {
        String str;
        boolean z10;
        String str2;
        String stringExtra;
        if (!Intrinsics.a(intent.getAction(), "android.app.action.SCHEDULE_EXACT_ALARM_PERMISSION_STATE_CHANGED")) {
            boolean z11 = true;
            boolean z12 = !f0.A0().isApplicationResumed();
            if (z12) {
                String stringExtra2 = intent.getStringExtra("param_channel");
                if (stringExtra2 == null) {
                    stringExtra2 = "";
                }
                int intExtra = intent.getIntExtra("param_request_id", 0);
                String stringExtra3 = intent.getStringExtra("param_title");
                f23735a.a(context, intent.getStringExtra("param_message"), stringExtra3, (Uri) null, intExtra, stringExtra2);
            } else if (!MfRAMService.R1().B3() && (stringExtra = intent.getStringExtra("param_message")) != null) {
                i2.w(stringExtra, "alert-snackbar-style", new rd.a());
            }
            String stringExtra4 = intent.getStringExtra("param_gai_category");
            if (z12) {
                str = "param_gai_action";
            } else {
                str = "param_gai_action_f";
            }
            String stringExtra5 = intent.getStringExtra(str);
            if (stringExtra4 == null || stringExtra4.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                if (!(stringExtra5 == null || stringExtra5.length() == 0)) {
                    z11 = false;
                }
                if (!z11) {
                    if (z12) {
                        str2 = "param_gai_action_label";
                    } else {
                        str2 = "param_gai_action_label_f";
                    }
                    sd.a.g(stringExtra4, stringExtra5, intent.getStringExtra(str2), 0, 8, (Object) null);
                }
            }
        } else if (Build.VERSION.SDK_INT >= 31) {
            e.d();
        }
    }
}
