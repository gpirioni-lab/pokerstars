package rd;

import android.app.Activity;
import android.app.AlarmManager;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.RequiresApi;
import androidx.core.app.e1;
import androidx.fragment.app.Fragment;
import com.google.android.exoplayer2.C;
import com.pokerstars.casinog.alarms.MfAlarmBroadcastReceiver;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.k1;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mpbba.impl.PlatformApplicationImpl;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpsrv.Translation;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import we.h;

public final class e {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final e f27843a = new e();

    /* renamed from: b  reason: collision with root package name */
    private static Bundle f27844b;

    public static final class b extends Navigator.TaskActivityRunnable {
        b() {
        }

        /* access modifiers changed from: private */
        public static final void d(Activity activity) {
            Intent intent = new Intent("android.settings.REQUEST_SCHEDULE_EXACT_ALARM");
            intent.setFlags(268468224);
            try {
                activity.startActivity(intent);
            } catch (ActivityNotFoundException unused) {
            }
        }

        /* access modifiers changed from: private */
        public static final void e() {
        }

        /* access modifiers changed from: private */
        public static final void f() {
            f4.f31157e.a().z("mfprefs_reminder_permission_asked", true);
        }

        @RequiresApi
        public void run() {
            Activity activity = getActivity();
            if (activity != null) {
                ArrayList arrayList = new ArrayList(3);
                arrayList.add(new MessageBoxFragment.AlertScreenButton(Translation.translate("TXTCLI_Settings"), "settings", new f(activity)));
                arrayList.add(new MessageBoxFragment.AlertScreenButton(Translation.translate("TXTCLI_No"), mpsrvConstants.PYRBEButtonNameNo, new g()));
                arrayList.add(new MessageBoxFragment.AlertScreenButton(Translation.translate("TXTCLI_DonXt_ask_me_again"), "dontAskAgain", new h()));
                String translate = Translation.translate("TXTMOB_Want_to_be_reminded_when_your__ELL");
                String translate2 = Translation.translate("TXTMOB_To_show_tournament_reminders_w_ELL");
                h.j(translate + "\n\n" + translate2, (Fragment) null, true, (Runnable) null, arrayList, 0, (String) null, 96, (Object) null);
            }
        }
    }

    private e() {
    }

    public static final boolean a(@NotNull e1 e1Var) {
        T t10;
        boolean z10;
        if (e1Var.a()) {
            if (Build.VERSION.SDK_INT < 26) {
                return true;
            }
            Iterator<T> it = e1Var.h().iterator();
            while (true) {
                if (!it.hasNext()) {
                    t10 = null;
                    break;
                }
                t10 = it.next();
                if (((NotificationChannel) t10).getImportance() == 0) {
                    z10 = true;
                    continue;
                } else {
                    z10 = false;
                    continue;
                }
                if (z10) {
                    break;
                }
            }
            if (t10 == null) {
                return true;
            }
        }
        return false;
    }

    public static final boolean b(int i10) {
        int i11;
        AlarmManager alarmManager;
        Context y02 = f0.y0();
        Intent intent = new Intent(y02, MfAlarmBroadcastReceiver.class);
        if (Build.VERSION.SDK_INT >= 23) {
            i11 = 603979776;
        } else {
            i11 = 536870912;
        }
        PendingIntent broadcast = PendingIntent.getBroadcast(y02, i10, intent, i11);
        if (broadcast == null) {
            return false;
        }
        Object systemService = y02.getSystemService("alarm");
        if (systemService instanceof AlarmManager) {
            alarmManager = (AlarmManager) systemService;
        } else {
            alarmManager = null;
        }
        if (alarmManager == null) {
            return false;
        }
        alarmManager.cancel(broadcast);
        return true;
    }

    public static final void c() {
        NotificationManager notificationManager;
        boolean z10;
        if (Build.VERSION.SDK_INT >= 26) {
            ArrayList<a> arrayList = new ArrayList<>(1);
            if (k1.TOURNEY_PUSH.on()) {
                arrayList.add(new a("pn_default", 4, "App notifications", (String) null, (Integer) null, (long[]) null, 56, (DefaultConstructorMarker) null));
            }
            Object systemService = f0.y0().getSystemService("notification");
            if (systemService instanceof NotificationManager) {
                notificationManager = (NotificationManager) systemService;
            } else {
                notificationManager = null;
            }
            if (notificationManager != null) {
                for (a aVar : arrayList) {
                    NotificationChannel notificationChannel = new NotificationChannel("pn_default", aVar.d(), aVar.b());
                    String a10 = aVar.a();
                    if (a10 == null || a10.length() == 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (!z10) {
                        notificationChannel.setDescription(aVar.a());
                    }
                    notificationChannel.enableLights(true);
                    notificationChannel.enableVibration(true);
                    if (aVar.c() != null) {
                        notificationChannel.setLightColor(aVar.c().intValue());
                    }
                    if (aVar.e() != null) {
                        notificationChannel.setVibrationPattern(aVar.e());
                    }
                    notificationManager.createNotificationChannel(notificationChannel);
                }
            }
        }
    }

    public static final void d() {
        Bundle bundle = f27844b;
        if (bundle != null) {
            String string = bundle.getString("title");
            String string2 = bundle.getString(WebComponentsConstants.StarsWebConstants.MESSAGE);
            long j10 = bundle.getLong("triggerTime");
            String string3 = bundle.getString("channelId");
            int i10 = bundle.getInt("requestId");
            String string4 = bundle.getString("gaiCategory");
            String string5 = bundle.getString("gaiAction");
            String string6 = bundle.getString("gaiActionLabel");
            String string7 = bundle.getString("gaiActionForeground");
            String string8 = bundle.getString("gaiActionLabelForeground");
            if (!(string2 == null || string3 == null)) {
                f(string, string2, j10, string3, i10, string4, string5, string6, string7, string8);
                f0.N1(Translation.translate("TXTMOB_You_will_get_a_reminder_before_ELL"), 1);
            }
        }
        f27844b = null;
    }

    private static final void e(Bundle bundle) {
        f27844b = bundle;
        PlatformApplicationImpl.navigator().scheduleTask(new b(), (Navigator.OnCompletedListener) null);
    }

    public static final boolean f(String str, @NotNull String str2, long j10, @NotNull String str3, int i10, String str4, String str5, String str6, String str7, String str8) {
        AlarmManager alarmManager;
        boolean z10;
        boolean z11;
        int i11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        String str9 = str;
        String str10 = str2;
        long j11 = j10;
        String str11 = str3;
        int i12 = i10;
        String str12 = str4;
        String str13 = str5;
        String str14 = str6;
        String str15 = str7;
        String str16 = str8;
        Context y02 = f0.y0();
        Object systemService = y02.getSystemService("alarm");
        if (systemService instanceof AlarmManager) {
            alarmManager = (AlarmManager) systemService;
        } else {
            alarmManager = null;
        }
        if (alarmManager == null) {
            return false;
        }
        int i13 = Build.VERSION.SDK_INT;
        if (i13 < 31 || alarmManager.canScheduleExactAlarms()) {
            Intent intent = new Intent(y02, MfAlarmBroadcastReceiver.class);
            if (str9 == null || str.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                intent.putExtra("param_title", str9);
            }
            intent.putExtra("param_message", str10);
            intent.putExtra("param_channel", str11);
            if (str12 == null || str4.length() == 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (!z11) {
                if (str13 == null || str5.length() == 0) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (!z12) {
                    intent.putExtra("param_gai_category", str12);
                    intent.putExtra("param_gai_action", str13);
                    if (str14 == null || str6.length() == 0) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (!z13) {
                        intent.putExtra("param_gai_action_label", str14);
                    }
                    if (str15 == null || str7.length() == 0) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    if (!z14) {
                        intent.putExtra("param_gai_action_f", str15);
                        if (str16 == null || str8.length() == 0) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        if (!z15) {
                            intent.putExtra("param_gai_action_label_f", str16);
                        }
                    }
                }
            }
            intent.putExtra("param_request_id", i12);
            if (i13 >= 23) {
                i11 = 201326592;
            } else {
                i11 = C.BUFFER_FLAG_FIRST_SAMPLE;
            }
            PendingIntent broadcast = PendingIntent.getBroadcast(y02, i12, intent, i11);
            if (i13 >= 23) {
                alarmManager.setExactAndAllowWhileIdle(0, j11, broadcast);
                return true;
            }
            alarmManager.setExact(0, j11, broadcast);
            return true;
        } else if (i13 < 31 || f4.f31157e.a().j("mfprefs_reminder_permission_asked", false)) {
            return false;
        } else {
            Bundle bundle = new Bundle(10);
            bundle.putString("title", str9);
            bundle.putString(WebComponentsConstants.StarsWebConstants.MESSAGE, str10);
            bundle.putLong("triggerTime", j11);
            bundle.putString("channelId", str11);
            bundle.putInt("requestId", i12);
            bundle.putString("gaiCategory", str12);
            bundle.putString("gaiAction", str13);
            bundle.putString("gaiActionLabel", str14);
            bundle.putString("gaiActionForeground", str15);
            bundle.putString("gaiActionLabelForeground", str16);
            e(bundle);
            return false;
        }
    }

    private static final class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final String f27845a;

        /* renamed from: b  reason: collision with root package name */
        private final int f27846b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final String f27847c;

        /* renamed from: d  reason: collision with root package name */
        private final String f27848d;

        /* renamed from: e  reason: collision with root package name */
        private final Integer f27849e;

        /* renamed from: f  reason: collision with root package name */
        private final long[] f27850f;

        public a(@NotNull String str, int i10, @NotNull String str2, String str3, Integer num, long[] jArr) {
            this.f27845a = str;
            this.f27846b = i10;
            this.f27847c = str2;
            this.f27848d = str3;
            this.f27849e = num;
            this.f27850f = jArr;
        }

        public final String a() {
            return this.f27848d;
        }

        public final int b() {
            return this.f27846b;
        }

        public final Integer c() {
            return this.f27849e;
        }

        @NotNull
        public final String d() {
            return this.f27847c;
        }

        public final long[] e() {
            return this.f27850f;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.a(this.f27845a, aVar.f27845a) && this.f27846b == aVar.f27846b && Intrinsics.a(this.f27847c, aVar.f27847c) && Intrinsics.a(this.f27848d, aVar.f27848d) && Intrinsics.a(this.f27849e, aVar.f27849e) && Intrinsics.a(this.f27850f, aVar.f27850f);
        }

        public int hashCode() {
            int hashCode = ((((this.f27845a.hashCode() * 31) + this.f27846b) * 31) + this.f27847c.hashCode()) * 31;
            String str = this.f27848d;
            int i10 = 0;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            Integer num = this.f27849e;
            int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            long[] jArr = this.f27850f;
            if (jArr != null) {
                i10 = Arrays.hashCode(jArr);
            }
            return hashCode3 + i10;
        }

        @NotNull
        public String toString() {
            String str = this.f27845a;
            int i10 = this.f27846b;
            String str2 = this.f27847c;
            String str3 = this.f27848d;
            Integer num = this.f27849e;
            String arrays = Arrays.toString(this.f27850f);
            return "NotificationChannel(id=" + str + ", importance=" + i10 + ", name=" + str2 + ", description=" + str3 + ", lightColor=" + num + ", vibrationPattern=" + arrays + ")";
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ a(String str, int i10, String str2, String str3, Integer num, long[] jArr, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i10, str2, (i11 & 8) != 0 ? null : str3, (i11 & 16) != 0 ? null : num, (i11 & 32) != 0 ? null : jArr);
        }
    }
}
