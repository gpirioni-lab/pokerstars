package com.sumsub.sns.prooface.network;

import androidx.annotation.Keep;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.sumsub.log.c;
import com.sumsub.sns.core.b;
import com.sumsub.sns.core.common.SNSSession;
import com.sumsub.sns.core.common.b0;
import com.sumsub.sns.core.common.d0;
import com.sumsub.sns.core.data.listener.TokenExpirationHandler;
import com.sumsub.sns.prooface.data.JcJpBMa05gma4DwTY66mt5XdgOzL;
import com.sumsub.sns.prooface.data.LivenessMessageType;
import com.sumsub.sns.prooface.data.YTz1yFczxr56uhjkcO1YnUZs2F;
import com.sumsub.sns.prooface.data.jhxTtnFdZscKhHSo4;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.n0;
import ln.m0;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import org.jetbrains.annotations.NotNull;
import sk.u;
import wn.n;
import zn.a;

@Metadata(bv = {}, d1 = {"\u0000e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\b\u000b*\u0001)\u0018\u0000 /2\u00020\u0001:\u0003012B5\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\u0006\u0010\u0012\u001a\u00020\u0010\u0012\u0006\u0010\u0016\u001a\u00020\u0013\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\r0\u0017¢\u0006\u0004\b-\u0010.J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u000e\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005J\u0006\u0010\u0007\u001a\u00020\u0002J\u000e\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bR\u0014\u0010\f\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\r0\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010,\u001a\u00020)8\u0002X\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u00063"}, d2 = {"Lcom/sumsub/sns/prooface/network/Liveness3dFaceRepository;", "", "", "wrgwWYmEq4lCRZfeconmk", "JZGsHunypk7G5c2xy2nb0z", "Lcom/sumsub/sns/prooface/network/Liveness3dFaceRepository$iJNefb8LtyDElPoR;", "callback", "rhufr61DvVVf22Pd4Yxnl5Nae", "Lcom/sumsub/sns/prooface/data/YTz1yFczxr56uhjkcO1YnUZs2F;", "message", "Lokhttp3/OkHttpClient;", "Lokhttp3/OkHttpClient;", "httpClient", "", "Ljava/lang/String;", "idDocSetType", "Lcom/sumsub/sns/core/common/SNSSession;", "Lcom/sumsub/sns/core/common/SNSSession;", "session", "Lzn/a;", "B0fr7FxbJnISwe", "Lzn/a;", "json", "Lcom/sumsub/sns/core/b;", "dP9JRAvS2rY2YffRj", "Lcom/sumsub/sns/core/b;", "tokenProvider", "", "ZVOwgrJnWYxfRxrtocAaPD", "I", "reconnectAttempts", "Lokhttp3/WebSocket;", "TP8Es9tZkLy2tCN", "Lokhttp3/WebSocket;", "socket", "BdkkcUeGYWMKu5xpmIL", "Lcom/sumsub/sns/prooface/network/Liveness3dFaceRepository$iJNefb8LtyDElPoR;", "", "LMDG4xnZyTFw6ZNDXezZzRr", "Z", "isClosed", "com/sumsub/sns/prooface/network/Liveness3dFaceRepository$QoFVcIjl0Mw4HXgC", "T8dwhkWqcMeDMnYOfrNt7CixtP", "Lcom/sumsub/sns/prooface/network/Liveness3dFaceRepository$QoFVcIjl0Mw4HXgC;", "listener", "<init>", "(Lokhttp3/OkHttpClient;Ljava/lang/String;Lcom/sumsub/sns/core/common/SNSSession;Lzn/a;Lcom/sumsub/sns/core/b;)V", "Bvolmt2bjWuHe", "iJNefb8LtyDElPoR", "mLLj39FEMvHLx2pTR8Xx", "LivenessRepositoryResult", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
public final class Liveness3dFaceRepository {
    @NotNull
    public static final mLLj39FEMvHLx2pTR8Xx Bvolmt2bjWuHe = new mLLj39FEMvHLx2pTR8Xx((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull
    public final a B0fr7FxbJnISwe;
    /* access modifiers changed from: private */
    public iJNefb8LtyDElPoR BdkkcUeGYWMKu5xpmIL;
    @NotNull
    private final SNSSession JZGsHunypk7G5c2xy2nb0z;
    /* access modifiers changed from: private */
    public boolean LMDG4xnZyTFw6ZNDXezZzRr;
    @NotNull
    private final QoFVcIjl0Mw4HXgC T8dwhkWqcMeDMnYOfrNt7CixtP = new QoFVcIjl0Mw4HXgC(this);
    private WebSocket TP8Es9tZkLy2tCN;
    /* access modifiers changed from: private */
    public int ZVOwgrJnWYxfRxrtocAaPD;
    /* access modifiers changed from: private */
    @NotNull
    public final b<String> dP9JRAvS2rY2YffRj;
    /* access modifiers changed from: private */
    @NotNull
    public final String rhufr61DvVVf22Pd4Yxnl5Nae;
    @NotNull
    private final OkHttpClient wrgwWYmEq4lCRZfeconmk;

    @Keep
    @Metadata(bv = {}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/sumsub/sns/prooface/network/Liveness3dFaceRepository$LivenessRepositoryResult;", "", "<init>", "()V", "iJNefb8LtyDElPoR", "mLLj39FEMvHLx2pTR8Xx", "QoFVcIjl0Mw4HXgC", "qc33DT97QYR3Gh", "o115Hh1pExJ4Ivs6kf", "kMlI2NSD6J3WeVPZ", "GFWaOu9Re1afic", "YTz1yFczxr56uhjkcO1YnUZs2F", "Lcom/sumsub/sns/prooface/network/Liveness3dFaceRepository$LivenessRepositoryResult$iJNefb8LtyDElPoR;", "Lcom/sumsub/sns/prooface/network/Liveness3dFaceRepository$LivenessRepositoryResult$mLLj39FEMvHLx2pTR8Xx;", "Lcom/sumsub/sns/prooface/network/Liveness3dFaceRepository$LivenessRepositoryResult$QoFVcIjl0Mw4HXgC;", "Lcom/sumsub/sns/prooface/network/Liveness3dFaceRepository$LivenessRepositoryResult$qc33DT97QYR3Gh;", "Lcom/sumsub/sns/prooface/network/Liveness3dFaceRepository$LivenessRepositoryResult$o115Hh1pExJ4Ivs6kf;", "Lcom/sumsub/sns/prooface/network/Liveness3dFaceRepository$LivenessRepositoryResult$kMlI2NSD6J3WeVPZ;", "Lcom/sumsub/sns/prooface/network/Liveness3dFaceRepository$LivenessRepositoryResult$GFWaOu9Re1afic;", "Lcom/sumsub/sns/prooface/network/Liveness3dFaceRepository$LivenessRepositoryResult$YTz1yFczxr56uhjkcO1YnUZs2F;", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
    public static abstract class LivenessRepositoryResult {

        @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\t"}, d2 = {"Lcom/sumsub/sns/prooface/network/Liveness3dFaceRepository$LivenessRepositoryResult$GFWaOu9Re1afic;", "Lcom/sumsub/sns/prooface/network/Liveness3dFaceRepository$LivenessRepositoryResult;", "Lcom/sumsub/sns/prooface/data/jhxTtnFdZscKhHSo4;", "wrgwWYmEq4lCRZfeconmk", "Lcom/sumsub/sns/prooface/data/jhxTtnFdZscKhHSo4;", "()Lcom/sumsub/sns/prooface/data/jhxTtnFdZscKhHSo4;", "session", "<init>", "(Lcom/sumsub/sns/prooface/data/jhxTtnFdZscKhHSo4;)V", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
        public static final class GFWaOu9Re1afic extends LivenessRepositoryResult {
            private final jhxTtnFdZscKhHSo4 wrgwWYmEq4lCRZfeconmk;

            public GFWaOu9Re1afic(jhxTtnFdZscKhHSo4 jhxttnfdzsckhhso4) {
                super((DefaultConstructorMarker) null);
                this.wrgwWYmEq4lCRZfeconmk = jhxttnfdzsckhhso4;
            }

            public final jhxTtnFdZscKhHSo4 wrgwWYmEq4lCRZfeconmk() {
                return this.wrgwWYmEq4lCRZfeconmk;
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\t"}, d2 = {"Lcom/sumsub/sns/prooface/network/Liveness3dFaceRepository$LivenessRepositoryResult$QoFVcIjl0Mw4HXgC;", "Lcom/sumsub/sns/prooface/network/Liveness3dFaceRepository$LivenessRepositoryResult;", "", "wrgwWYmEq4lCRZfeconmk", "Ljava/lang/Throwable;", "()Ljava/lang/Throwable;", "e", "<init>", "(Ljava/lang/Throwable;)V", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
        public static final class QoFVcIjl0Mw4HXgC extends LivenessRepositoryResult {
            @NotNull
            private final Throwable wrgwWYmEq4lCRZfeconmk;

            public QoFVcIjl0Mw4HXgC(@NotNull Throwable th2) {
                super((DefaultConstructorMarker) null);
                this.wrgwWYmEq4lCRZfeconmk = th2;
            }

            @NotNull
            public final Throwable wrgwWYmEq4lCRZfeconmk() {
                return this.wrgwWYmEq4lCRZfeconmk;
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/sumsub/sns/prooface/network/Liveness3dFaceRepository$LivenessRepositoryResult$YTz1yFczxr56uhjkcO1YnUZs2F;", "Lcom/sumsub/sns/prooface/network/Liveness3dFaceRepository$LivenessRepositoryResult;", "", "wrgwWYmEq4lCRZfeconmk", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "message", "<init>", "(Ljava/lang/String;)V", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
        public static final class YTz1yFczxr56uhjkcO1YnUZs2F extends LivenessRepositoryResult {
            private final String wrgwWYmEq4lCRZfeconmk;

            public YTz1yFczxr56uhjkcO1YnUZs2F(String str) {
                super((DefaultConstructorMarker) null);
                this.wrgwWYmEq4lCRZfeconmk = str;
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/sumsub/sns/prooface/network/Liveness3dFaceRepository$LivenessRepositoryResult$iJNefb8LtyDElPoR;", "Lcom/sumsub/sns/prooface/network/Liveness3dFaceRepository$LivenessRepositoryResult;", "<init>", "()V", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
        public static final class iJNefb8LtyDElPoR extends LivenessRepositoryResult {
            @NotNull
            public static final iJNefb8LtyDElPoR wrgwWYmEq4lCRZfeconmk = new iJNefb8LtyDElPoR();

            private iJNefb8LtyDElPoR() {
                super((DefaultConstructorMarker) null);
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\t"}, d2 = {"Lcom/sumsub/sns/prooface/network/Liveness3dFaceRepository$LivenessRepositoryResult$kMlI2NSD6J3WeVPZ;", "Lcom/sumsub/sns/prooface/network/Liveness3dFaceRepository$LivenessRepositoryResult;", "Lcom/sumsub/sns/prooface/data/jhxTtnFdZscKhHSo4;", "wrgwWYmEq4lCRZfeconmk", "Lcom/sumsub/sns/prooface/data/jhxTtnFdZscKhHSo4;", "()Lcom/sumsub/sns/prooface/data/jhxTtnFdZscKhHSo4;", "session", "<init>", "(Lcom/sumsub/sns/prooface/data/jhxTtnFdZscKhHSo4;)V", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
        public static final class kMlI2NSD6J3WeVPZ extends LivenessRepositoryResult {
            private final jhxTtnFdZscKhHSo4 wrgwWYmEq4lCRZfeconmk;

            public kMlI2NSD6J3WeVPZ(jhxTtnFdZscKhHSo4 jhxttnfdzsckhhso4) {
                super((DefaultConstructorMarker) null);
                this.wrgwWYmEq4lCRZfeconmk = jhxttnfdzsckhhso4;
            }

            public final jhxTtnFdZscKhHSo4 wrgwWYmEq4lCRZfeconmk() {
                return this.wrgwWYmEq4lCRZfeconmk;
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/sumsub/sns/prooface/network/Liveness3dFaceRepository$LivenessRepositoryResult$mLLj39FEMvHLx2pTR8Xx;", "Lcom/sumsub/sns/prooface/network/Liveness3dFaceRepository$LivenessRepositoryResult;", "Lcom/sumsub/sns/prooface/data/jhxTtnFdZscKhHSo4;", "wrgwWYmEq4lCRZfeconmk", "Lcom/sumsub/sns/prooface/data/jhxTtnFdZscKhHSo4;", "getSession", "()Lcom/sumsub/sns/prooface/data/jhxTtnFdZscKhHSo4;", "session", "<init>", "(Lcom/sumsub/sns/prooface/data/jhxTtnFdZscKhHSo4;)V", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
        public static final class mLLj39FEMvHLx2pTR8Xx extends LivenessRepositoryResult {
            private final jhxTtnFdZscKhHSo4 wrgwWYmEq4lCRZfeconmk;

            public mLLj39FEMvHLx2pTR8Xx(jhxTtnFdZscKhHSo4 jhxttnfdzsckhhso4) {
                super((DefaultConstructorMarker) null);
                this.wrgwWYmEq4lCRZfeconmk = jhxttnfdzsckhhso4;
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/sumsub/sns/prooface/network/Liveness3dFaceRepository$LivenessRepositoryResult$o115Hh1pExJ4Ivs6kf;", "Lcom/sumsub/sns/prooface/network/Liveness3dFaceRepository$LivenessRepositoryResult;", "<init>", "()V", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
        public static final class o115Hh1pExJ4Ivs6kf extends LivenessRepositoryResult {
            @NotNull
            public static final o115Hh1pExJ4Ivs6kf wrgwWYmEq4lCRZfeconmk = new o115Hh1pExJ4Ivs6kf();

            private o115Hh1pExJ4Ivs6kf() {
                super((DefaultConstructorMarker) null);
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\t"}, d2 = {"Lcom/sumsub/sns/prooface/network/Liveness3dFaceRepository$LivenessRepositoryResult$qc33DT97QYR3Gh;", "Lcom/sumsub/sns/prooface/network/Liveness3dFaceRepository$LivenessRepositoryResult;", "Lcom/sumsub/sns/prooface/data/jhxTtnFdZscKhHSo4;", "wrgwWYmEq4lCRZfeconmk", "Lcom/sumsub/sns/prooface/data/jhxTtnFdZscKhHSo4;", "()Lcom/sumsub/sns/prooface/data/jhxTtnFdZscKhHSo4;", "session", "<init>", "(Lcom/sumsub/sns/prooface/data/jhxTtnFdZscKhHSo4;)V", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
        public static final class qc33DT97QYR3Gh extends LivenessRepositoryResult {
            private final jhxTtnFdZscKhHSo4 wrgwWYmEq4lCRZfeconmk;

            public qc33DT97QYR3Gh(jhxTtnFdZscKhHSo4 jhxttnfdzsckhhso4) {
                super((DefaultConstructorMarker) null);
                this.wrgwWYmEq4lCRZfeconmk = jhxttnfdzsckhhso4;
            }

            public final jhxTtnFdZscKhHSo4 wrgwWYmEq4lCRZfeconmk() {
                return this.wrgwWYmEq4lCRZfeconmk;
            }
        }

        private LivenessRepositoryResult() {
        }

        public /* synthetic */ LivenessRepositoryResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\"\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u0018\u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016J \u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000bH\u0016J \u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000bH\u0016¨\u0006\u0013"}, d2 = {"com/sumsub/sns/prooface/network/Liveness3dFaceRepository$QoFVcIjl0Mw4HXgC", "Lokhttp3/WebSocketListener;", "Lokhttp3/WebSocket;", "webSocket", "Lokhttp3/Response;", "response", "", "onOpen", "", "t", "onFailure", "", "text", "onMessage", "", "code", "reason", "onClosed", "onClosing", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
    public static final class QoFVcIjl0Mw4HXgC extends WebSocketListener {
        final /* synthetic */ Liveness3dFaceRepository wrgwWYmEq4lCRZfeconmk;

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public /* synthetic */ class iJNefb8LtyDElPoR {
            public static final /* synthetic */ int[] wrgwWYmEq4lCRZfeconmk;

            static {
                int[] iArr = new int[LivenessMessageType.values().length];
                iArr[LivenessMessageType.livenessSessionStarted.ordinal()] = 1;
                iArr[LivenessMessageType.livenessSessionInProgress.ordinal()] = 2;
                iArr[LivenessMessageType.livenessSessionCompleted.ordinal()] = 3;
                iArr[LivenessMessageType.livenessSessionTerminated.ordinal()] = 4;
                wrgwWYmEq4lCRZfeconmk = iArr;
            }
        }

        QoFVcIjl0Mw4HXgC(Liveness3dFaceRepository liveness3dFaceRepository) {
            this.wrgwWYmEq4lCRZfeconmk = liveness3dFaceRepository;
        }

        public void onClosed(@NotNull WebSocket webSocket, int i10, @NotNull String str) {
            com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
            String a10 = c.a(this);
            wg.a.a(aVar, a10, "Liveness3dFaceRepository.onClosed: code=" + i10 + " reason=" + str, (Throwable) null, 4, (Object) null);
        }

        public void onClosing(@NotNull WebSocket webSocket, int i10, @NotNull String str) {
            com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
            String a10 = c.a(this);
            wg.a.a(aVar, a10, "Liveness3dFaceRepository.onClosing: code=" + i10 + " reason=" + str, (Throwable) null, 4, (Object) null);
            if (i10 == 4001) {
                iJNefb8LtyDElPoR rhufr61DvVVf22Pd4Yxnl5Nae = this.wrgwWYmEq4lCRZfeconmk.BdkkcUeGYWMKu5xpmIL;
                if (rhufr61DvVVf22Pd4Yxnl5Nae != null) {
                    rhufr61DvVVf22Pd4Yxnl5Nae.wrgwWYmEq4lCRZfeconmk(LivenessRepositoryResult.o115Hh1pExJ4Ivs6kf.wrgwWYmEq4lCRZfeconmk);
                }
                this.wrgwWYmEq4lCRZfeconmk.JZGsHunypk7G5c2xy2nb0z();
                return;
            }
            this.wrgwWYmEq4lCRZfeconmk.LMDG4xnZyTFw6ZNDXezZzRr = true;
        }

        public void onFailure(@NotNull WebSocket webSocket, @NotNull Throwable th2, Response response) {
            if (!this.wrgwWYmEq4lCRZfeconmk.LMDG4xnZyTFw6ZNDXezZzRr) {
                com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
                String a10 = c.a(this);
                wg.a.a(aVar, a10, "Liveness3dFaceRepository.onFailure: e=" + th2 + ' ', (Throwable) null, 4, (Object) null);
                iJNefb8LtyDElPoR rhufr61DvVVf22Pd4Yxnl5Nae = this.wrgwWYmEq4lCRZfeconmk.BdkkcUeGYWMKu5xpmIL;
                if (rhufr61DvVVf22Pd4Yxnl5Nae != null) {
                    rhufr61DvVVf22Pd4Yxnl5Nae.wrgwWYmEq4lCRZfeconmk(new LivenessRepositoryResult.QoFVcIjl0Mw4HXgC(th2));
                }
            }
        }

        public void onMessage(@NotNull WebSocket webSocket, @NotNull String str) {
            try {
                a B0fr7FxbJnISwe = this.wrgwWYmEq4lCRZfeconmk.B0fr7FxbJnISwe;
                YTz1yFczxr56uhjkcO1YnUZs2F yTz1yFczxr56uhjkcO1YnUZs2F = (YTz1yFczxr56uhjkcO1YnUZs2F) B0fr7FxbJnISwe.b(n.c(B0fr7FxbJnISwe.a(), n0.n(YTz1yFczxr56uhjkcO1YnUZs2F.class)), str);
                int i10 = iJNefb8LtyDElPoR.wrgwWYmEq4lCRZfeconmk[LivenessMessageType.Companion.wrgwWYmEq4lCRZfeconmk(yTz1yFczxr56uhjkcO1YnUZs2F.rhufr61DvVVf22Pd4Yxnl5Nae()).ordinal()];
                if (i10 == 1) {
                    this.wrgwWYmEq4lCRZfeconmk.ZVOwgrJnWYxfRxrtocAaPD = 0;
                    iJNefb8LtyDElPoR rhufr61DvVVf22Pd4Yxnl5Nae = this.wrgwWYmEq4lCRZfeconmk.BdkkcUeGYWMKu5xpmIL;
                    if (rhufr61DvVVf22Pd4Yxnl5Nae != null) {
                        rhufr61DvVVf22Pd4Yxnl5Nae.wrgwWYmEq4lCRZfeconmk(new LivenessRepositoryResult.kMlI2NSD6J3WeVPZ(yTz1yFczxr56uhjkcO1YnUZs2F.wrgwWYmEq4lCRZfeconmk()));
                    }
                } else if (i10 == 2) {
                    iJNefb8LtyDElPoR rhufr61DvVVf22Pd4Yxnl5Nae2 = this.wrgwWYmEq4lCRZfeconmk.BdkkcUeGYWMKu5xpmIL;
                    if (rhufr61DvVVf22Pd4Yxnl5Nae2 != null) {
                        rhufr61DvVVf22Pd4Yxnl5Nae2.wrgwWYmEq4lCRZfeconmk(new LivenessRepositoryResult.qc33DT97QYR3Gh(yTz1yFczxr56uhjkcO1YnUZs2F.wrgwWYmEq4lCRZfeconmk()));
                    }
                } else if (i10 == 3) {
                    iJNefb8LtyDElPoR rhufr61DvVVf22Pd4Yxnl5Nae3 = this.wrgwWYmEq4lCRZfeconmk.BdkkcUeGYWMKu5xpmIL;
                    if (rhufr61DvVVf22Pd4Yxnl5Nae3 != null) {
                        rhufr61DvVVf22Pd4Yxnl5Nae3.wrgwWYmEq4lCRZfeconmk(new LivenessRepositoryResult.mLLj39FEMvHLx2pTR8Xx(yTz1yFczxr56uhjkcO1YnUZs2F.wrgwWYmEq4lCRZfeconmk()));
                    }
                } else if (i10 != 4) {
                    iJNefb8LtyDElPoR rhufr61DvVVf22Pd4Yxnl5Nae4 = this.wrgwWYmEq4lCRZfeconmk.BdkkcUeGYWMKu5xpmIL;
                    if (rhufr61DvVVf22Pd4Yxnl5Nae4 != null) {
                        rhufr61DvVVf22Pd4Yxnl5Nae4.wrgwWYmEq4lCRZfeconmk(new LivenessRepositoryResult.YTz1yFczxr56uhjkcO1YnUZs2F(str));
                    }
                } else {
                    iJNefb8LtyDElPoR rhufr61DvVVf22Pd4Yxnl5Nae5 = this.wrgwWYmEq4lCRZfeconmk.BdkkcUeGYWMKu5xpmIL;
                    if (rhufr61DvVVf22Pd4Yxnl5Nae5 != null) {
                        rhufr61DvVVf22Pd4Yxnl5Nae5.wrgwWYmEq4lCRZfeconmk(new LivenessRepositoryResult.GFWaOu9Re1afic(yTz1yFczxr56uhjkcO1YnUZs2F.wrgwWYmEq4lCRZfeconmk()));
                    }
                }
            } catch (Exception e10) {
                com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
                String a10 = c.a(this);
                com.sumsub.log.b.b(aVar, a10, "Can't parse liveness message=" + str, e10);
                iJNefb8LtyDElPoR rhufr61DvVVf22Pd4Yxnl5Nae6 = this.wrgwWYmEq4lCRZfeconmk.BdkkcUeGYWMKu5xpmIL;
                if (rhufr61DvVVf22Pd4Yxnl5Nae6 != null) {
                    rhufr61DvVVf22Pd4Yxnl5Nae6.wrgwWYmEq4lCRZfeconmk(new LivenessRepositoryResult.QoFVcIjl0Mw4HXgC(e10));
                }
            }
        }

        public void onOpen(@NotNull WebSocket webSocket, @NotNull Response response) {
            this.wrgwWYmEq4lCRZfeconmk.LMDG4xnZyTFw6ZNDXezZzRr = false;
            Liveness3dFaceRepository liveness3dFaceRepository = this.wrgwWYmEq4lCRZfeconmk;
            liveness3dFaceRepository.wrgwWYmEq4lCRZfeconmk(JcJpBMa05gma4DwTY66mt5XdgOzL.rhufr61DvVVf22Pd4Yxnl5Nae(liveness3dFaceRepository.rhufr61DvVVf22Pd4Yxnl5Nae));
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/sumsub/sns/prooface/network/Liveness3dFaceRepository$iJNefb8LtyDElPoR;", "", "Lcom/sumsub/sns/prooface/network/Liveness3dFaceRepository$LivenessRepositoryResult;", "result", "", "wrgwWYmEq4lCRZfeconmk", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
    public interface iJNefb8LtyDElPoR {
        void wrgwWYmEq4lCRZfeconmk(@NotNull LivenessRepositoryResult livenessRepositoryResult);
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/prooface/network/Liveness3dFaceRepository$mLLj39FEMvHLx2pTR8Xx;", "", "", "MAX_RECONNECT_ATTEMPTS", "I", "<init>", "()V", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
    public static final class mLLj39FEMvHLx2pTR8Xx {
        private mLLj39FEMvHLx2pTR8Xx() {
        }

        public /* synthetic */ mLLj39FEMvHLx2pTR8Xx(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.sns.prooface.network.Liveness3dFaceRepository$updateToken$1$1", f = "Liveness3dFaceRepository.kt", l = {}, m = "invokeSuspend")
    static final class qc33DT97QYR3Gh extends l implements Function2<m0, d<? super Unit>, Object> {
        final /* synthetic */ Liveness3dFaceRepository JZGsHunypk7G5c2xy2nb0z;
        private /* synthetic */ Object rhufr61DvVVf22Pd4Yxnl5Nae;
        int wrgwWYmEq4lCRZfeconmk;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        qc33DT97QYR3Gh(Liveness3dFaceRepository liveness3dFaceRepository, d<? super qc33DT97QYR3Gh> dVar) {
            super(2, dVar);
            this.JZGsHunypk7G5c2xy2nb0z = liveness3dFaceRepository;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            qc33DT97QYR3Gh qc33dt97qyr3gh = new qc33DT97QYR3Gh(this.JZGsHunypk7G5c2xy2nb0z, dVar);
            qc33dt97qyr3gh.rhufr61DvVVf22Pd4Yxnl5Nae = obj;
            return qc33dt97qyr3gh;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.wrgwWYmEq4lCRZfeconmk == 0) {
                u.b(obj);
                m0 m0Var = (m0) this.rhufr61DvVVf22Pd4Yxnl5Nae;
                String str = null;
                try {
                    TokenExpirationHandler tokenExpirationHandler = b0.f33428a.getTokenExpirationHandler();
                    if (tokenExpirationHandler != null) {
                        str = tokenExpirationHandler.onTokenExpired();
                    }
                } catch (Exception e10) {
                    com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
                    String a10 = c.a(m0Var);
                    String message = e10.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    aVar.e(a10, message, e10);
                }
                boolean z10 = true;
                if (str == null || !d0.b(str)) {
                    z10 = false;
                }
                if (z10) {
                    com.sumsub.log.a aVar2 = com.sumsub.log.a.f32454a;
                    String a11 = c.a(m0Var);
                    wg.a.a(aVar2, a11, "Liveness3dFaceRepository.New token is available. Token is " + str, (Throwable) null, 4, (Object) null);
                    this.JZGsHunypk7G5c2xy2nb0z.dP9JRAvS2rY2YffRj.a(str);
                    this.JZGsHunypk7G5c2xy2nb0z.wrgwWYmEq4lCRZfeconmk();
                }
                return Unit.f39065a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        /* renamed from: wrgwWYmEq4lCRZfeconmk */
        public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
            return ((qc33DT97QYR3Gh) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }
    }

    public Liveness3dFaceRepository(@NotNull OkHttpClient okHttpClient, @NotNull String str, @NotNull SNSSession sNSSession, @NotNull a aVar, @NotNull b<String> bVar) {
        this.wrgwWYmEq4lCRZfeconmk = okHttpClient;
        this.rhufr61DvVVf22Pd4Yxnl5Nae = str;
        this.JZGsHunypk7G5c2xy2nb0z = sNSSession;
        this.B0fr7FxbJnISwe = aVar;
        this.dP9JRAvS2rY2YffRj = bVar;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0052, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0053, code lost:
        al.c.a(r0, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0056, code lost:
        throw r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void JZGsHunypk7G5c2xy2nb0z() {
        /*
            r7 = this;
            com.sumsub.log.a r6 = com.sumsub.log.a.f32454a
            java.lang.String r1 = com.sumsub.log.c.a(r7)
            java.lang.String r2 = "Liveness3dFaceRepository.updateToken"
            r3 = 0
            r4 = 4
            r5 = 0
            r0 = r6
            wg.a.a(r0, r1, r2, r3, r4, r5)
            int r0 = r7.ZVOwgrJnWYxfRxrtocAaPD
            r1 = 1
            int r0 = r0 + r1
            r7.ZVOwgrJnWYxfRxrtocAaPD = r0
            r2 = 3
            if (r0 <= r2) goto L_0x0039
            java.lang.String r1 = com.sumsub.log.c.a(r7)
            r3 = 0
            r4 = 4
            r5 = 0
            java.lang.String r2 = "Liveness3dFaceRepository. Max reconnect attempts reached"
            r0 = r6
            wg.a.a(r0, r1, r2, r3, r4, r5)
            com.sumsub.sns.prooface.network.Liveness3dFaceRepository$iJNefb8LtyDElPoR r0 = r7.BdkkcUeGYWMKu5xpmIL
            if (r0 == 0) goto L_0x0038
            com.sumsub.sns.prooface.network.Liveness3dFaceRepository$LivenessRepositoryResult$QoFVcIjl0Mw4HXgC r1 = new com.sumsub.sns.prooface.network.Liveness3dFaceRepository$LivenessRepositoryResult$QoFVcIjl0Mw4HXgC
            java.lang.Exception r2 = new java.lang.Exception
            java.lang.String r3 = "Invalid access token"
            r2.<init>(r3)
            r1.<init>(r2)
            r0.wrgwWYmEq4lCRZfeconmk(r1)
        L_0x0038:
            return
        L_0x0039:
            java.util.concurrent.ExecutorService r0 = java.util.concurrent.Executors.newSingleThreadExecutor()
            ln.o1 r0 = ln.q1.b(r0)
            com.sumsub.sns.prooface.network.Liveness3dFaceRepository$qc33DT97QYR3Gh r2 = new com.sumsub.sns.prooface.network.Liveness3dFaceRepository$qc33DT97QYR3Gh     // Catch:{ all -> 0x0050 }
            r3 = 0
            r2.<init>(r7, r3)     // Catch:{ all -> 0x0050 }
            java.lang.Object unused = ln.j.b(r3, r2, r1, r3)     // Catch:{ all -> 0x0050 }
            kotlin.Unit r1 = kotlin.Unit.f39065a     // Catch:{ all -> 0x0050 }
            al.c.a(r0, r3)
            return
        L_0x0050:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x0052 }
        L_0x0052:
            r2 = move-exception
            al.c.a(r0, r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.prooface.network.Liveness3dFaceRepository.JZGsHunypk7G5c2xy2nb0z():void");
    }

    public final void rhufr61DvVVf22Pd4Yxnl5Nae() {
        wg.a.a(com.sumsub.log.a.f32454a, c.a(this), "Liveness3dFaceRepository.disconnect", (Throwable) null, 4, (Object) null);
        WebSocket webSocket = this.TP8Es9tZkLy2tCN;
        if (webSocket != null) {
            webSocket.close(1000, "disconnect");
        }
        this.TP8Es9tZkLy2tCN = null;
    }

    public final void wrgwWYmEq4lCRZfeconmk(@NotNull iJNefb8LtyDElPoR ijnefb8ltydelpor) {
        this.ZVOwgrJnWYxfRxrtocAaPD = 0;
        this.BdkkcUeGYWMKu5xpmIL = ijnefb8ltydelpor;
        wrgwWYmEq4lCRZfeconmk();
    }

    public final void wrgwWYmEq4lCRZfeconmk(@NotNull YTz1yFczxr56uhjkcO1YnUZs2F yTz1yFczxr56uhjkcO1YnUZs2F) {
        com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
        String a10 = c.a(this);
        wg.a.a(aVar, a10, "Liveness3dFaceRepository.send: " + yTz1yFczxr56uhjkcO1YnUZs2F.rhufr61DvVVf22Pd4Yxnl5Nae() + " isClosed=" + this.LMDG4xnZyTFw6ZNDXezZzRr, (Throwable) null, 4, (Object) null);
        if (!this.LMDG4xnZyTFw6ZNDXezZzRr) {
            WebSocket webSocket = this.TP8Es9tZkLy2tCN;
            if (webSocket != null) {
                a aVar2 = this.B0fr7FxbJnISwe;
                webSocket.send(aVar2.c(n.c(aVar2.a(), n0.n(YTz1yFczxr56uhjkcO1YnUZs2F.class)), yTz1yFczxr56uhjkcO1YnUZs2F));
                return;
            }
            iJNefb8LtyDElPoR ijnefb8ltydelpor = this.BdkkcUeGYWMKu5xpmIL;
            if (ijnefb8ltydelpor != null) {
                ijnefb8ltydelpor.wrgwWYmEq4lCRZfeconmk(LivenessRepositoryResult.iJNefb8LtyDElPoR.wrgwWYmEq4lCRZfeconmk);
            }
        }
    }

    /* access modifiers changed from: private */
    public final void wrgwWYmEq4lCRZfeconmk() {
        try {
            wg.a.a(com.sumsub.log.a.f32454a, c.a(this), "Liveness3dFaceRepository.newWebSocket", (Throwable) null, 4, (Object) null);
            WebSocket webSocket = this.TP8Es9tZkLy2tCN;
            if (webSocket != null) {
                webSocket.close(1000, WebComponentsConstants.RECONNECT);
            }
            this.TP8Es9tZkLy2tCN = null;
            Request.Builder builder = new Request.Builder();
            this.TP8Es9tZkLy2tCN = this.wrgwWYmEq4lCRZfeconmk.newWebSocket(builder.url(this.JZGsHunypk7G5c2xy2nb0z.getUrl() + "ws/liveness?token=" + this.JZGsHunypk7G5c2xy2nb0z.getAccessToken()).build(), this.T8dwhkWqcMeDMnYOfrNt7CixtP);
        } catch (Exception e10) {
            iJNefb8LtyDElPoR ijnefb8ltydelpor = this.BdkkcUeGYWMKu5xpmIL;
            if (ijnefb8ltydelpor != null) {
                ijnefb8ltydelpor.wrgwWYmEq4lCRZfeconmk(new LivenessRepositoryResult.QoFVcIjl0Mw4HXgC(e10));
            }
        }
    }
}
