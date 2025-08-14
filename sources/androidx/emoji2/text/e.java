package androidx.emoji2.text;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class e {

    /* renamed from: n  reason: collision with root package name */
    private static final Object f5357n = new Object();

    /* renamed from: o  reason: collision with root package name */
    private static final Object f5358o = new Object();
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private static volatile e f5359p;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ReadWriteLock f5360a = new ReentrantReadWriteLock();
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final Set<C0072e> f5361b;

    /* renamed from: c  reason: collision with root package name */
    private volatile int f5362c = 3;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private final Handler f5363d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    private final b f5364e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    final g f5365f;

    /* renamed from: g  reason: collision with root package name */
    final boolean f5366g;

    /* renamed from: h  reason: collision with root package name */
    final boolean f5367h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    final int[] f5368i;

    /* renamed from: j  reason: collision with root package name */
    private final boolean f5369j;

    /* renamed from: k  reason: collision with root package name */
    private final int f5370k;

    /* renamed from: l  reason: collision with root package name */
    private final int f5371l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public final d f5372m;

    @RequiresApi
    private static final class a extends b {

        /* renamed from: b  reason: collision with root package name */
        private volatile h f5373b;

        /* renamed from: c  reason: collision with root package name */
        private volatile m f5374c;

        /* renamed from: androidx.emoji2.text.e$a$a  reason: collision with other inner class name */
        class C0071a extends h {
            C0071a() {
            }

            public void a(@Nullable Throwable th2) {
                a.this.f5376a.m(th2);
            }

            public void b(@NonNull m mVar) {
                a.this.d(mVar);
            }
        }

        a(e eVar) {
            super(eVar);
        }

        /* access modifiers changed from: package-private */
        public void a() {
            try {
                this.f5376a.f5365f.a(new C0071a());
            } catch (Throwable th2) {
                this.f5376a.m(th2);
            }
        }

        /* access modifiers changed from: package-private */
        public CharSequence b(@NonNull CharSequence charSequence, int i10, int i11, int i12, boolean z10) {
            return this.f5373b.h(charSequence, i10, i11, i12, z10);
        }

        /* access modifiers changed from: package-private */
        public void c(@NonNull EditorInfo editorInfo) {
            editorInfo.extras.putInt("android.support.text.emoji.emojiCompat_metadataVersion", this.f5374c.e());
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", this.f5376a.f5366g);
        }

        /* access modifiers changed from: package-private */
        public void d(@NonNull m mVar) {
            if (mVar == null) {
                this.f5376a.m(new IllegalArgumentException("metadataRepo cannot be null"));
                return;
            }
            this.f5374c = mVar;
            m mVar2 = this.f5374c;
            i iVar = new i();
            d a10 = this.f5376a.f5372m;
            e eVar = this.f5376a;
            this.f5373b = new h(mVar2, iVar, a10, eVar.f5367h, eVar.f5368i);
            this.f5376a.n();
        }
    }

    private static class b {

        /* renamed from: a  reason: collision with root package name */
        final e f5376a;

        b(e eVar) {
            this.f5376a = eVar;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            throw null;
        }

        /* access modifiers changed from: package-private */
        public CharSequence b(@NonNull CharSequence charSequence, int i10, int i11, int i12, boolean z10) {
            throw null;
        }

        /* access modifiers changed from: package-private */
        public void c(@NonNull EditorInfo editorInfo) {
            throw null;
        }
    }

    public static abstract class c {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        final g f5377a;

        /* renamed from: b  reason: collision with root package name */
        boolean f5378b;

        /* renamed from: c  reason: collision with root package name */
        boolean f5379c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        int[] f5380d;
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        Set<C0072e> f5381e;

        /* renamed from: f  reason: collision with root package name */
        boolean f5382f;

        /* renamed from: g  reason: collision with root package name */
        int f5383g = -16711936;

        /* renamed from: h  reason: collision with root package name */
        int f5384h = 0;
        @NonNull

        /* renamed from: i  reason: collision with root package name */
        d f5385i = new d();

        protected c(@NonNull g gVar) {
            androidx.core.util.i.h(gVar, "metadataLoader cannot be null.");
            this.f5377a = gVar;
        }

        /* access modifiers changed from: protected */
        @NonNull
        public final g a() {
            return this.f5377a;
        }

        @NonNull
        public c b(int i10) {
            this.f5384h = i10;
            return this;
        }
    }

    public interface d {
        boolean a(@NonNull CharSequence charSequence, int i10, int i11, int i12);
    }

    /* renamed from: androidx.emoji2.text.e$e  reason: collision with other inner class name */
    public static abstract class C0072e {
        public void a(@Nullable Throwable th2) {
        }

        public void b() {
        }
    }

    private static class f implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final List<C0072e> f5386a;

        /* renamed from: b  reason: collision with root package name */
        private final Throwable f5387b;

        /* renamed from: c  reason: collision with root package name */
        private final int f5388c;

        f(@NonNull C0072e eVar, int i10) {
            this(Arrays.asList(new C0072e[]{(C0072e) androidx.core.util.i.h(eVar, "initCallback cannot be null")}), i10, (Throwable) null);
        }

        public void run() {
            int size = this.f5386a.size();
            int i10 = 0;
            if (this.f5388c != 1) {
                while (i10 < size) {
                    this.f5386a.get(i10).a(this.f5387b);
                    i10++;
                }
                return;
            }
            while (i10 < size) {
                this.f5386a.get(i10).b();
                i10++;
            }
        }

        f(@NonNull Collection<C0072e> collection, int i10) {
            this(collection, i10, (Throwable) null);
        }

        f(@NonNull Collection<C0072e> collection, int i10, @Nullable Throwable th2) {
            androidx.core.util.i.h(collection, "initCallbacks cannot be null");
            this.f5386a = new ArrayList(collection);
            this.f5388c = i10;
            this.f5387b = th2;
        }
    }

    public interface g {
        void a(@NonNull h hVar);
    }

    public static abstract class h {
        public abstract void a(@Nullable Throwable th2);

        public abstract void b(@NonNull m mVar);
    }

    @RequiresApi
    static class i {
        i() {
        }

        /* access modifiers changed from: package-private */
        public i a(@NonNull g gVar) {
            return new o(gVar);
        }
    }

    private e(@NonNull c cVar) {
        this.f5366g = cVar.f5378b;
        this.f5367h = cVar.f5379c;
        this.f5368i = cVar.f5380d;
        this.f5369j = cVar.f5382f;
        this.f5370k = cVar.f5383g;
        this.f5365f = cVar.f5377a;
        this.f5371l = cVar.f5384h;
        this.f5372m = cVar.f5385i;
        this.f5363d = new Handler(Looper.getMainLooper());
        androidx.collection.b bVar = new androidx.collection.b();
        this.f5361b = bVar;
        Set<C0072e> set = cVar.f5381e;
        if (set != null && !set.isEmpty()) {
            bVar.addAll(cVar.f5381e);
        }
        this.f5364e = new a(this);
        l();
    }

    @NonNull
    public static e b() {
        e eVar;
        boolean z10;
        synchronized (f5357n) {
            eVar = f5359p;
            if (eVar != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            androidx.core.util.i.j(z10, "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
        }
        return eVar;
    }

    public static boolean e(@NonNull InputConnection inputConnection, @NonNull Editable editable, int i10, int i11, boolean z10) {
        return h.c(inputConnection, editable, i10, i11, z10);
    }

    public static boolean f(@NonNull Editable editable, int i10, @NonNull KeyEvent keyEvent) {
        return h.d(editable, i10, keyEvent);
    }

    @NonNull
    public static e g(@NonNull c cVar) {
        e eVar = f5359p;
        if (eVar == null) {
            synchronized (f5357n) {
                eVar = f5359p;
                if (eVar == null) {
                    eVar = new e(cVar);
                    f5359p = eVar;
                }
            }
        }
        return eVar;
    }

    public static boolean h() {
        return f5359p != null;
    }

    private boolean j() {
        return d() == 1;
    }

    /* JADX INFO: finally extract failed */
    private void l() {
        this.f5360a.writeLock().lock();
        try {
            if (this.f5371l == 0) {
                this.f5362c = 0;
            }
            this.f5360a.writeLock().unlock();
            if (d() == 0) {
                this.f5364e.a();
            }
        } catch (Throwable th2) {
            this.f5360a.writeLock().unlock();
            throw th2;
        }
    }

    public int c() {
        return this.f5370k;
    }

    public int d() {
        this.f5360a.readLock().lock();
        try {
            return this.f5362c;
        } finally {
            this.f5360a.readLock().unlock();
        }
    }

    public boolean i() {
        return this.f5369j;
    }

    public void k() {
        boolean z10 = true;
        if (this.f5371l != 1) {
            z10 = false;
        }
        androidx.core.util.i.j(z10, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (!j()) {
            this.f5360a.writeLock().lock();
            try {
                if (this.f5362c != 0) {
                    this.f5362c = 0;
                    this.f5360a.writeLock().unlock();
                    this.f5364e.a();
                }
            } finally {
                this.f5360a.writeLock().unlock();
            }
        }
    }

    /* JADX INFO: finally extract failed */
    /* access modifiers changed from: package-private */
    public void m(@Nullable Throwable th2) {
        ArrayList arrayList = new ArrayList();
        this.f5360a.writeLock().lock();
        try {
            this.f5362c = 2;
            arrayList.addAll(this.f5361b);
            this.f5361b.clear();
            this.f5360a.writeLock().unlock();
            this.f5363d.post(new f(arrayList, this.f5362c, th2));
        } catch (Throwable th3) {
            this.f5360a.writeLock().unlock();
            throw th3;
        }
    }

    /* JADX INFO: finally extract failed */
    /* access modifiers changed from: package-private */
    public void n() {
        ArrayList arrayList = new ArrayList();
        this.f5360a.writeLock().lock();
        try {
            this.f5362c = 1;
            arrayList.addAll(this.f5361b);
            this.f5361b.clear();
            this.f5360a.writeLock().unlock();
            this.f5363d.post(new f((Collection<C0072e>) arrayList, this.f5362c));
        } catch (Throwable th2) {
            this.f5360a.writeLock().unlock();
            throw th2;
        }
    }

    @Nullable
    public CharSequence o(@Nullable CharSequence charSequence) {
        int i10;
        if (charSequence == null) {
            i10 = 0;
        } else {
            i10 = charSequence.length();
        }
        return p(charSequence, 0, i10);
    }

    @Nullable
    public CharSequence p(@Nullable CharSequence charSequence, int i10, int i11) {
        return q(charSequence, i10, i11, Integer.MAX_VALUE);
    }

    @Nullable
    public CharSequence q(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        return r(charSequence, i10, i11, i12, 0);
    }

    @Nullable
    public CharSequence r(@Nullable CharSequence charSequence, int i10, int i11, int i12, int i13) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        androidx.core.util.i.j(j(), "Not initialized yet");
        androidx.core.util.i.e(i10, "start cannot be negative");
        androidx.core.util.i.e(i11, "end cannot be negative");
        androidx.core.util.i.e(i12, "maxEmojiCount cannot be negative");
        if (i10 <= i11) {
            z10 = true;
        } else {
            z10 = false;
        }
        androidx.core.util.i.b(z10, "start should be <= than end");
        if (charSequence == null) {
            return null;
        }
        if (i10 <= charSequence.length()) {
            z11 = true;
        } else {
            z11 = false;
        }
        androidx.core.util.i.b(z11, "start should be < than charSequence length");
        if (i11 <= charSequence.length()) {
            z12 = true;
        } else {
            z12 = false;
        }
        androidx.core.util.i.b(z12, "end should be < than charSequence length");
        if (charSequence.length() == 0 || i10 == i11) {
            return charSequence;
        }
        if (i13 == 1) {
            z13 = true;
        } else if (i13 != 2) {
            z13 = this.f5366g;
        } else {
            z13 = false;
        }
        return this.f5364e.b(charSequence, i10, i11, i12, z13);
    }

    public void s(@NonNull C0072e eVar) {
        androidx.core.util.i.h(eVar, "initCallback cannot be null");
        this.f5360a.writeLock().lock();
        try {
            if (this.f5362c != 1) {
                if (this.f5362c != 2) {
                    this.f5361b.add(eVar);
                }
            }
            this.f5363d.post(new f(eVar, this.f5362c));
        } finally {
            this.f5360a.writeLock().unlock();
        }
    }

    public void t(@NonNull C0072e eVar) {
        androidx.core.util.i.h(eVar, "initCallback cannot be null");
        this.f5360a.writeLock().lock();
        try {
            this.f5361b.remove(eVar);
        } finally {
            this.f5360a.writeLock().unlock();
        }
    }

    public void u(@NonNull EditorInfo editorInfo) {
        if (j() && editorInfo != null) {
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            this.f5364e.c(editorInfo);
        }
    }
}
