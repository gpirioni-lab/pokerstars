package bj;

import androidx.annotation.NonNull;
import cj.c;
import lj.e;
import lj.f;

public class g {

    /* renamed from: a  reason: collision with root package name */
    private final c f29275a;

    /* renamed from: b  reason: collision with root package name */
    private final lj.a f29276b;

    /* renamed from: c  reason: collision with root package name */
    private final pj.a f29277c;

    /* renamed from: d  reason: collision with root package name */
    private final c f29278d;

    /* renamed from: e  reason: collision with root package name */
    private final mj.a f29279e;

    /* renamed from: f  reason: collision with root package name */
    private final e f29280f;

    /* renamed from: g  reason: collision with root package name */
    private final j f29281g;

    public static class b {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public c f29282a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public lj.a f29283b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public pj.a f29284c;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public c f29285d;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public mj.a f29286e;
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public e f29287f;
        /* access modifiers changed from: private */

        /* renamed from: g  reason: collision with root package name */
        public j f29288g;

        b() {
        }

        @NonNull
        public g h(@NonNull c cVar, @NonNull j jVar) {
            this.f29282a = cVar;
            this.f29288g = jVar;
            if (this.f29283b == null) {
                this.f29283b = lj.a.a();
            }
            if (this.f29284c == null) {
                this.f29284c = new pj.b();
            }
            if (this.f29285d == null) {
                this.f29285d = new d();
            }
            if (this.f29286e == null) {
                this.f29286e = mj.a.a();
            }
            if (this.f29287f == null) {
                this.f29287f = new f();
            }
            return new g(this);
        }
    }

    @NonNull
    public mj.a a() {
        return this.f29279e;
    }

    @NonNull
    public c b() {
        return this.f29278d;
    }

    @NonNull
    public j c() {
        return this.f29281g;
    }

    @NonNull
    public pj.a d() {
        return this.f29277c;
    }

    @NonNull
    public c e() {
        return this.f29275a;
    }

    private g(@NonNull b bVar) {
        this.f29275a = bVar.f29282a;
        this.f29276b = bVar.f29283b;
        this.f29277c = bVar.f29284c;
        this.f29278d = bVar.f29285d;
        this.f29279e = bVar.f29286e;
        this.f29280f = bVar.f29287f;
        this.f29281g = bVar.f29288g;
    }
}
