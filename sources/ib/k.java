package ib;

import android.text.TextUtils;
import java.util.List;

public class k {

    /* renamed from: a  reason: collision with root package name */
    String f26150a;

    /* renamed from: b  reason: collision with root package name */
    String f26151b;

    /* renamed from: c  reason: collision with root package name */
    String f26152c;

    /* renamed from: d  reason: collision with root package name */
    public List<String> f26153d;

    public boolean a() {
        return TextUtils.isEmpty(this.f26150a) || TextUtils.isEmpty(this.f26151b) || TextUtils.isEmpty(this.f26152c);
    }

    public void b(String str, String str2, String str3, List<String> list) {
        this.f26150a = str;
        this.f26151b = str2;
        this.f26152c = str3;
        this.f26153d = list;
    }
}
