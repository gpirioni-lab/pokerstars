package androidx.room;

import a3.b;
import a3.c;
import android.content.Context;
import android.util.Log;
import androidx.annotation.RequiresApi;
import c3.j;
import c3.k;
import d3.a;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002BC\u0012\u0006\u0010\u0015\u001a\u00020\u0012\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c\u0012\u0006\u0010#\u001a\u00020 \u0012\u0006\u0010'\u001a\u00020\u0001¢\u0006\u0004\b5\u00106J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0018\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0018\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0003H\u0017J\b\u0010\u000e\u001a\u00020\u0005H\u0016J\u000e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fR\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001eR\u0014\u0010#\u001a\u00020 8\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001a\u0010'\u001a\u00020\u00018\u0016X\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u0013\u0010&R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0011\u0010(R\u0016\u0010+\u001a\u00020\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010.\u001a\u0004\u0018\u00010\u00168VX\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0014\u00102\u001a\u00020/8VX\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u0014\u00104\u001a\u00020/8VX\u0004¢\u0006\u0006\u001a\u0004\b3\u00101¨\u00067"}, d2 = {"Landroidx/room/q0;", "Lc3/k;", "Landroidx/room/i;", "", "writable", "", "m", "Ljava/io/File;", "destinationFile", "b", "databaseFile", "d", "enabled", "setWriteAheadLoggingEnabled", "close", "Landroidx/room/h;", "databaseConfiguration", "g", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "", "Ljava/lang/String;", "copyFromAssetPath", "c", "Ljava/io/File;", "copyFromFile", "Ljava/util/concurrent/Callable;", "Ljava/io/InputStream;", "Ljava/util/concurrent/Callable;", "copyFromInputStream", "", "e", "I", "databaseVersion", "f", "Lc3/k;", "()Lc3/k;", "delegate", "Landroidx/room/h;", "h", "Z", "verified", "getDatabaseName", "()Ljava/lang/String;", "databaseName", "Lc3/j;", "getWritableDatabase", "()Lc3/j;", "writableDatabase", "getReadableDatabase", "readableDatabase", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/io/File;Ljava/util/concurrent/Callable;ILc3/k;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
public final class q0 implements k, i {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f6727a;

    /* renamed from: b  reason: collision with root package name */
    private final String f6728b;

    /* renamed from: c  reason: collision with root package name */
    private final File f6729c;

    /* renamed from: d  reason: collision with root package name */
    private final Callable<InputStream> f6730d;

    /* renamed from: e  reason: collision with root package name */
    private final int f6731e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final k f6732f;

    /* renamed from: g  reason: collision with root package name */
    private h f6733g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f6734h;

    public q0(@NotNull Context context, String str, File file, Callable<InputStream> callable, int i10, @NotNull k kVar) {
        this.f6727a = context;
        this.f6728b = str;
        this.f6729c = file;
        this.f6730d = callable;
        this.f6731e = i10;
        this.f6732f = kVar;
    }

    private final void b(File file, boolean z10) throws IOException {
        ReadableByteChannel readableByteChannel;
        if (this.f6728b != null) {
            readableByteChannel = Channels.newChannel(this.f6727a.getAssets().open(this.f6728b));
        } else if (this.f6729c != null) {
            readableByteChannel = new FileInputStream(this.f6729c).getChannel();
        } else {
            Callable<InputStream> callable = this.f6730d;
            if (callable != null) {
                try {
                    readableByteChannel = Channels.newChannel(callable.call());
                } catch (Exception e10) {
                    throw new IOException("inputStreamCallable exception on call", e10);
                }
            } else {
                throw new IllegalStateException("copyFromAssetPath, copyFromFile and copyFromInputStream are all null!");
            }
        }
        File createTempFile = File.createTempFile("room-copy-helper", ".tmp", this.f6727a.getCacheDir());
        createTempFile.deleteOnExit();
        c.a(readableByteChannel, new FileOutputStream(createTempFile).getChannel());
        File parentFile = file.getParentFile();
        if (parentFile == null || parentFile.exists() || parentFile.mkdirs()) {
            d(createTempFile, z10);
            if (!createTempFile.renameTo(file)) {
                throw new IOException("Failed to move intermediate file (" + createTempFile.getAbsolutePath() + ") to destination (" + file.getAbsolutePath() + ").");
            }
            return;
        }
        throw new IOException("Failed to create directories for " + file.getAbsolutePath());
    }

    private final void d(File file, boolean z10) {
        h hVar = this.f6733g;
        if (hVar == null) {
            hVar = null;
        }
        hVar.getClass();
    }

    private final void m(boolean z10) {
        String databaseName = getDatabaseName();
        if (databaseName != null) {
            File databasePath = this.f6727a.getDatabasePath(databaseName);
            h hVar = this.f6733g;
            h hVar2 = null;
            if (hVar == null) {
                hVar = null;
            }
            a aVar = new a(databaseName, this.f6727a.getFilesDir(), hVar.f6638s);
            try {
                a.c(aVar, false, 1, (Object) null);
                if (!databasePath.exists()) {
                    b(databasePath, z10);
                    aVar.d();
                    return;
                }
                try {
                    int d10 = b.d(databasePath);
                    if (d10 == this.f6731e) {
                        aVar.d();
                        return;
                    }
                    h hVar3 = this.f6733g;
                    if (hVar3 != null) {
                        hVar2 = hVar3;
                    }
                    if (hVar2.a(d10, this.f6731e)) {
                        aVar.d();
                        return;
                    }
                    if (this.f6727a.deleteDatabase(databaseName)) {
                        try {
                            b(databasePath, z10);
                        } catch (IOException e10) {
                            Log.w("ROOM", "Unable to copy database file.", e10);
                        }
                    } else {
                        Log.w("ROOM", "Failed to delete database file (" + databaseName + ") for a copy destructive migration.");
                    }
                    aVar.d();
                } catch (IOException e11) {
                    Log.w("ROOM", "Unable to read database version.", e11);
                    aVar.d();
                }
            } catch (IOException e12) {
                throw new RuntimeException("Unable to copy database file.", e12);
            } catch (Throwable th2) {
                aVar.d();
                throw th2;
            }
        } else {
            throw new IllegalStateException("Required value was null.".toString());
        }
    }

    @NotNull
    public k a() {
        return this.f6732f;
    }

    public synchronized void close() {
        a().close();
        this.f6734h = false;
    }

    public final void g(@NotNull h hVar) {
        this.f6733g = hVar;
    }

    public String getDatabaseName() {
        return a().getDatabaseName();
    }

    @NotNull
    public j getReadableDatabase() {
        if (!this.f6734h) {
            m(false);
            this.f6734h = true;
        }
        return a().getReadableDatabase();
    }

    @NotNull
    public j getWritableDatabase() {
        if (!this.f6734h) {
            m(true);
            this.f6734h = true;
        }
        return a().getWritableDatabase();
    }

    @RequiresApi
    public void setWriteAheadLoggingEnabled(boolean z10) {
        a().setWriteAheadLoggingEnabled(z10);
    }
}
