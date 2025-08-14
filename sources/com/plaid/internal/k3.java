package com.plaid.internal;

import android.os.Build;
import android.util.Log;
import cl.n;
import com.plaid.internal.h9;
import com.plaid.internal.xd;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.r;

public final class k3 implements i9 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final h9 f22618a;

    /* renamed from: b  reason: collision with root package name */
    public final n<Integer, String, String, Unit> f22619b;

    /* renamed from: c  reason: collision with root package name */
    public final Pattern f22620c = Pattern.compile("(\\$\\d+)+$");
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final List<String> f22621d = r.m(xd.class.getName(), xd.a.class.getName(), k3.class.getName());

    public k3(@NotNull h9 h9Var, n<? super Integer, ? super String, ? super String, Unit> nVar) {
        this.f22618a = h9Var;
        this.f22619b = nVar;
    }

    public final void a(int i10, Throwable th2, String str, Object[] objArr, boolean z10) {
        String str2;
        if (!z10) {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            int length = stackTrace.length;
            boolean z11 = false;
            int i11 = 0;
            while (i11 < length) {
                StackTraceElement stackTraceElement = stackTrace[i11];
                i11++;
                if (!this.f22621d.contains(stackTraceElement.getClassName())) {
                    String className = stackTraceElement.getClassName();
                    int i12 = 2;
                    String d12 = s.d1(className, '.', (String) null, 2, (Object) null);
                    Matcher matcher = this.f22620c.matcher(d12);
                    if (matcher.find()) {
                        d12 = matcher.replaceAll("");
                    }
                    if (d12.length() > 23 && Build.VERSION.SDK_INT < 24) {
                        d12 = d12.substring(0, 23);
                    }
                    h9.a aVar = h9.Companion;
                    h9 h9Var = this.f22618a;
                    aVar.getClass();
                    switch (h9.a.C0328a.f22247a[h9Var.ordinal()]) {
                        case 1:
                            i12 = 7;
                            break;
                        case 2:
                            i12 = 3;
                            break;
                        case 3:
                            i12 = 6;
                            break;
                        case 4:
                            i12 = 4;
                            break;
                        case 5:
                            break;
                        case 6:
                            i12 = 5;
                            break;
                        default:
                            throw new r();
                    }
                    if (i10 >= i12) {
                        if (!(str == null || str.length() == 0)) {
                            if (objArr.length == 0) {
                                z11 = true;
                            }
                            if (!z11) {
                                Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
                                str = String.format(str, Arrays.copyOf(copyOf, copyOf.length));
                            }
                            if (th2 != null) {
                                str2 = str + 10 + a(th2);
                            } else {
                                str2 = str;
                            }
                        } else if (th2 != null) {
                            str2 = a(th2);
                        } else {
                            return;
                        }
                        try {
                            a(i10, d12, str2);
                            return;
                        } catch (Throwable unused) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }
    }

    public void b(String str, @NotNull Object[] objArr, boolean z10) {
        a(5, (Throwable) null, str, Arrays.copyOf(objArr, objArr.length), z10);
    }

    public void c(String str, @NotNull Object[] objArr, boolean z10) {
        a(6, new Throwable(), Intrinsics.i("Plog.e: ", str), Arrays.copyOf(objArr, objArr.length), z10);
    }

    public void d(String str, @NotNull Object[] objArr, boolean z10) {
        a(4, (Throwable) null, str, Arrays.copyOf(objArr, objArr.length), z10);
    }

    public void b(Throwable th2, boolean z10) {
        a(5, th2, (String) null, new Object[0], z10);
    }

    public void b(Throwable th2, String str, @NotNull Object[] objArr, boolean z10) {
        a(6, th2, str, Arrays.copyOf(objArr, objArr.length), z10);
    }

    public void a(String str, @NotNull Object[] objArr, boolean z10) {
        a(3, (Throwable) null, str, Arrays.copyOf(objArr, objArr.length), z10);
    }

    public void a(Throwable th2, String str, @NotNull Object[] objArr, boolean z10) {
        a(5, th2, str, Arrays.copyOf(objArr, objArr.length), z10);
    }

    public void a(Throwable th2, boolean z10) {
        a(6, th2, (String) null, new Object[0], z10);
    }

    public final void a(int i10, String str, String str2) {
        int min;
        if (str2.length() < 4000) {
            n<Integer, String, String, Unit> nVar = this.f22619b;
            if (nVar != null) {
                nVar.invoke(Integer.valueOf(i10), str, str2);
            }
            if (i10 == 7) {
                Log.wtf(str, str2);
            } else {
                Log.println(i10, str, str2);
            }
        } else {
            int i11 = 0;
            int length = str2.length();
            while (i11 < length) {
                int k02 = s.k0(str2, 10, i11, false, 4, (Object) null);
                if (k02 == -1) {
                    k02 = length;
                }
                while (true) {
                    min = Math.min(k02, i11 + 4000);
                    String substring = str2.substring(i11, min);
                    n<Integer, String, String, Unit> nVar2 = this.f22619b;
                    if (nVar2 != null) {
                        nVar2.invoke(Integer.valueOf(i10), str, substring);
                    }
                    if (i10 == 7) {
                        Log.wtf(str, substring);
                    } else {
                        Log.println(i10, str, substring);
                    }
                    if (min >= k02) {
                        break;
                    }
                    i11 = min;
                }
                i11 = min + 1;
            }
        }
    }

    public final String a(Throwable th2) {
        StringWriter stringWriter = new StringWriter(256);
        PrintWriter printWriter = new PrintWriter(stringWriter, false);
        th2.printStackTrace(printWriter);
        printWriter.flush();
        return stringWriter.toString();
    }
}
