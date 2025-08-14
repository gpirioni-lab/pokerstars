package com.sumsub.sns.core.data.source.common;

import com.sumsub.sns.core.data.model.SNSInitConfig;
import com.sumsub.sns.core.data.model.remote.i;
import com.sumsub.sns.core.data.model.remote.response.d;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.d;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import xo.a;
import xo.f;
import xo.n;
import xo.o;
import xo.s;
import xo.t;

@Metadata(bv = {}, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0013\u0010\u0003\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\u0006\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\n\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\tJ\u001d\u0010\u0010\u001a\u00020\u000f2\b\b\u0001\u0010\u000e\u001a\u00020\rH§@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0010\u001a\u00020\u00152\b\b\u0001\u0010\u0013\u001a\u00020\u00122\b\b\u0001\u0010\u0014\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0016J\u001d\u0010\u0010\u001a\u00020\u00152\b\b\u0001\u0010\u0014\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\tJ\u001f\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0017H§@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0004J)\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00172\b\b\u0001\u0010\u0014\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\tJ\u0019\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H§@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\u0004J'\u0010\u0010\u001a\u00020\u00072\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u001b\u001a\u00020\u001aH§@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u001cJ)\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001f0\u00172\b\b\u0001\u0010\u001e\u001a\u00020\u001dH§@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010 ø\u0001\u0001\u0002\n\n\u0002\b\u0019\n\u0004\b!0\u0001¨\u0006!À\u0006\u0001"}, d2 = {"Lcom/sumsub/sns/core/data/source/common/b;", "", "Lcom/sumsub/sns/core/data/model/remote/response/f;", "c", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "applicantId", "Lcom/sumsub/sns/core/data/model/remote/response/d$c$d;", "e", "(Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "actionId", "Lcom/sumsub/sns/core/data/model/remote/f;", "b", "Lokhttp3/RequestBody;", "applicantAndLanguage", "Lcom/sumsub/sns/core/data/model/remote/response/d;", "a", "(Lokhttp3/RequestBody;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/model/SNSInitConfig;", "conf", "language", "Lcom/sumsub/sns/core/data/model/remote/i;", "(Lcom/sumsub/sns/core/data/model/SNSInitConfig;Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "", "Lcom/sumsub/sns/core/data/model/d;", "Lcom/sumsub/sns/core/data/model/b;", "agreement", "(Ljava/lang/String;Lcom/sumsub/sns/core/data/model/b;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/ff/model/a;", "requestedFlags", "Lcom/sumsub/ff/model/b;", "(Lcom/sumsub/ff/model/a;Lkotlin/coroutines/d;)Ljava/lang/Object;", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public interface b {
    @o("/resources/featureFlags/msdk")
    Object a(@NotNull @a com.sumsub.ff.model.a aVar, @NotNull d<? super Map<String, com.sumsub.ff.model.b>> dVar);

    @o("resources/sdkIntegrations/msdkInit")
    Object a(@NotNull @a SNSInitConfig sNSInitConfig, @NotNull @t("lang") String str, @NotNull d<? super i> dVar);

    @o("resources/applicants/{applicantId}/agreement")
    Object a(@NotNull @s("applicantId") String str, @NotNull @a com.sumsub.sns.core.data.model.b bVar, @NotNull d<? super d.c.C0561d> dVar);

    @o("resources/sdkIntegrations/msdkReinit")
    Object a(@NotNull @t("lang") String str, @NotNull kotlin.coroutines.d<? super i> dVar);

    @f("resources/sdkIntegrations/-/clientIntegrationSettings")
    Object a(@NotNull kotlin.coroutines.d<? super Map<String, ? extends Object>> dVar);

    @n("resources/applicants")
    Object a(@NotNull @a RequestBody requestBody, @NotNull kotlin.coroutines.d<? super com.sumsub.sns.core.data.model.remote.response.d> dVar);

    @f("resources/applicantActions/{actionId}/one")
    Object b(@NotNull @s("actionId") String str, @NotNull kotlin.coroutines.d<? super com.sumsub.sns.core.data.model.remote.f> dVar);

    @f("/resources/sdkIntegrations/agreements")
    Object b(@NotNull kotlin.coroutines.d<? super List<com.sumsub.sns.core.data.model.d>> dVar);

    @f("/resources/msdk/i18n")
    Object c(@NotNull @t("lang") String str, @NotNull kotlin.coroutines.d<? super Map<String, ? extends Object>> dVar);

    @f("/resources/sdk/applicant/requiredIdDocsStatus")
    Object c(@NotNull kotlin.coroutines.d<? super com.sumsub.sns.core.data.model.remote.response.f> dVar);

    @f("resources/applicants/{applicantId}/one")
    Object e(@NotNull @s("applicantId") String str, @NotNull kotlin.coroutines.d<? super d.c.C0561d> dVar);
}
