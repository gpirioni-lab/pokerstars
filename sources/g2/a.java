package g2;

import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.util.i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class a {

    /* renamed from: m  reason: collision with root package name */
    private static final Object f11425m = new Object();

    /* renamed from: n  reason: collision with root package name */
    private static volatile a f11426n;

    /* renamed from: a  reason: collision with root package name */
    private final ReadWriteLock f11427a = new ReentrantReadWriteLock();

    /* renamed from: b  reason: collision with root package name */
    private final Set<d> f11428b;

    /* renamed from: c  reason: collision with root package name */
    private int f11429c = 3;

    /* renamed from: d  reason: collision with root package name */
    private final Handler f11430d;

    /* renamed from: e  reason: collision with root package name */
    private final b f11431e;

    /* renamed from: f  reason: collision with root package name */
    final f f11432f;

    /* renamed from: g  reason: collision with root package name */
    final boolean f11433g;

    /* renamed from: h  reason: collision with root package name */
    final boolean f11434h;

    /* renamed from: i  reason: collision with root package name */
    final int[] f11435i;

    /* renamed from: j  reason: collision with root package name */
    private final boolean f11436j;

    /* renamed from: k  reason: collision with root package name */
    private final int f11437k;

    /* renamed from: l  reason: collision with root package name */
    private final int f11438l;

    @RequiresApi
    /* renamed from: g2.a$a  reason: collision with other inner class name */
    private static final class C0145a extends b {

        /* renamed from: b  reason: collision with root package name */
        private volatile c f11439b;

        /* renamed from: c  reason: collision with root package name */
        private volatile g f11440c;

        /* renamed from: g2.a$a$a  reason: collision with other inner class name */
        class C0146a extends g {
            C0146a() {
            }

            public void a(@Nullable Throwable th2) {
                C0145a.this.f11442a.j(th2);
            }

            public void b(@NonNull g gVar) {
                C0145a.this.d(gVar);
            }
        }

        C0145a(a aVar) {
            super(aVar);
        }

        /* access modifiers changed from: package-private */
        public void a() {
            try {
                this.f11442a.f11432f.a(new C0146a());
            } catch (Throwable th2) {
                this.f11442a.j(th2);
            }
        }

        /* access modifiers changed from: package-private */
        public CharSequence b(@NonNull CharSequence charSequence, int i10, int i11, int i12, boolean z10) {
            return this.f11439b.h(charSequence, i10, i11, i12, z10);
        }

        /* access modifiers changed from: package-private */
        public void c(@NonNull EditorInfo editorInfo) {
            editorInfo.extras.putInt("android.support.text.emoji.emojiCompat_metadataVersion", this.f11440c.e());
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", this.f11442a.f11433g);
        }

        /* access modifiers changed from: package-private */
        public void d(@NonNull g gVar) {
            if (gVar == null) {
                this.f11442a.j(new IllegalArgumentException("metadataRepo cannot be null"));
                return;
            }
            this.f11440c = gVar;
            g gVar2 = this.f11440c;
            h hVar = new h();
            a aVar = this.f11442a;
            this.f11439b = new c(gVar2, hVar, aVar.f11434h, aVar.f11435i);
            this.f11442a.k();
        }
    }

    private static class b {

        /* renamed from: a  reason: collision with root package name */
        final a f11442a;

        b(a aVar) {
            this.f11442a = aVar;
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

        /* renamed from: a  reason: collision with root package name */
        final f f11443a;

        /* renamed from: b  reason: collision with root package name */
        boolean f11444b;

        /* renamed from: c  reason: collision with root package name */
        boolean f11445c;

        /* renamed from: d  reason: collision with root package name */
        int[] f11446d;

        /* renamed from: e  reason: collision with root package name */
        Set<d> f11447e;

        /* renamed from: f  reason: collision with root package name */
        boolean f11448f;

        /* renamed from: g  reason: collision with root package name */
        int f11449g = -16711936;

        /* renamed from: h  reason: collision with root package name */
        int f11450h = 0;

        protected c(@NonNull f fVar) {
            i.h(fVar, "metadataLoader cannot be null.");
            this.f11443a = fVar;
        }

        public c a(@NonNull d dVar) {
            i.h(dVar, "initCallback cannot be null");
            if (this.f11447e == null) {
                this.f11447e = new androidx.collection.b();
            }
            this.f11447e.add(dVar);
            return this;
        }

        public c b(boolean z10) {
            this.f11444b = z10;
            return this;
        }
    }

    public static abstract class d {
        public void a(@Nullable Throwable th2) {
        }

        public void b() {
        }
    }

    private static class e implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final List<d> f11451a;

        /* renamed from: b  reason: collision with root package name */
        private final Throwable f11452b;

        /* renamed from: c  reason: collision with root package name */
        private final int f11453c;

        e(@NonNull d dVar, int i10) {
            this(Arrays.asList(new d[]{(d) i.h(dVar, "initCallback cannot be null")}), i10, (Throwable) null);
        }

        public void run() {
            int size = this.f11451a.size();
            int i10 = 0;
            if (this.f11453c != 1) {
                while (i10 < size) {
                    this.f11451a.get(i10).a(this.f11452b);
                    i10++;
                }
                return;
            }
            while (i10 < size) {
                this.f11451a.get(i10).b();
                i10++;
            }
        }

        e(@NonNull Collection<d> collection, int i10) {
            this(collection, i10, (Throwable) null);
        }

        e(@NonNull Collection<d> collection, int i10, @Nullable Throwable th2) {
            i.h(collection, "initCallbacks cannot be null");
            this.f11451a = new ArrayList(collection);
            this.f11453c = i10;
            this.f11452b = th2;
        }
    }

    public interface f {
        void a(@NonNull g gVar);
    }

    public static abstract class g {
        public abstract void a(@Nullable Throwable th2);

        public abstract void b(@NonNull g gVar);
    }

    @RequiresApi
    static class h {
        h() {
        }

        /* access modifiers changed from: package-private */
        public d a(@NonNull b bVar) {
            return new h(bVar);
        }
    }

    private a(@NonNull c cVar) {
        this.f11433g = cVar.f11444b;
        this.f11434h = cVar.f11445c;
        this.f11435i = cVar.f11446d;
        this.f11436j = cVar.f11448f;
        this.f11437k = cVar.f11449g;
        this.f11432f = cVar.f11443a;
        this.f11438l = cVar.f11450h;
        this.f11430d = new Handler(Looper.getMainLooper());
        androidx.collection.b bVar = new androidx.collection.b();
        this.f11428b = bVar;
        Set<d> set = cVar.f11447e;
        if (set != null && !set.isEmpty()) {
            bVar.addAll(cVar.f11447e);
        }
        this.f11431e = new C0145a(this);
        i();
    }

    public static a a() {
        boolean z10;
        a aVar;
        synchronized (f11425m) {
            if (f11426n != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            i.j(z10, "EmojiCompat is not initialized. Please call EmojiCompat.init() first");
            aVar = f11426n;
        }
        return aVar;
    }

    public static boolean d(@NonNull InputConnection inputConnection, @NonNull Editable editable, int i10, int i11, boolean z10) {
        return c.c(inputConnection, editable, i10, i11, z10);
    }

    public static boolean e(@NonNull Editable editable, int i10, KeyEvent keyEvent) {
        return c.d(editable, i10, keyEvent);
    }

    public static a f(@NonNull c cVar) {
        if (f11426n == null) {
            synchronized (f11425m) {
                if (f11426n == null) {
                    f11426n = new a(cVar);
                }
            }
        }
        return f11426n;
    }

    private boolean h() {
        return c() == 1;
    }

    /* JADX INFO: finally extract failed */
    private void i() {
        this.f11427a.writeLock().lock();
        try {
            if (this.f11438l == 0) {
                this.f11429c = 0;
            }
            this.f11427a.writeLock().unlock();
            if (c() == 0) {
                this.f11431e.a();
            }
        } catch (Throwable th2) {
            this.f11427a.writeLock().unlock();
            throw th2;
        }
    }

    /* access modifiers changed from: package-private */
    public int b() {
        return this.f11437k;
    }

    public int c() {
        this.f11427a.readLock().lock();
        try {
            return this.f11429c;
        } finally {
            this.f11427a.readLock().unlock();
        }
    }

    /* access modifiers changed from: package-private */
    public boolean g() {
        return this.f11436j;
    }

    /* JADX INFO: finally extract failed */
    /* access modifiers changed from: package-private */
    public void j(@Nullable Throwable th2) {
        ArrayList arrayList = new ArrayList();
        this.f11427a.writeLock().lock();
        try {
            this.f11429c = 2;
            arrayList.addAll(this.f11428b);
            this.f11428b.clear();
            this.f11427a.writeLock().unlock();
            this.f11430d.post(new e(arrayList, this.f11429c, th2));
        } catch (Throwable th3) {
            this.f11427a.writeLock().unlock();
            throw th3;
        }
    }

    /* JADX INFO: finally extract failed */
    /* access modifiers changed from: package-private */
    public void k() {
        ArrayList arrayList = new ArrayList();
        this.f11427a.writeLock().lock();
        try {
            this.f11429c = 1;
            arrayList.addAll(this.f11428b);
            this.f11428b.clear();
            this.f11427a.writeLock().unlock();
            this.f11430d.post(new e((Collection<d>) arrayList, this.f11429c));
        } catch (Throwable th2) {
            this.f11427a.writeLock().unlock();
            throw th2;
        }
    }

    public CharSequence l(@NonNull CharSequence charSequence) {
        int i10;
        if (charSequence == null) {
            i10 = 0;
        } else {
            i10 = charSequence.length();
        }
        return m(charSequence, 0, i10);
    }

    public CharSequence m(@NonNull CharSequence charSequence, int i10, int i11) {
        return n(charSequence, i10, i11, Integer.MAX_VALUE);
    }

    public CharSequence n(@NonNull CharSequence charSequence, int i10, int i11, int i12) {
        return o(charSequence, i10, i11, i12, 0);
    }

    public CharSequence o(@NonNull CharSequence charSequence, int i10, int i11, int i12, int i13) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        i.j(h(), "Not initialized yet");
        i.e(i10, "start cannot be negative");
        i.e(i11, "end cannot be negative");
        i.e(i12, "maxEmojiCount cannot be negative");
        if (i10 <= i11) {
            z10 = true;
        } else {
            z10 = false;
        }
        i.b(z10, "start should be <= than end");
        if (charSequence == null) {
            return charSequence;
        }
        if (i10 <= charSequence.length()) {
            z11 = true;
        } else {
            z11 = false;
        }
        i.b(z11, "start should be < than charSequence length");
        if (i11 <= charSequence.length()) {
            z12 = true;
        } else {
            z12 = false;
        }
        i.b(z12, "end should be < than charSequence length");
        if (charSequence.length() == 0 || i10 == i11) {
            return charSequence;
        }
        if (i13 == 1) {
            z13 = true;
        } else if (i13 != 2) {
            z13 = this.f11433g;
        } else {
            z13 = false;
        }
        return this.f11431e.b(charSequence, i10, i11, i12, z13);
    }

    public void p(@NonNull d dVar) {
        i.h(dVar, "initCallback cannot be null");
        this.f11427a.writeLock().lock();
        try {
            int i10 = this.f11429c;
            if (i10 != 1) {
                if (i10 != 2) {
                    this.f11428b.add(dVar);
                }
            }
            this.f11430d.post(new e(dVar, i10));
        } finally {
            this.f11427a.writeLock().unlock();
        }
    }

    public void q(@NonNull EditorInfo editorInfo) {
        if (h() && editorInfo != null && editorInfo.extras != null) {
            this.f11431e.c(editorInfo);
        }
    }
}
