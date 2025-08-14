package q7;

import android.content.ContentValues;
import q7.c;

public class a extends d {

    /* renamed from: e  reason: collision with root package name */
    private ContentValues f17154e;

    public a(ContentValues contentValues, ContentValues contentValues2, String str, String[] strArr) {
        super(contentValues2, str, strArr);
        this.f17154e = contentValues;
    }

    public int b() {
        return 2;
    }

    public void c(long j10) {
        c.a aVar = this.f17155a;
        if (aVar != null) {
            aVar.a(j10);
        }
    }

    public ContentValues g() {
        return this.f17154e;
    }

    public ContentValues h() {
        return a();
    }
}
