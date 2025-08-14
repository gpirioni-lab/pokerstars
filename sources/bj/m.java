package bj;

import androidx.annotation.NonNull;
import bj.l;

abstract class m {

    class a extends m {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l.b f29298a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ g f29299b;

        a(l.b bVar, g gVar) {
            this.f29298a = bVar;
            this.f29299b = gVar;
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public l a() {
            return this.f29298a.a(this.f29299b, new r());
        }
    }

    m() {
    }

    @NonNull
    static m b(@NonNull l.b bVar, @NonNull g gVar) {
        return new a(bVar, gVar);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public abstract l a();
}
