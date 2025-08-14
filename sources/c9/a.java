package c9;

import android.content.Context;
import android.content.SharedPreferences;
import com.liveperson.infra.i;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import k7.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import n7.e;
import org.jetbrains.annotations.NotNull;
import s9.m;
import u7.c;

@Metadata(bv = {}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001c2\u00020\u0001:\u0001\u0015B\u0011\b\u0002\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0002J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002J\u001c\u0010\n\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u0002J\u001a\u0010\u000b\u001a\u00020\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002J\u001c\u0010\f\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u0002J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002J\u0018\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002J\u0006\u0010\u0013\u001a\u00020\u0007R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001d"}, d2 = {"Lc9/a;", "", "", "key", "brandId", "c", "value", "", "k", "defaultValue", "h", "i", "e", "Lk7/b;", "g", "Ln8/a;", "consumer", "j", "f", "d", "Landroid/content/SharedPreferences;", "a", "Landroid/content/SharedPreferences;", "preferences", "Landroid/content/Context;", "applicationContext", "<init>", "(Landroid/content/Context;)V", "b", "infra_release"}, k = 1, mv = {1, 6, 0})
public final class a {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final C0251a f17401b = new C0251a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public static a f17402c;

    /* renamed from: a  reason: collision with root package name */
    private SharedPreferences f17403a;

    @Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\bR\u0014\u0010\f\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\bR\u0014\u0010\r\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\r\u0010\bR\u0014\u0010\u000e\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u000e\u0010\bR\u0014\u0010\u000f\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u000f\u0010\bR\u0014\u0010\u0010\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u0010\u0010\bR\u0014\u0010\u0011\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u0011\u0010\bR\u0014\u0010\u0012\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u0012\u0010\bR\u0014\u0010\u0013\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u0013\u0010\bR\u0014\u0010\u0014\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u0014\u0010\bR\u0014\u0010\u0015\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u0015\u0010\bR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lc9/a$a;", "", "Landroid/content/Context;", "context", "Lc9/a;", "a", "", "KEY_ACCOUNT_UN_AUTH_TOKEN", "Ljava/lang/String;", "KEY_AUTH_KEY", "KEY_AUTH_TYPE", "KEY_CONSUMER_ID", "KEY_CURRENT_AUTH_TYPE", "KEY_HOST_APP_JWT", "KEY_HOST_APP_REDIRECT_URI", "KEY_IDP_DOMAIN", "KEY_LP_TOKEN", "KEY_ORIGINAL_CONSUMER_ID", "KEY_PINNING_KEYS", "LP_AUTH_SHARED_PREF_FILENAME", "OLD_KEY_IDP_DOMAIN", "TAG", "instance", "Lc9/a;", "<init>", "()V", "infra_release"}, k = 1, mv = {1, 6, 0})
    /* renamed from: c9.a$a  reason: collision with other inner class name */
    public static final class C0251a {
        private C0251a() {
        }

        public /* synthetic */ C0251a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final a a(@NotNull Context context) {
            if (a.f17402c == null) {
                a.f17402c = new a(context, (DefaultConstructorMarker) null);
            }
            a a10 = a.f17402c;
            if (a10 != null) {
                return a10;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.liveperson.infra.preferences.AuthPreferences");
        }
    }

    private a(Context context) {
        this.f17403a = context.getSharedPreferences("lp_auth_shared_pref", 0);
    }

    public /* synthetic */ a(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    private final String c(String str, String str2) {
        return str + "$$" + str2;
    }

    public final void d() {
        SharedPreferences.Editor edit;
        SharedPreferences.Editor clear;
        c.f17176a.a("AuthPreferences", "clearAll: Clearing all data of Auth preferences");
        SharedPreferences sharedPreferences = this.f17403a;
        if (sharedPreferences != null && (edit = sharedPreferences.edit()) != null && (clear = edit.clear()) != null) {
            clear.apply();
        }
    }

    public final String e(String str, String str2) {
        String str3;
        m mVar = m.VERSION_1;
        SharedPreferences sharedPreferences = this.f17403a;
        if (sharedPreferences != null) {
            str3 = sharedPreferences.getString(c("lp_token", str), str2);
        } else {
            str3 = null;
        }
        return e.a(mVar, str3);
    }

    public final n8.a f(String str) {
        boolean z10;
        boolean z11;
        k7.a aVar;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        boolean z12;
        int i10;
        String str8;
        String str9;
        String str10;
        Set<String> set;
        boolean z13 = false;
        if (str == null || r.E(str)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return null;
        }
        SharedPreferences sharedPreferences = this.f17403a;
        if (sharedPreferences == null || !sharedPreferences.contains(c("auth_type", str))) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (z11) {
            b.a aVar2 = b.Companion;
            SharedPreferences sharedPreferences2 = this.f17403a;
            if (sharedPreferences2 != null) {
                i10 = sharedPreferences2.getInt(c("auth_type", str), b.SIGN_UP.getStorageVal());
            } else {
                i10 = b.SIGN_UP.getStorageVal();
            }
            k7.a aVar3 = new k7.a(aVar2.a(i10));
            m mVar = m.VERSION_1;
            SharedPreferences sharedPreferences3 = this.f17403a;
            if (sharedPreferences3 != null) {
                str8 = sharedPreferences3.getString(c(i.KEY_AUTH_KEY, str), "");
            } else {
                str8 = null;
            }
            aVar3.k(e.a(mVar, str8));
            SharedPreferences sharedPreferences4 = this.f17403a;
            if (sharedPreferences4 != null) {
                str9 = sharedPreferences4.getString(c("host_app_jwt", str), "");
            } else {
                str9 = null;
            }
            aVar3.l(e.a(mVar, str9));
            SharedPreferences sharedPreferences5 = this.f17403a;
            if (sharedPreferences5 != null) {
                str10 = sharedPreferences5.getString(c("host_app_redirect_uri", str), "");
            } else {
                str10 = null;
            }
            aVar3.m(e.a(mVar, str10));
            SharedPreferences sharedPreferences6 = this.f17403a;
            if (sharedPreferences6 == null || (set = sharedPreferences6.getStringSet(c("pinning_keys", str), Collections.emptySet())) == null) {
                set = Collections.emptySet();
            }
            for (String a10 : set) {
                aVar3.a(e.a(m.VERSION_1, a10));
            }
            aVar = aVar3;
        } else {
            aVar = null;
        }
        m mVar2 = m.VERSION_1;
        SharedPreferences sharedPreferences7 = this.f17403a;
        if (sharedPreferences7 != null) {
            str2 = sharedPreferences7.getString(c("consumer_id", str), "");
        } else {
            str2 = null;
        }
        String a11 = e.a(mVar2, str2);
        if (a11 == null) {
            str3 = "";
        } else {
            str3 = a11;
        }
        SharedPreferences sharedPreferences8 = this.f17403a;
        if (sharedPreferences8 != null) {
            str4 = sharedPreferences8.getString(c("original_consumer_id", str), "");
        } else {
            str4 = null;
        }
        String a12 = e.a(mVar2, str4);
        if (a12 == null) {
            str5 = "";
        } else {
            str5 = a12;
        }
        SharedPreferences sharedPreferences9 = this.f17403a;
        if (sharedPreferences9 != null) {
            str6 = sharedPreferences9.getString(c("lp_token", str), "");
        } else {
            str6 = null;
        }
        String a13 = e.a(mVar2, str6);
        if (a13 == null) {
            str7 = "";
        } else {
            str7 = a13;
        }
        if (str3.length() > 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (z12) {
            if (str7.length() > 0) {
                z13 = true;
            }
            if (z13) {
                return new n8.a(aVar, str, str3, str5, str7);
            }
        }
        d();
        return null;
    }

    public final b g(String str) {
        int i10;
        b.a aVar = b.Companion;
        SharedPreferences sharedPreferences = this.f17403a;
        if (sharedPreferences != null) {
            i10 = sharedPreferences.getInt(c("current_auth_type", str), b.SIGN_UP.getStorageVal());
        } else {
            i10 = b.SIGN_UP.getStorageVal();
        }
        return aVar.a(i10);
    }

    public final String h(String str, String str2) {
        String str3;
        m mVar = m.VERSION_1;
        SharedPreferences sharedPreferences = this.f17403a;
        if (sharedPreferences != null) {
            str3 = sharedPreferences.getString(c("account_un_auth_token", str), str2);
        } else {
            str3 = null;
        }
        return e.a(mVar, str3);
    }

    public final void i(String str, String str2) {
        SharedPreferences.Editor edit;
        SharedPreferences.Editor putString;
        SharedPreferences sharedPreferences = this.f17403a;
        if (sharedPreferences != null && (edit = sharedPreferences.edit()) != null && (putString = edit.putString(c("lp_token", str), e.b(m.VERSION_1, str2))) != null) {
            putString.apply();
        }
    }

    public final void j(@NotNull String str, n8.a aVar) {
        SharedPreferences.Editor editor;
        SharedPreferences.Editor putInt;
        SharedPreferences.Editor putInt2;
        SharedPreferences.Editor putString;
        SharedPreferences.Editor putString2;
        SharedPreferences.Editor remove;
        SharedPreferences.Editor remove2;
        SharedPreferences.Editor remove3;
        SharedPreferences.Editor remove4;
        SharedPreferences.Editor remove5;
        SharedPreferences.Editor remove6;
        SharedPreferences.Editor remove7;
        SharedPreferences sharedPreferences = this.f17403a;
        if (sharedPreferences != null) {
            editor = sharedPreferences.edit();
        } else {
            editor = null;
        }
        if (aVar != null) {
            if (editor != null) {
                String c10 = c("consumer_id", str);
                m mVar = m.VERSION_1;
                SharedPreferences.Editor putString3 = editor.putString(c10, e.b(mVar, aVar.b()));
                if (!(putString3 == null || (putString2 = putString3.putString(c("original_consumer_id", str), e.b(mVar, aVar.e()))) == null)) {
                    putString2.putString(c("lp_token", str), e.b(mVar, aVar.d()));
                }
            }
            if (aVar.c() != null) {
                if (!(editor == null || (putInt = editor.putInt(c("auth_type", str), aVar.c().c().getStorageVal())) == null || (putInt2 = putInt.putInt(c("current_auth_type", str), aVar.c().c().getStorageVal())) == null)) {
                    String c11 = c(i.KEY_AUTH_KEY, str);
                    m mVar2 = m.VERSION_1;
                    SharedPreferences.Editor putString4 = putInt2.putString(c11, e.b(mVar2, aVar.c().b()));
                    if (!(putString4 == null || (putString = putString4.putString(c("host_app_jwt", str), e.b(mVar2, aVar.c().f()))) == null)) {
                        putString.putString(c("host_app_redirect_uri", str), e.b(mVar2, aVar.c().g()));
                    }
                }
                HashSet hashSet = new HashSet();
                for (String b10 : aVar.c().d()) {
                    hashSet.add(e.b(m.VERSION_1, b10));
                }
                if (editor != null) {
                    editor.putStringSet(c("pinning_keys", str), hashSet);
                }
            }
        } else if (!(editor == null || (remove = editor.remove(c("consumer_id", str))) == null || (remove2 = remove.remove(c("original_consumer_id", str))) == null || (remove3 = remove2.remove(c("lp_token", str))) == null || (remove4 = remove3.remove(c("auth_type", str))) == null || (remove5 = remove4.remove(c(i.KEY_AUTH_KEY, str))) == null || (remove6 = remove5.remove(c("host_app_jwt", str))) == null || (remove7 = remove6.remove(c("host_app_redirect_uri", str))) == null)) {
            remove7.remove(c("pinning_keys", str));
        }
        if (editor != null) {
            editor.apply();
        }
    }

    public final void k(String str, String str2) {
        SharedPreferences.Editor edit;
        SharedPreferences.Editor putString;
        SharedPreferences sharedPreferences = this.f17403a;
        if (sharedPreferences != null && (edit = sharedPreferences.edit()) != null && (putString = edit.putString(c("account_un_auth_token", str), e.b(m.VERSION_1, str2))) != null) {
            putString.apply();
        }
    }
}
