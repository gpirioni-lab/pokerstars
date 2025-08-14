package eb;

import i9.a;
import j9.b;

public class h extends a {

    /* renamed from: b  reason: collision with root package name */
    int f25194b;

    /* renamed from: c  reason: collision with root package name */
    private int f25195c;

    public h() {
        super("RunTaskEvent");
        this.f25194b = 0;
    }

    public void a(b bVar) {
        ((db.a) bVar).l(this);
    }

    public String toString() {
        return super.toString() + " #" + this.f25195c;
    }

    public h(int i10, int i11) {
        super("RunTaskEvent");
        this.f25195c = i10;
        this.f25194b = i11;
    }
}
