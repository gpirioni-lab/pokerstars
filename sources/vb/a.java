package vb;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.net.Uri;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import tb.b;

@Metadata(bv = {}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016J\b\u0010\u000b\u001a\u00020\u0006H\u0016R\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\rR&\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011¨\u0006\u0015"}, d2 = {"Lvb/a;", "Ltb/b;", "Landroid/content/ContentValues;", "contentValues", "", "a", "", "b", "", "key", "remove", "clear", "Landroid/content/ContentResolver;", "Landroid/content/ContentResolver;", "contentResolver", "Lkotlin/Function2;", "Landroid/net/Uri;", "Lkotlin/jvm/functions/Function2;", "uriGenerator", "<init>", "(Landroid/content/ContentResolver;Lkotlin/jvm/functions/Function2;)V", "messaging_release"}, k = 1, mv = {1, 6, 0})
public final class a implements b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ContentResolver f28535a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Function2<String, String, Uri> f28536b;

    public a(@NotNull ContentResolver contentResolver, @NotNull Function2<? super String, ? super String, ? extends Uri> function2) {
        this.f28535a = contentResolver;
        this.f28536b = function2;
    }

    public boolean a(@NotNull ContentValues contentValues) {
        return this.f28535a.insert(this.f28536b.invoke("key", SessionDescription.ATTR_TYPE), contentValues) != null;
    }

    public void b(@NotNull ContentValues contentValues) {
        this.f28535a.insert(this.f28536b.invoke("key", SessionDescription.ATTR_TYPE), contentValues);
    }

    public void clear() {
        this.f28535a.delete(this.f28536b.invoke("key", "key"), (String) null, (String[]) null);
    }

    public void remove(@NotNull String str) {
        this.f28535a.delete(this.f28536b.invoke(str, SessionDescription.ATTR_TYPE), (String) null, (String[]) null);
    }
}
