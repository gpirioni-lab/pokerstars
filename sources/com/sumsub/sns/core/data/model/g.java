package com.sumsub.sns.core.data.model;

import com.sumsub.sns.core.data.model.h;
import com.sumsub.sns.core.data.source.applicant.remote.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\b\b\u0018\u00002\u00020\u0001:\u0004\u0005\b\u0016\u0019B¯\u0001\u0012\u0006\u0010\u0014\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010$\u001a\u00020\u001f\u0012\b\u0010'\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010(\u0012\u0006\u00104\u001a\u00020.\u0012\b\u00107\u001a\u0004\u0018\u00010\t\u0012\b\u0010=\u001a\u0004\u0018\u000108\u0012\b\u0010@\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010F\u001a\n\u0012\u0004\u0012\u00020A\u0018\u00010\u0006\u0012\b\u0010I\u001a\u0004\u0018\u00010\t\u0012\b\u0010L\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010Q\u001a\n\u0012\u0004\u0012\u00020N\u0018\u00010M¢\u0006\u0004\ba\u0010bJ\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u0002ø\u0001\u0000J\u000e\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tJ\t\u0010\f\u001a\u00020\tHÖ\u0001J\t\u0010\u000e\u001a\u00020\rHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0014\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0011\u001a\u0004\b\u001a\u0010\u0013R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0011\u001a\u0004\b\u001d\u0010\u0013R\u0017\u0010$\u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010'\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b%\u0010\u0011\u001a\u0004\b&\u0010\u0013R\u0019\u0010-\u001a\u0004\u0018\u00010(8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\"\u00104\u001a\u00020.8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b\u0005\u00103R\u0019\u00107\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b5\u0010\u0011\u001a\u0004\b6\u0010\u0013R\u0019\u0010=\u001a\u0004\u0018\u0001088\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0019\u0010@\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b>\u0010\u0011\u001a\u0004\b?\u0010\u0013R\u001f\u0010F\u001a\n\u0012\u0004\u0012\u00020A\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u0019\u0010I\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\bG\u0010\u0011\u001a\u0004\bH\u0010\u0013R\u0019\u0010L\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\bJ\u0010\u0011\u001a\u0004\bK\u0010\u0013R\u001f\u0010Q\u001a\n\u0012\u0004\u0012\u00020N\u0018\u00010M8\u0006¢\u0006\f\n\u0004\bO\u0010C\u001a\u0004\bP\u0010ER\u0013\u0010S\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\bR\u0010\u0013R\u0011\u0010W\u001a\u00020T8F¢\u0006\u0006\u001a\u0004\bU\u0010VR\u0011\u0010Z\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\bX\u0010YR\u0011\u0010\\\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b[\u0010YR\u0011\u0010^\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b]\u0010YR\u0011\u0010`\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b_\u0010Y\u0002\u0004\n\u0002\b\u0019¨\u0006c"}, d2 = {"Lcom/sumsub/sns/core/data/model/g;", "", "Lcom/sumsub/sns/core/data/model/DocumentType;", "type", "Lcom/sumsub/sns/core/data/model/g$c$a;", "a", "", "Lcom/sumsub/sns/core/data/model/p;", "b", "", "doctype", "", "toString", "", "hashCode", "other", "equals", "Ljava/lang/String;", "z", "()Ljava/lang/String;", "id", "J", "c", "r", "clientId", "d", "t", "createdAt", "e", "B", "inspectionId", "Lcom/sumsub/sns/core/data/model/g$c;", "f", "Lcom/sumsub/sns/core/data/model/g$c;", "G", "()Lcom/sumsub/sns/core/data/model/g$c;", "requiredIdDocs", "g", "x", "externalUserId", "Lcom/sumsub/sns/core/data/model/b;", "h", "Lcom/sumsub/sns/core/data/model/b;", "q", "()Lcom/sumsub/sns/core/data/model/b;", "agreement", "Lcom/sumsub/sns/core/data/model/g$d;", "i", "Lcom/sumsub/sns/core/data/model/g$d;", "H", "()Lcom/sumsub/sns/core/data/model/g$d;", "(Lcom/sumsub/sns/core/data/model/g$d;)V", "review", "j", "w", "env", "Lcom/sumsub/sns/core/data/model/g$a;", "k", "Lcom/sumsub/sns/core/data/model/g$a;", "A", "()Lcom/sumsub/sns/core/data/model/g$a;", "info", "l", "C", "lang", "Lcom/sumsub/sns/core/data/model/g$b;", "m", "Ljava/util/List;", "D", "()Ljava/util/List;", "metadata", "n", "v", "email", "o", "E", "phone", "", "Lcom/sumsub/sns/core/data/source/applicant/remote/p;", "p", "F", "questionnaires", "s", "country", "Lcom/sumsub/sns/core/data/model/ReviewStatusType;", "I", "()Lcom/sumsub/sns/core/data/model/ReviewStatusType;", "status", "K", "()Z", "isApproved", "M", "isTemporarilyDeclined", "L", "isFinallyRejected", "y", "hasVideoIdentOnly", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/sumsub/sns/core/data/model/g$c;Ljava/lang/String;Lcom/sumsub/sns/core/data/model/b;Lcom/sumsub/sns/core/data/model/g$d;Ljava/lang/String;Lcom/sumsub/sns/core/data/model/g$a;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class g {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f33775a;

    /* renamed from: b  reason: collision with root package name */
    private final String f33776b;

    /* renamed from: c  reason: collision with root package name */
    private final String f33777c;

    /* renamed from: d  reason: collision with root package name */
    private final String f33778d;

    /* renamed from: e  reason: collision with root package name */
    private final String f33779e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final c f33780f;

    /* renamed from: g  reason: collision with root package name */
    private final String f33781g;

    /* renamed from: h  reason: collision with root package name */
    private final b f33782h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private d f33783i;

    /* renamed from: j  reason: collision with root package name */
    private final String f33784j;

    /* renamed from: k  reason: collision with root package name */
    private final a f33785k;

    /* renamed from: l  reason: collision with root package name */
    private final String f33786l;

    /* renamed from: m  reason: collision with root package name */
    private final List<b> f33787m;

    /* renamed from: n  reason: collision with root package name */
    private final String f33788n;

    /* renamed from: o  reason: collision with root package name */
    private final String f33789o;

    /* renamed from: p  reason: collision with root package name */
    private final List<p> f33790p;

    @Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b$\n\u0002\u0010 \n\u0002\u0010$\n\u0002\b\u000b\b\b\u0018\u00002\u00020\u0001B\u0001\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010%\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010(\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010+\u001a\u0004\u0018\u00010\u0002\u0012\u001a\u00102\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020-\u0018\u00010,\u0012\b\u00105\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b6\u00107J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\fR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\n\u001a\u0004\b\u0012\u0010\fR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0015\u0010\fR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\n\u001a\u0004\b\u0018\u0010\fR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\n\u001a\u0004\b\u001b\u0010\fR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\n\u001a\u0004\b\u001e\u0010\fR\u0019\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\n\u001a\u0004\b!\u0010\fR\u0019\u0010%\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\n\u001a\u0004\b$\u0010\fR\u0019\u0010(\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\n\u001a\u0004\b'\u0010\fR\u0019\u0010+\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\n\u001a\u0004\b*\u0010\fR+\u00102\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020-\u0018\u00010,8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0019\u00105\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b3\u0010\n\u001a\u0004\b4\u0010\f¨\u00068"}, d2 = {"Lcom/sumsub/sns/core/data/model/g$a;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "o", "()Ljava/lang/String;", "country", "b", "r", "firstName", "c", "t", "lastName", "d", "v", "middleName", "e", "u", "legalName", "f", "s", "gender", "g", "q", "dob", "h", "x", "placeOfBirth", "i", "p", "countryOfBirth", "j", "y", "stateOfBirth", "k", "w", "nationality", "", "", "l", "Ljava/util/List;", "n", "()Ljava/util/List;", "addresses", "m", "z", "tin", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final String f33791a;

        /* renamed from: b  reason: collision with root package name */
        private final String f33792b;

        /* renamed from: c  reason: collision with root package name */
        private final String f33793c;

        /* renamed from: d  reason: collision with root package name */
        private final String f33794d;

        /* renamed from: e  reason: collision with root package name */
        private final String f33795e;

        /* renamed from: f  reason: collision with root package name */
        private final String f33796f;

        /* renamed from: g  reason: collision with root package name */
        private final String f33797g;

        /* renamed from: h  reason: collision with root package name */
        private final String f33798h;

        /* renamed from: i  reason: collision with root package name */
        private final String f33799i;

        /* renamed from: j  reason: collision with root package name */
        private final String f33800j;

        /* renamed from: k  reason: collision with root package name */
        private final String f33801k;

        /* renamed from: l  reason: collision with root package name */
        private final List<Map<String, String>> f33802l;

        /* renamed from: m  reason: collision with root package name */
        private final String f33803m;

        public a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, List<? extends Map<String, String>> list, String str12) {
            this.f33791a = str;
            this.f33792b = str2;
            this.f33793c = str3;
            this.f33794d = str4;
            this.f33795e = str5;
            this.f33796f = str6;
            this.f33797g = str7;
            this.f33798h = str8;
            this.f33799i = str9;
            this.f33800j = str10;
            this.f33801k = str11;
            this.f33802l = list;
            this.f33803m = str12;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.a(this.f33791a, aVar.f33791a) && Intrinsics.a(this.f33792b, aVar.f33792b) && Intrinsics.a(this.f33793c, aVar.f33793c) && Intrinsics.a(this.f33794d, aVar.f33794d) && Intrinsics.a(this.f33795e, aVar.f33795e) && Intrinsics.a(this.f33796f, aVar.f33796f) && Intrinsics.a(this.f33797g, aVar.f33797g) && Intrinsics.a(this.f33798h, aVar.f33798h) && Intrinsics.a(this.f33799i, aVar.f33799i) && Intrinsics.a(this.f33800j, aVar.f33800j) && Intrinsics.a(this.f33801k, aVar.f33801k) && Intrinsics.a(this.f33802l, aVar.f33802l) && Intrinsics.a(this.f33803m, aVar.f33803m);
        }

        public int hashCode() {
            String str = this.f33791a;
            int i10 = 0;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f33792b;
            int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f33793c;
            int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f33794d;
            int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.f33795e;
            int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.f33796f;
            int hashCode6 = (hashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.f33797g;
            int hashCode7 = (hashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.f33798h;
            int hashCode8 = (hashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.f33799i;
            int hashCode9 = (hashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
            String str10 = this.f33800j;
            int hashCode10 = (hashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
            String str11 = this.f33801k;
            int hashCode11 = (hashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
            List<Map<String, String>> list = this.f33802l;
            int hashCode12 = (hashCode11 + (list == null ? 0 : list.hashCode())) * 31;
            String str12 = this.f33803m;
            if (str12 != null) {
                i10 = str12.hashCode();
            }
            return hashCode12 + i10;
        }

        public final List<Map<String, String>> n() {
            return this.f33802l;
        }

        public final String o() {
            return this.f33791a;
        }

        public final String p() {
            return this.f33799i;
        }

        public final String q() {
            return this.f33797g;
        }

        public final String r() {
            return this.f33792b;
        }

        public final String s() {
            return this.f33796f;
        }

        public final String t() {
            return this.f33793c;
        }

        @NotNull
        public String toString() {
            return "Info(country=" + this.f33791a + ", firstName=" + this.f33792b + ", lastName=" + this.f33793c + ", middleName=" + this.f33794d + ", legalName=" + this.f33795e + ", gender=" + this.f33796f + ", dob=" + this.f33797g + ", placeOfBirth=" + this.f33798h + ", countryOfBirth=" + this.f33799i + ", stateOfBirth=" + this.f33800j + ", nationality=" + this.f33801k + ", addresses=" + this.f33802l + ", tin=" + this.f33803m + ')';
        }

        public final String u() {
            return this.f33795e;
        }

        public final String v() {
            return this.f33794d;
        }

        public final String w() {
            return this.f33801k;
        }

        public final String x() {
            return this.f33798h;
        }

        public final String y() {
            return this.f33800j;
        }

        public final String z() {
            return this.f33803m;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/sumsub/sns/core/data/model/g$b;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "key", "b", "d", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final String f33804a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final String f33805b;

        public b(@NotNull String str, @NotNull String str2) {
            this.f33804a = str;
            this.f33805b = str2;
        }

        @NotNull
        public final String c() {
            return this.f33804a;
        }

        @NotNull
        public final String d() {
            return this.f33805b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.a(this.f33804a, bVar.f33804a) && Intrinsics.a(this.f33805b, bVar.f33805b);
        }

        public int hashCode() {
            return (this.f33804a.hashCode() * 31) + this.f33805b.hashCode();
        }

        @NotNull
        public String toString() {
            return "MetaValue(key=" + this.f33804a + ", value=" + this.f33805b + ')';
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0019\b\b\u0018\u00002\u00020\u0001:\u0001\u000bBg\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t\u0012\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t¢\u0006\u0004\b!\u0010\"J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0014\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001f\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\f\u001a\u0004\b\u0016\u0010\u000eR\u001f\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\f\u001a\u0004\b\u0019\u0010\u000eR\u001f\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\f\u001a\u0004\b\u001c\u0010\u000eR\u001f\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\f\u001a\u0004\b\u001f\u0010\u000e¨\u0006#"}, d2 = {"Lcom/sumsub/sns/core/data/model/g$c;", "", "", "toString", "", "hashCode", "other", "", "equals", "", "Lcom/sumsub/sns/core/data/model/g$c$a;", "a", "Ljava/util/List;", "g", "()Ljava/util/List;", "docSets", "b", "Z", "k", "()Z", "videoIdent", "c", "l", "videoIdentUploadTypes", "d", "j", "stepsOutsideVideoId", "e", "i", "includedCountries", "f", "h", "excludedCountries", "<init>", "(Ljava/util/List;ZLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class c {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final List<a> f33806a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f33807b;

        /* renamed from: c  reason: collision with root package name */
        private final List<String> f33808c;

        /* renamed from: d  reason: collision with root package name */
        private final List<String> f33809d;

        /* renamed from: e  reason: collision with root package name */
        private final List<String> f33810e;

        /* renamed from: f  reason: collision with root package name */
        private final List<String> f33811f;

        @Metadata(bv = {}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\b\b\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u000f\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u000f\u0012\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\u000f\u0012\b\u0010(\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010+\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010.\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b6\u00107J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u000f8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001f\u0010!\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0011\u001a\u0004\b \u0010\u0013R\u001f\u0010%\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b#\u0010\u0011\u001a\u0004\b$\u0010\u0013R\u0019\u0010(\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001a\u001a\u0004\b'\u0010\u001cR\u0019\u0010+\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\u001a\u001a\u0004\b*\u0010\u001cR\u0019\u0010.\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u0010\u001a\u001a\u0004\b-\u0010\u001cR\u0011\u00101\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b/\u00100R\u0011\u00103\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b2\u00100R\u0011\u00105\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b4\u00100¨\u00068"}, d2 = {"Lcom/sumsub/sns/core/data/model/g$c$a;", "", "", "toString", "", "hashCode", "other", "", "equals", "Lcom/sumsub/sns/core/data/model/DocumentType;", "a", "Lcom/sumsub/sns/core/data/model/DocumentType;", "m", "()Lcom/sumsub/sns/core/data/model/DocumentType;", "idDocSetType", "", "b", "Ljava/util/List;", "q", "()Ljava/util/List;", "types", "Lcom/sumsub/sns/core/data/model/IdentitySide;", "c", "p", "sides", "d", "Ljava/lang/String;", "r", "()Ljava/lang/String;", "videoRequired", "Lcom/sumsub/sns/core/data/model/h$d;", "e", "l", "fields", "Lcom/sumsub/sns/core/data/model/h$c;", "f", "k", "customField", "g", "o", "questionnaireId", "h", "n", "questionnaireDefId", "i", "j", "captureMode", "u", "()Z", "isSelfieWithDocument", "t", "isSelfiePhoto", "s", "isGeoEnabled", "<init>", "(Lcom/sumsub/sns/core/data/model/DocumentType;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        public static final class a {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            private final DocumentType f33812a;
            @NotNull

            /* renamed from: b  reason: collision with root package name */
            private final List<String> f33813b;
            @NotNull

            /* renamed from: c  reason: collision with root package name */
            private final List<IdentitySide> f33814c;

            /* renamed from: d  reason: collision with root package name */
            private final String f33815d;

            /* renamed from: e  reason: collision with root package name */
            private final List<h.d> f33816e;

            /* renamed from: f  reason: collision with root package name */
            private final List<h.c> f33817f;

            /* renamed from: g  reason: collision with root package name */
            private final String f33818g;

            /* renamed from: h  reason: collision with root package name */
            private final String f33819h;

            /* renamed from: i  reason: collision with root package name */
            private final String f33820i;

            public a(@NotNull DocumentType documentType, @NotNull List<String> list, @NotNull List<? extends IdentitySide> list2, String str, List<h.d> list3, List<h.c> list4, String str2, String str3, String str4) {
                this.f33812a = documentType;
                this.f33813b = list;
                this.f33814c = list2;
                this.f33815d = str;
                this.f33816e = list3;
                this.f33817f = list4;
                this.f33818g = str2;
                this.f33819h = str3;
                this.f33820i = str4;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return Intrinsics.a(this.f33812a, aVar.f33812a) && Intrinsics.a(this.f33813b, aVar.f33813b) && Intrinsics.a(this.f33814c, aVar.f33814c) && Intrinsics.a(this.f33815d, aVar.f33815d) && Intrinsics.a(this.f33816e, aVar.f33816e) && Intrinsics.a(this.f33817f, aVar.f33817f) && Intrinsics.a(this.f33818g, aVar.f33818g) && Intrinsics.a(this.f33819h, aVar.f33819h) && Intrinsics.a(this.f33820i, aVar.f33820i);
            }

            public int hashCode() {
                int hashCode = ((((this.f33812a.hashCode() * 31) + this.f33813b.hashCode()) * 31) + this.f33814c.hashCode()) * 31;
                String str = this.f33815d;
                int i10 = 0;
                int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
                List<h.d> list = this.f33816e;
                int hashCode3 = (hashCode2 + (list == null ? 0 : list.hashCode())) * 31;
                List<h.c> list2 = this.f33817f;
                int hashCode4 = (hashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
                String str2 = this.f33818g;
                int hashCode5 = (hashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.f33819h;
                int hashCode6 = (hashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.f33820i;
                if (str4 != null) {
                    i10 = str4.hashCode();
                }
                return hashCode6 + i10;
            }

            public final List<h.c> k() {
                return this.f33817f;
            }

            public final List<h.d> l() {
                return this.f33816e;
            }

            @NotNull
            public final DocumentType m() {
                return this.f33812a;
            }

            public final String n() {
                return this.f33819h;
            }

            public final String o() {
                return this.f33818g;
            }

            @NotNull
            public final List<String> q() {
                return this.f33813b;
            }

            public final String r() {
                return this.f33815d;
            }

            public final boolean s() {
                String str = this.f33820i;
                return Intrinsics.a(str != null ? str.toLowerCase(Locale.ROOT) : null, "manualandauto");
            }

            public final boolean t() {
                return this.f33812a.k() && Intrinsics.a(this.f33815d, VideoRequiredType.PhotoRequired.getValue());
            }

            @NotNull
            public String toString() {
                return "DocSetsItem(idDocSetType=" + this.f33812a + ", types=" + this.f33813b + ", sides=" + this.f33814c + ", videoRequired=" + this.f33815d + ", fields=" + this.f33816e + ", customField=" + this.f33817f + ", questionnaireId=" + this.f33818g + ", questionnaireDefId=" + this.f33819h + ", captureMode=" + this.f33820i + ')';
            }

            public final boolean u() {
                return this.f33812a.k() && Intrinsics.a(this.f33815d, VideoRequiredType.Disabled.getValue());
            }
        }

        public c(@NotNull List<a> list, boolean z10, List<String> list2, List<String> list3, List<String> list4, List<String> list5) {
            this.f33806a = list;
            this.f33807b = z10;
            this.f33808c = list2;
            this.f33809d = list3;
            this.f33810e = list4;
            this.f33811f = list5;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.a(this.f33806a, cVar.f33806a) && this.f33807b == cVar.f33807b && Intrinsics.a(this.f33808c, cVar.f33808c) && Intrinsics.a(this.f33809d, cVar.f33809d) && Intrinsics.a(this.f33810e, cVar.f33810e) && Intrinsics.a(this.f33811f, cVar.f33811f);
        }

        @NotNull
        public final List<a> g() {
            return this.f33806a;
        }

        public final List<String> h() {
            return this.f33811f;
        }

        public int hashCode() {
            int hashCode = this.f33806a.hashCode() * 31;
            boolean z10 = this.f33807b;
            if (z10) {
                z10 = true;
            }
            int i10 = (hashCode + (z10 ? 1 : 0)) * 31;
            List<String> list = this.f33808c;
            int i11 = 0;
            int hashCode2 = (i10 + (list == null ? 0 : list.hashCode())) * 31;
            List<String> list2 = this.f33809d;
            int hashCode3 = (hashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
            List<String> list3 = this.f33810e;
            int hashCode4 = (hashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
            List<String> list4 = this.f33811f;
            if (list4 != null) {
                i11 = list4.hashCode();
            }
            return hashCode4 + i11;
        }

        public final List<String> i() {
            return this.f33810e;
        }

        public final List<String> j() {
            return this.f33809d;
        }

        public final boolean k() {
            return this.f33807b;
        }

        @NotNull
        public String toString() {
            return "RequiredIdDocs(docSets=" + this.f33806a + ", videoIdent=" + this.f33807b + ", videoIdentUploadTypes=" + this.f33808c + ", stepsOutsideVideoId=" + this.f33809d + ", includedCountries=" + this.f33810e + ", excludedCountries=" + this.f33811f + ')';
        }
    }

    @Metadata(bv = {}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000e\b\b\u0018\u00002\u00020\u0001:\u0001\tBU\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0013\u001a\u00020\u000e\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010!\u001a\u0004\u0018\u00010\u001c\u0012\b\u0010'\u001a\u0004\u0018\u00010\"\u0012\b\u0010*\u001a\u0004\u0018\u00010\"\u0012\b\u0010-\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b.\u0010/J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0013\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0015\u0010\fR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010!\u001a\u0004\u0018\u00010\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010'\u001a\u0004\u0018\u00010\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010*\u001a\u0004\u0018\u00010\"8\u0006¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b)\u0010&R\u0019\u0010-\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b+\u0010\u0018\u001a\u0004\b,\u0010\u001a¨\u00060"}, d2 = {"Lcom/sumsub/sns/core/data/model/g$d;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/Integer;", "m", "()Ljava/lang/Integer;", "notificationFailureCnt", "Lcom/sumsub/sns/core/data/model/ReviewStatusType;", "b", "Lcom/sumsub/sns/core/data/model/ReviewStatusType;", "p", "()Lcom/sumsub/sns/core/data/model/ReviewStatusType;", "status", "c", "n", "priority", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "createDate", "Lcom/sumsub/sns/core/data/model/g$d$a;", "e", "Lcom/sumsub/sns/core/data/model/g$d$a;", "o", "()Lcom/sumsub/sns/core/data/model/g$d$a;", "result", "", "f", "Ljava/lang/Long;", "k", "()Ljava/lang/Long;", "elapsedSinceQueuedMs", "g", "j", "elapsedSincePendingMs", "h", "l", "levelName", "<init>", "(Ljava/lang/Integer;Lcom/sumsub/sns/core/data/model/ReviewStatusType;Ljava/lang/Integer;Ljava/lang/String;Lcom/sumsub/sns/core/data/model/g$d$a;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        private final Integer f33821a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final ReviewStatusType f33822b;

        /* renamed from: c  reason: collision with root package name */
        private final Integer f33823c;

        /* renamed from: d  reason: collision with root package name */
        private final String f33824d;

        /* renamed from: e  reason: collision with root package name */
        private final a f33825e;

        /* renamed from: f  reason: collision with root package name */
        private final Long f33826f;

        /* renamed from: g  reason: collision with root package name */
        private final Long f33827g;

        /* renamed from: h  reason: collision with root package name */
        private final String f33828h;

        @Metadata(bv = {}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0011\u0012\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017\u0012\u0006\u0010\"\u001a\u00020\u001d¢\u0006\u0004\b#\u0010$J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\fR\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\"\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006%"}, d2 = {"Lcom/sumsub/sns/core/data/model/g$d$a;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "moderationComment", "b", "f", "clientComment", "Lcom/sumsub/sns/core/data/model/ReviewAnswerType;", "c", "Lcom/sumsub/sns/core/data/model/ReviewAnswerType;", "i", "()Lcom/sumsub/sns/core/data/model/ReviewAnswerType;", "reviewAnswer", "", "d", "Ljava/util/List;", "h", "()Ljava/util/List;", "rejectLabels", "Lcom/sumsub/sns/core/data/model/ReviewRejectType;", "e", "Lcom/sumsub/sns/core/data/model/ReviewRejectType;", "j", "()Lcom/sumsub/sns/core/data/model/ReviewRejectType;", "reviewRejectType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/sumsub/sns/core/data/model/ReviewAnswerType;Ljava/util/List;Lcom/sumsub/sns/core/data/model/ReviewRejectType;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            private final String f33829a;

            /* renamed from: b  reason: collision with root package name */
            private final String f33830b;
            @NotNull

            /* renamed from: c  reason: collision with root package name */
            private final ReviewAnswerType f33831c;
            @NotNull

            /* renamed from: d  reason: collision with root package name */
            private final List<String> f33832d;
            @NotNull

            /* renamed from: e  reason: collision with root package name */
            private final ReviewRejectType f33833e;

            public a(String str, String str2, @NotNull ReviewAnswerType reviewAnswerType, @NotNull List<String> list, @NotNull ReviewRejectType reviewRejectType) {
                this.f33829a = str;
                this.f33830b = str2;
                this.f33831c = reviewAnswerType;
                this.f33832d = list;
                this.f33833e = reviewRejectType;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return Intrinsics.a(this.f33829a, aVar.f33829a) && Intrinsics.a(this.f33830b, aVar.f33830b) && this.f33831c == aVar.f33831c && Intrinsics.a(this.f33832d, aVar.f33832d) && this.f33833e == aVar.f33833e;
            }

            public final String g() {
                return this.f33829a;
            }

            public int hashCode() {
                String str = this.f33829a;
                int i10 = 0;
                int hashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.f33830b;
                if (str2 != null) {
                    i10 = str2.hashCode();
                }
                return ((((((hashCode + i10) * 31) + this.f33831c.hashCode()) * 31) + this.f33832d.hashCode()) * 31) + this.f33833e.hashCode();
            }

            @NotNull
            public final ReviewAnswerType i() {
                return this.f33831c;
            }

            @NotNull
            public final ReviewRejectType j() {
                return this.f33833e;
            }

            @NotNull
            public String toString() {
                return "Result(moderationComment=" + this.f33829a + ", clientComment=" + this.f33830b + ", reviewAnswer=" + this.f33831c + ", rejectLabels=" + this.f33832d + ", reviewRejectType=" + this.f33833e + ')';
            }
        }

        public d(Integer num, @NotNull ReviewStatusType reviewStatusType, Integer num2, String str, a aVar, Long l10, Long l11, String str2) {
            this.f33821a = num;
            this.f33822b = reviewStatusType;
            this.f33823c = num2;
            this.f33824d = str;
            this.f33825e = aVar;
            this.f33826f = l10;
            this.f33827g = l11;
            this.f33828h = str2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Intrinsics.a(this.f33821a, dVar.f33821a) && this.f33822b == dVar.f33822b && Intrinsics.a(this.f33823c, dVar.f33823c) && Intrinsics.a(this.f33824d, dVar.f33824d) && Intrinsics.a(this.f33825e, dVar.f33825e) && Intrinsics.a(this.f33826f, dVar.f33826f) && Intrinsics.a(this.f33827g, dVar.f33827g) && Intrinsics.a(this.f33828h, dVar.f33828h);
        }

        public int hashCode() {
            Integer num = this.f33821a;
            int i10 = 0;
            int hashCode = (((num == null ? 0 : num.hashCode()) * 31) + this.f33822b.hashCode()) * 31;
            Integer num2 = this.f33823c;
            int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
            String str = this.f33824d;
            int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            a aVar = this.f33825e;
            int hashCode4 = (hashCode3 + (aVar == null ? 0 : aVar.hashCode())) * 31;
            Long l10 = this.f33826f;
            int hashCode5 = (hashCode4 + (l10 == null ? 0 : l10.hashCode())) * 31;
            Long l11 = this.f33827g;
            int hashCode6 = (hashCode5 + (l11 == null ? 0 : l11.hashCode())) * 31;
            String str2 = this.f33828h;
            if (str2 != null) {
                i10 = str2.hashCode();
            }
            return hashCode6 + i10;
        }

        public final String l() {
            return this.f33828h;
        }

        public final a o() {
            return this.f33825e;
        }

        @NotNull
        public final ReviewStatusType p() {
            return this.f33822b;
        }

        @NotNull
        public String toString() {
            return "Review(notificationFailureCnt=" + this.f33821a + ", status=" + this.f33822b + ", priority=" + this.f33823c + ", createDate=" + this.f33824d + ", result=" + this.f33825e + ", elapsedSinceQueuedMs=" + this.f33826f + ", elapsedSincePendingMs=" + this.f33827g + ", levelName=" + this.f33828h + ')';
        }
    }

    public g(@NotNull String str, String str2, String str3, String str4, String str5, @NotNull c cVar, String str6, b bVar, @NotNull d dVar, String str7, a aVar, String str8, List<b> list, String str9, String str10, List<p> list2) {
        this.f33775a = str;
        this.f33776b = str2;
        this.f33777c = str3;
        this.f33778d = str4;
        this.f33779e = str5;
        this.f33780f = cVar;
        this.f33781g = str6;
        this.f33782h = bVar;
        this.f33783i = dVar;
        this.f33784j = str7;
        this.f33785k = aVar;
        this.f33786l = str8;
        this.f33787m = list;
        this.f33788n = str9;
        this.f33789o = str10;
        this.f33790p = list2;
    }

    public final a A() {
        return this.f33785k;
    }

    public final String C() {
        return this.f33786l;
    }

    public final List<b> D() {
        return this.f33787m;
    }

    public final String E() {
        return this.f33789o;
    }

    public final List<p> F() {
        return this.f33790p;
    }

    @NotNull
    public final c G() {
        return this.f33780f;
    }

    @NotNull
    public final d H() {
        return this.f33783i;
    }

    @NotNull
    public final ReviewStatusType I() {
        return this.f33783i.p();
    }

    public final boolean K() {
        d.a o10 = this.f33783i.o();
        return (o10 != null ? o10.i() : null) == ReviewAnswerType.Green;
    }

    public final boolean L() {
        ReviewAnswerType reviewAnswerType;
        ReviewRejectType reviewRejectType;
        d.a o10 = this.f33783i.o();
        ReviewRejectType reviewRejectType2 = null;
        if (o10 != null) {
            reviewAnswerType = o10.i();
        } else {
            reviewAnswerType = null;
        }
        if (reviewAnswerType == ReviewAnswerType.Red && this.f33783i.p() == ReviewStatusType.Completed) {
            d.a o11 = this.f33783i.o();
            if (o11 != null) {
                reviewRejectType = o11.j();
            } else {
                reviewRejectType = null;
            }
            if (reviewRejectType != ReviewRejectType.Final) {
                d.a o12 = this.f33783i.o();
                if (o12 != null) {
                    reviewRejectType2 = o12.j();
                }
                if (reviewRejectType2 == ReviewRejectType.External) {
                    return true;
                }
            }
            return true;
        }
        return false;
    }

    public final boolean M() {
        d.a o10 = this.f33783i.o();
        ReviewRejectType reviewRejectType = null;
        if ((o10 != null ? o10.i() : null) == ReviewAnswerType.Red && this.f33783i.p() == ReviewStatusType.Completed) {
            d.a o11 = this.f33783i.o();
            if (o11 != null) {
                reviewRejectType = o11.j();
            }
            if (reviewRejectType == ReviewRejectType.Retry) {
                return true;
            }
        }
        return false;
    }

    public final void a(@NotNull d dVar) {
        this.f33783i = dVar;
    }

    @NotNull
    public final List<p> b(@NotNull DocumentType documentType) {
        List<String> q10;
        c.a a10 = a(documentType);
        if (a10 == null || (q10 = a10.q()) == null) {
            return r.j();
        }
        ArrayList arrayList = new ArrayList(s.u(q10, 10));
        for (String b10 : q10) {
            arrayList.add(p.a(p.b(b10)));
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.a(this.f33775a, gVar.f33775a) && Intrinsics.a(this.f33776b, gVar.f33776b) && Intrinsics.a(this.f33777c, gVar.f33777c) && Intrinsics.a(this.f33778d, gVar.f33778d) && Intrinsics.a(this.f33779e, gVar.f33779e) && Intrinsics.a(this.f33780f, gVar.f33780f) && Intrinsics.a(this.f33781g, gVar.f33781g) && Intrinsics.a(this.f33782h, gVar.f33782h) && Intrinsics.a(this.f33783i, gVar.f33783i) && Intrinsics.a(this.f33784j, gVar.f33784j) && Intrinsics.a(this.f33785k, gVar.f33785k) && Intrinsics.a(this.f33786l, gVar.f33786l) && Intrinsics.a(this.f33787m, gVar.f33787m) && Intrinsics.a(this.f33788n, gVar.f33788n) && Intrinsics.a(this.f33789o, gVar.f33789o) && Intrinsics.a(this.f33790p, gVar.f33790p);
    }

    public int hashCode() {
        int hashCode = this.f33775a.hashCode() * 31;
        String str = this.f33776b;
        int i10 = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f33777c;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f33778d;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f33779e;
        int hashCode5 = (((hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.f33780f.hashCode()) * 31;
        String str5 = this.f33781g;
        int hashCode6 = (hashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        b bVar = this.f33782h;
        int hashCode7 = (((hashCode6 + (bVar == null ? 0 : bVar.hashCode())) * 31) + this.f33783i.hashCode()) * 31;
        String str6 = this.f33784j;
        int hashCode8 = (hashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        a aVar = this.f33785k;
        int hashCode9 = (hashCode8 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        String str7 = this.f33786l;
        int hashCode10 = (hashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        List<b> list = this.f33787m;
        int hashCode11 = (hashCode10 + (list == null ? 0 : list.hashCode())) * 31;
        String str8 = this.f33788n;
        int hashCode12 = (hashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.f33789o;
        int hashCode13 = (hashCode12 + (str9 == null ? 0 : str9.hashCode())) * 31;
        List<p> list2 = this.f33790p;
        if (list2 != null) {
            i10 = list2.hashCode();
        }
        return hashCode13 + i10;
    }

    public final b q() {
        return this.f33782h;
    }

    public final String s() {
        a aVar = this.f33785k;
        if (aVar != null) {
            return aVar.o();
        }
        return null;
    }

    @NotNull
    public String toString() {
        return "Applicant(id=" + this.f33775a + ", type=" + this.f33776b + ", clientId=" + this.f33777c + ", createdAt=" + this.f33778d + ", inspectionId=" + this.f33779e + ", requiredIdDocs=" + this.f33780f + ", externalUserId=" + this.f33781g + ", agreement=" + this.f33782h + ", review=" + this.f33783i + ", env=" + this.f33784j + ", info=" + this.f33785k + ", lang=" + this.f33786l + ", metadata=" + this.f33787m + ", email=" + this.f33788n + ", phone=" + this.f33789o + ", questionnaires=" + this.f33790p + ')';
    }

    public final String v() {
        return this.f33788n;
    }

    public final String x() {
        return this.f33781g;
    }

    public final boolean y() {
        if (this.f33780f.k()) {
            List<String> j10 = this.f33780f.j();
            if (j10 == null || j10.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final String z() {
        return this.f33775a;
    }

    public final c.a a(@NotNull DocumentType documentType) {
        T t10;
        Iterator<T> it = this.f33780f.g().iterator();
        while (true) {
            if (!it.hasNext()) {
                t10 = null;
                break;
            }
            t10 = it.next();
            if (Intrinsics.a(((c.a) t10).m(), documentType)) {
                break;
            }
        }
        return (c.a) t10;
    }

    public final boolean a(@NotNull String str) {
        if (this.f33780f.k()) {
            List<String> j10 = this.f33780f.j();
            if (j10 == null || !j10.contains(str)) {
                return true;
            }
        }
        return false;
    }
}
