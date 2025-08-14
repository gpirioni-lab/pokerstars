package com.sumsub.sns.core.presentation.base;

import androidx.lifecycle.u0;
import androidx.lifecycle.v0;
import com.sumsub.log.c;
import com.sumsub.sns.core.common.m;
import com.sumsub.sns.core.common.o;
import com.sumsub.sns.core.data.model.Document;
import com.sumsub.sns.core.data.model.SNSCompletionResult;
import com.sumsub.sns.core.data.model.e;
import com.sumsub.sns.core.data.model.n;
import com.sumsub.sns.core.data.source.common.a;
import com.sumsub.sns.core.data.source.dynamic.b;
import com.sumsub.sns.core.presentation.base.SNSViewModel.SNSViewModelState;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ln.c1;
import ln.k0;
import ln.m0;
import ln.m2;
import ln.o0;
import ln.y1;
import nn.d;
import nn.g;
import nn.t;
import on.b0;
import on.d0;
import on.f;
import on.h;
import on.h0;
import on.l0;
import on.n0;
import on.w;
import on.x;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0017\b&\u0018\u0000 k*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\rklmnopqrstuvwB\u0017\u0012\u0006\u0010>\u001a\u00020=\u0012\u0006\u0010A\u001a\u00020@¢\u0006\u0004\bi\u0010jJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0019\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\f\u001a\u00020\u0004H@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u000e\u001a\u00020\u0004H\u0014J\b\u0010\u000f\u001a\u00020\u0004H\u0014J\u0011\u0010\u0010\u001a\u0004\u0018\u00018\u0000H\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0012\u001a\u00020\u0004H\u0014J\u0010\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\u0010\u0010\u0016\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013J\u001a\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019J\u000e\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bJA\u0010#\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00022\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\u001c\u0010\"\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010!\u0012\u0006\u0012\u0004\u0018\u00010\u00190 H@ø\u0001\u0000¢\u0006\u0004\b#\u0010$J\u0006\u0010%\u001a\u00020\u001bJ/\u0010)\u001a\u00020\u00042\b\b\u0002\u0010'\u001a\u00020&2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b)\u0010*J\u000e\u0010-\u001a\u00020\u00042\u0006\u0010,\u001a\u00020+J\r\u0010.\u001a\u00028\u0000¢\u0006\u0004\b.\u0010\u0011J\u0010\u00101\u001a\u00020\u00042\u0006\u00100\u001a\u00020/H\u0015J@\u00105\u001a\u00020\u00042\b\b\u0002\u00102\u001a\u00020\u001b2\"\u00104\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000!\u0012\u0006\u0012\u0004\u0018\u00010\u001903H\u0004ø\u0001\u0000¢\u0006\u0004\b5\u00106J\u001f\u00108\u001a\u0004\u0018\u00010+2\b\u00107\u001a\u0004\u0018\u00010+H@ø\u0001\u0000¢\u0006\u0004\b8\u00109J\u0013\u0010;\u001a\u00020:H@ø\u0001\u0000¢\u0006\u0004\b;\u0010\rJ\u0013\u0010<\u001a\u00020\u001bH@ø\u0001\u0000¢\u0006\u0004\b<\u0010\rR\u0014\u0010>\u001a\u00020=8\u0002X\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010A\u001a\u00020@8\u0002X\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010C\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020/0E8\u0002X\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u001d\u0010I\u001a\b\u0012\u0004\u0012\u00020/0H8\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR9\u0010M\u001a$\u0012 \u0012\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000!\u0012\u0006\u0012\u0004\u0018\u00010\u0019030E8\u0002X\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\bM\u0010GR\u001a\u0010O\u001a\b\u0012\u0004\u0012\u00028\u00000N8\u0002X\u0004¢\u0006\u0006\n\u0004\bO\u0010PR \u0010R\u001a\b\u0012\u0004\u0012\u00028\u00000Q8\u0016X\u0004¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020W0V8\u0002X\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u001d\u0010[\u001a\b\u0012\u0004\u0012\u00020W0Z8\u0006¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R\u0018\u0010_\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b_\u0010`R(\u0010c\u001a\u0004\u0018\u00010a2\b\u0010b\u001a\u0004\u0018\u00010a8\u0004@BX\u000e¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010fR\u0014\u0010h\u001a\u00020:8DX\u0004¢\u0006\u0006\u001a\u0004\b;\u0010g\u0002\u0004\n\u0002\b\u0019¨\u0006x"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/SNSViewModel;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;", "T", "Landroidx/lifecycle/u0;", "", "prepare", "Lcom/sumsub/sns/core/data/model/SNSCompletionResult;", "result", "onCancel", "state", "assertStateNotNull", "(Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;)V", "assertStringsNotNull", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "onCleared", "onPrepared", "getDefaultState", "()Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;", "onLoad", "Lcom/sumsub/sns/core/data/model/n;", "error", "onHandleError", "throwError", "", "e", "", "payload", "", "show", "showProgress", "", "progressDelayMs", "Lkotlin/Function1;", "Lkotlin/coroutines/d;", "action", "runWithProgressIndicator", "(JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/d;)Ljava/lang/Object;", "shouldHideLogo", "Lcom/sumsub/sns/core/common/o;", "reason", "delay", "finish", "(Lcom/sumsub/sns/core/common/o;Ljava/lang/Object;Ljava/lang/Long;)V", "", "url", "onLinkClicked", "currentState", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "event", "fireEvent", "immediately", "Lkotlin/Function2;", "update", "updateState", "(ZLkotlin/jvm/functions/Function2;)V", "id", "getString", "(Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/source/dynamic/b$c;", "getStrings", "awaitViewModelPrepared", "Lcom/sumsub/sns/core/data/source/common/a;", "commonRepository", "Lcom/sumsub/sns/core/data/source/common/a;", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "dataRepository", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "isAttachedToFragment", "Ljava/lang/Boolean;", "Lnn/d;", "_events", "Lnn/d;", "Lon/f;", "events", "Lon/f;", "getEvents", "()Lon/f;", "updateStateQueue", "Lon/w;", "_viewState", "Lon/w;", "Lon/b0;", "viewState", "Lon/b0;", "getViewState", "()Lon/b0;", "Lon/x;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelInternalState;", "_viewModelInternalState", "Lon/x;", "Lon/l0;", "viewModelInternalState", "Lon/l0;", "getViewModelInternalState", "()Lon/l0;", "_strings", "Lcom/sumsub/sns/core/data/source/dynamic/b$c;", "Lcom/sumsub/sns/core/data/model/e;", "<set-?>", "config", "Lcom/sumsub/sns/core/data/model/e;", "getConfig", "()Lcom/sumsub/sns/core/data/model/e;", "()Lcom/sumsub/sns/core/data/source/dynamic/b$c;", "strings", "<init>", "(Lcom/sumsub/sns/core/data/source/common/a;Lcom/sumsub/sns/core/data/source/dynamic/b;)V", "Companion", "ErrorEvent", "FinishEvent", "OpenAppSettings", "OpenLocationSourceSettings", "OpenUrlEvent", "SNSViewModelEvent", "SNSViewModelInternalState", "SNSViewModelState", "ShowDocumentEvent", "ShowPermissionDialog", "ShowProgressEvent", "ShowSupportEvent", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public abstract class SNSViewModel<T extends SNSViewModelState> extends u0 {
    @NotNull
    private static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull
    public final d<SNSViewModelEvent> _events;
    /* access modifiers changed from: private */
    public b.c _strings;
    /* access modifiers changed from: private */
    @NotNull
    public final x<SNSViewModelInternalState> _viewModelInternalState;
    /* access modifiers changed from: private */
    @NotNull
    public final w<T> _viewState;
    /* access modifiers changed from: private */
    @NotNull
    public final a commonRepository;
    /* access modifiers changed from: private */
    public e config;
    /* access modifiers changed from: private */
    @NotNull
    public final b dataRepository;
    @NotNull
    private final f<SNSViewModelEvent> events;
    /* access modifiers changed from: private */
    public Boolean isAttachedToFragment;
    /* access modifiers changed from: private */
    @NotNull
    public final d<Function2<T, kotlin.coroutines.d<? super T>, Object>> updateStateQueue = g.b(Integer.MAX_VALUE, (nn.a) null, (Function1) null, 6, (Object) null);
    @NotNull
    private final l0<SNSViewModelInternalState> viewModelInternalState;
    @NotNull
    private final b0<T> viewState;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/SNSViewModel$Companion;", "", "()V", "DEFAULT_TIMEOUT", "", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    private static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/SNSViewModel$ErrorEvent;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/sumsub/sns/core/data/model/n;", "error", "Lcom/sumsub/sns/core/data/model/n;", "getError", "()Lcom/sumsub/sns/core/data/model/n;", "", "buttonText", "Ljava/lang/CharSequence;", "getButtonText", "()Ljava/lang/CharSequence;", "<init>", "(Lcom/sumsub/sns/core/data/model/n;Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
    public static final class ErrorEvent implements SNSViewModelEvent {
        private final CharSequence buttonText;
        private final n error;

        public ErrorEvent(n nVar, CharSequence charSequence) {
            this.error = nVar;
            this.buttonText = charSequence;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ErrorEvent)) {
                return false;
            }
            ErrorEvent errorEvent = (ErrorEvent) obj;
            return Intrinsics.a(this.error, errorEvent.error) && Intrinsics.a(this.buttonText, errorEvent.buttonText);
        }

        public final CharSequence getButtonText() {
            return this.buttonText;
        }

        public final n getError() {
            return this.error;
        }

        public int hashCode() {
            n nVar = this.error;
            int i10 = 0;
            int hashCode = (nVar == null ? 0 : nVar.hashCode()) * 31;
            CharSequence charSequence = this.buttonText;
            if (charSequence != null) {
                i10 = charSequence.hashCode();
            }
            return hashCode + i10;
        }

        @NotNull
        public String toString() {
            return "ErrorEvent(error=" + this.error + ", buttonText=" + this.buttonText + ')';
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/SNSViewModel$OpenAppSettings;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "()V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class OpenAppSettings implements SNSViewModelEvent {
        @NotNull
        public static final OpenAppSettings INSTANCE = new OpenAppSettings();

        private OpenAppSettings() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/SNSViewModel$OpenLocationSourceSettings;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "()V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class OpenLocationSourceSettings implements SNSViewModelEvent {
        @NotNull
        public static final OpenLocationSourceSettings INSTANCE = new OpenLocationSourceSettings();

        private OpenLocationSourceSettings() {
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/SNSViewModel$OpenUrlEvent;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "", "toString", "", "hashCode", "", "other", "", "equals", "uri", "Ljava/lang/String;", "getUri", "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
    public static final class OpenUrlEvent implements SNSViewModelEvent {
        @NotNull
        private final String uri;

        public OpenUrlEvent(@NotNull String str) {
            this.uri = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof OpenUrlEvent) && Intrinsics.a(this.uri, ((OpenUrlEvent) obj).uri);
        }

        @NotNull
        public final String getUri() {
            return this.uri;
        }

        public int hashCode() {
            return this.uri.hashCode();
        }

        @NotNull
        public String toString() {
            return "OpenUrlEvent(uri=" + this.uri + ')';
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface SNSViewModelEvent {
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;", "", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface SNSViewModelState {
    }

    @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/SNSViewModel$ShowDocumentEvent;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/sumsub/sns/core/data/model/Document;", "document", "Lcom/sumsub/sns/core/data/model/Document;", "getDocument", "()Lcom/sumsub/sns/core/data/model/Document;", "<init>", "(Lcom/sumsub/sns/core/data/model/Document;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
    public static final class ShowDocumentEvent implements SNSViewModelEvent {
        @NotNull
        private final Document document;

        public ShowDocumentEvent(@NotNull Document document2) {
            this.document = document2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ShowDocumentEvent) && Intrinsics.a(this.document, ((ShowDocumentEvent) obj).document);
        }

        @NotNull
        public final Document getDocument() {
            return this.document;
        }

        public int hashCode() {
            return this.document.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShowDocumentEvent(document=" + this.document + ')';
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/SNSViewModel$ShowProgressEvent;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "", "toString", "", "hashCode", "", "other", "", "equals", "show", "Z", "getShow", "()Z", "<init>", "(Z)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
    public static final class ShowProgressEvent implements SNSViewModelEvent {
        private final boolean show;

        public ShowProgressEvent(boolean z10) {
            this.show = z10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ShowProgressEvent) && this.show == ((ShowProgressEvent) obj).show;
        }

        public final boolean getShow() {
            return this.show;
        }

        public int hashCode() {
            boolean z10 = this.show;
            if (z10) {
                return 1;
            }
            return z10 ? 1 : 0;
        }

        @NotNull
        public String toString() {
            return "ShowProgressEvent(show=" + this.show + ')';
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/SNSViewModel$ShowSupportEvent;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "()V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class ShowSupportEvent implements SNSViewModelEvent {
        @NotNull
        public static final ShowSupportEvent INSTANCE = new ShowSupportEvent();

        private ShowSupportEvent() {
        }
    }

    public SNSViewModel(@NotNull a aVar, @NotNull b bVar) {
        this.commonRepository = aVar;
        this.dataRepository = bVar;
        d<SNSViewModelEvent> b10 = g.b(0, (nn.a) null, (Function1) null, 7, (Object) null);
        this._events = b10;
        f d10 = l.b(h.C(h.J(b10), c1.c()), 0, (nn.a) null, 3, (Object) null);
        m0 a10 = v0.a(this);
        h0.a aVar2 = h0.f44413a;
        this.events = h.F(h.I(t.g(d10, a10, h0.a.b(aVar2, 0, 0, 3, (Object) null), 0, 4, (Object) null), new SNSViewModel$events$1(this, (kotlin.coroutines.d<? super SNSViewModel$events$1>) null)), new SNSViewModel$events$2(this, (kotlin.coroutines.d<? super SNSViewModel$events$2>) null));
        w<T> b11 = d0.b(1, 0, (nn.a) null, 6, (Object) null);
        this._viewState = b11;
        this.viewState = h.L(h.q(b11), v0.a(this), h0.a.b(aVar2, 0, 0, 3, (Object) null), 1);
        x<SNSViewModelInternalState> a11 = n0.a(new SNSViewModelInternalState(false, false, (CharSequence) null, (CharSequence) null, 15, (DefaultConstructorMarker) null));
        this._viewModelInternalState = a11;
        this.viewModelInternalState = h.b(a11);
        prepare();
    }

    /* access modifiers changed from: private */
    public final void assertStateNotNull(T t10) {
        if (t10 == null && com.sumsub.sns.core.common.b0.f33428a.isDebug()) {
            throw new IllegalStateException(("Before updating state provide default state for " + c.a(this) + " by overriding getDefaultState()").toString());
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0058  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0069  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object assertStringsNotNull(kotlin.coroutines.d<? super kotlin.Unit> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.sumsub.sns.core.presentation.base.SNSViewModel$assertStringsNotNull$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.sumsub.sns.core.presentation.base.SNSViewModel$assertStringsNotNull$1 r0 = (com.sumsub.sns.core.presentation.base.SNSViewModel$assertStringsNotNull$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.core.presentation.base.SNSViewModel$assertStringsNotNull$1 r0 = new com.sumsub.sns.core.presentation.base.SNSViewModel$assertStringsNotNull$1
            r0.<init>(r7, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            java.lang.Object r0 = r0.L$0
            com.sumsub.sns.core.presentation.base.SNSViewModel r0 = (com.sumsub.sns.core.presentation.base.SNSViewModel) r0
            sk.u.b(r8)
            goto L_0x0044
        L_0x002d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L_0x0035:
            sk.u.b(r8)
            r0.L$0 = r7
            r0.label = r3
            java.lang.Object r8 = r7.awaitViewModelPrepared(r0)
            if (r8 != r1) goto L_0x0043
            return r1
        L_0x0043:
            r0 = r7
        L_0x0044:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L_0x0050
            com.sumsub.sns.core.data.source.dynamic.b$c r8 = r0._strings
            if (r8 != 0) goto L_0x0066
        L_0x0050:
            com.sumsub.sns.core.common.b0 r8 = com.sumsub.sns.core.common.b0.f33428a
            boolean r8 = r8.isDebug()
            if (r8 != 0) goto L_0x0069
            com.sumsub.log.a r1 = com.sumsub.log.a.f32454a
            java.lang.String r2 = com.sumsub.log.c.a(r0)
            r4 = 0
            r5 = 4
            r6 = 0
            java.lang.String r3 = "Calling getString() before onPrepared() called"
            wg.a.b(r1, r2, r3, r4, r5, r6)
        L_0x0066:
            kotlin.Unit r8 = kotlin.Unit.f39065a
            return r8
        L_0x0069:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "Calling getString() before onPrepared() called"
            java.lang.String r0 = r0.toString()
            r8.<init>(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.presentation.base.SNSViewModel.assertStringsNotNull(kotlin.coroutines.d):java.lang.Object");
    }

    public static /* synthetic */ void finish$default(SNSViewModel sNSViewModel, o oVar, Object obj, Long l10, int i10, Object obj2) {
        if (obj2 == null) {
            if ((i10 & 1) != 0) {
                oVar = o.c.f33521a;
            }
            if ((i10 & 2) != 0) {
                obj = null;
            }
            if ((i10 & 4) != 0) {
                l10 = null;
            }
            sNSViewModel.finish(oVar, obj, l10);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: finish");
    }

    /* access modifiers changed from: private */
    public final void onCancel(SNSCompletionResult sNSCompletionResult) {
        com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
        String a10 = c.a(this);
        wg.a.a(aVar, a10, "Completion the SDK with result - " + sNSCompletionResult, (Throwable) null, 4, (Object) null);
        finish$default(this, new o.d(sNSCompletionResult), (Object) null, (Long) null, 6, (Object) null);
    }

    private final void prepare() {
        y1 unused = k.d(v0.a(this), new SNSViewModel$prepare$$inlined$CoroutineExceptionHandler$1(k0.f43805b0, this), (o0) null, new SNSViewModel$prepare$1(this, (kotlin.coroutines.d<? super SNSViewModel$prepare$1>) null), 2, (Object) null);
        com.sumsub.sns.core.common.x.b(this.dataRepository.b(), v0.a(this), new SNSViewModel$prepare$2(this, (kotlin.coroutines.d<? super SNSViewModel$prepare$2>) null));
        y1 unused2 = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new SNSViewModel$prepare$3(this, (kotlin.coroutines.d<? super SNSViewModel$prepare$3>) null), 3, (Object) null);
    }

    public static /* synthetic */ Object runWithProgressIndicator$default(SNSViewModel sNSViewModel, long j10, Function1 function1, kotlin.coroutines.d dVar, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 1) != 0) {
                j10 = 300;
            }
            return sNSViewModel.runWithProgressIndicator(j10, function1, dVar);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: runWithProgressIndicator");
    }

    /* access modifiers changed from: private */
    /* renamed from: runWithProgressIndicator$lambda-4  reason: not valid java name */
    public static final void m18runWithProgressIndicator$lambda4(SNSViewModel sNSViewModel) {
        sNSViewModel.showProgress(true);
    }

    /* access modifiers changed from: private */
    /* renamed from: runWithProgressIndicator$lambda-5  reason: not valid java name */
    public static final void m19runWithProgressIndicator$lambda5(SNSViewModel sNSViewModel) {
        sNSViewModel.showProgress(false);
    }

    public static /* synthetic */ void throwError$default(SNSViewModel sNSViewModel, Throwable th2, Object obj, int i10, Object obj2) {
        if (obj2 == null) {
            if ((i10 & 2) != 0) {
                obj = null;
            }
            sNSViewModel.throwError(th2, obj);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: throwError");
    }

    public static /* synthetic */ void updateState$default(SNSViewModel sNSViewModel, boolean z10, Function2 function2, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            sNSViewModel.updateState(z10, function2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateState");
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0048  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object awaitViewModelPrepared(@org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super java.lang.Boolean> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.sumsub.sns.core.presentation.base.SNSViewModel$awaitViewModelPrepared$1
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.sumsub.sns.core.presentation.base.SNSViewModel$awaitViewModelPrepared$1 r0 = (com.sumsub.sns.core.presentation.base.SNSViewModel$awaitViewModelPrepared$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.core.presentation.base.SNSViewModel$awaitViewModelPrepared$1 r0 = new com.sumsub.sns.core.presentation.base.SNSViewModel$awaitViewModelPrepared$1
            r0.<init>(r6, r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            sk.u.b(r7)
            goto L_0x0045
        L_0x0029:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L_0x0031:
            sk.u.b(r7)
            com.sumsub.sns.core.presentation.base.SNSViewModel$awaitViewModelPrepared$2 r7 = new com.sumsub.sns.core.presentation.base.SNSViewModel$awaitViewModelPrepared$2
            r2 = 0
            r7.<init>(r6, r2)
            r0.label = r3
            r4 = 25000(0x61a8, double:1.23516E-319)
            java.lang.Object r7 = ln.c3.d(r4, r7, r0)
            if (r7 != r1) goto L_0x0045
            return r1
        L_0x0045:
            if (r7 == 0) goto L_0x0048
            goto L_0x0049
        L_0x0048:
            r3 = 0
        L_0x0049:
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.b.a(r3)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.presentation.base.SNSViewModel.awaitViewModelPrepared(kotlin.coroutines.d):java.lang.Object");
    }

    @NotNull
    public final T currentState() {
        T t10 = (SNSViewModelState) z.j0(this._viewState.b());
        return t10 == null ? getDefaultState() : t10;
    }

    public final void finish(@NotNull o oVar, Object obj, Long l10) {
        fireEvent(new FinishEvent(oVar, obj, l10));
    }

    /* access modifiers changed from: protected */
    public void fireEvent(@NotNull SNSViewModelEvent sNSViewModelEvent) {
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new SNSViewModel$fireEvent$1(this, sNSViewModelEvent, (kotlin.coroutines.d<? super SNSViewModel$fireEvent$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: protected */
    public final e getConfig() {
        return this.config;
    }

    /* access modifiers changed from: protected */
    public T getDefaultState() {
        return null;
    }

    @NotNull
    public final f<SNSViewModelEvent> getEvents() {
        return this.events;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x004c A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x004e  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object getString(java.lang.String r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super java.lang.String> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.sumsub.sns.core.presentation.base.SNSViewModel$getString$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            com.sumsub.sns.core.presentation.base.SNSViewModel$getString$1 r0 = (com.sumsub.sns.core.presentation.base.SNSViewModel$getString$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.core.presentation.base.SNSViewModel$getString$1 r0 = new com.sumsub.sns.core.presentation.base.SNSViewModel$getString$1
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0039
            if (r2 != r3) goto L_0x0031
            java.lang.Object r5 = r0.L$1
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r0 = r0.L$0
            com.sumsub.sns.core.presentation.base.SNSViewModel r0 = (com.sumsub.sns.core.presentation.base.SNSViewModel) r0
            sk.u.b(r6)
            goto L_0x004a
        L_0x0031:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0039:
            sk.u.b(r6)
            r0.L$0 = r4
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r6 = r4.assertStringsNotNull(r0)
            if (r6 != r1) goto L_0x0049
            return r1
        L_0x0049:
            r0 = r4
        L_0x004a:
            if (r5 != 0) goto L_0x004e
            r5 = 0
            goto L_0x0056
        L_0x004e:
            com.sumsub.sns.core.data.source.dynamic.b$c r6 = r0.getStrings()
            java.lang.String r5 = r6.a((java.lang.String) r5)
        L_0x0056:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.presentation.base.SNSViewModel.getString(java.lang.String, kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final b.c getStrings() {
        b.c cVar = this._strings;
        if (cVar != null) {
            return cVar;
        }
        if (!com.sumsub.sns.core.common.b0.f33428a.isDebug()) {
            wg.a.b(com.sumsub.log.a.f32454a, c.a(this), "Accessing strings before onPrepared()", (Throwable) null, 4, (Object) null);
            return new b.c((Map) null, (List) null, 3, (DefaultConstructorMarker) null);
        }
        throw new IllegalStateException("Accessing strings before onPrepared()".toString());
    }

    @NotNull
    public final l0<SNSViewModelInternalState> getViewModelInternalState() {
        return this.viewModelInternalState;
    }

    @NotNull
    public b0<T> getViewState() {
        return this.viewState;
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        t.a.a(this.updateStateQueue, (CancellationException) null, 1, (Object) null);
    }

    public void onHandleError(@NotNull n nVar) {
        com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
        String a10 = c.a(this);
        wg.a.a(aVar, a10, "Handle error: " + nVar, (Throwable) null, 4, (Object) null);
        if (nVar instanceof n.c) {
            onLoad();
        } else if (nVar instanceof n.b) {
            onLoad();
        } else if (nVar instanceof n.a) {
            onCancel(new SNSCompletionResult.AbnormalTermination(nVar.a()));
        }
    }

    public final void onLinkClicked(@NotNull String str) {
        try {
            com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
            String a10 = c.a(this);
            wg.a.a(aVar, a10, "An user has clicked on " + str, (Throwable) null, 4, (Object) null);
            if (Intrinsics.a(str, "support")) {
                fireEvent(ShowSupportEvent.INSTANCE);
            } else {
                fireEvent(new OpenUrlEvent(str));
            }
        } catch (Throwable th2) {
            com.sumsub.log.a.f32454a.e(c.a(this), "onLinkClicked", th2);
        }
    }

    /* access modifiers changed from: protected */
    public void onLoad() {
    }

    /* access modifiers changed from: protected */
    public void onPrepared() {
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final <T> java.lang.Object runWithProgressIndicator(long r5, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super kotlin.coroutines.d<? super T>, ? extends java.lang.Object> r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super T> r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof com.sumsub.sns.core.presentation.base.SNSViewModel$runWithProgressIndicator$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.sumsub.sns.core.presentation.base.SNSViewModel$runWithProgressIndicator$1 r0 = (com.sumsub.sns.core.presentation.base.SNSViewModel$runWithProgressIndicator$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.core.presentation.base.SNSViewModel$runWithProgressIndicator$1 r0 = new com.sumsub.sns.core.presentation.base.SNSViewModel$runWithProgressIndicator$1
            r0.<init>(r4, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x003d
            if (r2 != r3) goto L_0x0035
            java.lang.Object r5 = r0.L$2
            java.lang.Runnable r5 = (java.lang.Runnable) r5
            java.lang.Object r6 = r0.L$1
            android.os.Handler r6 = (android.os.Handler) r6
            java.lang.Object r7 = r0.L$0
            com.sumsub.sns.core.presentation.base.SNSViewModel r7 = (com.sumsub.sns.core.presentation.base.SNSViewModel) r7
            sk.u.b(r8)
            goto L_0x0064
        L_0x0035:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x003d:
            sk.u.b(r8)
            android.os.Handler r8 = new android.os.Handler
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            r8.<init>(r2)
            mh.a r2 = new mh.a
            r2.<init>(r4)
            r8.postDelayed(r2, r5)
            r0.L$0 = r4
            r0.L$1 = r8
            r0.L$2 = r2
            r0.label = r3
            java.lang.Object r5 = r7.invoke(r0)
            if (r5 != r1) goto L_0x0060
            return r1
        L_0x0060:
            r7 = r4
            r6 = r8
            r8 = r5
            r5 = r2
        L_0x0064:
            r6.removeCallbacks(r5)
            mh.b r5 = new mh.b
            r5.<init>(r7)
            r6.post(r5)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.presentation.base.SNSViewModel.runWithProgressIndicator(long, kotlin.jvm.functions.Function1, kotlin.coroutines.d):java.lang.Object");
    }

    public final boolean shouldHideLogo() {
        return this.viewModelInternalState.getValue().getHideLogo();
    }

    public final void showProgress(boolean z10) {
        fireEvent(new ShowProgressEvent(z10));
    }

    public final void throwError(n nVar) {
        boolean z10;
        Throwable a10;
        if (!Intrinsics.a(this.isAttachedToFragment, Boolean.FALSE)) {
            String str = null;
            com.sumsub.log.a.f32454a.e(c.a(this), "An error happened", nVar != null ? nVar.a() : null);
            boolean z11 = true;
            if (nVar instanceof n.c) {
                z10 = true;
            } else {
                z10 = nVar instanceof n.a;
            }
            if (!z10) {
                z11 = nVar instanceof n.b;
            }
            if (z11 && (a10 = nVar.a()) != null) {
                y1 unused = k.d(v0.a(this), m2.f43810a, (o0) null, new SNSViewModel$throwError$1$1(a10, (kotlin.coroutines.d<? super SNSViewModel$throwError$1$1>) null), 2, (Object) null);
            }
            b.c cVar = this._strings;
            if (cVar != null) {
                str = cVar.a("sns_alert_action_ok");
            }
            fireEvent(new ErrorEvent(nVar, str));
        }
    }

    /* access modifiers changed from: protected */
    public final void updateState(boolean z10, @NotNull Function2<? super T, ? super kotlin.coroutines.d<? super T>, ? extends Object> function2) {
        if (z10) {
            SNSViewModelState currentState = currentState();
            assertStateNotNull(currentState);
            y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new SNSViewModel$updateState$1(this, function2, currentState, (kotlin.coroutines.d<? super SNSViewModel$updateState$1>) null), 3, (Object) null);
            return;
        }
        this.updateStateQueue.k(function2);
    }

    @Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0018\u0010\u0019J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/SNSViewModel$FinishEvent;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/sumsub/sns/core/common/o;", "reason", "Lcom/sumsub/sns/core/common/o;", "getReason", "()Lcom/sumsub/sns/core/common/o;", "payload", "Ljava/lang/Object;", "getPayload", "()Ljava/lang/Object;", "", "delay", "Ljava/lang/Long;", "getDelay", "()Ljava/lang/Long;", "<init>", "(Lcom/sumsub/sns/core/common/o;Ljava/lang/Object;Ljava/lang/Long;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
    public static final class FinishEvent implements SNSViewModelEvent {
        private final Long delay;
        private final Object payload;
        @NotNull
        private final o reason;

        public FinishEvent() {
            this((o) null, (Object) null, (Long) null, 7, (DefaultConstructorMarker) null);
        }

        public FinishEvent(@NotNull o oVar, Object obj, Long l10) {
            this.reason = oVar;
            this.payload = obj;
            this.delay = l10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FinishEvent)) {
                return false;
            }
            FinishEvent finishEvent = (FinishEvent) obj;
            return Intrinsics.a(this.reason, finishEvent.reason) && Intrinsics.a(this.payload, finishEvent.payload) && Intrinsics.a(this.delay, finishEvent.delay);
        }

        public final Long getDelay() {
            return this.delay;
        }

        public final Object getPayload() {
            return this.payload;
        }

        @NotNull
        public final o getReason() {
            return this.reason;
        }

        public int hashCode() {
            int hashCode = this.reason.hashCode() * 31;
            Object obj = this.payload;
            int i10 = 0;
            int hashCode2 = (hashCode + (obj == null ? 0 : obj.hashCode())) * 31;
            Long l10 = this.delay;
            if (l10 != null) {
                i10 = l10.hashCode();
            }
            return hashCode2 + i10;
        }

        @NotNull
        public String toString() {
            return "FinishEvent(reason=" + this.reason + ", payload=" + this.payload + ", delay=" + this.delay + ')';
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ FinishEvent(o oVar, Object obj, Long l10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? o.c.f33521a : oVar, (i10 & 2) != 0 ? null : obj, (i10 & 4) != 0 ? null : l10);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0016\u0010\u0017J5\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0004\u0010\u0011R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelInternalState;", "", "", "hideLogo", "isPrepared", "", "poweredByText", "progressText", "copy", "", "toString", "", "hashCode", "other", "equals", "Z", "getHideLogo", "()Z", "Ljava/lang/CharSequence;", "getPoweredByText", "()Ljava/lang/CharSequence;", "getProgressText", "<init>", "(ZZLjava/lang/CharSequence;Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
    public static final class SNSViewModelInternalState {
        private final boolean hideLogo;
        private final boolean isPrepared;
        private final CharSequence poweredByText;
        private final CharSequence progressText;

        public SNSViewModelInternalState() {
            this(false, false, (CharSequence) null, (CharSequence) null, 15, (DefaultConstructorMarker) null);
        }

        public SNSViewModelInternalState(boolean z10, boolean z11, CharSequence charSequence, CharSequence charSequence2) {
            this.hideLogo = z10;
            this.isPrepared = z11;
            this.poweredByText = charSequence;
            this.progressText = charSequence2;
        }

        public static /* synthetic */ SNSViewModelInternalState copy$default(SNSViewModelInternalState sNSViewModelInternalState, boolean z10, boolean z11, CharSequence charSequence, CharSequence charSequence2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = sNSViewModelInternalState.hideLogo;
            }
            if ((i10 & 2) != 0) {
                z11 = sNSViewModelInternalState.isPrepared;
            }
            if ((i10 & 4) != 0) {
                charSequence = sNSViewModelInternalState.poweredByText;
            }
            if ((i10 & 8) != 0) {
                charSequence2 = sNSViewModelInternalState.progressText;
            }
            return sNSViewModelInternalState.copy(z10, z11, charSequence, charSequence2);
        }

        @NotNull
        public final SNSViewModelInternalState copy(boolean z10, boolean z11, CharSequence charSequence, CharSequence charSequence2) {
            return new SNSViewModelInternalState(z10, z11, charSequence, charSequence2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SNSViewModelInternalState)) {
                return false;
            }
            SNSViewModelInternalState sNSViewModelInternalState = (SNSViewModelInternalState) obj;
            return this.hideLogo == sNSViewModelInternalState.hideLogo && this.isPrepared == sNSViewModelInternalState.isPrepared && Intrinsics.a(this.poweredByText, sNSViewModelInternalState.poweredByText) && Intrinsics.a(this.progressText, sNSViewModelInternalState.progressText);
        }

        public final boolean getHideLogo() {
            return this.hideLogo;
        }

        public final CharSequence getPoweredByText() {
            return this.poweredByText;
        }

        public final CharSequence getProgressText() {
            return this.progressText;
        }

        public int hashCode() {
            boolean z10 = this.hideLogo;
            boolean z11 = true;
            if (z10) {
                z10 = true;
            }
            int i10 = (z10 ? 1 : 0) * true;
            boolean z12 = this.isPrepared;
            if (!z12) {
                z11 = z12;
            }
            int i11 = (i10 + (z11 ? 1 : 0)) * 31;
            CharSequence charSequence = this.poweredByText;
            int i12 = 0;
            int hashCode = (i11 + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
            CharSequence charSequence2 = this.progressText;
            if (charSequence2 != null) {
                i12 = charSequence2.hashCode();
            }
            return hashCode + i12;
        }

        public final boolean isPrepared() {
            return this.isPrepared;
        }

        @NotNull
        public String toString() {
            return "SNSViewModelInternalState(hideLogo=" + this.hideLogo + ", isPrepared=" + this.isPrepared + ", poweredByText=" + this.poweredByText + ", progressText=" + this.progressText + ')';
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ SNSViewModelInternalState(boolean z10, boolean z11, CharSequence charSequence, CharSequence charSequence2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? null : charSequence, (i10 & 8) != 0 ? null : charSequence2);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u000b\b\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0017\u0010\u0018J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012¨\u0006\u0019"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/SNSViewModel$ShowPermissionDialog;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "", "toString", "", "hashCode", "", "other", "", "equals", "dialogId", "I", "getDialogId", "()I", "", "message", "Ljava/lang/CharSequence;", "getMessage", "()Ljava/lang/CharSequence;", "positiveButton", "getPositiveButton", "negativeButton", "getNegativeButton", "<init>", "(ILjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
    public static final class ShowPermissionDialog implements SNSViewModelEvent {
        private final int dialogId;
        private final CharSequence message;
        private final CharSequence negativeButton;
        private final CharSequence positiveButton;

        public ShowPermissionDialog(int i10, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
            this.dialogId = i10;
            this.message = charSequence;
            this.positiveButton = charSequence2;
            this.negativeButton = charSequence3;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ShowPermissionDialog)) {
                return false;
            }
            ShowPermissionDialog showPermissionDialog = (ShowPermissionDialog) obj;
            return this.dialogId == showPermissionDialog.dialogId && Intrinsics.a(this.message, showPermissionDialog.message) && Intrinsics.a(this.positiveButton, showPermissionDialog.positiveButton) && Intrinsics.a(this.negativeButton, showPermissionDialog.negativeButton);
        }

        public final int getDialogId() {
            return this.dialogId;
        }

        public final CharSequence getMessage() {
            return this.message;
        }

        public final CharSequence getNegativeButton() {
            return this.negativeButton;
        }

        public final CharSequence getPositiveButton() {
            return this.positiveButton;
        }

        public int hashCode() {
            int i10 = this.dialogId * 31;
            CharSequence charSequence = this.message;
            int i11 = 0;
            int hashCode = (i10 + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
            CharSequence charSequence2 = this.positiveButton;
            int hashCode2 = (hashCode + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
            CharSequence charSequence3 = this.negativeButton;
            if (charSequence3 != null) {
                i11 = charSequence3.hashCode();
            }
            return hashCode2 + i11;
        }

        @NotNull
        public String toString() {
            return "ShowPermissionDialog(dialogId=" + this.dialogId + ", message=" + this.message + ", positiveButton=" + this.positiveButton + ", negativeButton=" + this.negativeButton + ')';
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ ShowPermissionDialog(int i10, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? 0 : i10, charSequence, charSequence2, charSequence3);
        }
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object getStrings(@org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super com.sumsub.sns.core.data.source.dynamic.b.c> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.sumsub.sns.core.presentation.base.SNSViewModel$getStrings$1
            if (r0 == 0) goto L_0x0013
            r0 = r5
            com.sumsub.sns.core.presentation.base.SNSViewModel$getStrings$1 r0 = (com.sumsub.sns.core.presentation.base.SNSViewModel$getStrings$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.core.presentation.base.SNSViewModel$getStrings$1 r0 = new com.sumsub.sns.core.presentation.base.SNSViewModel$getStrings$1
            r0.<init>(r4, r5)
        L_0x0018:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            java.lang.Object r0 = r0.L$0
            com.sumsub.sns.core.presentation.base.SNSViewModel r0 = (com.sumsub.sns.core.presentation.base.SNSViewModel) r0
            sk.u.b(r5)
            goto L_0x0044
        L_0x002d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L_0x0035:
            sk.u.b(r5)
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r5 = r4.assertStringsNotNull(r0)
            if (r5 != r1) goto L_0x0043
            return r1
        L_0x0043:
            r0 = r4
        L_0x0044:
            com.sumsub.sns.core.data.source.dynamic.b$c r5 = r0.getStrings()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.presentation.base.SNSViewModel.getStrings(kotlin.coroutines.d):java.lang.Object");
    }

    public final void throwError(@NotNull Throwable th2, Object obj) {
        n a10 = m.a(th2, obj);
        if (a10 != null) {
            throwError(a10);
        }
    }
}
