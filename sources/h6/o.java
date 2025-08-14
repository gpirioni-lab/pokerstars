package h6;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.c;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import n6.k;

public class o {

    /* renamed from: a  reason: collision with root package name */
    private final Set<c> f11592a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b  reason: collision with root package name */
    private final List<c> f11593b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private boolean f11594c;

    public boolean a(@Nullable c cVar) {
        boolean z10 = true;
        if (cVar == null) {
            return true;
        }
        boolean remove = this.f11592a.remove(cVar);
        if (!this.f11593b.remove(cVar) && !remove) {
            z10 = false;
        }
        if (z10) {
            cVar.clear();
        }
        return z10;
    }

    public void b() {
        for (T a10 : k.i(this.f11592a)) {
            a(a10);
        }
        this.f11593b.clear();
    }

    public void c() {
        this.f11594c = true;
        for (T t10 : k.i(this.f11592a)) {
            if (t10.isRunning() || t10.f()) {
                t10.clear();
                this.f11593b.add(t10);
            }
        }
    }

    public void d() {
        this.f11594c = true;
        for (T t10 : k.i(this.f11592a)) {
            if (t10.isRunning()) {
                t10.pause();
                this.f11593b.add(t10);
            }
        }
    }

    public void e() {
        for (T t10 : k.i(this.f11592a)) {
            if (!t10.f() && !t10.d()) {
                t10.clear();
                if (!this.f11594c) {
                    t10.h();
                } else {
                    this.f11593b.add(t10);
                }
            }
        }
    }

    public void f() {
        this.f11594c = false;
        for (T t10 : k.i(this.f11592a)) {
            if (!t10.f() && !t10.isRunning()) {
                t10.h();
            }
        }
        this.f11593b.clear();
    }

    public void g(@NonNull c cVar) {
        this.f11592a.add(cVar);
        if (!this.f11594c) {
            cVar.h();
            return;
        }
        cVar.clear();
        if (Log.isLoggable("RequestTracker", 2)) {
            Log.v("RequestTracker", "Paused, delaying request");
        }
        this.f11593b.add(cVar);
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.f11592a.size() + ", isPaused=" + this.f11594c + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}
