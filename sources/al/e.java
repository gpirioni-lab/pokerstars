package al;

import java.io.File;
import java.io.IOException;
import org.jetbrains.annotations.NotNull;

public class e extends IOException {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final File f29226a;

    /* renamed from: b  reason: collision with root package name */
    private final File f29227b;

    /* renamed from: c  reason: collision with root package name */
    private final String f29228c;

    public e(@NotNull File file, File file2, String str) {
        super(d.b(file, file2, str));
        this.f29226a = file;
        this.f29227b = file2;
        this.f29228c = str;
    }
}
