package androidx.core.text;

import android.annotation.SuppressLint;
import android.os.Build;
import android.text.Html;
import android.text.Spanned;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

@SuppressLint({"InlinedApi"})
public final class d {

    @RequiresApi
    static class a {
        static Spanned a(String str, int i10) {
            return Html.fromHtml(str, i10);
        }

        static Spanned b(String str, int i10, Html.ImageGetter imageGetter, Html.TagHandler tagHandler) {
            return Html.fromHtml(str, i10, imageGetter, tagHandler);
        }

        static String c(Spanned spanned, int i10) {
            return Html.toHtml(spanned, i10);
        }
    }

    @NonNull
    public static Spanned a(@NonNull String str, int i10) {
        if (Build.VERSION.SDK_INT >= 24) {
            return a.a(str, i10);
        }
        return Html.fromHtml(str);
    }
}
