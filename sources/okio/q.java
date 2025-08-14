package okio;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.logging.Logger;
import org.jetbrains.annotations.NotNull;

final /* synthetic */ class q {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public static final Logger f44252a = Logger.getLogger("okio.Okio");

    @NotNull
    public static final a0 b(@NotNull File file) throws FileNotFoundException {
        return p.g(new FileOutputStream(file, true));
    }

    public static final boolean c(@NotNull AssertionError assertionError) {
        if (assertionError.getCause() == null) {
            return false;
        }
        String message = assertionError.getMessage();
        return message != null ? s.W(message, "getsockname failed", false, 2, (Object) null) : false;
    }

    @NotNull
    public static final a0 d(@NotNull File file, boolean z10) throws FileNotFoundException {
        return p.g(new FileOutputStream(file, z10));
    }

    @NotNull
    public static final a0 e(@NotNull OutputStream outputStream) {
        return new t(outputStream, new d0());
    }

    @NotNull
    public static final a0 f(@NotNull Socket socket) throws IOException {
        b0 b0Var = new b0(socket);
        return b0Var.sink(new t(socket.getOutputStream(), b0Var));
    }

    public static /* synthetic */ a0 g(File file, boolean z10, int i10, Object obj) throws FileNotFoundException {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return p.f(file, z10);
    }

    @NotNull
    public static final c0 h(@NotNull File file) throws FileNotFoundException {
        return new o(new FileInputStream(file), d0.NONE);
    }

    @NotNull
    public static final c0 i(@NotNull InputStream inputStream) {
        return new o(inputStream, new d0());
    }

    @NotNull
    public static final c0 j(@NotNull Socket socket) throws IOException {
        b0 b0Var = new b0(socket);
        return b0Var.source(new o(socket.getInputStream(), b0Var));
    }
}
