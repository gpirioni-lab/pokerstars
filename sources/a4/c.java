package a4;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import androidx.annotation.VisibleForTesting;
import g4.g;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.Intrinsics;
import okio.p;
import org.jetbrains.annotations.NotNull;
import x3.a;
import z3.b;
import z3.j;

@Metadata(bv = {}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J3\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015\u0002\u0004\n\u0002\b\u0019¨\u0006\u0019"}, d2 = {"La4/c;", "La4/g;", "Landroid/net/Uri;", "data", "", "e", "", "g", "Lx3/a;", "pool", "Lg4/g;", "size", "Lz3/j;", "options", "La4/f;", "d", "(Lx3/a;Landroid/net/Uri;Lg4/g;Lz3/j;Lkotlin/coroutines/d;)Ljava/lang/Object;", "f", "(Landroid/net/Uri;)Z", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class c implements g<Uri> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f291a;

    public c(@NotNull Context context) {
        this.f291a = context;
    }

    /* renamed from: d */
    public Object c(@NotNull a aVar, @NotNull Uri uri, @NotNull g gVar, @NotNull j jVar, @NotNull d<? super f> dVar) {
        InputStream inputStream;
        if (f(uri)) {
            AssetFileDescriptor openAssetFileDescriptor = this.f291a.getContentResolver().openAssetFileDescriptor(uri, "r");
            if (openAssetFileDescriptor != null) {
                inputStream = openAssetFileDescriptor.createInputStream();
            } else {
                inputStream = null;
            }
            if (inputStream == null) {
                throw new IllegalStateException(("Unable to find a contact photo associated with '" + uri + "'.").toString());
            }
        } else {
            inputStream = this.f291a.getContentResolver().openInputStream(uri);
            if (inputStream == null) {
                throw new IllegalStateException(("Unable to open '" + uri + "'.").toString());
            }
        }
        return new m(p.d(p.k(inputStream)), this.f291a.getContentResolver().getType(uri), b.DISK);
    }

    /* renamed from: e */
    public boolean a(@NotNull Uri uri) {
        return Intrinsics.a(uri.getScheme(), "content");
    }

    @VisibleForTesting
    public final boolean f(@NotNull Uri uri) {
        return Intrinsics.a(uri.getAuthority(), "com.android.contacts") && Intrinsics.a(uri.getLastPathSegment(), "display_photo");
    }

    @NotNull
    /* renamed from: g */
    public String b(@NotNull Uri uri) {
        return uri.toString();
    }
}
