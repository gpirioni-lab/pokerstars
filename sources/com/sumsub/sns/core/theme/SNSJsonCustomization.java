package com.sumsub.sns.core.theme;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \b2\u00020\u0001:\u0001\bJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/sumsub/sns/core/theme/SNSJsonCustomization;", "", "Landroid/content/Context;", "context", "", "loadResources", "Lcom/sumsub/sns/core/theme/SNSCustomizationTheme;", "getTheme", "Companion", "idensic-mobile-sdk-publicapi_release"}, k = 1, mv = {1, 7, 1})
public interface SNSJsonCustomization {
    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bR(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X.¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/sumsub/sns/core/theme/SNSJsonCustomization$Companion;", "", "Lkotlin/Function0;", "Lcom/sumsub/sns/core/theme/SNSJsonCustomization;", "defaultJsonCustomizationProvider", "Lkotlin/jvm/functions/Function0;", "getDefaultJsonCustomizationProvider", "()Lkotlin/jvm/functions/Function0;", "setDefaultJsonCustomizationProvider", "(Lkotlin/jvm/functions/Function0;)V", "<init>", "()V", "idensic-mobile-sdk-publicapi_release"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static Function0<? extends SNSJsonCustomization> defaultJsonCustomizationProvider;

        private Companion() {
        }

        public final void setDefaultJsonCustomizationProvider(@NotNull Function0<? extends SNSJsonCustomization> function0) {
            defaultJsonCustomizationProvider = function0;
        }
    }

    SNSCustomizationTheme getTheme();

    void loadResources(@NotNull Context context);
}
