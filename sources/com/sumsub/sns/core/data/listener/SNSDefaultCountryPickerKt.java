package com.sumsub.sns.core.data.listener;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.sumsub.sns.core.common.b0;
import com.sumsub.sns.core.common.z;
import com.sumsub.sns.core.data.listener.SNSCountryPicker;
import java.util.Locale;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"getFlagDrawable", "Landroid/graphics/drawable/Drawable;", "Lcom/sumsub/sns/core/data/listener/SNSCountryPicker$CountryItem;", "context", "Landroid/content/Context;", "idensic-mobile-sdk-ui_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class SNSDefaultCountryPickerKt {
    public static final Drawable getFlagDrawable(@NotNull SNSCountryPicker.CountryItem countryItem, @NotNull Context context) {
        String a10 = z.f33583a.a(countryItem.getCode());
        SNSIconHandler iconHandler = b0.f33428a.getIconHandler();
        return iconHandler.onResolveIcon(context, "Flag/" + a10.toLowerCase(Locale.ROOT));
    }
}
