package com.sumsub.sns.core.data.source.applicant.remote;

import com.sumsub.sns.core.data.model.remote.k;
import com.sumsub.sns.core.data.model.remote.response.d;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.u;
import xo.a;
import xo.b;
import xo.f;
import xo.j;
import xo.l;
import xo.n;
import xo.o;
import xo.q;
import xo.s;
import xo.t;

@Metadata(bv = {}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J[\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u00062\u0014\b\u0001\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0002H§@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\r\u001a\u00020\u00112\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0010\u001a\u00020\u000fH§@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u0012J\u001d\u0010\u0014\u001a\u00020\u00132\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\r\u001a\u00020\u00192\b\b\u0001\u0010\u0017\u001a\u00020\u00162\n\b\u0001\u0010\u0018\u001a\u0004\u0018\u00010\u0002H§@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u001aJ3\u0010\r\u001a\u00020\u001b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0017\u001a\u00020\u00062\n\b\u0001\u0010\u0018\u001a\u0004\u0018\u00010\u0002H§@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u001cJ'\u0010\r\u001a\u00020\u001e2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0017\u001a\u00020\u001dH§@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u001fJ1\u0010\r\u001a\u00020\u001e2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010 \u001a\u00020\u00022\b\b\u0001\u0010!\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\"J\u001d\u0010%\u001a\u00020$2\b\b\u0001\u0010#\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0004\b%\u0010\u0015J\u001d\u0010\r\u001a\u00020$2\b\b\u0001\u0010\u0017\u001a\u00020&H§@ø\u0001\u0000¢\u0006\u0004\b\r\u0010'J'\u0010\r\u001a\u00020)2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0017\u001a\u00020(H§@ø\u0001\u0000¢\u0006\u0004\b\r\u0010*J3\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0017\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0004\b\r\u0010+J\u001d\u0010,\u001a\u00020\u00192\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0004\b,\u0010\u0015J'\u0010\r\u001a\u00020.2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0017\u001a\u00020-H§@ø\u0001\u0000¢\u0006\u0004\b\r\u0010/J1\u0010\r\u001a\u00020.2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u00100\u001a\u00020\u00022\b\b\u0001\u0010\u0017\u001a\u000201H§@ø\u0001\u0000¢\u0006\u0004\b\r\u00102J\u001d\u00104\u001a\u0002032\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0004\b4\u0010\u0015ø\u0001\u0001\u0002\n\n\u0002\b\u0019\n\u0004\b!0\u0001¨\u00065À\u0006\u0001"}, d2 = {"Lcom/sumsub/sns/core/data/source/applicant/remote/d;", "", "", "applicantId", "Lokhttp3/MultipartBody$Part;", "image", "Lokhttp3/RequestBody;", "meta", "", "headers", "idDocSetType", "Lretrofit2/u;", "Lcom/sumsub/sns/core/data/model/remote/k;", "a", "(Ljava/lang/String;Lokhttp3/MultipartBody$Part;Lokhttp3/RequestBody;Ljava/util/Map;Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "imageId", "", "(Ljava/lang/String;ILkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/model/remote/response/d$c$f;", "c", "(Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/model/remote/d;", "data", "unsetFields", "Lcom/sumsub/sns/core/data/model/remote/response/d$c$d;", "(Lcom/sumsub/sns/core/data/model/remote/d;Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/model/remote/response/d$c$c;", "(Ljava/lang/String;Lokhttp3/RequestBody;Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/source/applicant/remote/u;", "Lcom/sumsub/sns/core/data/source/applicant/remote/v;", "(Ljava/lang/String;Lcom/sumsub/sns/core/data/source/applicant/remote/u;Lkotlin/coroutines/d;)Ljava/lang/Object;", "verificationId", "code", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "questionnaireId", "Lcom/sumsub/sns/core/data/source/applicant/remote/r;", "f", "Lcom/sumsub/sns/core/data/source/applicant/remote/t;", "(Lcom/sumsub/sns/core/data/source/applicant/remote/t;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/model/remote/b;", "Lcom/sumsub/sns/core/data/source/applicant/remote/e;", "(Ljava/lang/String;Lcom/sumsub/sns/core/data/model/remote/b;Lkotlin/coroutines/d;)Ljava/lang/Object;", "(Ljava/lang/String;Lokhttp3/RequestBody;Lkotlin/coroutines/d;)Ljava/lang/Object;", "e", "Lcom/sumsub/sns/core/data/source/applicant/remote/b;", "Lcom/sumsub/sns/core/data/source/applicant/remote/y;", "(Ljava/lang/String;Lcom/sumsub/sns/core/data/source/applicant/remote/b;Lkotlin/coroutines/d;)Ljava/lang/Object;", "confirmationId", "Lcom/sumsub/sns/core/data/source/applicant/remote/a;", "(Ljava/lang/String;Ljava/lang/String;Lcom/sumsub/sns/core/data/source/applicant/remote/a;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/source/applicant/remote/x;", "b", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public interface d {
    @n("/resources/applicants")
    Object a(@NotNull @a com.sumsub.sns.core.data.model.remote.d dVar, @t("unsetFields") String str, @NotNull kotlin.coroutines.d<? super d.c.C0561d> dVar2);

    @n("/resources/applicants")
    Object a(@NotNull @a t tVar, @NotNull kotlin.coroutines.d<? super r> dVar);

    @b("/resources/applicants/{applicantId}/resources/{imageId}")
    Object a(@NotNull @s("applicantId") String str, @s("imageId") int i10, @NotNull kotlin.coroutines.d<? super Unit> dVar);

    @o("/resources/applicants/{applicantId}/info/mrtd")
    Object a(@NotNull @s("applicantId") String str, @NotNull @a com.sumsub.sns.core.data.model.remote.b bVar, @NotNull kotlin.coroutines.d<? super e> dVar);

    @o("resources/applicants/{applicantId}/ekyc/submit")
    Object a(@NotNull @s("applicantId") String str, @NotNull @a b bVar, @NotNull kotlin.coroutines.d<? super y> dVar);

    @o("resources/applicants/{applicantId}/identifierConfirmation/-/request")
    Object a(@NotNull @s("applicantId") String str, @NotNull @a u uVar, @NotNull kotlin.coroutines.d<? super v> dVar);

    @o("resources/applicants/{applicantId}/ekyc/confirm/{confirmationId}")
    Object a(@NotNull @s("applicantId") String str, @NotNull @s("confirmationId") String str2, @NotNull @a a aVar, @NotNull kotlin.coroutines.d<? super y> dVar);

    @o("resources/applicants/{applicantId}/identifierConfirmation/{verificationId}/verify")
    Object a(@NotNull @s("applicantId") String str, @NotNull @s("verificationId") String str2, @NotNull @t("code") String str3, @NotNull kotlin.coroutines.d<? super v> dVar);

    @o("/resources/applicants/{applicantId}/info/idDoc")
    @l
    Object a(@NotNull @s("applicantId") String str, @NotNull @q MultipartBody.Part part, @NotNull @q("metadata") RequestBody requestBody, @NotNull @j Map<String, String> map, @t("idDocSetType") String str2, @NotNull kotlin.coroutines.d<? super u<k>> dVar);

    @n("/resources/applicants/{applicantId}/fixedInfo")
    Object a(@NotNull @s("applicantId") String str, @NotNull @a RequestBody requestBody, @t("unsetFields") String str2, @NotNull kotlin.coroutines.d<? super d.c.C0560c> dVar);

    @o("/resources/applicants/{applicantId}/info/location")
    Object a(@NotNull @s("applicantId") String str, @NotNull @a RequestBody requestBody, @NotNull kotlin.coroutines.d<? super Map<String, ? extends Object>> dVar);

    @o("resources/applicants/{applicantId}/ekyc/skip")
    Object b(@NotNull @s("applicantId") String str, @NotNull kotlin.coroutines.d<? super x> dVar);

    @o("/resources/applicants/{applicantId}/review/status/pending")
    Object c(@NotNull @s("applicantId") String str, @NotNull kotlin.coroutines.d<? super d.c.f> dVar);

    @f("resources/applicants/{applicantId}/one")
    Object e(@NotNull @s("applicantId") String str, @NotNull kotlin.coroutines.d<? super d.c.C0561d> dVar);

    @f("/resources/questionnaires/-;id={questionnaireId}/one")
    Object f(@NotNull @s("questionnaireId") String str, @NotNull kotlin.coroutines.d<? super r> dVar);
}
