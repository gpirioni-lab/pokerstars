package com.sumsub.sns.camera.video.presentation;

import android.os.CountDownTimer;
import androidx.lifecycle.v0;
import com.google.android.exoplayer2.C;
import com.google.firebase.remoteconfig.RemoteConfigComponent;
import com.sumsub.sns.core.common.ExtensionsKt;
import com.sumsub.sns.core.common.o;
import com.sumsub.sns.core.domain.j;
import com.sumsub.sns.core.domain.m;
import com.sumsub.sns.core.domain.model.a;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import java.io.File;
import java.util.Arrays;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.s0;
import ln.m0;
import ln.o0;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0006\u000b\u0006\u0004#\u000e\rB'\u0012\u0006\u0010\u0011\u001a\u00020\u000f\u0012\u0006\u0010\u0014\u001a\u00020\u0012\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0014J\b\u0010\u0006\u001a\u00020\u0002H\u0014J\b\u0010\u0007\u001a\u00020\u0003H\u0014J\u001a\u0010\u000b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\bJ\u0006\u0010\u000b\u001a\u00020\u0003J\u0006\u0010\f\u001a\u00020\u0003J\u0006\u0010\r\u001a\u00020\u0003J\u0006\u0010\u000e\u001a\u00020\u0003R\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0013R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\u0016R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001b¨\u0006$"}, d2 = {"Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel;", "Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$d;", "", "c", "onCleared", "b", "onPrepared", "", "idDocSetType", "type", "a", "f", "e", "d", "Lcom/sumsub/sns/core/domain/j;", "Lcom/sumsub/sns/core/domain/j;", "createNewFileUseCase", "Lcom/sumsub/sns/core/domain/m;", "Lcom/sumsub/sns/core/domain/m;", "getConfigUseCase", "Landroid/os/CountDownTimer;", "Landroid/os/CountDownTimer;", "timer", "Ljava/lang/String;", "phrase", "Ljava/io/File;", "Ljava/io/File;", "file", "Lcom/sumsub/sns/core/data/source/common/a;", "commonRepository", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "dataRepository", "<init>", "(Lcom/sumsub/sns/core/domain/j;Lcom/sumsub/sns/core/domain/m;Lcom/sumsub/sns/core/data/source/common/a;Lcom/sumsub/sns/core/data/source/dynamic/b;)V", "State", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class SNSVideoSelfieViewModel extends SNSViewModel<d> {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final a f33231f = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final com.sumsub.sns.core.domain.j f33232a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final com.sumsub.sns.core.domain.m f33233b;

    /* renamed from: c  reason: collision with root package name */
    private CountDownTimer f33234c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public String f33235d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public File f33236e;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$State;", "", "(Ljava/lang/String;I)V", "Countdown", "Recording", "Done", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum State {
        Countdown,
        Recording,
        Done
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\t\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0000XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0000XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0000XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0000XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0000XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004¨\u0006\u000b"}, d2 = {"Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$a;", "", "", "COUNTDOWN_PERIOD", "J", "COUNT_DOWN_DURATION", "DONE_DURATAION", "MILLIS_IN_SEC", "RECORD_DURATAION", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$b;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "<init>", "()V", "a", "b", "c", "d", "Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$b$a;", "Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$b$b;", "Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$b$c;", "Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$b$d;", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static abstract class b implements SNSViewModel.SNSViewModelEvent {

        @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$b$a;", "Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$b;", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$c;", "a", "Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$c;", "b", "()Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$c;", "result", "<init>", "(Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$c;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
        public static final class a extends b {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            private final c f33237a;

            public a(@NotNull c cVar) {
                super((DefaultConstructorMarker) null);
                this.f33237a = cVar;
            }

            @NotNull
            public final c b() {
                return this.f33237a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics.a(this.f33237a, ((a) obj).f33237a);
            }

            public int hashCode() {
                return this.f33237a.hashCode();
            }

            @NotNull
            public String toString() {
                return "ResultObtained(result=" + this.f33237a + ')';
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$b$b;", "Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$b;", "", "toString", "", "hashCode", "", "other", "", "equals", "Ljava/io/File;", "a", "Ljava/io/File;", "b", "()Ljava/io/File;", "file", "<init>", "(Ljava/io/File;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
        /* renamed from: com.sumsub.sns.camera.video.presentation.SNSVideoSelfieViewModel$b$b  reason: collision with other inner class name */
        public static final class C0529b extends b {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            private final File f33238a;

            public C0529b(@NotNull File file) {
                super((DefaultConstructorMarker) null);
                this.f33238a = file;
            }

            @NotNull
            public final File b() {
                return this.f33238a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0529b) && Intrinsics.a(this.f33238a, ((C0529b) obj).f33238a);
            }

            public int hashCode() {
                return this.f33238a.hashCode();
            }

            @NotNull
            public String toString() {
                return "StartRecording(file=" + this.f33238a + ')';
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$b$c;", "Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$b;", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
        public static final class c extends b {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            public static final c f33239a = new c();

            private c() {
                super((DefaultConstructorMarker) null);
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\tB\u0011\b\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$b$d;", "Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$b;", "Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$State;", "a", "Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$State;", "()Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$State;", "state", "<init>", "(Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$State;)V", "b", "Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$b$d$a;", "Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$b$d$b;", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
        public static abstract class d extends b {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            private final State f33240a;

            @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$b$d$a;", "Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$b$d;", "Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$State;", "state", "<init>", "(Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$State;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
            public static final class a extends d {
                public a(@NotNull State state) {
                    super(state, (DefaultConstructorMarker) null);
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\u000b"}, d2 = {"Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$b$d$b;", "Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$b$d;", "", "b", "J", "()J", "ms", "Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$State;", "state", "<init>", "(Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$State;J)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
            /* renamed from: com.sumsub.sns.camera.video.presentation.SNSVideoSelfieViewModel$b$d$b  reason: collision with other inner class name */
            public static final class C0530b extends d {

                /* renamed from: b  reason: collision with root package name */
                private final long f33241b;

                public C0530b(@NotNull State state, long j10) {
                    super(state, (DefaultConstructorMarker) null);
                    this.f33241b = j10;
                }

                public final long b() {
                    return this.f33241b;
                }
            }

            private d(State state) {
                super((DefaultConstructorMarker) null);
                this.f33240a = state;
            }

            public /* synthetic */ d(State state, DefaultConstructorMarker defaultConstructorMarker) {
                this(state);
            }

            @NotNull
            public final State a() {
                return this.f33240a;
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\u0006\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$c;", "", "", "toString", "", "hashCode", "other", "", "equals", "Ljava/io/File;", "a", "Ljava/io/File;", "c", "()Ljava/io/File;", "file", "b", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "phrase", "<init>", "(Ljava/io/File;Ljava/lang/String;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class c {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final File f33242a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final String f33243b;

        public c(@NotNull File file, @NotNull String str) {
            this.f33242a = file;
            this.f33243b = str;
        }

        @NotNull
        public final File c() {
            return this.f33242a;
        }

        @NotNull
        public final String d() {
            return this.f33243b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.a(this.f33242a, cVar.f33242a) && Intrinsics.a(this.f33243b, cVar.f33243b);
        }

        public int hashCode() {
            return (this.f33242a.hashCode() * 31) + this.f33243b.hashCode();
        }

        @NotNull
        public String toString() {
            return "Result(file=" + this.f33242a + ", phrase=" + this.f33243b + ')';
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$d;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.camera.video.presentation.SNSVideoSelfieViewModel$onCountdownFinished$1", f = "SNSVideoSelfieViewModel.kt", l = {}, m = "invokeSuspend")
    static final class f extends kotlin.coroutines.jvm.internal.l implements Function2<d, kotlin.coroutines.d<? super d>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f33252a;

        /* renamed from: b  reason: collision with root package name */
        /* synthetic */ Object f33253b;

        f(kotlin.coroutines.d<? super f> dVar) {
            super(2, dVar);
        }

        /* renamed from: a */
        public final Object invoke(@NotNull d dVar, kotlin.coroutines.d<? super d> dVar2) {
            return ((f) create(dVar, dVar2)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            f fVar = new f(dVar);
            fVar.f33253b = obj;
            return fVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f33252a == 0) {
                u.b(obj);
                return d.a((d) this.f33253b, (e) null, State.Recording, 1, (Object) null);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.camera.video.presentation.SNSVideoSelfieViewModel$onCountdownFinished$2", f = "SNSVideoSelfieViewModel.kt", l = {93}, m = "invokeSuspend")
    static final class g extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        Object f33254a;

        /* renamed from: b  reason: collision with root package name */
        int f33255b;

        /* renamed from: c  reason: collision with root package name */
        private /* synthetic */ Object f33256c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ SNSVideoSelfieViewModel f33257d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(SNSVideoSelfieViewModel sNSVideoSelfieViewModel, kotlin.coroutines.d<? super g> dVar) {
            super(2, dVar);
            this.f33257d = sNSVideoSelfieViewModel;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((g) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            g gVar = new g(this.f33257d, dVar);
            gVar.f33256c = obj;
            return gVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            m0 m0Var;
            SNSVideoSelfieViewModel sNSVideoSelfieViewModel;
            Object f10 = d.f();
            int i10 = this.f33255b;
            if (i10 == 0) {
                u.b(obj);
                m0Var = (m0) this.f33256c;
                String str = UUID.randomUUID().toString() + ".mp4";
                wg.a.a(com.sumsub.log.a.f32454a, com.sumsub.log.c.a(m0Var), "File name is " + str, (Throwable) null, 4, (Object) null);
                SNSVideoSelfieViewModel sNSVideoSelfieViewModel2 = this.f33257d;
                com.sumsub.sns.core.domain.j a10 = sNSVideoSelfieViewModel2.f33232a;
                j.a aVar = new j.a(str);
                this.f33256c = m0Var;
                this.f33254a = sNSVideoSelfieViewModel2;
                this.f33255b = 1;
                obj = a10.a(aVar, this);
                if (obj == f10) {
                    return f10;
                }
                sNSVideoSelfieViewModel = sNSVideoSelfieViewModel2;
            } else if (i10 == 1) {
                sNSVideoSelfieViewModel = (SNSVideoSelfieViewModel) this.f33254a;
                m0Var = (m0) this.f33256c;
                try {
                    u.b(obj);
                } catch (Exception e10) {
                    com.sumsub.log.a.f32454a.e(com.sumsub.log.c.a(m0Var), "An error while creating new video selfie file...", e10);
                    SNSViewModel.finish$default(this.f33257d, (o) null, (Object) null, (Long) null, 7, (Object) null);
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sNSVideoSelfieViewModel.f33236e = (File) obj;
            SNSVideoSelfieViewModel sNSVideoSelfieViewModel3 = this.f33257d;
            sNSVideoSelfieViewModel3.fireEvent(new b.C0529b(sNSVideoSelfieViewModel3.f33236e));
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\u0007"}, d2 = {"com/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$h", "Landroid/os/CountDownTimer;", "", "millisUntilFinished", "", "onTick", "onFinish", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class h extends CountDownTimer {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SNSVideoSelfieViewModel f33258a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        h(SNSVideoSelfieViewModel sNSVideoSelfieViewModel) {
            super(6600, 50);
            this.f33258a = sNSVideoSelfieViewModel;
        }

        public void onFinish() {
            this.f33258a.fireEvent(new b.d.a(State.Recording));
        }

        public void onTick(long j10) {
            this.f33258a.fireEvent(new b.d.C0530b(State.Recording, j10));
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$d;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.camera.video.presentation.SNSVideoSelfieViewModel$onPrepared$1", f = "SNSVideoSelfieViewModel.kt", l = {49, 50, 51, 52, 53}, m = "invokeSuspend")
    static final class i extends kotlin.coroutines.jvm.internal.l implements Function2<d, kotlin.coroutines.d<? super d>, Object> {

        /* renamed from: a  reason: collision with root package name */
        Object f33259a;

        /* renamed from: b  reason: collision with root package name */
        Object f33260b;

        /* renamed from: c  reason: collision with root package name */
        Object f33261c;

        /* renamed from: d  reason: collision with root package name */
        Object f33262d;

        /* renamed from: e  reason: collision with root package name */
        Object f33263e;

        /* renamed from: f  reason: collision with root package name */
        int f33264f;

        /* renamed from: g  reason: collision with root package name */
        /* synthetic */ Object f33265g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ SNSVideoSelfieViewModel f33266h;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        i(SNSVideoSelfieViewModel sNSVideoSelfieViewModel, kotlin.coroutines.d<? super i> dVar) {
            super(2, dVar);
            this.f33266h = sNSVideoSelfieViewModel;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull d dVar, kotlin.coroutines.d<? super d> dVar2) {
            return ((i) create(dVar, dVar2)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            i iVar = new i(this.f33266h, dVar);
            iVar.f33265g = obj;
            return iVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:24:0x00f0 A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:25:0x00f1  */
        /* JADX WARNING: Removed duplicated region for block: B:28:0x0110 A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:29:0x0111  */
        /* JADX WARNING: Removed duplicated region for block: B:32:0x0130 A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:33:0x0131  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r19) {
            /*
                r18 = this;
                r0 = r18
                java.lang.Object r1 = vk.d.f()
                int r2 = r0.f33264f
                r3 = 5
                r4 = 4
                r5 = 3
                r6 = 1
                r7 = 2
                if (r2 == 0) goto L_0x009f
                if (r2 == r6) goto L_0x0090
                if (r2 == r7) goto L_0x007e
                if (r2 == r5) goto L_0x0064
                if (r2 == r4) goto L_0x0045
                if (r2 != r3) goto L_0x003d
                java.lang.Object r1 = r0.f33263e
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                java.lang.Object r2 = r0.f33262d
                java.lang.CharSequence r2 = (java.lang.CharSequence) r2
                java.lang.Object r3 = r0.f33261c
                java.lang.CharSequence r3 = (java.lang.CharSequence) r3
                java.lang.Object r4 = r0.f33260b
                java.lang.CharSequence r4 = (java.lang.CharSequence) r4
                java.lang.Object r5 = r0.f33259a
                com.sumsub.sns.camera.video.presentation.SNSVideoSelfieViewModel$e r5 = (com.sumsub.sns.camera.video.presentation.SNSVideoSelfieViewModel.e) r5
                java.lang.Object r6 = r0.f33265g
                com.sumsub.sns.camera.video.presentation.SNSVideoSelfieViewModel$d r6 = (com.sumsub.sns.camera.video.presentation.SNSVideoSelfieViewModel.d) r6
                sk.u.b(r19)
                r13 = r1
                r12 = r2
                r11 = r3
                r10 = r4
                r8 = r5
                r3 = r19
                goto L_0x0136
            L_0x003d:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
            L_0x0045:
                java.lang.Object r2 = r0.f33262d
                java.lang.CharSequence r2 = (java.lang.CharSequence) r2
                java.lang.Object r4 = r0.f33261c
                java.lang.CharSequence r4 = (java.lang.CharSequence) r4
                java.lang.Object r5 = r0.f33260b
                java.lang.CharSequence r5 = (java.lang.CharSequence) r5
                java.lang.Object r6 = r0.f33259a
                com.sumsub.sns.camera.video.presentation.SNSVideoSelfieViewModel$e r6 = (com.sumsub.sns.camera.video.presentation.SNSVideoSelfieViewModel.e) r6
                java.lang.Object r8 = r0.f33265g
                com.sumsub.sns.camera.video.presentation.SNSVideoSelfieViewModel$d r8 = (com.sumsub.sns.camera.video.presentation.SNSVideoSelfieViewModel.d) r8
                sk.u.b(r19)
                r9 = r8
                r8 = r6
                r6 = r5
                r5 = r4
                r4 = r19
                goto L_0x0116
            L_0x0064:
                java.lang.Object r2 = r0.f33261c
                java.lang.CharSequence r2 = (java.lang.CharSequence) r2
                java.lang.Object r5 = r0.f33260b
                java.lang.CharSequence r5 = (java.lang.CharSequence) r5
                java.lang.Object r6 = r0.f33259a
                com.sumsub.sns.camera.video.presentation.SNSVideoSelfieViewModel$e r6 = (com.sumsub.sns.camera.video.presentation.SNSVideoSelfieViewModel.e) r6
                java.lang.Object r8 = r0.f33265g
                com.sumsub.sns.camera.video.presentation.SNSVideoSelfieViewModel$d r8 = (com.sumsub.sns.camera.video.presentation.SNSVideoSelfieViewModel.d) r8
                sk.u.b(r19)
                r9 = r8
                r8 = r6
                r6 = r5
                r5 = r19
                goto L_0x00f8
            L_0x007e:
                java.lang.Object r2 = r0.f33260b
                java.lang.CharSequence r2 = (java.lang.CharSequence) r2
                java.lang.Object r6 = r0.f33259a
                com.sumsub.sns.camera.video.presentation.SNSVideoSelfieViewModel$e r6 = (com.sumsub.sns.camera.video.presentation.SNSVideoSelfieViewModel.e) r6
                java.lang.Object r8 = r0.f33265g
                com.sumsub.sns.camera.video.presentation.SNSVideoSelfieViewModel$d r8 = (com.sumsub.sns.camera.video.presentation.SNSVideoSelfieViewModel.d) r8
                sk.u.b(r19)
                r9 = r19
                goto L_0x00da
            L_0x0090:
                java.lang.Object r2 = r0.f33259a
                com.sumsub.sns.camera.video.presentation.SNSVideoSelfieViewModel$e r2 = (com.sumsub.sns.camera.video.presentation.SNSVideoSelfieViewModel.e) r2
                java.lang.Object r6 = r0.f33265g
                com.sumsub.sns.camera.video.presentation.SNSVideoSelfieViewModel$d r6 = (com.sumsub.sns.camera.video.presentation.SNSVideoSelfieViewModel.d) r6
                sk.u.b(r19)
                r8 = r6
                r6 = r19
                goto L_0x00c0
            L_0x009f:
                sk.u.b(r19)
                java.lang.Object r2 = r0.f33265g
                com.sumsub.sns.camera.video.presentation.SNSVideoSelfieViewModel$d r2 = (com.sumsub.sns.camera.video.presentation.SNSVideoSelfieViewModel.d) r2
                com.sumsub.sns.camera.video.presentation.SNSVideoSelfieViewModel$e r8 = r2.d()
                com.sumsub.sns.camera.video.presentation.SNSVideoSelfieViewModel r9 = r0.f33266h
                r0.f33265g = r2
                r0.f33259a = r8
                r0.f33264f = r6
                java.lang.String r6 = "sns_step_SELFIE_recording_header"
                java.lang.Object r6 = r9.getString(r6, r0)
                if (r6 != r1) goto L_0x00bb
                return r1
            L_0x00bb:
                r17 = r8
                r8 = r2
                r2 = r17
            L_0x00c0:
                java.lang.CharSequence r6 = (java.lang.CharSequence) r6
                com.sumsub.sns.camera.video.presentation.SNSVideoSelfieViewModel r9 = r0.f33266h
                r0.f33265g = r8
                r0.f33259a = r2
                r0.f33260b = r6
                r0.f33264f = r7
                java.lang.String r10 = "sns_step_SELFIE_recording_instructions"
                java.lang.Object r9 = r9.getString(r10, r0)
                if (r9 != r1) goto L_0x00d5
                return r1
            L_0x00d5:
                r17 = r6
                r6 = r2
                r2 = r17
            L_0x00da:
                java.lang.CharSequence r9 = (java.lang.CharSequence) r9
                com.sumsub.sns.camera.video.presentation.SNSVideoSelfieViewModel r10 = r0.f33266h
                r0.f33265g = r8
                r0.f33259a = r6
                r0.f33260b = r2
                r0.f33261c = r9
                r0.f33264f = r5
                java.lang.String r5 = "sns_alert_lackOfCameraPermissions"
                java.lang.Object r5 = r10.getString(r5, r0)
                if (r5 != r1) goto L_0x00f1
                return r1
            L_0x00f1:
                r17 = r6
                r6 = r2
                r2 = r9
                r9 = r8
                r8 = r17
            L_0x00f8:
                java.lang.CharSequence r5 = (java.lang.CharSequence) r5
                com.sumsub.sns.camera.video.presentation.SNSVideoSelfieViewModel r10 = r0.f33266h
                r0.f33265g = r9
                r0.f33259a = r8
                r0.f33260b = r6
                r0.f33261c = r2
                r0.f33262d = r5
                r0.f33264f = r4
                java.lang.String r4 = "sns_alert_action_ok"
                java.lang.Object r4 = r10.getString(r4, r0)
                if (r4 != r1) goto L_0x0111
                return r1
            L_0x0111:
                r17 = r5
                r5 = r2
                r2 = r17
            L_0x0116:
                java.lang.CharSequence r4 = (java.lang.CharSequence) r4
                com.sumsub.sns.camera.video.presentation.SNSVideoSelfieViewModel r10 = r0.f33266h
                r0.f33265g = r9
                r0.f33259a = r8
                r0.f33260b = r6
                r0.f33261c = r5
                r0.f33262d = r2
                r0.f33263e = r4
                r0.f33264f = r3
                java.lang.String r3 = "sns_alert_action_settings"
                java.lang.Object r3 = r10.getString(r3, r0)
                if (r3 != r1) goto L_0x0131
                return r1
            L_0x0131:
                r12 = r2
                r13 = r4
                r11 = r5
                r10 = r6
                r6 = r9
            L_0x0136:
                r14 = r3
                java.lang.CharSequence r14 = (java.lang.CharSequence) r14
                r9 = 0
                r15 = 1
                r16 = 0
                com.sumsub.sns.camera.video.presentation.SNSVideoSelfieViewModel$e r1 = com.sumsub.sns.camera.video.presentation.SNSVideoSelfieViewModel.e.a(r8, r9, r10, r11, r12, r13, r14, r15, r16)
                r2 = 0
                com.sumsub.sns.camera.video.presentation.SNSVideoSelfieViewModel$d r1 = com.sumsub.sns.camera.video.presentation.SNSVideoSelfieViewModel.d.a(r6, r1, r2, r7, r2)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.camera.video.presentation.SNSVideoSelfieViewModel.i.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$d;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.camera.video.presentation.SNSVideoSelfieViewModel$onRecordingFinished$1", f = "SNSVideoSelfieViewModel.kt", l = {}, m = "invokeSuspend")
    static final class j extends kotlin.coroutines.jvm.internal.l implements Function2<d, kotlin.coroutines.d<? super d>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f33267a;

        /* renamed from: b  reason: collision with root package name */
        /* synthetic */ Object f33268b;

        j(kotlin.coroutines.d<? super j> dVar) {
            super(2, dVar);
        }

        /* renamed from: a */
        public final Object invoke(@NotNull d dVar, kotlin.coroutines.d<? super d> dVar2) {
            return ((j) create(dVar, dVar2)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            j jVar = new j(dVar);
            jVar.f33268b = obj;
            return jVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f33267a == 0) {
                u.b(obj);
                return d.a((d) this.f33268b, (e) null, State.Done, 1, (Object) null);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\u0007"}, d2 = {"com/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$k", "Landroid/os/CountDownTimer;", "", "millisUntilFinished", "", "onTick", "onFinish", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class k extends CountDownTimer {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SNSVideoSelfieViewModel f33269a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        k(SNSVideoSelfieViewModel sNSVideoSelfieViewModel) {
            super(1000, 1000);
            this.f33269a = sNSVideoSelfieViewModel;
        }

        public void onFinish() {
            this.f33269a.d();
        }

        public void onTick(long j10) {
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.camera.video.presentation.SNSVideoSelfieViewModel$setPhrase$1", f = "SNSVideoSelfieViewModel.kt", l = {61}, m = "invokeSuspend")
    static final class l extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f33270a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ SNSVideoSelfieViewModel f33271b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f33272c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ String f33273d;

        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$d;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.camera.video.presentation.SNSVideoSelfieViewModel$setPhrase$1$1$1", f = "SNSVideoSelfieViewModel.kt", l = {}, m = "invokeSuspend")
        static final class a extends kotlin.coroutines.jvm.internal.l implements Function2<d, kotlin.coroutines.d<? super d>, Object> {

            /* renamed from: a  reason: collision with root package name */
            int f33274a;

            /* renamed from: b  reason: collision with root package name */
            /* synthetic */ Object f33275b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ String f33276c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(String str, kotlin.coroutines.d<? super a> dVar) {
                super(2, dVar);
                this.f33276c = str;
            }

            /* renamed from: a */
            public final Object invoke(@NotNull d dVar, kotlin.coroutines.d<? super d> dVar2) {
                return ((a) create(dVar, dVar2)).invokeSuspend(Unit.f39065a);
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                a aVar = new a(this.f33276c, dVar);
                aVar.f33275b = obj;
                return aVar;
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object unused = d.f();
                if (this.f33274a == 0) {
                    u.b(obj);
                    d dVar = (d) this.f33275b;
                    return d.a(dVar, e.a(dVar.d(), this.f33276c, (CharSequence) null, (CharSequence) null, (CharSequence) null, (CharSequence) null, (CharSequence) null, 62, (Object) null), (State) null, 2, (Object) null);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        l(SNSVideoSelfieViewModel sNSVideoSelfieViewModel, String str, String str2, kotlin.coroutines.d<? super l> dVar) {
            super(2, dVar);
            this.f33271b = sNSVideoSelfieViewModel;
            this.f33272c = str;
            this.f33273d = str2;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((l) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new l(this.f33271b, this.f33272c, this.f33273d, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            a.b bVar;
            com.sumsub.sns.core.data.model.e eVar;
            boolean z10;
            String str;
            Object f10 = d.f();
            int i10 = this.f33270a;
            if (i10 == 0) {
                u.b(obj);
                com.sumsub.sns.core.domain.m c10 = this.f33271b.f33233b;
                m.a aVar = new m.a();
                this.f33270a = 1;
                obj = c10.a(aVar, this);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            if (obj instanceof a.b) {
                bVar = (a.b) obj;
            } else {
                bVar = null;
            }
            if (bVar != null) {
                eVar = (com.sumsub.sns.core.data.model.e) bVar.d();
            } else {
                eVar = null;
            }
            if (eVar != null) {
                s0 s0Var = s0.f39155a;
                String format = String.format("selfiePhrase_%s", Arrays.copyOf(new Object[]{this.f33272c}, 1));
                SNSVideoSelfieViewModel sNSVideoSelfieViewModel = this.f33271b;
                Map<String, String> z11 = eVar.z();
                if (z11 != null) {
                    str = z11.get(format);
                } else {
                    str = null;
                }
                sNSVideoSelfieViewModel.f33235d = str;
            }
            String d10 = this.f33271b.f33235d;
            if (d10 == null || r.E(d10)) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                s0 s0Var2 = s0.f39155a;
                this.f33271b.f33235d = (String) z.E0(s.O0(ExtensionsKt.getByPriority(this.f33271b.getStrings(), String.format("sns_step_%s_recording_readAloudText", Arrays.copyOf(new Object[]{this.f33273d}, 1)), String.format("sns_step_%s_recording_readAloudText", Arrays.copyOf(new Object[]{RemoteConfigComponent.DEFAULTS_FILE_NAME}, 1))), new String[]{";"}, false, 0, 6, (Object) null), kotlin.random.c.f39167a);
            }
            String d11 = this.f33271b.f33235d;
            if (d11 != null) {
                SNSViewModel.updateState$default(this.f33271b, false, new a(d11, (kotlin.coroutines.d<? super a>) null), 1, (Object) null);
            }
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$d;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.camera.video.presentation.SNSVideoSelfieViewModel$startCountdown$1", f = "SNSVideoSelfieViewModel.kt", l = {}, m = "invokeSuspend")
    static final class m extends kotlin.coroutines.jvm.internal.l implements Function2<d, kotlin.coroutines.d<? super d>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f33277a;

        /* renamed from: b  reason: collision with root package name */
        /* synthetic */ Object f33278b;

        m(kotlin.coroutines.d<? super m> dVar) {
            super(2, dVar);
        }

        /* renamed from: a */
        public final Object invoke(@NotNull d dVar, kotlin.coroutines.d<? super d> dVar2) {
            return ((m) create(dVar, dVar2)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            m mVar = new m(dVar);
            mVar.f33278b = obj;
            return mVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f33277a == 0) {
                u.b(obj);
                return d.a((d) this.f33278b, (e) null, State.Countdown, 1, (Object) null);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\u0007"}, d2 = {"com/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$n", "Landroid/os/CountDownTimer;", "", "millisUntilFinished", "", "onTick", "onFinish", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class n extends CountDownTimer {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SNSVideoSelfieViewModel f33279a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        n(SNSVideoSelfieViewModel sNSVideoSelfieViewModel) {
            super(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS, 50);
            this.f33279a = sNSVideoSelfieViewModel;
        }

        public void onFinish() {
            this.f33279a.c();
        }

        public void onTick(long j10) {
            this.f33279a.fireEvent(new b.d.C0530b(State.Countdown, j10));
        }
    }

    public SNSVideoSelfieViewModel(@NotNull com.sumsub.sns.core.domain.j jVar, @NotNull com.sumsub.sns.core.domain.m mVar, @NotNull com.sumsub.sns.core.data.source.common.a aVar, @NotNull com.sumsub.sns.core.data.source.dynamic.b bVar) {
        super(aVar, bVar);
        this.f33232a = jVar;
        this.f33233b = mVar;
        wg.a.a(com.sumsub.log.a.f32454a, com.sumsub.log.c.a(this), "Video Selfie is created", (Throwable) null, 4, (Object) null);
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        a();
    }

    /* access modifiers changed from: protected */
    public void onPrepared() {
        super.onPrepared();
        SNSViewModel.updateState$default(this, false, new i(this, (kotlin.coroutines.d<? super i>) null), 1, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void c() {
        wg.a.c(com.sumsub.log.a.f32454a, com.sumsub.log.c.a(this), "Countdown is finished", (Throwable) null, 4, (Object) null);
        SNSViewModel.updateState$default(this, false, new f((kotlin.coroutines.d<? super f>) null), 1, (Object) null);
        a();
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new g(this, (kotlin.coroutines.d<? super g>) null), 3, (Object) null);
        this.f33234c = new h(this).start();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: b */
    public d getDefaultState() {
        return new d((e) null, (State) null, 3, (DefaultConstructorMarker) null);
    }

    public final void d() {
        com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
        String a10 = com.sumsub.log.c.a(this);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("File is created. File - ");
        File file = this.f33236e;
        sb2.append(file != null ? file.getAbsolutePath() : null);
        wg.a.a(aVar, a10, sb2.toString(), (Throwable) null, 4, (Object) null);
        File file2 = this.f33236e;
        if (file2 != null) {
            String str = this.f33235d;
            if (str == null) {
                str = "";
            }
            fireEvent(new b.a(new c(file2, str)));
        }
    }

    public final void e() {
        wg.a.c(com.sumsub.log.a.f32454a, com.sumsub.log.c.a(this), "Recording is finished", (Throwable) null, 4, (Object) null);
        a();
        fireEvent(b.c.f33239a);
        SNSViewModel.updateState$default(this, false, new j((kotlin.coroutines.d<? super j>) null), 1, (Object) null);
        this.f33234c = new k(this).start();
    }

    public final void f() {
        SNSViewModel.updateState$default(this, false, new m((kotlin.coroutines.d<? super m>) null), 1, (Object) null);
        a();
        this.f33234c = new n(this).start();
    }

    @Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\t\u0010\b\u001a\u00020\u0007HÖ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$d;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;", "Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$e;", "viewText", "Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$State;", "state", "a", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$e;", "d", "()Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$e;", "b", "Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$State;", "c", "()Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$State;", "<init>", "(Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$e;Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$State;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class d implements SNSViewModel.SNSViewModelState {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final e f33244a;

        /* renamed from: b  reason: collision with root package name */
        private final State f33245b;

        public d() {
            this((e) null, (State) null, 3, (DefaultConstructorMarker) null);
        }

        public d(@NotNull e eVar, State state) {
            this.f33244a = eVar;
            this.f33245b = state;
        }

        public static /* synthetic */ d a(d dVar, e eVar, State state, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                eVar = dVar.f33244a;
            }
            if ((i10 & 2) != 0) {
                state = dVar.f33245b;
            }
            return dVar.a(eVar, state);
        }

        @NotNull
        public final d a(@NotNull e eVar, State state) {
            return new d(eVar, state);
        }

        public final State c() {
            return this.f33245b;
        }

        @NotNull
        public final e d() {
            return this.f33244a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Intrinsics.a(this.f33244a, dVar.f33244a) && this.f33245b == dVar.f33245b;
        }

        public int hashCode() {
            int hashCode = this.f33244a.hashCode() * 31;
            State state = this.f33245b;
            return hashCode + (state == null ? 0 : state.hashCode());
        }

        @NotNull
        public String toString() {
            return "ViewState(viewText=" + this.f33244a + ", state=" + this.f33245b + ')';
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ d(e eVar, State state, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? new e((CharSequence) null, (CharSequence) null, (CharSequence) null, (CharSequence) null, (CharSequence) null, (CharSequence) null, 63, (DefaultConstructorMarker) null) : eVar, (i10 & 2) != 0 ? null : state);
        }
    }

    public final void a(String str, String str2) {
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new l(this, str2, str, (kotlin.coroutines.d<? super l>) null), 3, (Object) null);
    }

    @Metadata(bv = {}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\b\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001e\u0010\u001fJQ\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\t\u0010\r\u001a\u00020\fHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u0019\u0010\u0013R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0011\u001a\u0004\b\u001b\u0010\u0013R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0011\u001a\u0004\b\u001d\u0010\u0013¨\u0006 "}, d2 = {"Lcom/sumsub/sns/camera/video/presentation/SNSVideoSelfieViewModel$e;", "", "", "message", "description1", "description2", "lackOfCameraMessage", "lackOfCameraPositive", "lackOfCameraNeutral", "a", "", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/CharSequence;", "l", "()Ljava/lang/CharSequence;", "b", "g", "c", "h", "d", "i", "e", "k", "f", "j", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class e {

        /* renamed from: a  reason: collision with root package name */
        private final CharSequence f33246a;

        /* renamed from: b  reason: collision with root package name */
        private final CharSequence f33247b;

        /* renamed from: c  reason: collision with root package name */
        private final CharSequence f33248c;

        /* renamed from: d  reason: collision with root package name */
        private final CharSequence f33249d;

        /* renamed from: e  reason: collision with root package name */
        private final CharSequence f33250e;

        /* renamed from: f  reason: collision with root package name */
        private final CharSequence f33251f;

        public e() {
            this((CharSequence) null, (CharSequence) null, (CharSequence) null, (CharSequence) null, (CharSequence) null, (CharSequence) null, 63, (DefaultConstructorMarker) null);
        }

        public e(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, CharSequence charSequence5, CharSequence charSequence6) {
            this.f33246a = charSequence;
            this.f33247b = charSequence2;
            this.f33248c = charSequence3;
            this.f33249d = charSequence4;
            this.f33250e = charSequence5;
            this.f33251f = charSequence6;
        }

        public static /* synthetic */ e a(e eVar, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, CharSequence charSequence5, CharSequence charSequence6, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                charSequence = eVar.f33246a;
            }
            if ((i10 & 2) != 0) {
                charSequence2 = eVar.f33247b;
            }
            CharSequence charSequence7 = charSequence2;
            if ((i10 & 4) != 0) {
                charSequence3 = eVar.f33248c;
            }
            CharSequence charSequence8 = charSequence3;
            if ((i10 & 8) != 0) {
                charSequence4 = eVar.f33249d;
            }
            CharSequence charSequence9 = charSequence4;
            if ((i10 & 16) != 0) {
                charSequence5 = eVar.f33250e;
            }
            CharSequence charSequence10 = charSequence5;
            if ((i10 & 32) != 0) {
                charSequence6 = eVar.f33251f;
            }
            return eVar.a(charSequence, charSequence7, charSequence8, charSequence9, charSequence10, charSequence6);
        }

        @NotNull
        public final e a(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, CharSequence charSequence5, CharSequence charSequence6) {
            return new e(charSequence, charSequence2, charSequence3, charSequence4, charSequence5, charSequence6);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return Intrinsics.a(this.f33246a, eVar.f33246a) && Intrinsics.a(this.f33247b, eVar.f33247b) && Intrinsics.a(this.f33248c, eVar.f33248c) && Intrinsics.a(this.f33249d, eVar.f33249d) && Intrinsics.a(this.f33250e, eVar.f33250e) && Intrinsics.a(this.f33251f, eVar.f33251f);
        }

        public final CharSequence g() {
            return this.f33247b;
        }

        public final CharSequence h() {
            return this.f33248c;
        }

        public int hashCode() {
            CharSequence charSequence = this.f33246a;
            int i10 = 0;
            int hashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
            CharSequence charSequence2 = this.f33247b;
            int hashCode2 = (hashCode + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
            CharSequence charSequence3 = this.f33248c;
            int hashCode3 = (hashCode2 + (charSequence3 == null ? 0 : charSequence3.hashCode())) * 31;
            CharSequence charSequence4 = this.f33249d;
            int hashCode4 = (hashCode3 + (charSequence4 == null ? 0 : charSequence4.hashCode())) * 31;
            CharSequence charSequence5 = this.f33250e;
            int hashCode5 = (hashCode4 + (charSequence5 == null ? 0 : charSequence5.hashCode())) * 31;
            CharSequence charSequence6 = this.f33251f;
            if (charSequence6 != null) {
                i10 = charSequence6.hashCode();
            }
            return hashCode5 + i10;
        }

        public final CharSequence i() {
            return this.f33249d;
        }

        public final CharSequence j() {
            return this.f33251f;
        }

        public final CharSequence k() {
            return this.f33250e;
        }

        public final CharSequence l() {
            return this.f33246a;
        }

        @NotNull
        public String toString() {
            return "ViewText(message=" + this.f33246a + ", description1=" + this.f33247b + ", description2=" + this.f33248c + ", lackOfCameraMessage=" + this.f33249d + ", lackOfCameraPositive=" + this.f33250e + ", lackOfCameraNeutral=" + this.f33251f + ')';
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public /* synthetic */ e(java.lang.CharSequence r6, java.lang.CharSequence r7, java.lang.CharSequence r8, java.lang.CharSequence r9, java.lang.CharSequence r10, java.lang.CharSequence r11, int r12, kotlin.jvm.internal.DefaultConstructorMarker r13) {
            /*
                r5 = this;
                r13 = r12 & 1
                r0 = 0
                if (r13 == 0) goto L_0x0007
                r13 = r0
                goto L_0x0008
            L_0x0007:
                r13 = r6
            L_0x0008:
                r6 = r12 & 2
                if (r6 == 0) goto L_0x000e
                r1 = r0
                goto L_0x000f
            L_0x000e:
                r1 = r7
            L_0x000f:
                r6 = r12 & 4
                if (r6 == 0) goto L_0x0015
                r2 = r0
                goto L_0x0016
            L_0x0015:
                r2 = r8
            L_0x0016:
                r6 = r12 & 8
                if (r6 == 0) goto L_0x001c
                r3 = r0
                goto L_0x001d
            L_0x001c:
                r3 = r9
            L_0x001d:
                r6 = r12 & 16
                if (r6 == 0) goto L_0x0023
                r4 = r0
                goto L_0x0024
            L_0x0023:
                r4 = r10
            L_0x0024:
                r6 = r12 & 32
                if (r6 == 0) goto L_0x002a
                r12 = r0
                goto L_0x002b
            L_0x002a:
                r12 = r11
            L_0x002b:
                r6 = r5
                r7 = r13
                r8 = r1
                r9 = r2
                r10 = r3
                r11 = r4
                r6.<init>(r7, r8, r9, r10, r11, r12)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.camera.video.presentation.SNSVideoSelfieViewModel.e.<init>(java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }
    }

    public final void a() {
        CountDownTimer countDownTimer = this.f33234c;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.f33234c = null;
    }
}
