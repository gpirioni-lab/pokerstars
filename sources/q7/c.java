package q7;

import android.content.ContentValues;

public abstract class c {

    /* renamed from: a  reason: collision with root package name */
    protected a f17155a;

    /* renamed from: b  reason: collision with root package name */
    private ContentValues f17156b;

    public interface a {
        void a(long j10);
    }

    c(ContentValues contentValues) {
        this.f17156b = contentValues;
    }

    public ContentValues a() {
        return this.f17156b;
    }

    public abstract int b();

    public void c(long j10) {
    }

    public void d(a aVar) {
        this.f17155a = aVar;
    }
}
