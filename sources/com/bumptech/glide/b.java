package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import b6.a0;
import b6.c;
import b6.g;
import b6.p;
import b6.s;
import b6.w;
import b6.y;
import c6.a;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.request.e;
import com.bumptech.glide.request.f;
import h6.m;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import r5.j;
import s5.k;
import u5.k;
import v5.d;
import w5.h;
import y5.a;
import y5.b;
import y5.d;
import y5.e;
import y5.f;
import y5.k;
import y5.s;
import y5.t;
import y5.u;
import y5.v;
import y5.w;
import y5.x;
import z5.a;
import z5.b;
import z5.c;
import z5.d;
import z5.e;

public class b implements ComponentCallbacks2 {

    /* renamed from: l  reason: collision with root package name */
    private static volatile b f8826l;

    /* renamed from: m  reason: collision with root package name */
    private static volatile boolean f8827m;

    /* renamed from: a  reason: collision with root package name */
    private final k f8828a;

    /* renamed from: b  reason: collision with root package name */
    private final d f8829b;

    /* renamed from: c  reason: collision with root package name */
    private final h f8830c;

    /* renamed from: d  reason: collision with root package name */
    private final d f8831d;

    /* renamed from: e  reason: collision with root package name */
    private final h f8832e;

    /* renamed from: f  reason: collision with root package name */
    private final v5.b f8833f;

    /* renamed from: g  reason: collision with root package name */
    private final m f8834g;

    /* renamed from: h  reason: collision with root package name */
    private final h6.d f8835h;

    /* renamed from: i  reason: collision with root package name */
    private final List<j> f8836i = new ArrayList();

    /* renamed from: j  reason: collision with root package name */
    private final a f8837j;

    /* renamed from: k  reason: collision with root package name */
    private e f8838k = e.NORMAL;

    public interface a {
        @NonNull
        f build();
    }

    b(@NonNull Context context, @NonNull k kVar, @NonNull h hVar, @NonNull d dVar, @NonNull v5.b bVar, @NonNull m mVar, @NonNull h6.d dVar2, int i10, @NonNull a aVar, @NonNull Map<Class<?>, k<?, ?>> map, @NonNull List<e<Object>> list, boolean z10, boolean z11, int i11, int i12) {
        j jVar;
        j jVar2;
        Context context2 = context;
        d dVar3 = dVar;
        v5.b bVar2 = bVar;
        Class<q5.a> cls = q5.a.class;
        Class<String> cls2 = String.class;
        Class<Integer> cls3 = Integer.class;
        Class<byte[]> cls4 = byte[].class;
        this.f8828a = kVar;
        this.f8829b = dVar3;
        this.f8833f = bVar2;
        this.f8830c = hVar;
        this.f8834g = mVar;
        this.f8835h = dVar2;
        this.f8837j = aVar;
        Resources resources = context.getResources();
        h hVar2 = new h();
        this.f8832e = hVar2;
        hVar2.o(new b6.k());
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 27) {
            hVar2.o(new p());
        }
        List<ImageHeaderParser> g10 = hVar2.g();
        f6.a aVar2 = new f6.a(context2, g10, dVar3, bVar2);
        j<ParcelFileDescriptor, Bitmap> g11 = a0.g(dVar);
        if (!z11 || i13 < 28) {
            b6.m mVar2 = new b6.m(hVar2.g(), resources.getDisplayMetrics(), dVar3, bVar2);
            jVar = new g(mVar2);
            jVar2 = new w(mVar2, bVar2);
        } else {
            jVar2 = new s();
            jVar = new b6.h();
        }
        d6.d dVar4 = new d6.d(context2);
        s.c cVar = new s.c(resources);
        Class<byte[]> cls5 = cls4;
        s.d dVar5 = new s.d(resources);
        s.b bVar3 = new s.b(resources);
        Class<String> cls6 = cls2;
        s.a aVar3 = new s.a(resources);
        c cVar2 = new c(bVar2);
        s.d dVar6 = dVar5;
        g6.a aVar4 = new g6.a();
        g6.d dVar7 = new g6.d();
        ContentResolver contentResolver = context.getContentResolver();
        Class<Integer> cls7 = cls3;
        s.b bVar4 = bVar3;
        s.c cVar3 = cVar;
        h q10 = hVar2.c(ByteBuffer.class, new y5.c()).c(InputStream.class, new t(bVar2)).e("Bitmap", ByteBuffer.class, Bitmap.class, jVar).e("Bitmap", InputStream.class, Bitmap.class, jVar2).e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, g11).e("Bitmap", AssetFileDescriptor.class, Bitmap.class, a0.c(dVar)).b(Bitmap.class, Bitmap.class, v.a.a()).e("Bitmap", Bitmap.class, Bitmap.class, new y()).d(Bitmap.class, cVar2).e("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new b6.a(resources, jVar)).e("BitmapDrawable", InputStream.class, BitmapDrawable.class, new b6.a(resources, jVar2)).e("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new b6.a(resources, g11)).d(BitmapDrawable.class, new b6.b(dVar3, cVar2)).e("Gif", InputStream.class, f6.c.class, new f6.j(g10, aVar2, bVar2)).e("Gif", ByteBuffer.class, f6.c.class, aVar2).d(f6.c.class, new f6.d()).b(cls, cls, v.a.a()).e("Bitmap", cls, Bitmap.class, new f6.h(dVar3)).a(Uri.class, Drawable.class, dVar4).a(Uri.class, Bitmap.class, new b6.v(dVar4, dVar3)).q(new a.C0128a()).b(File.class, ByteBuffer.class, new d.b()).b(File.class, InputStream.class, new f.e()).a(File.class, File.class, new e6.a()).b(File.class, ParcelFileDescriptor.class, new f.b()).b(File.class, File.class, v.a.a()).q(new k.a(bVar2));
        Class cls8 = Integer.TYPE;
        s.c cVar4 = cVar3;
        s.b bVar5 = bVar4;
        Class<Integer> cls9 = cls7;
        s.d dVar8 = dVar6;
        s.a aVar5 = aVar3;
        Class<String> cls10 = cls6;
        Context context3 = context;
        ContentResolver contentResolver2 = contentResolver;
        Class<byte[]> cls11 = cls5;
        g6.a aVar6 = aVar4;
        g6.d dVar9 = dVar7;
        q10.b(cls8, InputStream.class, cVar4).b(cls8, ParcelFileDescriptor.class, bVar5).b(cls9, InputStream.class, cVar4).b(cls9, ParcelFileDescriptor.class, bVar5).b(cls9, Uri.class, dVar8).b(cls8, AssetFileDescriptor.class, aVar5).b(cls9, AssetFileDescriptor.class, aVar5).b(cls8, Uri.class, dVar8).b(cls10, InputStream.class, new e.c()).b(Uri.class, InputStream.class, new e.c()).b(cls10, InputStream.class, new u.c()).b(cls10, ParcelFileDescriptor.class, new u.b()).b(cls10, AssetFileDescriptor.class, new u.a()).b(Uri.class, InputStream.class, new b.a()).b(Uri.class, InputStream.class, new a.c(context.getAssets())).b(Uri.class, ParcelFileDescriptor.class, new a.b(context.getAssets())).b(Uri.class, InputStream.class, new c.a(context3)).b(Uri.class, InputStream.class, new d.a(context3)).b(Uri.class, InputStream.class, new w.d(contentResolver2)).b(Uri.class, ParcelFileDescriptor.class, new w.b(contentResolver2)).b(Uri.class, AssetFileDescriptor.class, new w.a(contentResolver2)).b(Uri.class, InputStream.class, new x.a()).b(URL.class, InputStream.class, new e.a()).b(Uri.class, File.class, new k.a(context3)).b(y5.g.class, InputStream.class, new a.C0231a()).b(cls11, ByteBuffer.class, new b.a()).b(cls11, InputStream.class, new b.d()).b(Uri.class, Uri.class, v.a.a()).b(Drawable.class, Drawable.class, v.a.a()).a(Drawable.class, Drawable.class, new d6.e()).p(Bitmap.class, BitmapDrawable.class, new g6.b(resources)).p(Bitmap.class, cls11, aVar6).p(Drawable.class, cls11, new g6.c(dVar3, aVar6, dVar9)).p(f6.c.class, cls11, dVar9);
        this.f8831d = new d(context, bVar, hVar2, new k6.f(), aVar, map, list, kVar, z10, i10);
    }

    private static void a(@NonNull Context context, @Nullable GeneratedAppGlideModule generatedAppGlideModule) {
        if (!f8827m) {
            f8827m = true;
            m(context, generatedAppGlideModule);
            f8827m = false;
            return;
        }
        throw new IllegalStateException("You cannot call Glide.get() in registerComponents(), use the provided Glide instance instead");
    }

    @NonNull
    public static b c(@NonNull Context context) {
        if (f8826l == null) {
            GeneratedAppGlideModule d10 = d(context.getApplicationContext());
            synchronized (b.class) {
                if (f8826l == null) {
                    a(context, d10);
                }
            }
        }
        return f8826l;
    }

    @Nullable
    private static GeneratedAppGlideModule d(Context context) {
        try {
            return (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(new Class[]{Context.class}).newInstance(new Object[]{context.getApplicationContext()});
        } catch (ClassNotFoundException unused) {
            if (Log.isLoggable("Glide", 5)) {
                Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
            }
        } catch (InstantiationException e10) {
            q(e10);
        } catch (IllegalAccessException e11) {
            q(e11);
        } catch (NoSuchMethodException e12) {
            q(e12);
        } catch (InvocationTargetException e13) {
            q(e13);
        }
        return null;
    }

    @NonNull
    private static m l(@Nullable Context context) {
        n6.j.e(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return c(context).k();
    }

    private static void m(@NonNull Context context, @Nullable GeneratedAppGlideModule generatedAppGlideModule) {
        n(context, new c(), generatedAppGlideModule);
    }

    private static void n(@NonNull Context context, @NonNull c cVar, @Nullable GeneratedAppGlideModule generatedAppGlideModule) {
        m.b bVar;
        Context applicationContext = context.getApplicationContext();
        List<i6.b> emptyList = Collections.emptyList();
        if (generatedAppGlideModule == null || generatedAppGlideModule.c()) {
            emptyList = new i6.d(applicationContext).a();
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.d().isEmpty()) {
            Set<Class<?>> d10 = generatedAppGlideModule.d();
            Iterator<i6.b> it = emptyList.iterator();
            while (it.hasNext()) {
                i6.b next = it.next();
                if (d10.contains(next.getClass())) {
                    if (Log.isLoggable("Glide", 3)) {
                        Log.d("Glide", "AppGlideModule excludes manifest GlideModule: " + next);
                    }
                    it.remove();
                }
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            for (i6.b bVar2 : emptyList) {
                Log.d("Glide", "Discovered GlideModule from manifest: " + bVar2.getClass());
            }
        }
        if (generatedAppGlideModule != null) {
            bVar = generatedAppGlideModule.e();
        } else {
            bVar = null;
        }
        cVar.b(bVar);
        for (i6.b a10 : emptyList) {
            a10.a(applicationContext, cVar);
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.b(applicationContext, cVar);
        }
        b a11 = cVar.a(applicationContext);
        for (i6.b next2 : emptyList) {
            try {
                next2.b(applicationContext, a11, a11.f8832e);
            } catch (AbstractMethodError e10) {
                throw new IllegalStateException("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: " + next2.getClass().getName(), e10);
            }
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.a(applicationContext, a11, a11.f8832e);
        }
        applicationContext.registerComponentCallbacks(a11);
        f8826l = a11;
    }

    private static void q(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    @NonNull
    public static j t(@NonNull Context context) {
        return l(context).k(context);
    }

    @NonNull
    public static j u(@NonNull View view) {
        return l(view.getContext()).l(view);
    }

    @NonNull
    public static j v(@NonNull Fragment fragment) {
        return l(fragment.getContext()).m(fragment);
    }

    public void b() {
        n6.k.a();
        this.f8830c.d();
        this.f8829b.d();
        this.f8833f.d();
    }

    @NonNull
    public v5.b e() {
        return this.f8833f;
    }

    @NonNull
    public v5.d f() {
        return this.f8829b;
    }

    /* access modifiers changed from: package-private */
    public h6.d g() {
        return this.f8835h;
    }

    @NonNull
    public Context h() {
        return this.f8831d.getBaseContext();
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public d i() {
        return this.f8831d;
    }

    @NonNull
    public h j() {
        return this.f8832e;
    }

    @NonNull
    public m k() {
        return this.f8834g;
    }

    /* access modifiers changed from: package-private */
    public void o(j jVar) {
        synchronized (this.f8836i) {
            if (!this.f8836i.contains(jVar)) {
                this.f8836i.add(jVar);
            } else {
                throw new IllegalStateException("Cannot register already registered manager");
            }
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
    }

    public void onLowMemory() {
        b();
    }

    public void onTrimMemory(int i10) {
        r(i10);
    }

    /* access modifiers changed from: package-private */
    public boolean p(@NonNull k6.h<?> hVar) {
        synchronized (this.f8836i) {
            for (j v10 : this.f8836i) {
                if (v10.v(hVar)) {
                    return true;
                }
            }
            return false;
        }
    }

    public void r(int i10) {
        n6.k.a();
        for (j onTrimMemory : this.f8836i) {
            onTrimMemory.onTrimMemory(i10);
        }
        this.f8830c.a(i10);
        this.f8829b.a(i10);
        this.f8833f.a(i10);
    }

    /* access modifiers changed from: package-private */
    public void s(j jVar) {
        synchronized (this.f8836i) {
            if (this.f8836i.contains(jVar)) {
                this.f8836i.remove(jVar);
            } else {
                throw new IllegalStateException("Cannot unregister not yet registered manager");
            }
        }
    }
}
