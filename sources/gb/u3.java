package gb;

import android.database.Cursor;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Objects;
import p7.e;

public class u3 {

    /* renamed from: a  reason: collision with root package name */
    private long f25909a;

    /* renamed from: b  reason: collision with root package name */
    private String f25910b;

    /* renamed from: c  reason: collision with root package name */
    private String f25911c;

    /* renamed from: d  reason: collision with root package name */
    private String f25912d;

    /* renamed from: e  reason: collision with root package name */
    private String f25913e;

    /* renamed from: f  reason: collision with root package name */
    private long f25914f;

    /* renamed from: g  reason: collision with root package name */
    private e.a f25915g;

    public u3(String str, String str2, String str3, String str4, long j10) {
        this.f25910b = str;
        this.f25912d = str2;
        this.f25913e = str3;
        this.f25915g = e.a.NOT_STARTED;
        this.f25914f = j10;
        this.f25911c = str4;
    }

    public static u3 a(Cursor cursor) {
        if (cursor == null || cursor.getColumnIndex("relatedMessageRowID") == -1) {
            return null;
        }
        return new u3(cursor);
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_PREVIEW", this.f25910b);
        bundle.putString("EXTRA_LOCAL_URL", this.f25913e);
        bundle.putLong("EXTRA_FILE_ROW_ID", this.f25909a);
        if (!TextUtils.isEmpty(this.f25913e)) {
            bundle.putBoolean("EXTRA_FULL_IMAGE_EXISTS", true);
        } else if (!TextUtils.isEmpty(this.f25910b)) {
            bundle.putBoolean("EXTRA_PREVIEW_IMAGE_EXISTS", true);
        }
        bundle.putInt("EXTRA_LOAD_STATUS", this.f25915g.ordinal());
        return bundle;
    }

    public long c() {
        return this.f25909a;
    }

    public String d() {
        return this.f25912d;
    }

    public e.a e() {
        return this.f25915g;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        u3 u3Var = (u3) obj;
        if (this.f25909a != u3Var.f25909a || this.f25914f != u3Var.f25914f || !Objects.equals(this.f25910b, u3Var.f25910b) || !Objects.equals(this.f25911c, u3Var.f25911c) || !Objects.equals(this.f25912d, u3Var.f25912d) || !Objects.equals(this.f25913e, u3Var.f25913e) || this.f25915g != u3Var.f25915g) {
            return false;
        }
        return true;
    }

    public String f() {
        return this.f25913e;
    }

    public String g() {
        return this.f25910b;
    }

    public long h() {
        return this.f25914f;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Long.valueOf(this.f25909a), this.f25910b, this.f25911c, this.f25912d, this.f25913e, Long.valueOf(this.f25914f), this.f25915g});
    }

    public String i() {
        return this.f25911c;
    }

    public Bundle j(u3 u3Var) {
        Bundle bundle = new Bundle();
        if (u3Var != null) {
            if (this.f25909a != u3Var.c()) {
                long c10 = u3Var.c();
                this.f25909a = c10;
                bundle.putLong("EXTRA_FILE_ROW_ID", c10);
            }
            boolean z10 = false;
            if (!TextUtils.equals(this.f25910b, u3Var.g())) {
                this.f25910b = u3Var.g();
                z10 = true;
            }
            bundle.putString("EXTRA_PREVIEW", this.f25910b);
            if (!TextUtils.equals(this.f25913e, u3Var.f())) {
                this.f25913e = u3Var.f();
                z10 = true;
            }
            bundle.putString("EXTRA_LOCAL_URL", this.f25913e);
            if (this.f25915g != u3Var.e()) {
                e.a e10 = u3Var.e();
                this.f25915g = e10;
                bundle.putInt("EXTRA_LOAD_STATUS", e10.ordinal());
            }
            if (!TextUtils.equals(this.f25911c, u3Var.i())) {
                this.f25911c = u3Var.i();
            }
            String str = this.f25912d;
            if (str != null) {
                bundle.putString("EXTRA_FILE_TYPE", str);
            }
            if (!bundle.isEmpty() && !z10) {
                if (!TextUtils.isEmpty(this.f25913e)) {
                    bundle.putBoolean("EXTRA_FULL_IMAGE_EXISTS", true);
                } else if (!TextUtils.isEmpty(this.f25910b)) {
                    bundle.putBoolean("EXTRA_PREVIEW_IMAGE_EXISTS", true);
                }
            }
        }
        return bundle;
    }

    public u3(u3 u3Var, long j10) {
        this(u3Var.g(), u3Var.d(), u3Var.f(), u3Var.i(), u3Var.h());
        this.f25909a = j10;
    }

    private u3(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex("file_row_id");
        if (columnIndex != -1) {
            this.f25909a = cursor.getLong(columnIndex);
        } else {
            this.f25909a = cursor.getLong(cursor.getColumnIndex("_id"));
        }
        this.f25914f = (long) cursor.getInt(cursor.getColumnIndex("relatedMessageRowID"));
        this.f25910b = cursor.getString(cursor.getColumnIndex("preview"));
        this.f25912d = cursor.getString(cursor.getColumnIndex("fileType"));
        this.f25913e = cursor.getString(cursor.getColumnIndex("localUrl"));
        this.f25915g = e.a.values()[cursor.getInt(cursor.getColumnIndex("loadStatus"))];
        this.f25911c = cursor.getString(cursor.getColumnIndex("swiftPath"));
    }
}
