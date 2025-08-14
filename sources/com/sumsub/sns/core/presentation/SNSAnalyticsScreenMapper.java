package com.sumsub.sns.core.presentation;

import androidx.fragment.app.Fragment;
import com.sumsub.sns.core.analytics.Screen;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\b\u001a\u00020\u00072\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002j\u0002`\u0005J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0003R,\u0010\f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002j\u0002`\u00050\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/sumsub/sns/core/presentation/SNSAnalyticsScreenMapper;", "", "Lkotlin/Function1;", "Landroidx/fragment/app/Fragment;", "Lcom/sumsub/sns/core/analytics/Screen;", "Lcom/sumsub/sns/core/presentation/FragmentToScreenMapper;", "mapper", "", "addMapping", "fragment", "getScreenByFragment", "", "fragmentMappings", "Ljava/util/List;", "<init>", "()V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public final class SNSAnalyticsScreenMapper {
    @NotNull
    public static final SNSAnalyticsScreenMapper INSTANCE = new SNSAnalyticsScreenMapper();
    @NotNull
    private static final List<Function1<Fragment, Screen>> fragmentMappings = new ArrayList();

    private SNSAnalyticsScreenMapper() {
    }

    public final void addMapping(@NotNull Function1<? super Fragment, ? extends Screen> function1) {
        fragmentMappings.add(function1);
    }

    @NotNull
    public final Screen getScreenByFragment(@NotNull Fragment fragment) {
        T t10;
        Screen screen;
        boolean z10;
        Iterator<T> it = fragmentMappings.iterator();
        while (true) {
            if (!it.hasNext()) {
                t10 = null;
                break;
            }
            t10 = it.next();
            if (((Function1) t10).invoke(fragment) != null) {
                z10 = true;
                continue;
            } else {
                z10 = false;
                continue;
            }
            if (z10) {
                break;
            }
        }
        Function1 function1 = (Function1) t10;
        if (function1 == null || (screen = (Screen) function1.invoke(fragment)) == null) {
            return Screen.Other;
        }
        return screen;
    }
}
