package com.sumsub.sns.core.common;

import android.content.Context;
import android.content.res.TypedArray;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.text.style.URLSpan;
import android.widget.TextView;
import com.sumsub.sns.core.R$attr;
import com.sumsub.sns.core.data.listener.SNSEvent;
import com.sumsub.sns.core.data.listener.SNSEventHandler;
import com.sumsub.sns.core.data.model.SNSSupportItem;
import com.sumsub.sns.core.data.source.dynamic.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a\"\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001\u001a\u0012\u0010\n\u001a\u00020\t*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007\u001a'\u0010\u000f\u001a\u00020\u000e*\u0004\u0018\u00010\u000b2\u0012\u0010\r\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\f\"\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001a\u0010\u0012\u001a\u00020\u000e*\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\t\u001a \u0010\u0017\u001a\u00020\u0014*\u00020\u00132\b\b\u0001\u0010\u0015\u001a\u00020\u00142\b\b\u0001\u0010\u0016\u001a\u00020\u0014H\u0007¨\u0006\u0018"}, d2 = {"Landroid/widget/TextView;", "Lkotlin/Function1;", "", "", "onClicked", "handleUrlClicks", "Lcom/sumsub/sns/core/data/model/SNSSupportItem;", "Landroid/content/Context;", "context", "", "resolve", "Lcom/sumsub/sns/core/data/source/dynamic/b$c;", "", "keys", "", "getByPriority", "(Lcom/sumsub/sns/core/data/source/dynamic/b$c;[Ljava/lang/String;)Ljava/lang/CharSequence;", "isRequired", "formatRequired", "Landroid/content/res/TypedArray;", "", "index", "default", "getStyledColor", "idensic-mobile-sdk-ui_release"}, k = 2, mv = {1, 7, 1})
public final class ExtensionsKt {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SNSSupportItem.Type.values().length];
            iArr[SNSSupportItem.Type.Url.ordinal()] = 1;
            iArr[SNSSupportItem.Type.Email.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final CharSequence formatRequired(@NotNull CharSequence charSequence, @NotNull Context context, boolean z10) {
        if (!z10) {
            return charSequence;
        }
        return new SpannableStringBuilder(charSequence).append(" *", new ForegroundColorSpan(h.a(context, R$attr.colorOnError)), 33);
    }

    @NotNull
    public static final CharSequence getByPriority(b.c cVar, @NotNull String... strArr) {
        boolean z10;
        if (cVar == null) {
            return "";
        }
        for (String a10 : strArr) {
            String a11 = cVar.a(a10);
            if (a11 == null || r.E(a11)) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                return a11;
            }
        }
        return "";
    }

    public static final int getStyledColor(@NotNull TypedArray typedArray, int i10, int i11) {
        if (typedArray.hasValue(i10)) {
            if (typedArray.peekValue(i10).type != 2) {
                return typedArray.getColor(i10, i11);
            }
            int resourceId = typedArray.getResourceId(i10, -1);
            if (resourceId != -1) {
                return typedArray.getColor(resourceId, i11);
            }
        }
        return i11;
    }

    public static final void handleUrlClicks(@NotNull TextView textView, Function1<? super String, Unit> function1) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(textView.getText());
        for (Object obj : valueOf.getSpans(0, valueOf.length(), URLSpan.class)) {
            URLSpan uRLSpan = (URLSpan) obj;
            valueOf.setSpan(new ExtensionsKt$handleUrlClicks$1$1$1(function1, uRLSpan), valueOf.getSpanStart(uRLSpan), valueOf.getSpanEnd(uRLSpan), 17);
            valueOf.removeSpan(uRLSpan);
        }
        textView.setText(valueOf);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public static final boolean resolve(@NotNull SNSSupportItem sNSSupportItem, @NotNull Context context) {
        SNSEventHandler eventHandler = b0.f33428a.getEventHandler();
        if (eventHandler != null) {
            eventHandler.onEvent(new SNSEvent.SupportItemClicked(sNSSupportItem.getType().name(), sNSSupportItem.getValue()));
        }
        if (sNSSupportItem.getOnClick() != null) {
            Function1<SNSSupportItem, Unit> onClick = sNSSupportItem.getOnClick();
            if (onClick != null) {
                onClick.invoke(sNSSupportItem);
            }
            return true;
        }
        int i10 = WhenMappings.$EnumSwitchMapping$0[sNSSupportItem.getType().ordinal()];
        if (i10 == 1) {
            String value = sNSSupportItem.getValue();
            if (!r.R(value, "https://", false, 2, (Object) null) && !r.R(value, "http://", false, 2, (Object) null)) {
                value = "http://" + value;
            }
            return h.a(context, Uri.parse(value));
        } else if (i10 != 2) {
            return false;
        } else {
            return h.a(context, Uri.parse("mailto:" + sNSSupportItem.getValue()));
        }
    }
}
