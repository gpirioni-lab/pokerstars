package com.plaid.internal;

import android.content.Context;
import java.io.File;
import java.nio.charset.Charset;
import org.jetbrains.annotations.NotNull;

public final class nd {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f22937b = new a();

    /* renamed from: c  reason: collision with root package name */
    public static volatile nd f22938c;

    /* renamed from: a  reason: collision with root package name */
    public final Context f22939a;

    public static final class a {
    }

    public nd(@NotNull Context context) {
        this.f22939a = context.getApplicationContext();
    }

    public final void a(@NotNull String str, @NotNull String str2) {
        File filesDir = this.f22939a.getFilesDir();
        if (!filesDir.exists()) {
            filesDir.mkdirs();
        }
        File file = new File(filesDir, str);
        if (!file.exists()) {
            file.createNewFile();
        } else {
            file.delete();
            file.createNewFile();
        }
        i.e(file, str2, (Charset) null, 2, (Object) null);
    }

    public final String b(@NotNull String str) {
        File filesDir = this.f22939a.getFilesDir();
        if (!filesDir.exists()) {
            filesDir.mkdirs();
        }
        File file = new File(filesDir, str);
        if (!file.exists()) {
            file.createNewFile();
        }
        return i.b(file, (Charset) null, 1, (Object) null);
    }

    public final void a(@NotNull String str) {
        File file = new File(this.f22939a.getFilesDir().toString(), str);
        if (file.exists()) {
            file.delete();
        }
    }
}
