package androidx.loader.app;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.b1;
import androidx.lifecycle.v;
import androidx.loader.content.b;
import java.io.FileDescriptor;
import java.io.PrintWriter;

public abstract class a {

    /* renamed from: androidx.loader.app.a$a  reason: collision with other inner class name */
    public interface C0084a<D> {
        @NonNull
        b<D> onCreateLoader(int i10, @Nullable Bundle bundle);

        void onLoadFinished(@NonNull b<D> bVar, D d10);

        void onLoaderReset(@NonNull b<D> bVar);
    }

    @NonNull
    public static <T extends v & b1> a b(@NonNull T t10) {
        return new b(t10, ((b1) t10).getViewModelStore());
    }

    @Deprecated
    public abstract void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    @NonNull
    public abstract <D> b<D> c(int i10, @Nullable Bundle bundle, @NonNull C0084a<D> aVar);

    public abstract void d();
}
