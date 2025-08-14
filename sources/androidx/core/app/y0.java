package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.annotation.Nullable;
import androidx.collection.b;
import androidx.core.app.a0;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

class y0 implements t {

    /* renamed from: a  reason: collision with root package name */
    private final Context f4400a;

    /* renamed from: b  reason: collision with root package name */
    private final Notification.Builder f4401b;

    /* renamed from: c  reason: collision with root package name */
    private final a0.e f4402c;

    /* renamed from: d  reason: collision with root package name */
    private RemoteViews f4403d;

    /* renamed from: e  reason: collision with root package name */
    private RemoteViews f4404e;

    /* renamed from: f  reason: collision with root package name */
    private final List<Bundle> f4405f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    private final Bundle f4406g = new Bundle();

    /* renamed from: h  reason: collision with root package name */
    private int f4407h;

    /* renamed from: i  reason: collision with root package name */
    private RemoteViews f4408i;

    y0(a0.e eVar) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        List<String> list;
        int i10;
        Icon icon;
        this.f4402c = eVar;
        this.f4400a = eVar.f4248a;
        if (Build.VERSION.SDK_INT >= 26) {
            this.f4401b = new Notification.Builder(eVar.f4248a, eVar.K);
        } else {
            this.f4401b = new Notification.Builder(eVar.f4248a);
        }
        Notification notification = eVar.R;
        Notification.Builder lights = this.f4401b.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, eVar.f4256i).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS);
        if ((notification.flags & 2) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        Notification.Builder ongoing = lights.setOngoing(z10);
        if ((notification.flags & 8) != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        Notification.Builder onlyAlertOnce = ongoing.setOnlyAlertOnce(z11);
        if ((notification.flags & 16) != 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        Notification.Builder deleteIntent = onlyAlertOnce.setAutoCancel(z12).setDefaults(notification.defaults).setContentTitle(eVar.f4252e).setContentText(eVar.f4253f).setContentInfo(eVar.f4258k).setContentIntent(eVar.f4254g).setDeleteIntent(notification.deleteIntent);
        PendingIntent pendingIntent = eVar.f4255h;
        if ((notification.flags & 128) != 0) {
            z13 = true;
        } else {
            z13 = false;
        }
        deleteIntent.setFullScreenIntent(pendingIntent, z13).setLargeIcon(eVar.f4257j).setNumber(eVar.f4259l).setProgress(eVar.f4267t, eVar.f4268u, eVar.f4269v);
        this.f4401b.setSubText(eVar.f4264q).setUsesChronometer(eVar.f4262o).setPriority(eVar.f4260m);
        Iterator<a0.a> it = eVar.f4249b.iterator();
        while (it.hasNext()) {
            b(it.next());
        }
        Bundle bundle = eVar.D;
        if (bundle != null) {
            this.f4406g.putAll(bundle);
        }
        int i11 = Build.VERSION.SDK_INT;
        this.f4403d = eVar.H;
        this.f4404e = eVar.I;
        this.f4401b.setShowWhen(eVar.f4261n);
        this.f4401b.setLocalOnly(eVar.f4273z).setGroup(eVar.f4270w).setGroupSummary(eVar.f4271x).setSortKey(eVar.f4272y);
        this.f4407h = eVar.O;
        this.f4401b.setCategory(eVar.C).setColor(eVar.E).setVisibility(eVar.F).setPublicVersion(eVar.G).setSound(notification.sound, notification.audioAttributes);
        if (i11 < 28) {
            list = e(g(eVar.f4250c), eVar.U);
        } else {
            list = eVar.U;
        }
        if (list != null && !list.isEmpty()) {
            for (String addPerson : list) {
                this.f4401b.addPerson(addPerson);
            }
        }
        this.f4408i = eVar.J;
        if (eVar.f4251d.size() > 0) {
            Bundle bundle2 = eVar.e().getBundle("android.car.EXTENSIONS");
            bundle2 = bundle2 == null ? new Bundle() : bundle2;
            Bundle bundle3 = new Bundle(bundle2);
            Bundle bundle4 = new Bundle();
            for (int i12 = 0; i12 < eVar.f4251d.size(); i12++) {
                bundle4.putBundle(Integer.toString(i12), z0.a(eVar.f4251d.get(i12)));
            }
            bundle2.putBundle("invisible_actions", bundle4);
            bundle3.putBundle("invisible_actions", bundle4);
            eVar.e().putBundle("android.car.EXTENSIONS", bundle2);
            this.f4406g.putBundle("android.car.EXTENSIONS", bundle3);
        }
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 23 && (icon = eVar.T) != null) {
            Notification.Builder unused = this.f4401b.setSmallIcon(icon);
        }
        if (i13 >= 24) {
            Notification.Builder unused2 = this.f4401b.setExtras(eVar.D).setRemoteInputHistory(eVar.f4266s);
            RemoteViews remoteViews = eVar.H;
            if (remoteViews != null) {
                Notification.Builder unused3 = this.f4401b.setCustomContentView(remoteViews);
            }
            RemoteViews remoteViews2 = eVar.I;
            if (remoteViews2 != null) {
                Notification.Builder unused4 = this.f4401b.setCustomBigContentView(remoteViews2);
            }
            RemoteViews remoteViews3 = eVar.J;
            if (remoteViews3 != null) {
                Notification.Builder unused5 = this.f4401b.setCustomHeadsUpContentView(remoteViews3);
            }
        }
        if (i13 >= 26) {
            Notification.Builder unused6 = this.f4401b.setBadgeIconType(eVar.L).setSettingsText(eVar.f4265r).setShortcutId(eVar.M).setTimeoutAfter(eVar.N).setGroupAlertBehavior(eVar.O);
            if (eVar.B) {
                Notification.Builder unused7 = this.f4401b.setColorized(eVar.A);
            }
            if (!TextUtils.isEmpty(eVar.K)) {
                this.f4401b.setSound((Uri) null).setDefaults(0).setLights(0, 0, 0).setVibrate((long[]) null);
            }
        }
        if (i13 >= 28) {
            Iterator<h1> it2 = eVar.f4250c.iterator();
            while (it2.hasNext()) {
                Notification.Builder unused8 = this.f4401b.addPerson(it2.next().h());
            }
        }
        int i14 = Build.VERSION.SDK_INT;
        if (i14 >= 29) {
            Notification.Builder unused9 = this.f4401b.setAllowSystemGeneratedContextualActions(eVar.Q);
            Notification.Builder unused10 = this.f4401b.setBubbleMetadata(a0.d.a((a0.d) null));
        }
        if (i14 >= 31 && (i10 = eVar.P) != 0) {
            Notification.Builder unused11 = this.f4401b.setForegroundServiceBehavior(i10);
        }
        if (eVar.S) {
            if (this.f4402c.f4271x) {
                this.f4407h = 2;
            } else {
                this.f4407h = 1;
            }
            this.f4401b.setVibrate((long[]) null);
            this.f4401b.setSound((Uri) null);
            int i15 = notification.defaults & -2 & -3;
            notification.defaults = i15;
            this.f4401b.setDefaults(i15);
            if (i14 >= 26) {
                if (TextUtils.isEmpty(this.f4402c.f4270w)) {
                    this.f4401b.setGroup("silent");
                }
                Notification.Builder unused12 = this.f4401b.setGroupAlertBehavior(this.f4407h);
            }
        }
    }

    private void b(a0.a aVar) {
        Notification.Action.Builder builder;
        Bundle bundle;
        int i10;
        Icon icon;
        int i11 = Build.VERSION.SDK_INT;
        IconCompat d10 = aVar.d();
        if (i11 >= 23) {
            if (d10 != null) {
                icon = d10.r();
            } else {
                icon = null;
            }
            builder = new Notification.Action.Builder(icon, aVar.h(), aVar.a());
        } else {
            if (d10 != null) {
                i10 = d10.k();
            } else {
                i10 = 0;
            }
            builder = new Notification.Action.Builder(i10, aVar.h(), aVar.a());
        }
        if (aVar.e() != null) {
            for (RemoteInput addRemoteInput : j1.b(aVar.e())) {
                builder.addRemoteInput(addRemoteInput);
            }
        }
        if (aVar.c() != null) {
            bundle = new Bundle(aVar.c());
        } else {
            bundle = new Bundle();
        }
        bundle.putBoolean("android.support.allowGeneratedReplies", aVar.b());
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 24) {
            Notification.Action.Builder unused = builder.setAllowGeneratedReplies(aVar.b());
        }
        bundle.putInt("android.support.action.semanticAction", aVar.f());
        if (i12 >= 28) {
            Notification.Action.Builder unused2 = builder.setSemanticAction(aVar.f());
        }
        if (i12 >= 29) {
            Notification.Action.Builder unused3 = builder.setContextual(aVar.j());
        }
        if (i12 >= 31) {
            Notification.Action.Builder unused4 = builder.setAuthenticationRequired(aVar.i());
        }
        bundle.putBoolean("android.support.action.showsUserInterface", aVar.g());
        builder.addExtras(bundle);
        this.f4401b.addAction(builder.build());
    }

    @Nullable
    private static List<String> e(@Nullable List<String> list, @Nullable List<String> list2) {
        if (list == null) {
            return list2;
        }
        if (list2 == null) {
            return list;
        }
        b bVar = new b(list.size() + list2.size());
        bVar.addAll(list);
        bVar.addAll(list2);
        return new ArrayList(bVar);
    }

    @Nullable
    private static List<String> g(@Nullable List<h1> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (h1 g10 : list) {
            arrayList.add(g10.g());
        }
        return arrayList;
    }

    private void h(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults = notification.defaults & -2 & -3;
    }

    public Notification.Builder a() {
        return this.f4401b;
    }

    public Notification c() {
        RemoteViews remoteViews;
        Bundle b10;
        RemoteViews f10;
        RemoteViews d10;
        a0.h hVar = this.f4402c.f4263p;
        if (hVar != null) {
            hVar.b(this);
        }
        if (hVar != null) {
            remoteViews = hVar.e(this);
        } else {
            remoteViews = null;
        }
        Notification d11 = d();
        if (remoteViews != null) {
            d11.contentView = remoteViews;
        } else {
            RemoteViews remoteViews2 = this.f4402c.H;
            if (remoteViews2 != null) {
                d11.contentView = remoteViews2;
            }
        }
        if (!(hVar == null || (d10 = hVar.d(this)) == null)) {
            d11.bigContentView = d10;
        }
        if (!(hVar == null || (f10 = this.f4402c.f4263p.f(this)) == null)) {
            d11.headsUpContentView = f10;
        }
        if (!(hVar == null || (b10 = a0.b(d11)) == null)) {
            hVar.a(b10);
        }
        return d11;
    }

    /* access modifiers changed from: protected */
    public Notification d() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 26) {
            return this.f4401b.build();
        }
        if (i10 >= 24) {
            Notification build = this.f4401b.build();
            if (this.f4407h != 0) {
                if (!(build.getGroup() == null || (build.flags & 512) == 0 || this.f4407h != 2)) {
                    h(build);
                }
                if (build.getGroup() != null && (build.flags & 512) == 0 && this.f4407h == 1) {
                    h(build);
                }
            }
            return build;
        }
        this.f4401b.setExtras(this.f4406g);
        Notification build2 = this.f4401b.build();
        RemoteViews remoteViews = this.f4403d;
        if (remoteViews != null) {
            build2.contentView = remoteViews;
        }
        RemoteViews remoteViews2 = this.f4404e;
        if (remoteViews2 != null) {
            build2.bigContentView = remoteViews2;
        }
        RemoteViews remoteViews3 = this.f4408i;
        if (remoteViews3 != null) {
            build2.headsUpContentView = remoteViews3;
        }
        if (this.f4407h != 0) {
            if (!(build2.getGroup() == null || (build2.flags & 512) == 0 || this.f4407h != 2)) {
                h(build2);
            }
            if (build2.getGroup() != null && (build2.flags & 512) == 0 && this.f4407h == 1) {
                h(build2);
            }
        }
        return build2;
    }

    /* access modifiers changed from: package-private */
    public Context f() {
        return this.f4400a;
    }
}
