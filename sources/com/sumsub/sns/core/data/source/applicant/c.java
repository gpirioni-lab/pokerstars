package com.sumsub.sns.core.data.source.applicant;

import com.sumsub.sns.core.data.model.DocumentType;
import com.sumsub.sns.core.data.model.IdentitySide;
import com.sumsub.sns.core.data.model.g;
import com.sumsub.sns.core.data.model.remote.e;
import com.sumsub.sns.core.data.model.remote.k;
import com.sumsub.sns.core.data.source.applicant.remote.a;
import com.sumsub.sns.core.data.source.applicant.remote.b;
import com.sumsub.sns.core.data.source.applicant.remote.r;
import com.sumsub.sns.core.data.source.applicant.remote.t;
import com.sumsub.sns.core.data.source.applicant.remote.u;
import com.sumsub.sns.core.data.source.applicant.remote.v;
import com.sumsub.sns.core.data.source.applicant.remote.x;
import com.sumsub.sns.core.data.source.applicant.remote.y;
import java.io.File;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010B\u001a\u00020@¢\u0006\u0004\bC\u0010DJ_\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u000f\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0014J\u001b\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J?\u0010\u000f\u001a\u00020\u001c2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00180\n2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001aH@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u001dJM\u0010\u000f\u001a\u00020\"2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u001e\u001a\u0004\u0018\u00010\u00022\b\u0010\u001f\u001a\u0004\u0018\u00010\u00022\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001a2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001aH@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010#J#\u0010\u000f\u001a\u00020&2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010%\u001a\u00020$H@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010'J+\u0010\u000f\u001a\u00020&2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010(\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010*J\u001b\u0010-\u001a\u00020,2\u0006\u0010+\u001a\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b-\u0010\u0017J\u001b\u0010\u000f\u001a\u00020,2\u0006\u0010/\u001a\u00020.H@ø\u0001\u0000¢\u0006\u0004\b\u000f\u00100JA\u0010\u000f\u001a\u0002032\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u00101\u001a\u00020\u00022\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH@ø\u0001\u0000¢\u0006\u0004\b\u000f\u00104J/\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00180\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u00102\u001a\u000205H@ø\u0001\u0000¢\u0006\u0004\b\u000f\u00106J+\u00107\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b7\u0010\u0017J#\u0010\u000f\u001a\u0002092\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u00102\u001a\u000208H@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010:J+\u0010\u000f\u001a\u0002092\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010;\u001a\u00020\u00022\u0006\u00102\u001a\u00020<H@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010=J\u001b\u0010?\u001a\u00020>2\u0006\u0010\u0003\u001a\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b?\u0010\u0017R\u0014\u0010B\u001a\u00020@8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010A\u0002\u0004\n\u0002\b\u0019¨\u0006E"}, d2 = {"Lcom/sumsub/sns/core/data/source/applicant/c;", "Lcom/sumsub/sns/core/data/source/applicant/b;", "", "applicantId", "country", "Ljava/io/File;", "file", "identityType", "Lcom/sumsub/sns/core/data/model/IdentitySide;", "side", "", "headers", "Lcom/sumsub/sns/core/data/model/DocumentType;", "idDocSetType", "Lcom/sumsub/sns/core/data/model/remote/k;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/io/File;Ljava/lang/String;Lcom/sumsub/sns/core/data/model/IdentitySide;Ljava/util/Map;Lcom/sumsub/sns/core/data/model/DocumentType;Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "imageId", "", "(Ljava/lang/String;ILkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/model/g$d;", "c", "(Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "fields", "", "unsetFields", "Lcom/sumsub/sns/core/data/model/g$a;", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/List;Lkotlin/coroutines/d;)Ljava/lang/Object;", "email", "phone", "Lcom/sumsub/sns/core/data/model/remote/e;", "customFields", "Lcom/sumsub/sns/core/data/model/g;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/source/applicant/remote/u;", "requestCode", "Lcom/sumsub/sns/core/data/source/applicant/remote/v;", "(Ljava/lang/String;Lcom/sumsub/sns/core/data/source/applicant/remote/u;Lkotlin/coroutines/d;)Ljava/lang/Object;", "verificationId", "code", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "questionnaireId", "Lcom/sumsub/sns/core/data/source/applicant/remote/r;", "e", "Lcom/sumsub/sns/core/data/source/applicant/remote/t;", "questionnarySummary", "(Lcom/sumsub/sns/core/data/source/applicant/remote/t;Lkotlin/coroutines/d;)Ljava/lang/Object;", "idDocType", "data", "Lcom/sumsub/sns/core/data/source/applicant/remote/e;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "(Ljava/lang/String;[BLkotlin/coroutines/d;)Ljava/lang/Object;", "f", "Lcom/sumsub/sns/core/data/source/applicant/remote/b;", "Lcom/sumsub/sns/core/data/source/applicant/remote/y;", "(Ljava/lang/String;Lcom/sumsub/sns/core/data/source/applicant/remote/b;Lkotlin/coroutines/d;)Ljava/lang/Object;", "confirmationId", "Lcom/sumsub/sns/core/data/source/applicant/remote/a;", "(Ljava/lang/String;Ljava/lang/String;Lcom/sumsub/sns/core/data/source/applicant/remote/a;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/source/applicant/remote/x;", "b", "Lcom/sumsub/sns/core/data/source/applicant/a;", "Lcom/sumsub/sns/core/data/source/applicant/a;", "remote", "<init>", "(Lcom/sumsub/sns/core/data/source/applicant/a;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class c implements b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final a f34146a;

    public c(@NotNull a aVar) {
        this.f34146a = aVar;
    }

    public Object a(@NotNull String str, @NotNull String str2, @NotNull File file, String str3, IdentitySide identitySide, @NotNull Map<String, String> map, DocumentType documentType, @NotNull d<? super k> dVar) {
        return this.f34146a.a(str, str2, file, str3, identitySide, map, documentType, dVar);
    }

    public Object b(@NotNull String str, @NotNull d<? super x> dVar) {
        return this.f34146a.b(str, dVar);
    }

    public Object c(@NotNull String str, @NotNull d<? super g.d> dVar) {
        return this.f34146a.c(str, dVar);
    }

    public Object e(@NotNull String str, @NotNull d<? super r> dVar) {
        return this.f34146a.e(str, dVar);
    }

    public Object f(@NotNull String str, @NotNull d<? super Map<String, ? extends Object>> dVar) {
        return this.f34146a.f(str, dVar);
    }

    public Object a(@NotNull String str, int i10, @NotNull d<? super Unit> dVar) {
        Object a10 = this.f34146a.a(str, i10, dVar);
        return a10 == d.f() ? a10 : Unit.f39065a;
    }

    public Object a(@NotNull String str, @NotNull Map<String, ? extends Object> map, List<String> list, @NotNull d<? super g.a> dVar) {
        return this.f34146a.a(str, map, list, dVar);
    }

    public Object a(@NotNull String str, String str2, String str3, @NotNull List<e> list, List<String> list2, @NotNull d<? super g> dVar) {
        return this.f34146a.a(str, str2, str3, list, list2, dVar);
    }

    public Object a(@NotNull String str, @NotNull u uVar, @NotNull d<? super v> dVar) {
        return this.f34146a.a(str, uVar, dVar);
    }

    public Object a(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull d<? super v> dVar) {
        return this.f34146a.a(str, str2, str3, dVar);
    }

    public Object a(@NotNull t tVar, @NotNull d<? super r> dVar) {
        return this.f34146a.a(tVar, dVar);
    }

    public Object a(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull List<String> list, @NotNull d<? super com.sumsub.sns.core.data.source.applicant.remote.e> dVar) {
        return this.f34146a.a(str, str2, str3, str4, list, dVar);
    }

    public Object a(@NotNull String str, @NotNull byte[] bArr, @NotNull d<? super Map<String, ? extends Object>> dVar) {
        return this.f34146a.a(str, bArr, dVar);
    }

    public Object a(@NotNull String str, @NotNull b bVar, @NotNull d<? super y> dVar) {
        return this.f34146a.a(str, bVar, dVar);
    }

    public Object a(@NotNull String str, @NotNull String str2, @NotNull a aVar, @NotNull d<? super y> dVar) {
        return this.f34146a.a(str, str2, aVar, dVar);
    }
}
