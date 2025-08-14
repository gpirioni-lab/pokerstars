package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.widget.RemoteViews;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.graphics.drawable.IconCompat;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class a0 {

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        final Bundle f4220a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private IconCompat f4221b;

        /* renamed from: c  reason: collision with root package name */
        private final j1[] f4222c;

        /* renamed from: d  reason: collision with root package name */
        private final j1[] f4223d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f4224e;

        /* renamed from: f  reason: collision with root package name */
        boolean f4225f;

        /* renamed from: g  reason: collision with root package name */
        private final int f4226g;

        /* renamed from: h  reason: collision with root package name */
        private final boolean f4227h;
        @Deprecated

        /* renamed from: i  reason: collision with root package name */
        public int f4228i;

        /* renamed from: j  reason: collision with root package name */
        public CharSequence f4229j;

        /* renamed from: k  reason: collision with root package name */
        public PendingIntent f4230k;

        /* renamed from: l  reason: collision with root package name */
        private boolean f4231l;

        /* renamed from: androidx.core.app.a0$a$a  reason: collision with other inner class name */
        public static final class C0036a {

            /* renamed from: a  reason: collision with root package name */
            private final IconCompat f4232a;

            /* renamed from: b  reason: collision with root package name */
            private final CharSequence f4233b;

            /* renamed from: c  reason: collision with root package name */
            private final PendingIntent f4234c;

            /* renamed from: d  reason: collision with root package name */
            private boolean f4235d;

            /* renamed from: e  reason: collision with root package name */
            private final Bundle f4236e;

            /* renamed from: f  reason: collision with root package name */
            private ArrayList<j1> f4237f;

            /* renamed from: g  reason: collision with root package name */
            private int f4238g;

            /* renamed from: h  reason: collision with root package name */
            private boolean f4239h;

            /* renamed from: i  reason: collision with root package name */
            private boolean f4240i;

            /* renamed from: j  reason: collision with root package name */
            private boolean f4241j;

            /* JADX INFO: this call moved to the top of the method (can break code semantics) */
            public C0036a(int i10, @Nullable CharSequence charSequence, @Nullable PendingIntent pendingIntent) {
                this(i10 != 0 ? IconCompat.i((Resources) null, "", i10) : null, charSequence, pendingIntent, new Bundle(), (j1[]) null, true, 0, true, false, false);
            }

            private void d() {
                if (this.f4240i && this.f4234c == null) {
                    throw new NullPointerException("Contextual Actions must contain a valid PendingIntent");
                }
            }

            @NonNull
            public C0036a a(@Nullable Bundle bundle) {
                if (bundle != null) {
                    this.f4236e.putAll(bundle);
                }
                return this;
            }

            @NonNull
            public C0036a b(@Nullable j1 j1Var) {
                if (this.f4237f == null) {
                    this.f4237f = new ArrayList<>();
                }
                if (j1Var != null) {
                    this.f4237f.add(j1Var);
                }
                return this;
            }

            /* JADX WARNING: type inference failed for: r1v5, types: [java.lang.Object[]] */
            /* JADX WARNING: Multi-variable type inference failed */
            @androidx.annotation.NonNull
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public androidx.core.app.a0.a c() {
                /*
                    r17 = this;
                    r0 = r17
                    r17.d()
                    java.util.ArrayList r1 = new java.util.ArrayList
                    r1.<init>()
                    java.util.ArrayList r2 = new java.util.ArrayList
                    r2.<init>()
                    java.util.ArrayList<androidx.core.app.j1> r3 = r0.f4237f
                    if (r3 == 0) goto L_0x0031
                    java.util.Iterator r3 = r3.iterator()
                L_0x0017:
                    boolean r4 = r3.hasNext()
                    if (r4 == 0) goto L_0x0031
                    java.lang.Object r4 = r3.next()
                    androidx.core.app.j1 r4 = (androidx.core.app.j1) r4
                    boolean r5 = r4.k()
                    if (r5 == 0) goto L_0x002d
                    r1.add(r4)
                    goto L_0x0017
                L_0x002d:
                    r2.add(r4)
                    goto L_0x0017
                L_0x0031:
                    boolean r3 = r1.isEmpty()
                    r4 = 0
                    if (r3 == 0) goto L_0x003a
                    r11 = r4
                    goto L_0x0047
                L_0x003a:
                    int r3 = r1.size()
                    androidx.core.app.j1[] r3 = new androidx.core.app.j1[r3]
                    java.lang.Object[] r1 = r1.toArray(r3)
                    androidx.core.app.j1[] r1 = (androidx.core.app.j1[]) r1
                    r11 = r1
                L_0x0047:
                    boolean r1 = r2.isEmpty()
                    if (r1 == 0) goto L_0x004e
                    goto L_0x005b
                L_0x004e:
                    int r1 = r2.size()
                    androidx.core.app.j1[] r1 = new androidx.core.app.j1[r1]
                    java.lang.Object[] r1 = r2.toArray(r1)
                    r4 = r1
                    androidx.core.app.j1[] r4 = (androidx.core.app.j1[]) r4
                L_0x005b:
                    r10 = r4
                    androidx.core.app.a0$a r1 = new androidx.core.app.a0$a
                    androidx.core.graphics.drawable.IconCompat r6 = r0.f4232a
                    java.lang.CharSequence r7 = r0.f4233b
                    android.app.PendingIntent r8 = r0.f4234c
                    android.os.Bundle r9 = r0.f4236e
                    boolean r12 = r0.f4235d
                    int r13 = r0.f4238g
                    boolean r14 = r0.f4239h
                    boolean r15 = r0.f4240i
                    boolean r2 = r0.f4241j
                    r5 = r1
                    r16 = r2
                    r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
                    return r1
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.a0.a.C0036a.c():androidx.core.app.a0$a");
            }

            @NonNull
            public C0036a e(@NonNull b bVar) {
                bVar.a(this);
                return this;
            }

            private C0036a(@Nullable IconCompat iconCompat, @Nullable CharSequence charSequence, @Nullable PendingIntent pendingIntent, @NonNull Bundle bundle, @Nullable j1[] j1VarArr, boolean z10, int i10, boolean z11, boolean z12, boolean z13) {
                ArrayList<j1> arrayList;
                this.f4235d = true;
                this.f4239h = true;
                this.f4232a = iconCompat;
                this.f4233b = e.f(charSequence);
                this.f4234c = pendingIntent;
                this.f4236e = bundle;
                if (j1VarArr == null) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList<>(Arrays.asList(j1VarArr));
                }
                this.f4237f = arrayList;
                this.f4235d = z10;
                this.f4238g = i10;
                this.f4239h = z11;
                this.f4240i = z12;
                this.f4241j = z13;
            }
        }

        public interface b {
            @NonNull
            C0036a a(@NonNull C0036a aVar);
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public a(int i10, @Nullable CharSequence charSequence, @Nullable PendingIntent pendingIntent) {
            this(i10 != 0 ? IconCompat.i((Resources) null, "", i10) : null, charSequence, pendingIntent);
        }

        @Nullable
        public PendingIntent a() {
            return this.f4230k;
        }

        public boolean b() {
            return this.f4224e;
        }

        @NonNull
        public Bundle c() {
            return this.f4220a;
        }

        @Nullable
        public IconCompat d() {
            int i10;
            if (this.f4221b == null && (i10 = this.f4228i) != 0) {
                this.f4221b = IconCompat.i((Resources) null, "", i10);
            }
            return this.f4221b;
        }

        @Nullable
        public j1[] e() {
            return this.f4222c;
        }

        public int f() {
            return this.f4226g;
        }

        public boolean g() {
            return this.f4225f;
        }

        @Nullable
        public CharSequence h() {
            return this.f4229j;
        }

        public boolean i() {
            return this.f4231l;
        }

        public boolean j() {
            return this.f4227h;
        }

        public a(@Nullable IconCompat iconCompat, @Nullable CharSequence charSequence, @Nullable PendingIntent pendingIntent) {
            this(iconCompat, charSequence, pendingIntent, new Bundle(), (j1[]) null, (j1[]) null, true, 0, true, false, false);
        }

        a(@Nullable IconCompat iconCompat, @Nullable CharSequence charSequence, @Nullable PendingIntent pendingIntent, @Nullable Bundle bundle, @Nullable j1[] j1VarArr, @Nullable j1[] j1VarArr2, boolean z10, int i10, boolean z11, boolean z12, boolean z13) {
            this.f4225f = true;
            this.f4221b = iconCompat;
            if (iconCompat != null && iconCompat.m() == 2) {
                this.f4228i = iconCompat.k();
            }
            this.f4229j = e.f(charSequence);
            this.f4230k = pendingIntent;
            this.f4220a = bundle == null ? new Bundle() : bundle;
            this.f4222c = j1VarArr;
            this.f4223d = j1VarArr2;
            this.f4224e = z10;
            this.f4226g = i10;
            this.f4225f = z11;
            this.f4227h = z12;
            this.f4231l = z13;
        }
    }

    public static class b extends h {

        /* renamed from: e  reason: collision with root package name */
        private IconCompat f4242e;

        /* renamed from: f  reason: collision with root package name */
        private IconCompat f4243f;

        /* renamed from: g  reason: collision with root package name */
        private boolean f4244g;

        /* renamed from: h  reason: collision with root package name */
        private CharSequence f4245h;

        /* renamed from: i  reason: collision with root package name */
        private boolean f4246i;

        @RequiresApi
        private static class a {
            @RequiresApi
            static void a(Notification.BigPictureStyle bigPictureStyle, Bitmap bitmap) {
                bigPictureStyle.bigLargeIcon(bitmap);
            }

            @RequiresApi
            static void b(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
                bigPictureStyle.setSummaryText(charSequence);
            }
        }

        @RequiresApi
        /* renamed from: androidx.core.app.a0$b$b  reason: collision with other inner class name */
        private static class C0037b {
            @RequiresApi
            static void a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                Notification.BigPictureStyle unused = bigPictureStyle.bigLargeIcon(icon);
            }
        }

        @RequiresApi
        private static class c {
            @RequiresApi
            static void a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                Notification.BigPictureStyle unused = bigPictureStyle.bigPicture(icon);
            }

            @RequiresApi
            static void b(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
                Notification.BigPictureStyle unused = bigPictureStyle.setContentDescription(charSequence);
            }

            @RequiresApi
            static void c(Notification.BigPictureStyle bigPictureStyle, boolean z10) {
                Notification.BigPictureStyle unused = bigPictureStyle.showBigPictureWhenCollapsed(z10);
            }
        }

        public void b(t tVar) {
            Context context;
            int i10 = Build.VERSION.SDK_INT;
            Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(tVar.a()).setBigContentTitle(this.f4276b);
            IconCompat iconCompat = this.f4242e;
            Context context2 = null;
            if (iconCompat != null) {
                if (i10 >= 31) {
                    if (tVar instanceof y0) {
                        context = ((y0) tVar).f();
                    } else {
                        context = null;
                    }
                    c.a(bigContentTitle, this.f4242e.s(context));
                } else if (iconCompat.m() == 1) {
                    bigContentTitle = bigContentTitle.bigPicture(this.f4242e.j());
                }
            }
            if (this.f4244g) {
                IconCompat iconCompat2 = this.f4243f;
                if (iconCompat2 == null) {
                    a.a(bigContentTitle, (Bitmap) null);
                } else if (i10 >= 23) {
                    if (tVar instanceof y0) {
                        context2 = ((y0) tVar).f();
                    }
                    C0037b.a(bigContentTitle, this.f4243f.s(context2));
                } else if (iconCompat2.m() == 1) {
                    a.a(bigContentTitle, this.f4243f.j());
                } else {
                    a.a(bigContentTitle, (Bitmap) null);
                }
            }
            if (this.f4278d) {
                a.b(bigContentTitle, this.f4277c);
            }
            if (i10 >= 31) {
                c.c(bigContentTitle, this.f4246i);
                c.b(bigContentTitle, this.f4245h);
            }
        }

        /* access modifiers changed from: protected */
        @NonNull
        public String c() {
            return "androidx.core.app.NotificationCompat$BigPictureStyle";
        }

        @NonNull
        public b h(@Nullable Bitmap bitmap) {
            IconCompat iconCompat;
            if (bitmap == null) {
                iconCompat = null;
            } else {
                iconCompat = IconCompat.f(bitmap);
            }
            this.f4243f = iconCompat;
            this.f4244g = true;
            return this;
        }

        @NonNull
        public b i(@Nullable Bitmap bitmap) {
            this.f4242e = bitmap == null ? null : IconCompat.f(bitmap);
            return this;
        }

        @NonNull
        public b j(@Nullable CharSequence charSequence) {
            this.f4276b = e.f(charSequence);
            return this;
        }

        @NonNull
        public b k(@Nullable CharSequence charSequence) {
            this.f4277c = e.f(charSequence);
            this.f4278d = true;
            return this;
        }
    }

    public static class c extends h {

        /* renamed from: e  reason: collision with root package name */
        private CharSequence f4247e;

        public void a(@NonNull Bundle bundle) {
            super.a(bundle);
        }

        public void b(t tVar) {
            Notification.BigTextStyle bigText = new Notification.BigTextStyle(tVar.a()).setBigContentTitle(this.f4276b).bigText(this.f4247e);
            if (this.f4278d) {
                bigText.setSummaryText(this.f4277c);
            }
        }

        /* access modifiers changed from: protected */
        @NonNull
        public String c() {
            return "androidx.core.app.NotificationCompat$BigTextStyle";
        }

        @NonNull
        public c h(@Nullable CharSequence charSequence) {
            this.f4247e = e.f(charSequence);
            return this;
        }

        @NonNull
        public c i(@Nullable CharSequence charSequence) {
            this.f4276b = e.f(charSequence);
            return this;
        }

        @NonNull
        public c j(@Nullable CharSequence charSequence) {
            this.f4277c = e.f(charSequence);
            this.f4278d = true;
            return this;
        }
    }

    public static final class d {
        @Nullable
        public static Notification.BubbleMetadata a(@Nullable d dVar) {
            return null;
        }
    }

    public interface f {
        @NonNull
        e extend(@NonNull e eVar);
    }

    public static class g extends h {

        /* renamed from: e  reason: collision with root package name */
        private ArrayList<CharSequence> f4274e = new ArrayList<>();

        public void b(t tVar) {
            Notification.InboxStyle bigContentTitle = new Notification.InboxStyle(tVar.a()).setBigContentTitle(this.f4276b);
            if (this.f4278d) {
                bigContentTitle.setSummaryText(this.f4277c);
            }
            Iterator<CharSequence> it = this.f4274e.iterator();
            while (it.hasNext()) {
                bigContentTitle.addLine(it.next());
            }
        }

        /* access modifiers changed from: protected */
        @NonNull
        public String c() {
            return "androidx.core.app.NotificationCompat$InboxStyle";
        }

        @NonNull
        public g h(@Nullable CharSequence charSequence) {
            if (charSequence != null) {
                this.f4274e.add(e.f(charSequence));
            }
            return this;
        }

        @NonNull
        public g i(@Nullable CharSequence charSequence) {
            this.f4276b = e.f(charSequence);
            return this;
        }

        @NonNull
        public g j(@Nullable CharSequence charSequence) {
            this.f4277c = e.f(charSequence);
            this.f4278d = true;
            return this;
        }
    }

    public static abstract class h {

        /* renamed from: a  reason: collision with root package name */
        protected e f4275a;

        /* renamed from: b  reason: collision with root package name */
        CharSequence f4276b;

        /* renamed from: c  reason: collision with root package name */
        CharSequence f4277c;

        /* renamed from: d  reason: collision with root package name */
        boolean f4278d = false;

        public void a(@NonNull Bundle bundle) {
            if (this.f4278d) {
                bundle.putCharSequence("android.summaryText", this.f4277c);
            }
            CharSequence charSequence = this.f4276b;
            if (charSequence != null) {
                bundle.putCharSequence("android.title.big", charSequence);
            }
            String c10 = c();
            if (c10 != null) {
                bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", c10);
            }
        }

        public abstract void b(t tVar);

        /* access modifiers changed from: protected */
        @Nullable
        public String c() {
            return null;
        }

        public RemoteViews d(t tVar) {
            return null;
        }

        public RemoteViews e(t tVar) {
            return null;
        }

        public RemoteViews f(t tVar) {
            return null;
        }

        public void g(@Nullable e eVar) {
            if (this.f4275a != eVar) {
                this.f4275a = eVar;
                if (eVar != null) {
                    eVar.I(this);
                }
            }
        }
    }

    public static final class i implements f {

        /* renamed from: a  reason: collision with root package name */
        private ArrayList<a> f4279a = new ArrayList<>();

        /* renamed from: b  reason: collision with root package name */
        private int f4280b = 1;

        /* renamed from: c  reason: collision with root package name */
        private PendingIntent f4281c;

        /* renamed from: d  reason: collision with root package name */
        private ArrayList<Notification> f4282d = new ArrayList<>();

        /* renamed from: e  reason: collision with root package name */
        private Bitmap f4283e;

        /* renamed from: f  reason: collision with root package name */
        private int f4284f;

        /* renamed from: g  reason: collision with root package name */
        private int f4285g = 8388613;

        /* renamed from: h  reason: collision with root package name */
        private int f4286h = -1;

        /* renamed from: i  reason: collision with root package name */
        private int f4287i = 0;

        /* renamed from: j  reason: collision with root package name */
        private int f4288j;

        /* renamed from: k  reason: collision with root package name */
        private int f4289k = 80;

        /* renamed from: l  reason: collision with root package name */
        private int f4290l;

        /* renamed from: m  reason: collision with root package name */
        private String f4291m;

        /* renamed from: n  reason: collision with root package name */
        private String f4292n;

        @RequiresApi
        private static Notification.Action c(a aVar) {
            Notification.Action.Builder builder;
            Bundle bundle;
            int i10;
            Icon icon;
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 23) {
                IconCompat d10 = aVar.d();
                if (d10 == null) {
                    icon = null;
                } else {
                    icon = d10.r();
                }
                builder = new Notification.Action.Builder(icon, aVar.h(), aVar.a());
            } else {
                IconCompat d11 = aVar.d();
                if (d11 == null || d11.m() != 2) {
                    i10 = 0;
                } else {
                    i10 = d11.k();
                }
                builder = new Notification.Action.Builder(i10, aVar.h(), aVar.a());
            }
            if (aVar.c() != null) {
                bundle = new Bundle(aVar.c());
            } else {
                bundle = new Bundle();
            }
            bundle.putBoolean("android.support.allowGeneratedReplies", aVar.b());
            if (i11 >= 24) {
                Notification.Action.Builder unused = builder.setAllowGeneratedReplies(aVar.b());
            }
            if (i11 >= 31) {
                Notification.Action.Builder unused2 = builder.setAuthenticationRequired(aVar.i());
            }
            builder.addExtras(bundle);
            j1[] e10 = aVar.e();
            if (e10 != null) {
                for (RemoteInput addRemoteInput : j1.b(e10)) {
                    builder.addRemoteInput(addRemoteInput);
                }
            }
            return builder.build();
        }

        @NonNull
        public i a(@NonNull List<a> list) {
            this.f4279a.addAll(list);
            return this;
        }

        @NonNull
        /* renamed from: b */
        public i clone() {
            i iVar = new i();
            iVar.f4279a = new ArrayList<>(this.f4279a);
            iVar.f4280b = this.f4280b;
            iVar.f4281c = this.f4281c;
            iVar.f4282d = new ArrayList<>(this.f4282d);
            iVar.f4283e = this.f4283e;
            iVar.f4284f = this.f4284f;
            iVar.f4285g = this.f4285g;
            iVar.f4286h = this.f4286h;
            iVar.f4287i = this.f4287i;
            iVar.f4288j = this.f4288j;
            iVar.f4289k = this.f4289k;
            iVar.f4290l = this.f4290l;
            iVar.f4291m = this.f4291m;
            iVar.f4292n = this.f4292n;
            return iVar;
        }

        @NonNull
        public e extend(@NonNull e eVar) {
            Bundle bundle = new Bundle();
            if (!this.f4279a.isEmpty()) {
                ArrayList arrayList = new ArrayList(this.f4279a.size());
                Iterator<a> it = this.f4279a.iterator();
                while (it.hasNext()) {
                    arrayList.add(c(it.next()));
                }
                bundle.putParcelableArrayList("actions", arrayList);
            }
            int i10 = this.f4280b;
            if (i10 != 1) {
                bundle.putInt("flags", i10);
            }
            PendingIntent pendingIntent = this.f4281c;
            if (pendingIntent != null) {
                bundle.putParcelable("displayIntent", pendingIntent);
            }
            if (!this.f4282d.isEmpty()) {
                ArrayList<Notification> arrayList2 = this.f4282d;
                bundle.putParcelableArray("pages", (Parcelable[]) arrayList2.toArray(new Notification[arrayList2.size()]));
            }
            Bitmap bitmap = this.f4283e;
            if (bitmap != null) {
                bundle.putParcelable(StyleConstants.PropertyNames.BACKGROUND, bitmap);
            }
            int i11 = this.f4284f;
            if (i11 != 0) {
                bundle.putInt("contentIcon", i11);
            }
            int i12 = this.f4285g;
            if (i12 != 8388613) {
                bundle.putInt("contentIconGravity", i12);
            }
            int i13 = this.f4286h;
            if (i13 != -1) {
                bundle.putInt("contentActionIndex", i13);
            }
            int i14 = this.f4287i;
            if (i14 != 0) {
                bundle.putInt("customSizePreset", i14);
            }
            int i15 = this.f4288j;
            if (i15 != 0) {
                bundle.putInt("customContentHeight", i15);
            }
            int i16 = this.f4289k;
            if (i16 != 80) {
                bundle.putInt("gravity", i16);
            }
            int i17 = this.f4290l;
            if (i17 != 0) {
                bundle.putInt("hintScreenTimeout", i17);
            }
            String str = this.f4291m;
            if (str != null) {
                bundle.putString("dismissalId", str);
            }
            String str2 = this.f4292n;
            if (str2 != null) {
                bundle.putString("bridgeTag", str2);
            }
            eVar.e().putBundle("android.wearable.EXTENSIONS", bundle);
            return eVar;
        }
    }

    @Nullable
    public static String a(@NonNull Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return notification.getChannelId();
        }
        return null;
    }

    @Nullable
    public static Bundle b(@NonNull Notification notification) {
        return notification.extras;
    }

    public static class e {
        boolean A;
        boolean B;
        String C;
        Bundle D;
        int E;
        int F;
        Notification G;
        RemoteViews H;
        RemoteViews I;
        RemoteViews J;
        String K;
        int L;
        String M;
        long N;
        int O;
        int P;
        boolean Q;
        Notification R;
        boolean S;
        Icon T;
        @Deprecated
        public ArrayList<String> U;

        /* renamed from: a  reason: collision with root package name */
        public Context f4248a;

        /* renamed from: b  reason: collision with root package name */
        public ArrayList<a> f4249b;
        @NonNull

        /* renamed from: c  reason: collision with root package name */
        public ArrayList<h1> f4250c;

        /* renamed from: d  reason: collision with root package name */
        ArrayList<a> f4251d;

        /* renamed from: e  reason: collision with root package name */
        CharSequence f4252e;

        /* renamed from: f  reason: collision with root package name */
        CharSequence f4253f;

        /* renamed from: g  reason: collision with root package name */
        PendingIntent f4254g;

        /* renamed from: h  reason: collision with root package name */
        PendingIntent f4255h;

        /* renamed from: i  reason: collision with root package name */
        RemoteViews f4256i;

        /* renamed from: j  reason: collision with root package name */
        Bitmap f4257j;

        /* renamed from: k  reason: collision with root package name */
        CharSequence f4258k;

        /* renamed from: l  reason: collision with root package name */
        int f4259l;

        /* renamed from: m  reason: collision with root package name */
        int f4260m;

        /* renamed from: n  reason: collision with root package name */
        boolean f4261n;

        /* renamed from: o  reason: collision with root package name */
        boolean f4262o;

        /* renamed from: p  reason: collision with root package name */
        h f4263p;

        /* renamed from: q  reason: collision with root package name */
        CharSequence f4264q;

        /* renamed from: r  reason: collision with root package name */
        CharSequence f4265r;

        /* renamed from: s  reason: collision with root package name */
        CharSequence[] f4266s;

        /* renamed from: t  reason: collision with root package name */
        int f4267t;

        /* renamed from: u  reason: collision with root package name */
        int f4268u;

        /* renamed from: v  reason: collision with root package name */
        boolean f4269v;

        /* renamed from: w  reason: collision with root package name */
        String f4270w;

        /* renamed from: x  reason: collision with root package name */
        boolean f4271x;

        /* renamed from: y  reason: collision with root package name */
        String f4272y;

        /* renamed from: z  reason: collision with root package name */
        boolean f4273z;

        public e(@NonNull Context context, @NonNull String str) {
            this.f4249b = new ArrayList<>();
            this.f4250c = new ArrayList<>();
            this.f4251d = new ArrayList<>();
            this.f4261n = true;
            this.f4273z = false;
            this.E = 0;
            this.F = 0;
            this.L = 0;
            this.O = 0;
            this.P = 0;
            Notification notification = new Notification();
            this.R = notification;
            this.f4248a = context;
            this.K = str;
            notification.when = System.currentTimeMillis();
            this.R.audioStreamType = -1;
            this.f4260m = 0;
            this.U = new ArrayList<>();
            this.Q = true;
        }

        @Nullable
        protected static CharSequence f(@Nullable CharSequence charSequence) {
            if (charSequence != null && charSequence.length() > 5120) {
                return charSequence.subSequence(0, 5120);
            }
            return charSequence;
        }

        @Nullable
        private Bitmap g(@Nullable Bitmap bitmap) {
            if (bitmap == null || Build.VERSION.SDK_INT >= 27) {
                return bitmap;
            }
            Resources resources = this.f4248a.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(t1.b.f14961b);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(t1.b.f14960a);
            if (bitmap.getWidth() <= dimensionPixelSize && bitmap.getHeight() <= dimensionPixelSize2) {
                return bitmap;
            }
            double min = Math.min(((double) dimensionPixelSize) / ((double) Math.max(1, bitmap.getWidth())), ((double) dimensionPixelSize2) / ((double) Math.max(1, bitmap.getHeight())));
            return Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * min), (int) Math.ceil(((double) bitmap.getHeight()) * min), true);
        }

        private void t(int i10, boolean z10) {
            if (z10) {
                Notification notification = this.R;
                notification.flags = i10 | notification.flags;
                return;
            }
            Notification notification2 = this.R;
            notification2.flags = (~i10) & notification2.flags;
        }

        @NonNull
        public e A(boolean z10) {
            t(2, z10);
            return this;
        }

        @NonNull
        public e B(boolean z10) {
            t(8, z10);
            return this;
        }

        @NonNull
        public e C(int i10) {
            this.f4260m = i10;
            return this;
        }

        @NonNull
        public e D(int i10, int i11, boolean z10) {
            this.f4267t = i10;
            this.f4268u = i11;
            this.f4269v = z10;
            return this;
        }

        @NonNull
        public e E(@Nullable Notification notification) {
            this.G = notification;
            return this;
        }

        @NonNull
        public e F(boolean z10) {
            this.f4261n = z10;
            return this;
        }

        @NonNull
        public e G(int i10) {
            this.R.icon = i10;
            return this;
        }

        @NonNull
        public e H(@Nullable Uri uri) {
            Notification notification = this.R;
            notification.sound = uri;
            notification.audioStreamType = -1;
            notification.audioAttributes = new AudioAttributes.Builder().setContentType(4).setUsage(5).build();
            return this;
        }

        @NonNull
        public e I(@Nullable h hVar) {
            if (this.f4263p != hVar) {
                this.f4263p = hVar;
                if (hVar != null) {
                    hVar.g(this);
                }
            }
            return this;
        }

        @NonNull
        public e J(@Nullable CharSequence charSequence) {
            this.f4264q = f(charSequence);
            return this;
        }

        @NonNull
        public e K(@Nullable CharSequence charSequence) {
            this.R.tickerText = f(charSequence);
            return this;
        }

        @NonNull
        public e L(boolean z10) {
            this.f4262o = z10;
            return this;
        }

        @NonNull
        public e M(@Nullable long[] jArr) {
            this.R.vibrate = jArr;
            return this;
        }

        @NonNull
        public e N(int i10) {
            this.F = i10;
            return this;
        }

        @NonNull
        public e O(long j10) {
            this.R.when = j10;
            return this;
        }

        @NonNull
        public e a(int i10, @Nullable CharSequence charSequence, @Nullable PendingIntent pendingIntent) {
            this.f4249b.add(new a(i10, charSequence, pendingIntent));
            return this;
        }

        @NonNull
        public e b(@Nullable a aVar) {
            if (aVar != null) {
                this.f4249b.add(aVar);
            }
            return this;
        }

        @NonNull
        public Notification c() {
            return new y0(this).c();
        }

        @NonNull
        public e d(@NonNull f fVar) {
            fVar.extend(this);
            return this;
        }

        @NonNull
        public Bundle e() {
            if (this.D == null) {
                this.D = new Bundle();
            }
            return this.D;
        }

        @NonNull
        public e h(boolean z10) {
            t(16, z10);
            return this;
        }

        @NonNull
        public e i(int i10) {
            this.L = i10;
            return this;
        }

        @NonNull
        public e j(@Nullable String str) {
            this.C = str;
            return this;
        }

        @NonNull
        public e k(@NonNull String str) {
            this.K = str;
            return this;
        }

        @NonNull
        public e l(int i10) {
            this.E = i10;
            return this;
        }

        @NonNull
        public e m(boolean z10) {
            this.A = z10;
            this.B = true;
            return this;
        }

        @NonNull
        public e n(@Nullable PendingIntent pendingIntent) {
            this.f4254g = pendingIntent;
            return this;
        }

        @NonNull
        public e o(@Nullable CharSequence charSequence) {
            this.f4253f = f(charSequence);
            return this;
        }

        @NonNull
        public e p(@Nullable CharSequence charSequence) {
            this.f4252e = f(charSequence);
            return this;
        }

        @NonNull
        public e q(@Nullable RemoteViews remoteViews) {
            this.H = remoteViews;
            return this;
        }

        @NonNull
        public e r(int i10) {
            Notification notification = this.R;
            notification.defaults = i10;
            if ((i10 & 4) != 0) {
                notification.flags |= 1;
            }
            return this;
        }

        @NonNull
        public e s(@Nullable PendingIntent pendingIntent) {
            this.R.deleteIntent = pendingIntent;
            return this;
        }

        @NonNull
        public e u(int i10) {
            this.P = i10;
            return this;
        }

        @NonNull
        public e v(@Nullable String str) {
            this.f4270w = str;
            return this;
        }

        @NonNull
        public e w(@Nullable Bitmap bitmap) {
            this.f4257j = g(bitmap);
            return this;
        }

        @NonNull
        public e x(int i10, int i11, int i12) {
            int i13;
            Notification notification = this.R;
            notification.ledARGB = i10;
            notification.ledOnMS = i11;
            notification.ledOffMS = i12;
            if (i11 == 0 || i12 == 0) {
                i13 = 0;
            } else {
                i13 = 1;
            }
            notification.flags = i13 | (notification.flags & -2);
            return this;
        }

        @NonNull
        public e y(boolean z10) {
            this.f4273z = z10;
            return this;
        }

        @NonNull
        public e z(int i10) {
            this.f4259l = i10;
            return this;
        }

        @Deprecated
        public e(@NonNull Context context) {
            this(context, (String) null);
        }
    }
}
