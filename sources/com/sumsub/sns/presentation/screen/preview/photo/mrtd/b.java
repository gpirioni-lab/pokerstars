package com.sumsub.sns.presentation.screen.preview.photo.mrtd;

import android.nfc.tech.IsoDep;
import androidx.lifecycle.v0;
import com.google.firebase.messaging.Constants;
import com.sumsub.sns.core.analytics.Action;
import com.sumsub.sns.core.common.r0;
import com.sumsub.sns.core.data.model.SNSException;
import com.sumsub.sns.core.data.model.n;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import com.sumsub.sns.domain.g;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlin.reflect.l;
import ln.m0;
import ln.o0;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import sk.u;
import sk.y;

@Metadata(bv = {}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0007B'\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0006\u0010\u001a\u001a\u00020\u0018\u0012\u0006\u0010$\u001a\u00020#\u0012\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J%\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0007\u001a\u00020\tH\u0014J\b\u0010\u000b\u001a\u00020\nH\u0014J\u0006\u0010\f\u001a\u00020\nJ@\u0010\u0007\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0014\u001a\u00020\u0003J\u0010\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u001b\u0010\u000f\u001a\u00020\u00038BX\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0016\u0010 \u001a\u00020\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001f\u0002\u0004\n\u0002\b\u0019¨\u0006*"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/mrtd/b;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel;", "Lcom/sumsub/sns/presentation/screen/preview/photo/mrtd/b$a$a;", "", "key", "defaultKey", "", "a", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/presentation/screen/preview/photo/mrtd/b$a$a$c;", "", "onPrepared", "c", "applicantId", "country", "idDocType", "Landroid/nfc/tech/IsoDep;", "isoDep", "seed", "mrtdDataFilesToRead", "imageId", "Lcom/sumsub/sns/core/data/model/n;", "error", "onHandleError", "Lcom/sumsub/sns/domain/g;", "Lcom/sumsub/sns/domain/g;", "readMRTDUseCase", "b", "Lcom/sumsub/sns/core/presentation/screen/base/a;", "()Ljava/lang/String;", "", "I", "attempt", "Landroidx/lifecycle/n0;", "savedStateHandle", "Lcom/sumsub/sns/core/data/source/common/a;", "commonRepository", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "dataRepository", "<init>", "(Landroidx/lifecycle/n0;Lcom/sumsub/sns/domain/g;Lcom/sumsub/sns/core/data/source/common/a;Lcom/sumsub/sns/core/data/source/dynamic/b;)V", "d", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class b extends SNSViewModel<a.C0625a> {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f35864d = new a((DefaultConstructorMarker) null);

    /* renamed from: e  reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f35865e = {n0.j(new e0(b.class, "idDocType", "getIdDocType()Ljava/lang/String;", 0))};
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final g f35866a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final com.sumsub.sns.core.presentation.screen.base.a f35867b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public int f35868c;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0016B\t\b\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\r\u0010\u0004R\u0014\u0010\u000e\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000f\u0010\u0004R\u0014\u0010\u0010\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0010\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0011\u0010\u0004R\u0014\u0010\u0012\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0012\u0010\u0004R\u0014\u0010\u0013\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0013\u0010\u0004¨\u0006\u0017"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/mrtd/b$a;", "", "", "KEY_ACTION_CANCEL", "Ljava/lang/String;", "KEY_ACTION_RETRY", "KEY_ACTION_SKIP", "KEY_DATA_FAILED", "KEY_DATA_SUBMITTED", "KEY_HEADER", "KEY_HEADER_GENERAL", "KEY_HEADER_READING", "KEY_HINT_PREPARE", "KEY_HINT_PREPARE_GENERAL", "KEY_HINT_READING", "KEY_SUBTITLE", "KEY_SUBTITLE_GENERAL", "PAYLOAD_ATTEMPT", "PAYLOAD_ERROR", "PAYLOAD_NUMBER_OF_ATTEMPTS", "<init>", "()V", "a", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {

        @Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/mrtd/b$a$a;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;", "<init>", "()V", "a", "b", "c", "d", "e", "Lcom/sumsub/sns/presentation/screen/preview/photo/mrtd/b$a$a$a;", "Lcom/sumsub/sns/presentation/screen/preview/photo/mrtd/b$a$a$b;", "Lcom/sumsub/sns/presentation/screen/preview/photo/mrtd/b$a$a$c;", "Lcom/sumsub/sns/presentation/screen/preview/photo/mrtd/b$a$a$d;", "Lcom/sumsub/sns/presentation/screen/preview/photo/mrtd/b$a$a$e;", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
        /* renamed from: com.sumsub.sns.presentation.screen.preview.photo.mrtd.b$a$a  reason: collision with other inner class name */
        public static abstract class C0625a implements SNSViewModel.SNSViewModelState {

            @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/mrtd/b$a$a$a;", "Lcom/sumsub/sns/presentation/screen/preview/photo/mrtd/b$a$a;", "", "toString", "", "hashCode", "", "other", "", "equals", "", "a", "Ljava/lang/CharSequence;", "b", "()Ljava/lang/CharSequence;", "message", "<init>", "(Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
            /* renamed from: com.sumsub.sns.presentation.screen.preview.photo.mrtd.b$a$a$a  reason: collision with other inner class name */
            public static final class C0626a extends C0625a {

                /* renamed from: a  reason: collision with root package name */
                private final CharSequence f35869a;

                public C0626a(CharSequence charSequence) {
                    super((DefaultConstructorMarker) null);
                    this.f35869a = charSequence;
                }

                public final CharSequence b() {
                    return this.f35869a;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof C0626a) && Intrinsics.a(this.f35869a, ((C0626a) obj).f35869a);
                }

                public int hashCode() {
                    CharSequence charSequence = this.f35869a;
                    if (charSequence == null) {
                        return 0;
                    }
                    return charSequence.hashCode();
                }

                @NotNull
                public String toString() {
                    return "Complete(message=" + this.f35869a + ')';
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0002\b\u000e\b\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0011\u0010\u000eR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u0014\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/mrtd/b$a$a$b;", "Lcom/sumsub/sns/presentation/screen/preview/photo/mrtd/b$a$a;", "", "toString", "", "hashCode", "", "other", "", "equals", "", "a", "Ljava/lang/CharSequence;", "d", "()Ljava/lang/CharSequence;", "message", "b", "e", "primaryButton", "c", "f", "secondaryButton", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
            /* renamed from: com.sumsub.sns.presentation.screen.preview.photo.mrtd.b$a$a$b  reason: collision with other inner class name */
            public static final class C0627b extends C0625a {

                /* renamed from: a  reason: collision with root package name */
                private final CharSequence f35870a;

                /* renamed from: b  reason: collision with root package name */
                private final CharSequence f35871b;

                /* renamed from: c  reason: collision with root package name */
                private final CharSequence f35872c;

                public C0627b(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
                    super((DefaultConstructorMarker) null);
                    this.f35870a = charSequence;
                    this.f35871b = charSequence2;
                    this.f35872c = charSequence3;
                }

                public final CharSequence d() {
                    return this.f35870a;
                }

                public final CharSequence e() {
                    return this.f35871b;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C0627b)) {
                        return false;
                    }
                    C0627b bVar = (C0627b) obj;
                    return Intrinsics.a(this.f35870a, bVar.f35870a) && Intrinsics.a(this.f35871b, bVar.f35871b) && Intrinsics.a(this.f35872c, bVar.f35872c);
                }

                public final CharSequence f() {
                    return this.f35872c;
                }

                public int hashCode() {
                    CharSequence charSequence = this.f35870a;
                    int i10 = 0;
                    int hashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
                    CharSequence charSequence2 = this.f35871b;
                    int hashCode2 = (hashCode + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
                    CharSequence charSequence3 = this.f35872c;
                    if (charSequence3 != null) {
                        i10 = charSequence3.hashCode();
                    }
                    return hashCode2 + i10;
                }

                @NotNull
                public String toString() {
                    return "Error(message=" + this.f35870a + ", primaryButton=" + this.f35871b + ", secondaryButton=" + this.f35872c + ')';
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/mrtd/b$a$a$c;", "Lcom/sumsub/sns/presentation/screen/preview/photo/mrtd/b$a$a;", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
            /* renamed from: com.sumsub.sns.presentation.screen.preview.photo.mrtd.b$a$a$c */
            public static final class c extends C0625a {
                @NotNull

                /* renamed from: a  reason: collision with root package name */
                public static final c f35873a = new c();

                private c() {
                    super((DefaultConstructorMarker) null);
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0014\b\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u001c\u0010\u001dJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0011\u0010\u000eR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u0014\u0010\u000eR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\f\u001a\u0004\b\u0017\u0010\u000eR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\f\u001a\u0004\b\u001a\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/mrtd/b$a$a$d;", "Lcom/sumsub/sns/presentation/screen/preview/photo/mrtd/b$a$a;", "", "toString", "", "hashCode", "", "other", "", "equals", "", "a", "Ljava/lang/CharSequence;", "j", "()Ljava/lang/CharSequence;", "title", "b", "i", "subtitle", "c", "f", "hint", "d", "g", "primaryButton", "e", "h", "secondaryButton", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
            /* renamed from: com.sumsub.sns.presentation.screen.preview.photo.mrtd.b$a$a$d */
            public static final class d extends C0625a {

                /* renamed from: a  reason: collision with root package name */
                private final CharSequence f35874a;

                /* renamed from: b  reason: collision with root package name */
                private final CharSequence f35875b;

                /* renamed from: c  reason: collision with root package name */
                private final CharSequence f35876c;

                /* renamed from: d  reason: collision with root package name */
                private final CharSequence f35877d;

                /* renamed from: e  reason: collision with root package name */
                private final CharSequence f35878e;

                public d(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, CharSequence charSequence5) {
                    super((DefaultConstructorMarker) null);
                    this.f35874a = charSequence;
                    this.f35875b = charSequence2;
                    this.f35876c = charSequence3;
                    this.f35877d = charSequence4;
                    this.f35878e = charSequence5;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof d)) {
                        return false;
                    }
                    d dVar = (d) obj;
                    return Intrinsics.a(this.f35874a, dVar.f35874a) && Intrinsics.a(this.f35875b, dVar.f35875b) && Intrinsics.a(this.f35876c, dVar.f35876c) && Intrinsics.a(this.f35877d, dVar.f35877d) && Intrinsics.a(this.f35878e, dVar.f35878e);
                }

                public final CharSequence f() {
                    return this.f35876c;
                }

                public final CharSequence h() {
                    return this.f35878e;
                }

                public int hashCode() {
                    CharSequence charSequence = this.f35874a;
                    int i10 = 0;
                    int hashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
                    CharSequence charSequence2 = this.f35875b;
                    int hashCode2 = (hashCode + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
                    CharSequence charSequence3 = this.f35876c;
                    int hashCode3 = (hashCode2 + (charSequence3 == null ? 0 : charSequence3.hashCode())) * 31;
                    CharSequence charSequence4 = this.f35877d;
                    int hashCode4 = (hashCode3 + (charSequence4 == null ? 0 : charSequence4.hashCode())) * 31;
                    CharSequence charSequence5 = this.f35878e;
                    if (charSequence5 != null) {
                        i10 = charSequence5.hashCode();
                    }
                    return hashCode4 + i10;
                }

                public final CharSequence i() {
                    return this.f35875b;
                }

                public final CharSequence j() {
                    return this.f35874a;
                }

                @NotNull
                public String toString() {
                    return "Listening(title=" + this.f35874a + ", subtitle=" + this.f35875b + ", hint=" + this.f35876c + ", primaryButton=" + this.f35877d + ", secondaryButton=" + this.f35878e + ')';
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0019\b\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010 \u001a\u00020\u0004¢\u0006\u0004\b!\u0010\"J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0011\u0010\u000eR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u0014\u0010\u000eR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\f\u001a\u0004\b\u0017\u0010\u000eR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\f\u001a\u0004\b\u001a\u0010\u000eR\u0017\u0010 \u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006#"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/mrtd/b$a$a$e;", "Lcom/sumsub/sns/presentation/screen/preview/photo/mrtd/b$a$a;", "", "toString", "", "hashCode", "", "other", "", "equals", "", "a", "Ljava/lang/CharSequence;", "l", "()Ljava/lang/CharSequence;", "title", "b", "k", "subtitle", "c", "g", "hint", "d", "h", "primaryButton", "e", "j", "secondaryButton", "f", "I", "i", "()I", "progress", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;I)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
            /* renamed from: com.sumsub.sns.presentation.screen.preview.photo.mrtd.b$a$a$e */
            public static final class e extends C0625a {

                /* renamed from: a  reason: collision with root package name */
                private final CharSequence f35879a;

                /* renamed from: b  reason: collision with root package name */
                private final CharSequence f35880b;

                /* renamed from: c  reason: collision with root package name */
                private final CharSequence f35881c;

                /* renamed from: d  reason: collision with root package name */
                private final CharSequence f35882d;

                /* renamed from: e  reason: collision with root package name */
                private final CharSequence f35883e;

                /* renamed from: f  reason: collision with root package name */
                private final int f35884f;

                public e(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, CharSequence charSequence5, int i10) {
                    super((DefaultConstructorMarker) null);
                    this.f35879a = charSequence;
                    this.f35880b = charSequence2;
                    this.f35881c = charSequence3;
                    this.f35882d = charSequence4;
                    this.f35883e = charSequence5;
                    this.f35884f = i10;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof e)) {
                        return false;
                    }
                    e eVar = (e) obj;
                    return Intrinsics.a(this.f35879a, eVar.f35879a) && Intrinsics.a(this.f35880b, eVar.f35880b) && Intrinsics.a(this.f35881c, eVar.f35881c) && Intrinsics.a(this.f35882d, eVar.f35882d) && Intrinsics.a(this.f35883e, eVar.f35883e) && this.f35884f == eVar.f35884f;
                }

                public final CharSequence g() {
                    return this.f35881c;
                }

                public int hashCode() {
                    CharSequence charSequence = this.f35879a;
                    int i10 = 0;
                    int hashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
                    CharSequence charSequence2 = this.f35880b;
                    int hashCode2 = (hashCode + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
                    CharSequence charSequence3 = this.f35881c;
                    int hashCode3 = (hashCode2 + (charSequence3 == null ? 0 : charSequence3.hashCode())) * 31;
                    CharSequence charSequence4 = this.f35882d;
                    int hashCode4 = (hashCode3 + (charSequence4 == null ? 0 : charSequence4.hashCode())) * 31;
                    CharSequence charSequence5 = this.f35883e;
                    if (charSequence5 != null) {
                        i10 = charSequence5.hashCode();
                    }
                    return ((hashCode4 + i10) * 31) + this.f35884f;
                }

                public final int i() {
                    return this.f35884f;
                }

                public final CharSequence j() {
                    return this.f35883e;
                }

                public final CharSequence k() {
                    return this.f35880b;
                }

                public final CharSequence l() {
                    return this.f35879a;
                }

                @NotNull
                public String toString() {
                    return "Reading(title=" + this.f35879a + ", subtitle=" + this.f35880b + ", hint=" + this.f35881c + ", primaryButton=" + this.f35882d + ", secondaryButton=" + this.f35883e + ", progress=" + this.f35884f + ')';
                }
            }

            private C0625a() {
            }

            public /* synthetic */ C0625a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @f(c = "com.sumsub.sns.presentation.screen.preview.photo.mrtd.SNSMRTDReadViewModel", f = "SNSMRTDReadViewModel.kt", l = {37, 37}, m = "getStringValue")
    /* renamed from: com.sumsub.sns.presentation.screen.preview.photo.mrtd.b$b  reason: collision with other inner class name */
    static final class C0628b extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f35885a;

        /* renamed from: b  reason: collision with root package name */
        Object f35886b;

        /* renamed from: c  reason: collision with root package name */
        /* synthetic */ Object f35887c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ b f35888d;

        /* renamed from: e  reason: collision with root package name */
        int f35889e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0628b(b bVar, kotlin.coroutines.d<? super C0628b> dVar) {
            super(dVar);
            this.f35888d = bVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f35887c = obj;
            this.f35889e |= Integer.MIN_VALUE;
            return this.f35888d.a((String) null, (String) null, (kotlin.coroutines.d<? super CharSequence>) this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/mrtd/b$a$a;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.sns.presentation.screen.preview.photo.mrtd.SNSMRTDReadViewModel$startListening$1", f = "SNSMRTDReadViewModel.kt", l = {43, 44, 45, 47}, m = "invokeSuspend")
    static final class c extends kotlin.coroutines.jvm.internal.l implements Function2<a.C0625a, kotlin.coroutines.d<? super a.C0625a>, Object> {

        /* renamed from: a  reason: collision with root package name */
        Object f35890a;

        /* renamed from: b  reason: collision with root package name */
        Object f35891b;

        /* renamed from: c  reason: collision with root package name */
        Object f35892c;

        /* renamed from: d  reason: collision with root package name */
        int f35893d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ b f35894e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(b bVar, kotlin.coroutines.d<? super c> dVar) {
            super(2, dVar);
            this.f35894e = bVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull a.C0625a aVar, kotlin.coroutines.d<? super a.C0625a> dVar) {
            return ((c) create(aVar, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new c(this.f35894e, dVar);
        }

        /* JADX WARNING: Removed duplicated region for block: B:18:0x006e A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:21:0x0083 A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:22:0x0084  */
        /* JADX WARNING: Removed duplicated region for block: B:25:0x009c A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:26:0x009d  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r7.f35893d
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L_0x0049
                if (r1 == r5) goto L_0x0045
                if (r1 == r4) goto L_0x003d
                if (r1 == r3) goto L_0x0031
                if (r1 != r2) goto L_0x0029
                java.lang.Object r0 = r7.f35892c
                java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                java.lang.Object r1 = r7.f35891b
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                java.lang.Object r2 = r7.f35890a
                java.lang.CharSequence r2 = (java.lang.CharSequence) r2
                sk.u.b(r8)
                r3 = r0
                r6 = r2
            L_0x0025:
                r2 = r1
                r1 = r6
                goto L_0x00a1
            L_0x0029:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L_0x0031:
                java.lang.Object r1 = r7.f35891b
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                java.lang.Object r3 = r7.f35890a
                java.lang.CharSequence r3 = (java.lang.CharSequence) r3
                sk.u.b(r8)
                goto L_0x0088
            L_0x003d:
                java.lang.Object r1 = r7.f35890a
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                sk.u.b(r8)
                goto L_0x006f
            L_0x0045:
                sk.u.b(r8)
                goto L_0x005b
            L_0x0049:
                sk.u.b(r8)
                com.sumsub.sns.presentation.screen.preview.photo.mrtd.b r8 = r7.f35894e
                r7.f35893d = r5
                java.lang.String r1 = "sns_mrtdscan_title::%s"
                java.lang.String r5 = "sns_mrtdscan_title"
                java.lang.Object r8 = r8.a((java.lang.String) r1, (java.lang.String) r5, (kotlin.coroutines.d<? super java.lang.CharSequence>) r7)
                if (r8 != r0) goto L_0x005b
                return r0
            L_0x005b:
                r1 = r8
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                com.sumsub.sns.presentation.screen.preview.photo.mrtd.b r8 = r7.f35894e
                r7.f35890a = r1
                r7.f35893d = r4
                java.lang.String r4 = "sns_mrtdscan_subtitle::%s"
                java.lang.String r5 = "sns_mrtdscan_subtitle"
                java.lang.Object r8 = r8.a((java.lang.String) r4, (java.lang.String) r5, (kotlin.coroutines.d<? super java.lang.CharSequence>) r7)
                if (r8 != r0) goto L_0x006f
                return r0
            L_0x006f:
                java.lang.CharSequence r8 = (java.lang.CharSequence) r8
                com.sumsub.sns.presentation.screen.preview.photo.mrtd.b r4 = r7.f35894e
                r7.f35890a = r1
                r7.f35891b = r8
                r7.f35893d = r3
                java.lang.String r3 = "sns_mrtdscan_hint_prepare::%s"
                java.lang.String r5 = "sns_mrtdscan_hint_prepare"
                java.lang.Object r3 = r4.a((java.lang.String) r3, (java.lang.String) r5, (kotlin.coroutines.d<? super java.lang.CharSequence>) r7)
                if (r3 != r0) goto L_0x0084
                return r0
            L_0x0084:
                r6 = r1
                r1 = r8
                r8 = r3
                r3 = r6
            L_0x0088:
                java.lang.CharSequence r8 = (java.lang.CharSequence) r8
                com.sumsub.sns.presentation.screen.preview.photo.mrtd.b r4 = r7.f35894e
                r7.f35890a = r3
                r7.f35891b = r1
                r7.f35892c = r8
                r7.f35893d = r2
                java.lang.String r2 = "sns_mrtdscan_action_skip"
                java.lang.Object r2 = r4.getString(r2, r7)
                if (r2 != r0) goto L_0x009d
                return r0
            L_0x009d:
                r6 = r3
                r3 = r8
                r8 = r2
                goto L_0x0025
            L_0x00a1:
                r5 = r8
                java.lang.CharSequence r5 = (java.lang.CharSequence) r5
                com.sumsub.sns.presentation.screen.preview.photo.mrtd.b$a$a$d r8 = new com.sumsub.sns.presentation.screen.preview.photo.mrtd.b$a$a$d
                r4 = 0
                r0 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.photo.mrtd.b.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/mrtd/b$a$a;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.sns.presentation.screen.preview.photo.mrtd.SNSMRTDReadViewModel$startRead$1", f = "SNSMRTDReadViewModel.kt", l = {69, 71, 73}, m = "invokeSuspend")
    static final class d extends kotlin.coroutines.jvm.internal.l implements Function2<a.C0625a, kotlin.coroutines.d<? super a.C0625a>, Object> {

        /* renamed from: a  reason: collision with root package name */
        Object f35895a;

        /* renamed from: b  reason: collision with root package name */
        Object f35896b;

        /* renamed from: c  reason: collision with root package name */
        int f35897c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ b f35898d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(b bVar, kotlin.coroutines.d<? super d> dVar) {
            super(2, dVar);
            this.f35898d = bVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull a.C0625a aVar, kotlin.coroutines.d<? super a.C0625a> dVar) {
            return ((d) create(aVar, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new d(this.f35898d, dVar);
        }

        /* JADX WARNING: Removed duplicated region for block: B:19:0x0068 A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:20:0x0069  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r8.f35897c
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L_0x0032
                if (r1 == r4) goto L_0x002e
                if (r1 == r3) goto L_0x0026
                if (r1 != r2) goto L_0x001e
                java.lang.Object r0 = r8.f35896b
                java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                java.lang.Object r1 = r8.f35895a
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                sk.u.b(r9)
                r3 = r0
                goto L_0x006b
            L_0x001e:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L_0x0026:
                java.lang.Object r1 = r8.f35895a
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                sk.u.b(r9)
                goto L_0x0056
            L_0x002e:
                sk.u.b(r9)
                goto L_0x0042
            L_0x0032:
                sk.u.b(r9)
                com.sumsub.sns.presentation.screen.preview.photo.mrtd.b r9 = r8.f35898d
                r8.f35897c = r4
                java.lang.String r1 = "sns_mrtdscan_hint_scanning"
                java.lang.Object r9 = r9.getString(r1, r8)
                if (r9 != r0) goto L_0x0042
                return r0
            L_0x0042:
                java.lang.CharSequence r9 = (java.lang.CharSequence) r9
                com.sumsub.sns.presentation.screen.preview.photo.mrtd.b r1 = r8.f35898d
                r8.f35895a = r9
                r8.f35897c = r3
                java.lang.String r3 = "sns_mrtdscan_reader_prompt"
                java.lang.Object r1 = r1.getString(r3, r8)
                if (r1 != r0) goto L_0x0053
                return r0
            L_0x0053:
                r7 = r1
                r1 = r9
                r9 = r7
            L_0x0056:
                java.lang.CharSequence r9 = (java.lang.CharSequence) r9
                com.sumsub.sns.presentation.screen.preview.photo.mrtd.b r3 = r8.f35898d
                r8.f35895a = r1
                r8.f35896b = r9
                r8.f35897c = r2
                java.lang.String r2 = "sns_alert_action_cancel"
                java.lang.Object r2 = r3.getString(r2, r8)
                if (r2 != r0) goto L_0x0069
                return r0
            L_0x0069:
                r3 = r9
                r9 = r2
            L_0x006b:
                r5 = r9
                java.lang.CharSequence r5 = (java.lang.CharSequence) r5
                com.sumsub.sns.presentation.screen.preview.photo.mrtd.b$a$a$e r9 = new com.sumsub.sns.presentation.screen.preview.photo.mrtd.b$a$a$e
                r2 = 0
                r4 = 0
                r6 = 0
                r0 = r9
                r0.<init>(r1, r2, r3, r4, r5, r6)
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.photo.mrtd.b.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.sns.presentation.screen.preview.photo.mrtd.SNSMRTDReadViewModel$startRead$2", f = "SNSMRTDReadViewModel.kt", l = {79}, m = "invokeSuspend")
    static final class e extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f35899a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ b f35900b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f35901c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ String f35902d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ String f35903e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ IsoDep f35904f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ String f35905g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ String f35906h;

        /* renamed from: i  reason: collision with root package name */
        final /* synthetic */ String f35907i;

        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/mrtd/b$a$a;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @f(c = "com.sumsub.sns.presentation.screen.preview.photo.mrtd.SNSMRTDReadViewModel$startRead$2$1", f = "SNSMRTDReadViewModel.kt", l = {110}, m = "invokeSuspend")
        static final class a extends kotlin.coroutines.jvm.internal.l implements Function2<a.C0625a, kotlin.coroutines.d<? super a.C0625a>, Object> {

            /* renamed from: a  reason: collision with root package name */
            int f35908a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ b f35909b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(b bVar, kotlin.coroutines.d<? super a> dVar) {
                super(2, dVar);
                this.f35909b = bVar;
            }

            /* renamed from: a */
            public final Object invoke(@NotNull a.C0625a aVar, kotlin.coroutines.d<? super a.C0625a> dVar) {
                return ((a) create(aVar, dVar)).invokeSuspend(Unit.f39065a);
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                return new a(this.f35909b, dVar);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object f10 = d.f();
                int i10 = this.f35908a;
                if (i10 == 0) {
                    u.b(obj);
                    b bVar = this.f35909b;
                    this.f35908a = 1;
                    obj = bVar.getString("sns_general_dataSubmited", this);
                    if (obj == f10) {
                        return f10;
                    }
                } else if (i10 == 1) {
                    u.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return new a.C0625a.C0626a((CharSequence) obj);
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/mrtd/b$a$a;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @f(c = "com.sumsub.sns.presentation.screen.preview.photo.mrtd.SNSMRTDReadViewModel$startRead$2$2", f = "SNSMRTDReadViewModel.kt", l = {128, 129, 130}, m = "invokeSuspend")
        /* renamed from: com.sumsub.sns.presentation.screen.preview.photo.mrtd.b$e$b  reason: collision with other inner class name */
        static final class C0629b extends kotlin.coroutines.jvm.internal.l implements Function2<a.C0625a, kotlin.coroutines.d<? super a.C0625a>, Object> {

            /* renamed from: a  reason: collision with root package name */
            Object f35910a;

            /* renamed from: b  reason: collision with root package name */
            Object f35911b;

            /* renamed from: c  reason: collision with root package name */
            int f35912c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ b f35913d;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0629b(b bVar, kotlin.coroutines.d<? super C0629b> dVar) {
                super(2, dVar);
                this.f35913d = bVar;
            }

            /* renamed from: a */
            public final Object invoke(@NotNull a.C0625a aVar, kotlin.coroutines.d<? super a.C0625a> dVar) {
                return ((C0629b) create(aVar, dVar)).invokeSuspend(Unit.f39065a);
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                return new C0629b(this.f35913d, dVar);
            }

            /* JADX WARNING: Removed duplicated region for block: B:19:0x0067 A[RETURN] */
            /* JADX WARNING: Removed duplicated region for block: B:20:0x0068  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
                /*
                    r6 = this;
                    java.lang.Object r0 = vk.d.f()
                    int r1 = r6.f35912c
                    r2 = 3
                    r3 = 2
                    r4 = 1
                    if (r1 == 0) goto L_0x0031
                    if (r1 == r4) goto L_0x002d
                    if (r1 == r3) goto L_0x0025
                    if (r1 != r2) goto L_0x001d
                    java.lang.Object r0 = r6.f35911b
                    java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                    java.lang.Object r1 = r6.f35910a
                    java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                    sk.u.b(r7)
                    goto L_0x006a
                L_0x001d:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r0)
                    throw r7
                L_0x0025:
                    java.lang.Object r1 = r6.f35910a
                    java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                    sk.u.b(r7)
                    goto L_0x0055
                L_0x002d:
                    sk.u.b(r7)
                    goto L_0x0041
                L_0x0031:
                    sk.u.b(r7)
                    com.sumsub.sns.presentation.screen.preview.photo.mrtd.b r7 = r6.f35913d
                    r6.f35912c = r4
                    java.lang.String r1 = "sns_mrtdscan_reader_error"
                    java.lang.Object r7 = r7.getString(r1, r6)
                    if (r7 != r0) goto L_0x0041
                    return r0
                L_0x0041:
                    java.lang.CharSequence r7 = (java.lang.CharSequence) r7
                    com.sumsub.sns.presentation.screen.preview.photo.mrtd.b r1 = r6.f35913d
                    r6.f35910a = r7
                    r6.f35912c = r3
                    java.lang.String r3 = "sns_mrtdscan_action_retry"
                    java.lang.Object r1 = r1.getString(r3, r6)
                    if (r1 != r0) goto L_0x0052
                    return r0
                L_0x0052:
                    r5 = r1
                    r1 = r7
                    r7 = r5
                L_0x0055:
                    java.lang.CharSequence r7 = (java.lang.CharSequence) r7
                    com.sumsub.sns.presentation.screen.preview.photo.mrtd.b r3 = r6.f35913d
                    r6.f35910a = r1
                    r6.f35911b = r7
                    r6.f35912c = r2
                    java.lang.String r2 = "sns_mrtdscan_action_skip"
                    java.lang.Object r2 = r3.getString(r2, r6)
                    if (r2 != r0) goto L_0x0068
                    return r0
                L_0x0068:
                    r0 = r7
                    r7 = r2
                L_0x006a:
                    java.lang.CharSequence r7 = (java.lang.CharSequence) r7
                    com.sumsub.sns.presentation.screen.preview.photo.mrtd.b$a$a$b r2 = new com.sumsub.sns.presentation.screen.preview.photo.mrtd.b$a$a$b
                    r2.<init>(r1, r0, r7)
                    return r2
                */
                throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.photo.mrtd.b.e.C0629b.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "progress", "", "a", "(I)V"}, k = 3, mv = {1, 7, 1})
        static final class c extends t implements Function1<Integer, Unit> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ b f35914a;

            @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/mrtd/b$a$a;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
            @f(c = "com.sumsub.sns.presentation.screen.preview.photo.mrtd.SNSMRTDReadViewModel$startRead$2$readingResult$1$1", f = "SNSMRTDReadViewModel.kt", l = {90, 92, 94}, m = "invokeSuspend")
            static final class a extends kotlin.coroutines.jvm.internal.l implements Function2<a.C0625a, kotlin.coroutines.d<? super a.C0625a>, Object> {

                /* renamed from: a  reason: collision with root package name */
                Object f35915a;

                /* renamed from: b  reason: collision with root package name */
                Object f35916b;

                /* renamed from: c  reason: collision with root package name */
                int f35917c;

                /* renamed from: d  reason: collision with root package name */
                final /* synthetic */ b f35918d;

                /* renamed from: e  reason: collision with root package name */
                final /* synthetic */ int f35919e;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                a(b bVar, int i10, kotlin.coroutines.d<? super a> dVar) {
                    super(2, dVar);
                    this.f35918d = bVar;
                    this.f35919e = i10;
                }

                /* renamed from: a */
                public final Object invoke(@NotNull a.C0625a aVar, kotlin.coroutines.d<? super a.C0625a> dVar) {
                    return ((a) create(aVar, dVar)).invokeSuspend(Unit.f39065a);
                }

                @NotNull
                public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                    return new a(this.f35918d, this.f35919e, dVar);
                }

                /* JADX WARNING: Removed duplicated region for block: B:19:0x0068 A[RETURN] */
                /* JADX WARNING: Removed duplicated region for block: B:20:0x0069  */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
                    /*
                        r8 = this;
                        java.lang.Object r0 = vk.d.f()
                        int r1 = r8.f35917c
                        r2 = 3
                        r3 = 2
                        r4 = 1
                        if (r1 == 0) goto L_0x0032
                        if (r1 == r4) goto L_0x002e
                        if (r1 == r3) goto L_0x0026
                        if (r1 != r2) goto L_0x001e
                        java.lang.Object r0 = r8.f35916b
                        java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                        java.lang.Object r1 = r8.f35915a
                        java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                        sk.u.b(r9)
                        r3 = r0
                        goto L_0x006b
                    L_0x001e:
                        java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r9.<init>(r0)
                        throw r9
                    L_0x0026:
                        java.lang.Object r1 = r8.f35915a
                        java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                        sk.u.b(r9)
                        goto L_0x0056
                    L_0x002e:
                        sk.u.b(r9)
                        goto L_0x0042
                    L_0x0032:
                        sk.u.b(r9)
                        com.sumsub.sns.presentation.screen.preview.photo.mrtd.b r9 = r8.f35918d
                        r8.f35917c = r4
                        java.lang.String r1 = "sns_mrtdscan_hint_scanning"
                        java.lang.Object r9 = r9.getString(r1, r8)
                        if (r9 != r0) goto L_0x0042
                        return r0
                    L_0x0042:
                        java.lang.CharSequence r9 = (java.lang.CharSequence) r9
                        com.sumsub.sns.presentation.screen.preview.photo.mrtd.b r1 = r8.f35918d
                        r8.f35915a = r9
                        r8.f35917c = r3
                        java.lang.String r3 = "sns_mrtdscan_reader_prompt"
                        java.lang.Object r1 = r1.getString(r3, r8)
                        if (r1 != r0) goto L_0x0053
                        return r0
                    L_0x0053:
                        r7 = r1
                        r1 = r9
                        r9 = r7
                    L_0x0056:
                        java.lang.CharSequence r9 = (java.lang.CharSequence) r9
                        com.sumsub.sns.presentation.screen.preview.photo.mrtd.b r3 = r8.f35918d
                        r8.f35915a = r1
                        r8.f35916b = r9
                        r8.f35917c = r2
                        java.lang.String r2 = "sns_alert_action_cancel"
                        java.lang.Object r2 = r3.getString(r2, r8)
                        if (r2 != r0) goto L_0x0069
                        return r0
                    L_0x0069:
                        r3 = r9
                        r9 = r2
                    L_0x006b:
                        r5 = r9
                        java.lang.CharSequence r5 = (java.lang.CharSequence) r5
                        int r6 = r8.f35919e
                        com.sumsub.sns.presentation.screen.preview.photo.mrtd.b$a$a$e r9 = new com.sumsub.sns.presentation.screen.preview.photo.mrtd.b$a$a$e
                        r2 = 0
                        r4 = 0
                        r0 = r9
                        r0.<init>(r1, r2, r3, r4, r5, r6)
                        return r9
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.photo.mrtd.b.e.c.a.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            c(b bVar) {
                super(1);
                this.f35914a = bVar;
            }

            public final void a(int i10) {
                b bVar = this.f35914a;
                SNSViewModel.updateState$default(bVar, false, new a(bVar, i10, (kotlin.coroutines.d<? super a>) null), 1, (Object) null);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a(((Number) obj).intValue());
                return Unit.f39065a;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(b bVar, String str, String str2, String str3, IsoDep isoDep, String str4, String str5, String str6, kotlin.coroutines.d<? super e> dVar) {
            super(2, dVar);
            this.f35900b = bVar;
            this.f35901c = str;
            this.f35902d = str2;
            this.f35903e = str3;
            this.f35904f = isoDep;
            this.f35905g = str4;
            this.f35906h = str5;
            this.f35907i = str6;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((e) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new e(this.f35900b, this.f35901c, this.f35902d, this.f35903e, this.f35904f, this.f35905g, this.f35906h, this.f35907i, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f35899a;
            if (i10 == 0) {
                u.b(obj);
                g b10 = this.f35900b.f35866a;
                String str = this.f35901c;
                String str2 = this.f35902d;
                String str3 = this.f35903e;
                IsoDep isoDep = this.f35904f;
                String str4 = this.f35905g;
                String str5 = this.f35906h;
                String str6 = this.f35907i;
                c cVar = new c(this.f35900b);
                this.f35899a = 1;
                obj = b10.a(str, str2, str3, isoDep, str4, str5, str6, cVar, this);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g.b bVar = (g.b) obj;
            if (Intrinsics.a(bVar, g.b.C0588b.f34902a)) {
                ch.a.a(com.sumsub.sns.core.analytics.f.a(0, 1, (Object) null).a(Action.NfcScan).j().a((Pair<String, ? extends Object>[]) new Pair[]{y.a("numberOfAttempts", kotlin.coroutines.jvm.internal.b.c(this.f35900b.f35868c))}), false, 1, (Object) null);
                b bVar2 = this.f35900b;
                SNSViewModel.updateState$default(bVar2, false, new a(bVar2, (kotlin.coroutines.d<? super a>) null), 1, (Object) null);
            } else if (bVar instanceof g.b.a) {
                g.b.a aVar = (g.b.a) bVar;
                ch.a.a(com.sumsub.sns.core.analytics.f.a(0, 1, (Object) null).a(Action.NfcScan).l().a((Pair<String, ? extends Object>[]) new Pair[]{y.a("attempt", kotlin.coroutines.jvm.internal.b.c(this.f35900b.f35868c)), y.a(Constants.IPC_BUNDLE_KEY_SEND_ERROR, String.valueOf(aVar.b().getMessage()))}), false, 1, (Object) null);
                if (aVar.b() instanceof SNSException) {
                    SNSViewModel.throwError$default(this.f35900b, aVar.b(), (Object) null, 2, (Object) null);
                } else {
                    b bVar3 = this.f35900b;
                    SNSViewModel.updateState$default(bVar3, false, new C0629b(bVar3, (kotlin.coroutines.d<? super C0629b>) null), 1, (Object) null);
                }
            }
            return Unit.f39065a;
        }
    }

    public b(@NotNull androidx.lifecycle.n0 n0Var, @NotNull g gVar, @NotNull com.sumsub.sns.core.data.source.common.a aVar, @NotNull com.sumsub.sns.core.data.source.dynamic.b bVar) {
        super(aVar, bVar);
        this.f35866a = gVar;
        this.f35867b = r0.a(n0Var, "ARGS_IDDOCTYPE");
    }

    public final void c() {
        SNSViewModel.updateState$default(this, false, new c(this, (kotlin.coroutines.d<? super c>) null), 1, (Object) null);
    }

    public void onHandleError(@NotNull n nVar) {
        super.onHandleError(nVar);
        c();
    }

    /* access modifiers changed from: protected */
    public void onPrepared() {
        c();
    }

    private final String b() {
        return (String) this.f35867b.a(this, f35865e[0]);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: a */
    public a.C0625a.c getDefaultState() {
        return a.C0625a.c.f35873a;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v2, resolved type: java.lang.String} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x006a  */
    /* JADX WARNING: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(java.lang.String r7, java.lang.String r8, kotlin.coroutines.d<? super java.lang.CharSequence> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.sumsub.sns.presentation.screen.preview.photo.mrtd.b.C0628b
            if (r0 == 0) goto L_0x0013
            r0 = r9
            com.sumsub.sns.presentation.screen.preview.photo.mrtd.b$b r0 = (com.sumsub.sns.presentation.screen.preview.photo.mrtd.b.C0628b) r0
            int r1 = r0.f35889e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f35889e = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.presentation.screen.preview.photo.mrtd.b$b r0 = new com.sumsub.sns.presentation.screen.preview.photo.mrtd.b$b
            r0.<init>(r6, r9)
        L_0x0018:
            java.lang.Object r9 = r0.f35887c
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f35889e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0041
            if (r2 == r4) goto L_0x0034
            if (r2 != r3) goto L_0x002c
            sk.u.b(r9)
            goto L_0x0078
        L_0x002c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0034:
            java.lang.Object r7 = r0.f35886b
            r8 = r7
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r7 = r0.f35885a
            com.sumsub.sns.presentation.screen.preview.photo.mrtd.b r7 = (com.sumsub.sns.presentation.screen.preview.photo.mrtd.b) r7
            sk.u.b(r9)
            goto L_0x0065
        L_0x0041:
            sk.u.b(r9)
            kotlin.jvm.internal.s0 r9 = kotlin.jvm.internal.s0.f39155a
            java.lang.Object[] r9 = new java.lang.Object[r4]
            java.lang.String r2 = r6.b()
            r5 = 0
            r9[r5] = r2
            java.lang.Object[] r9 = java.util.Arrays.copyOf(r9, r4)
            java.lang.String r7 = java.lang.String.format(r7, r9)
            r0.f35885a = r6
            r0.f35886b = r8
            r0.f35889e = r4
            java.lang.Object r9 = r6.getString(r7, r0)
            if (r9 != r1) goto L_0x0064
            return r1
        L_0x0064:
            r7 = r6
        L_0x0065:
            java.lang.String r9 = (java.lang.String) r9
            if (r9 == 0) goto L_0x006a
            goto L_0x007a
        L_0x006a:
            r9 = 0
            r0.f35885a = r9
            r0.f35886b = r9
            r0.f35889e = r3
            java.lang.Object r9 = r7.getString(r8, r0)
            if (r9 != r1) goto L_0x0078
            return r1
        L_0x0078:
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
        L_0x007a:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.photo.mrtd.b.a(java.lang.String, java.lang.String, kotlin.coroutines.d):java.lang.Object");
    }

    public final void a(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull IsoDep isoDep, @NotNull String str4, String str5, @NotNull String str6) {
        this.f35868c++;
        ch.a.a(com.sumsub.sns.core.analytics.f.a(0, 1, (Object) null).a(Action.NfcScan).a().a((Pair<String, ? extends Object>[]) new Pair[]{y.a("attempt", Integer.valueOf(this.f35868c))}), false, 1, (Object) null);
        SNSViewModel.updateState$default(this, false, new d(this, (kotlin.coroutines.d<? super d>) null), 1, (Object) null);
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new e(this, str, str2, str3, isoDep, str4, str5, str6, (kotlin.coroutines.d<? super e>) null), 3, (Object) null);
    }
}
