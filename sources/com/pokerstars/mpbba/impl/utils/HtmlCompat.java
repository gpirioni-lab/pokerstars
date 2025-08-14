package com.pokerstars.mpbba.impl.utils;

import android.os.Build;
import android.text.Html;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.URLSpan;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.pokerstars.mpbba.api.PlatformApplication;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import java.lang.ref.WeakReference;

public class HtmlCompat {

    public static class CustomURLSpan extends URLSpan {
        @NonNull
        protected final WeakReference<Fragment> parent;

        public CustomURLSpan(@NonNull String str, @Nullable Fragment fragment) {
            super(str);
            this.parent = new WeakReference<>(fragment);
        }

        public void onClick(View view) {
            PlatformApplication.getInstance().handleApplicationURL(UrlUtils.safeParseUri("HtmlCompat", getURL()), this.parent.get());
        }
    }

    public interface HtmlCompatCustomURLSpanFactory {
        CustomURLSpan createSpan(@Nullable Fragment fragment, String str);
    }

    public static String formatHtmlText(@Nullable String str) {
        if (str == null) {
            str = "";
        }
        return str.replaceAll("\n", "<br>");
    }

    public static Spanned fromHtml(@Nullable Fragment fragment, @Nullable String str, @Nullable HtmlCompatCustomURLSpanFactory htmlCompatCustomURLSpanFactory) {
        Spanned spanned;
        String formatHtmlText = formatHtmlText(str);
        if (Build.VERSION.SDK_INT >= 24) {
            spanned = Html.fromHtml(formatHtmlText, 0);
        } else {
            spanned = Html.fromHtml(formatHtmlText);
        }
        return htmlCompatCustomURLSpanFactory != null ? replaceUrlSpans(fragment, spanned, htmlCompatCustomURLSpanFactory) : spanned;
    }

    private static Spannable replaceUrlSpans(@Nullable Fragment fragment, @NonNull Spanned spanned, @NonNull HtmlCompatCustomURLSpanFactory htmlCompatCustomURLSpanFactory) {
        SpannableString spannableString = new SpannableString(spanned);
        for (URLSpan uRLSpan : (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class)) {
            int spanStart = spannableString.getSpanStart(uRLSpan);
            int spanEnd = spannableString.getSpanEnd(uRLSpan);
            int spanFlags = spannableString.getSpanFlags(uRLSpan);
            spannableString.removeSpan(uRLSpan);
            spannableString.setSpan(htmlCompatCustomURLSpanFactory.createSpan(fragment, uRLSpan.getURL()), spanStart, spanEnd, spanFlags);
        }
        return spannableString;
    }

    public static Spanned fromHtml(@Nullable Fragment fragment, @Nullable String str) {
        return fromHtml(fragment, str, new HtmlCompatCustomURLSpanFactory() {
            public /* synthetic */ CustomURLSpan createSpan(Fragment fragment, String str) {
                return o.a(this, fragment, str);
            }
        });
    }
}
