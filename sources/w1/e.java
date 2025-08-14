package w1;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.view.inputmethod.InputContentInfo;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

public final class e {

    /* renamed from: a  reason: collision with root package name */
    private final c f15941a;

    private static final class b implements c {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final Uri f15943a;
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        private final ClipDescription f15944b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private final Uri f15945c;

        b(@NonNull Uri uri, @NonNull ClipDescription clipDescription, @Nullable Uri uri2) {
            this.f15943a = uri;
            this.f15944b = clipDescription;
            this.f15945c = uri2;
        }

        @Nullable
        public Object a() {
            return null;
        }

        @NonNull
        public Uri b() {
            return this.f15943a;
        }

        public void c() {
        }

        @Nullable
        public Uri d() {
            return this.f15945c;
        }

        @NonNull
        public ClipDescription getDescription() {
            return this.f15944b;
        }
    }

    private interface c {
        @Nullable
        Object a();

        @NonNull
        Uri b();

        void c();

        @Nullable
        Uri d();

        @NonNull
        ClipDescription getDescription();
    }

    public e(@NonNull Uri uri, @NonNull ClipDescription clipDescription, @Nullable Uri uri2) {
        if (Build.VERSION.SDK_INT >= 25) {
            this.f15941a = new a(uri, clipDescription, uri2);
        } else {
            this.f15941a = new b(uri, clipDescription, uri2);
        }
    }

    @Nullable
    public static e f(@Nullable Object obj) {
        if (obj != null && Build.VERSION.SDK_INT >= 25) {
            return new e(new a(obj));
        }
        return null;
    }

    @NonNull
    public Uri a() {
        return this.f15941a.b();
    }

    @NonNull
    public ClipDescription b() {
        return this.f15941a.getDescription();
    }

    @Nullable
    public Uri c() {
        return this.f15941a.d();
    }

    public void d() {
        this.f15941a.c();
    }

    @Nullable
    public Object e() {
        return this.f15941a.a();
    }

    @RequiresApi
    private static final class a implements c {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        final InputContentInfo f15942a;

        a(@NonNull Object obj) {
            this.f15942a = (InputContentInfo) obj;
        }

        @NonNull
        public Object a() {
            return this.f15942a;
        }

        @NonNull
        public Uri b() {
            return this.f15942a.getContentUri();
        }

        public void c() {
            this.f15942a.requestPermission();
        }

        @Nullable
        public Uri d() {
            return this.f15942a.getLinkUri();
        }

        @NonNull
        public ClipDescription getDescription() {
            return this.f15942a.getDescription();
        }

        a(@NonNull Uri uri, @NonNull ClipDescription clipDescription, @Nullable Uri uri2) {
            this.f15942a = new InputContentInfo(uri, clipDescription, uri2);
        }
    }

    private e(@NonNull c cVar) {
        this.f15941a = cVar;
    }
}
