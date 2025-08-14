package com.sumsub.sns.core.data.source.common;

import com.sumsub.sns.core.data.model.SNSSDKState;
import com.sumsub.sns.core.data.model.b;
import com.sumsub.sns.core.data.model.g;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import on.f;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H¦@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\fJ\u0010\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH&J\u0013\u0010\u0010\u001a\u00020\u000fH@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0012H¦@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\u0011J#\u0010\u0007\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H¦@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\u0017R\u001e\u0010\u001a\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0007\u0010\u0018\"\u0004\b\u0007\u0010\u0019R\u001c\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dø\u0001\u0001\u0002\n\n\u0002\b\u0019\n\u0004\b!0\u0001¨\u0006\u001fÀ\u0006\u0001"}, d2 = {"Lcom/sumsub/sns/core/data/source/common/a;", "", "", "id", "", "force", "Lcom/sumsub/sns/core/data/model/a;", "a", "(Ljava/lang/String;ZLkotlin/coroutines/d;)Ljava/lang/Object;", "applicantId", "language", "", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/model/SNSSDKState;", "state", "Ljava/util/Locale;", "c", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "Lcom/sumsub/sns/core/data/model/g;", "applicant", "Lcom/sumsub/sns/core/data/model/b;", "agreement", "(Lcom/sumsub/sns/core/data/model/g;Lcom/sumsub/sns/core/data/model/b;Lkotlin/coroutines/d;)Ljava/lang/Object;", "()Ljava/lang/String;", "(Ljava/lang/String;)V", "selectedCountry", "Lon/f;", "b", "()Lon/f;", "sdkStateFlow", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public interface a {
    Object a(@NotNull g gVar, @NotNull b bVar, @NotNull d<? super g> dVar);

    Object a(@NotNull String str, @NotNull String str2, @NotNull d<? super Unit> dVar);

    Object a(@NotNull String str, boolean z10, @NotNull d<? super com.sumsub.sns.core.data.model.a> dVar);

    Object a(@NotNull d<? super Map<String, ? extends Object>> dVar);

    String a();

    void a(@NotNull SNSSDKState sNSSDKState);

    void a(String str);

    @NotNull
    f<SNSSDKState> b();

    Object c(@NotNull d<? super Locale> dVar);
}
