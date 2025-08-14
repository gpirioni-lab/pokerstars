package a4;

import android.net.Uri;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\f\u0010\t\u001a\u00020\b*\u00020\u0002H\u0016¨\u0006\u000e"}, d2 = {"La4/j;", "La4/i;", "Landroid/net/Uri;", "data", "", "g", "", "h", "Lokhttp3/HttpUrl;", "i", "Lokhttp3/Call$Factory;", "callFactory", "<init>", "(Lokhttp3/Call$Factory;)V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class j extends i<Uri> {
    public j(@NotNull Call.Factory factory) {
        super(factory);
    }

    /* renamed from: g */
    public boolean a(@NotNull Uri uri) {
        return Intrinsics.a(uri.getScheme(), "http") || Intrinsics.a(uri.getScheme(), "https");
    }

    @NotNull
    /* renamed from: h */
    public String b(@NotNull Uri uri) {
        return uri.toString();
    }

    @NotNull
    /* renamed from: i */
    public HttpUrl f(@NotNull Uri uri) {
        return HttpUrl.get(uri.toString());
    }
}
