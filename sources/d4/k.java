package d4;

import g4.c;
import g4.g;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0003J\u001a\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016R\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\nR\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Ld4/k;", "Ld4/g;", "Lk4/k;", "logger", "", "b", "Lg4/g;", "size", "a", "Ljava/io/File;", "Ljava/io/File;", "fileDescriptorList", "", "c", "I", "decodesSinceLastFileDescriptorCheck", "d", "Z", "hasAvailableFileDescriptors", "<init>", "()V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
final class k extends g {

    /* renamed from: b  reason: collision with root package name */
    private static final File f10898b = new File("/proc/self/fd");

    /* renamed from: c  reason: collision with root package name */
    private static volatile int f10899c;

    /* renamed from: d  reason: collision with root package name */
    private static volatile boolean f10900d = true;

    /* renamed from: e  reason: collision with root package name */
    public static final k f10901e = new k();

    private k() {
        super((DefaultConstructorMarker) null);
    }

    private final synchronized boolean b(k4.k kVar) {
        int i10 = f10899c;
        f10899c = i10 + 1;
        if (i10 >= 50) {
            boolean z10 = false;
            f10899c = 0;
            String[] list = f10898b.list();
            if (list == null) {
                list = new String[0];
            }
            int length = list.length;
            if (length < 750) {
                z10 = true;
            }
            f10900d = z10;
            if (f10900d && kVar != null && kVar.getLevel() <= 5) {
                kVar.a("LimitedFileDescriptorHardwareBitmapService", 5, "Unable to allocate more hardware bitmaps. Number of used file descriptors: " + length, (Throwable) null);
            }
        }
        return f10900d;
    }

    public boolean a(@NotNull g gVar, k4.k kVar) {
        if (gVar instanceof c) {
            c cVar = (c) gVar;
            if (cVar.getWidth() < 75 || cVar.getHeight() < 75) {
                return false;
            }
        }
        return b(kVar);
    }
}
