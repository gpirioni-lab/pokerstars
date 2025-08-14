package com.sumsub.sns.prooface.presentation;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Base64;
import android.util.Size;
import androidx.camera.core.v1;
import androidx.lifecycle.d0;
import androidx.lifecycle.v0;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpsrv.mpsrvConstants;
import com.sumsub.log.LoggerType;
import com.sumsub.log.c;
import com.sumsub.log.logger.Logger;
import com.sumsub.sns.core.SNSActionResult;
import com.sumsub.sns.core.common.b0;
import com.sumsub.sns.core.common.e;
import com.sumsub.sns.core.common.o;
import com.sumsub.sns.core.data.listener.SNSActionResultHandler;
import com.sumsub.sns.core.data.model.AnswerType;
import com.sumsub.sns.core.data.model.Document;
import com.sumsub.sns.core.data.model.FlowActionType;
import com.sumsub.sns.core.data.model.SNSException;
import com.sumsub.sns.core.data.model.SNSLivenessReason;
import com.sumsub.sns.core.data.model.SNSSDKState;
import com.sumsub.sns.core.data.model.n;
import com.sumsub.sns.core.data.model.s;
import com.sumsub.sns.core.data.model.t;
import com.sumsub.sns.core.data.source.common.a;
import com.sumsub.sns.core.data.source.dynamic.b;
import com.sumsub.sns.core.domain.g;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import com.sumsub.sns.prooface.network.Liveness3dFaceRepository;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.t;
import ln.c1;
import ln.m0;
import ln.o0;
import ln.o1;
import ln.q1;
import ln.y1;
import on.h;
import on.l0;
import on.n0;
import on.w;
import on.x;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import sk.m;
import sk.u;
import sk.y;

@Metadata(bv = {}, d1 = {"\u0000±\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012*\u0001y\u0018\u0000 ®\u00012\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000e¯\u0001°\u0001±\u0001²\u0001³\u0001´\u0001µ\u0001BA\u0012\u0006\u0010D\u001a\u00020B\u0012\u0006\u0010G\u001a\u00020E\u0012\u0006\u0010J\u001a\u00020H\u0012\u0006\u0010M\u001a\u00020K\u0012\u0006\u0010Q\u001a\u00020N\u0012\u0006\u0010T\u001a\u00020R\u0012\u0006\u0010X\u001a\u00020U¢\u0006\u0006\b¬\u0001\u0010­\u0001J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002J\u001c\u0010\u0006\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0002J\u0010\u0010\u0006\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u000bH\u0002J$\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\n0\u000f2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\u000fH\u0002J\b\u0010\u0011\u001a\u00020\rH\u0002J\u0010\u0010\u0006\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\u0010\u0010\u0006\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0005H\u0002J\u0010\u0010\u0006\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002J \u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0017H\u0002J\b\u0010\u001b\u001a\u00020\u0017H\u0002J\u0010\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u001cH\u0002J \u0010#\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u0005H\u0002J \u0010\u0006\u001a\u00020$2\u0006\u0010\u001f\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u0005H\u0002J\f\u0010\u0006\u001a\u00020%*\u00020\u001cH\u0002J\u0010\u0010#\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001cH\u0002J\b\u0010&\u001a\u00020\nH\u0002J\b\u0010'\u001a\u00020\nH\u0002J\b\u0010\u0006\u001a\u00020\nH\u0002J\b\u0010#\u001a\u00020\u0002H\u0014J\b\u0010(\u001a\u00020\nH\u0014J\u0006\u0010)\u001a\u00020\nJ\b\u0010*\u001a\u00020\nH\u0014J\u0006\u0010+\u001a\u00020\nJ\u0010\u0010.\u001a\u00020\n2\u0006\u0010-\u001a\u00020,H\u0016J\u0012\u0010\u0006\u001a\u00020\n2\n\u0010\u0013\u001a\u00060/j\u0002`0J\u0006\u00101\u001a\u00020\nJ\u0018\u0010\u0006\u001a\u00020\n2\u0006\u00102\u001a\u00020\u001d2\b\u0010\t\u001a\u0004\u0018\u00010\u0005J(\u0010\u0006\u001a\u00020\n2\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u00105\u001a\u00020\u0005J\u001e\u0010\u0006\u001a\u00020\n2\u0006\u00107\u001a\u0002062\u0006\u00109\u001a\u0002082\u0006\u0010;\u001a\u00020:J\u001e\u0010\u0006\u001a\u00020\n2\u0006\u0010<\u001a\u00020:2\u0006\u0010=\u001a\u00020:2\u0006\u0010>\u001a\u00020:J\u0006\u0010?\u001a\u00020\nJ\u0012\u0010#\u001a\u00020\n2\n\u0010@\u001a\u00060/j\u0002`0J\u0006\u0010A\u001a\u00020\nR\u0014\u0010D\u001a\u00020B8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010CR\u0014\u0010G\u001a\u00020E8\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010FR\u0014\u0010J\u001a\u00020H8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010IR\u0014\u0010M\u001a\u00020K8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010LR\u0014\u0010Q\u001a\u00020N8\u0002X\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010T\u001a\u00020R8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010SR\u0014\u0010X\u001a\u00020U8\u0002X\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010[\u001a\u00020\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0018\u0010^\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010]R\u0018\u0010_\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bA\u0010]R\u0018\u00103\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010`R\u0018\u00104\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010`R\u0014\u0010a\u001a\u00020\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b'\u0010`R\u0016\u0010b\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u0010`R,\u0010f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00050d0c8\u0002X\u0004¢\u0006\u0006\n\u0004\b1\u0010eR\u0014\u0010j\u001a\u00020g8\u0002X\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010n\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u0016\u0010p\u001a\u00020\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bo\u0010ZR\u0018\u0010t\u001a\u0004\u0018\u00010q8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0018\u00107\u001a\u0004\u0018\u0001068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u0016\u0010x\u001a\u00020\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bw\u0010ZR\u0014\u0010|\u001a\u00020y8\u0002X\u0004¢\u0006\u0006\n\u0004\bz\u0010{R\u0017\u0010\u0001\u001a\u00020}8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b~\u0010R\u0018\u0010\u0001\u001a\u00020}8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010R\u0019\u0010\u0001\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010`R\u001b\u0010\u0001\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R'\u0010\u0001\u001a\u00020\u001d8\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b\u0001\u0010Z\u001a\u0006\b\u0001\u0010\u0001\"\u0005\b\u0006\u0010\u0001R!\u0010\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u00010\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R%\u0010\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u00010\u00018\u0006¢\u0006\u000f\n\u0006\b\u0001\u0010\u0001\u001a\u0005\bV\u0010\u0001R#\u0010¡\u0001\u001a\n\u0012\u0005\u0012\u00030\u00010\u00018\u0006¢\u0006\u000f\n\u0006\b\u0001\u0010\u0001\u001a\u0005\bO\u0010 \u0001R\u001a\u0010£\u0001\u001a\u0004\u0018\u00010q8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b¢\u0001\u0010sR\u0018\u0010§\u0001\u001a\u00030¤\u00018\u0002X\u0004¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R\u001f\u0010ª\u0001\u001a\u00020\u001d8BX\u0002¢\u0006\u000f\n\u0006\b¨\u0001\u0010©\u0001\u001a\u0005\bY\u0010\u0001R\u0013\u0010«\u0001\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\b\u001e\u0010\u0001¨\u0006¶\u0001"}, d2 = {"Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel;", "Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$JcJpBMa05gma4DwTY66mt5XdgOzL;", "Lcom/sumsub/sns/prooface/data/jhxTtnFdZscKhHSo4;", "session", "", "wrgwWYmEq4lCRZfeconmk", "Lcom/sumsub/sns/core/data/model/SNSLivenessReason;", "reason", "answer", "", "Lcom/sumsub/sns/core/domain/g$a;", "result", "", "minTimeMs", "Lkotlin/Function0;", "onStopAction", "B0fr7FxbJnISwe", "", "e", "message", "Lcom/sumsub/sns/core/domain/g$a$b;", "segment", "", "meta", "image", "salt", "ZVOwgrJnWYxfRxrtocAaPD", "Landroid/graphics/Bitmap;", "", "JZGsHunypk7G5c2xy2nb0z", "bitmap", "Landroid/util/Size;", "trackSize", "faceStatus", "rhufr61DvVVf22Pd4Yxnl5Nae", "Lcom/sumsub/sns/prooface/data/YTz1yFczxr56uhjkcO1YnUZs2F;", "Lcom/sumsub/sns/core/domain/g$b;", "uCXhRULJ5rtUp7", "h43VruWc9ZY2W3nfWq7eaa8AeYyL", "onPrepared", "Bvolmt2bjWuHe", "onCleared", "LMDG4xnZyTFw6ZNDXezZzRr", "Lcom/sumsub/sns/core/data/model/n;", "error", "onHandleError", "Ljava/lang/Exception;", "Lkotlin/Exception;", "xkOuTTxIKTqenyqsleZkUVG", "allowContinue", "actionId", "actionType", "camera", "Landroidx/camera/core/v1;", "imageProxy", "Landroid/graphics/RectF;", "capturingBox", "", "exposure", "current", "min", "max", "OhZt9CLoe3p4c", "exception", "T8dwhkWqcMeDMnYOfrNt7CixtP", "Lcom/sumsub/sns/core/domain/g;", "Lcom/sumsub/sns/core/domain/g;", "faceDetector", "Lzn/a;", "Lzn/a;", "json", "Lcom/sumsub/sns/prooface/network/iJNefb8LtyDElPoR;", "Lcom/sumsub/sns/prooface/network/iJNefb8LtyDElPoR;", "crypto", "Lcom/sumsub/sns/prooface/network/Liveness3dFaceRepository;", "Lcom/sumsub/sns/prooface/network/Liveness3dFaceRepository;", "livenessRepository", "Lcom/sumsub/sns/core/data/source/settings/b;", "dP9JRAvS2rY2YffRj", "Lcom/sumsub/sns/core/data/source/settings/b;", "settingsRepository", "Lcom/sumsub/sns/core/data/source/common/a;", "Lcom/sumsub/sns/core/data/source/common/a;", "commonRepository", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "TP8Es9tZkLy2tCN", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "dataRepository", "BdkkcUeGYWMKu5xpmIL", "Z", "isNeedToScaleFragment", "Ljava/util/Timer;", "Ljava/util/Timer;", "slowConnectionTimer", "showProcessingTimer", "Ljava/lang/String;", "userAgent", "cameraName", "Lon/w;", "Lsk/x;", "Lon/w;", "encoderFlow", "Lln/o1;", "TonBKBCWxqaI0L", "Lln/o1;", "encoderDispatcher", "Lcom/sumsub/sns/prooface/data/iJNefb8LtyDElPoR;", "cE9NYo72CArkFY1lH", "Lcom/sumsub/sns/prooface/data/iJNefb8LtyDElPoR;", "calibrationResult", "u10bPt51EmfZDkp5Kz", "saveCalibrationValue", "Lln/y1;", "dessBcKEuW", "Lln/y1;", "calibrationJob", "OTvkXgr59DMxmtuh7uUE3i", "Landroidx/camera/core/v1;", "CXxbnd494eEUbmDD4iFPSgpTZKQM9", "isCalibrationNeeded", "com/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$jXHFUd1WIHDsEG2r", "nbXHlVxxkCq89skWJdbsWf", "Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$jXHFUd1WIHDsEG2r;", "livenessCallback", "", "lCEbTNOrrhWGJR", "I", "requiredFragments", "YFtP3jmvjev8OESWo53tBK0MM", "fragmentsSent", "Bt9WIKMAmtAYeRKSpIs", "J", "lastFragmentSent", "spVdugWhcQmo4xRUjhJTafSo0", "lastDebugFragmentSent", "hwo7dgnKO0YV", "sessionKey", "JsMfxNzMbK", "Landroid/graphics/Bitmap;", "lastImage", "uCNlOXULPjoCJKt4Ycf", "getFaceRecognizedState", "()Z", "(Z)V", "faceRecognizedState", "Lon/x;", "Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$kMlI2NSD6J3WeVPZ;", "RaN8jIN3BmA8DiJxIihehquZND1Si", "Lon/x;", "_status", "Lon/l0;", "xJvF9HcfpQYED9x", "Lon/l0;", "()Lon/l0;", "status", "Landroidx/lifecycle/d0;", "Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$GFWaOu9Re1afic;", "hwRI9u7DQ8AvkIIJwW1oZwjvu", "Landroidx/lifecycle/d0;", "()Landroidx/lifecycle/d0;", "livenessResult", "Y56NP3c21QqCPt18beHZtnoR2qs", "duplicateLivenessJob", "Lcom/sumsub/sns/core/common/e;", "JQCL1C9IeKANvBRn", "Lcom/sumsub/sns/core/common/e;", "bufferBitmap", "kSS0bxdETqgx", "Lsk/m;", "isEmulator", "dontShowSettingsDialog", "<init>", "(Lcom/sumsub/sns/core/domain/g;Lzn/a;Lcom/sumsub/sns/prooface/network/iJNefb8LtyDElPoR;Lcom/sumsub/sns/prooface/network/Liveness3dFaceRepository;Lcom/sumsub/sns/core/data/source/settings/b;Lcom/sumsub/sns/core/data/source/common/a;Lcom/sumsub/sns/core/data/source/dynamic/b;)V", "d1haA008GZmV", "qc33DT97QYR3Gh", "o115Hh1pExJ4Ivs6kf", "kMlI2NSD6J3WeVPZ", "GFWaOu9Re1afic", "YTz1yFczxr56uhjkcO1YnUZs2F", "JcJpBMa05gma4DwTY66mt5XdgOzL", "jhxTtnFdZscKhHSo4", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
public final class iJNefb8LtyDElPoR extends SNSViewModel<JcJpBMa05gma4DwTY66mt5XdgOzL> {
    @NotNull
    public static final qc33DT97QYR3Gh d1haA008GZmV = new qc33DT97QYR3Gh((DefaultConstructorMarker) null);
    @NotNull
    private static final SimpleDateFormat vfHDstJ3EKRQ9qiWxipzS = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
    /* access modifiers changed from: private */
    @NotNull
    public final Liveness3dFaceRepository B0fr7FxbJnISwe;
    /* access modifiers changed from: private */
    public boolean BdkkcUeGYWMKu5xpmIL;
    /* access modifiers changed from: private */
    public long Bt9WIKMAmtAYeRKSpIs;
    /* access modifiers changed from: private */
    public String Bvolmt2bjWuHe;
    private boolean CXxbnd494eEUbmDD4iFPSgpTZKQM9;
    /* access modifiers changed from: private */
    @NotNull
    public final e JQCL1C9IeKANvBRn;
    /* access modifiers changed from: private */
    @NotNull
    public final com.sumsub.sns.prooface.network.iJNefb8LtyDElPoR JZGsHunypk7G5c2xy2nb0z;
    /* access modifiers changed from: private */
    public Bitmap JsMfxNzMbK;
    private Timer LMDG4xnZyTFw6ZNDXezZzRr;
    private v1 OTvkXgr59DMxmtuh7uUE3i;
    @NotNull
    private String OhZt9CLoe3p4c = "";
    @NotNull
    private final x<kMlI2NSD6J3WeVPZ> RaN8jIN3BmA8DiJxIihehquZND1Si;
    private Timer T8dwhkWqcMeDMnYOfrNt7CixtP;
    /* access modifiers changed from: private */
    @NotNull
    public final b TP8Es9tZkLy2tCN;
    @NotNull
    private final o1 TonBKBCWxqaI0L;
    private y1 Y56NP3c21QqCPt18beHZtnoR2qs;
    /* access modifiers changed from: private */
    public int YFtP3jmvjev8OESWo53tBK0MM;
    /* access modifiers changed from: private */
    @NotNull
    public final a ZVOwgrJnWYxfRxrtocAaPD;
    /* access modifiers changed from: private */
    public com.sumsub.sns.prooface.data.iJNefb8LtyDElPoR cE9NYo72CArkFY1lH;
    /* access modifiers changed from: private */
    @NotNull
    public final com.sumsub.sns.core.data.source.settings.b dP9JRAvS2rY2YffRj;
    private y1 dessBcKEuW;
    @NotNull
    private final String h43VruWc9ZY2W3nfWq7eaa8AeYyL;
    @NotNull
    private final d0<GFWaOu9Re1afic> hwRI9u7DQ8AvkIIJwW1oZwjvu;
    /* access modifiers changed from: private */
    @NotNull
    public String hwo7dgnKO0YV;
    @NotNull
    private final m kSS0bxdETqgx;
    /* access modifiers changed from: private */
    public int lCEbTNOrrhWGJR;
    @NotNull
    private final jXHFUd1WIHDsEG2r nbXHlVxxkCq89skWJdbsWf;
    @NotNull
    private final zn.a rhufr61DvVVf22Pd4Yxnl5Nae;
    private long spVdugWhcQmo4xRUjhJTafSo0;
    /* access modifiers changed from: private */
    public boolean u10bPt51EmfZDkp5Kz;
    private boolean uCNlOXULPjoCJKt4Ycf;
    /* access modifiers changed from: private */
    public String uCXhRULJ5rtUp7;
    @NotNull
    private final g wrgwWYmEq4lCRZfeconmk;
    @NotNull
    private final l0<kMlI2NSD6J3WeVPZ> xJvF9HcfpQYED9x;
    /* access modifiers changed from: private */
    @NotNull
    public final w<sk.x<Bitmap, Size, String>> xkOuTTxIKTqenyqsleZkUVG = on.d0.b(0, 0, (nn.a) null, 7, (Object) null);

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.sns.prooface.presentation.SNSLiveness3dFaceViewModel$enqueueSegment$1", f = "SNSLiveness3dFaceViewModel.kt", l = {634}, m = "invokeSuspend")
    static final class FARhA5Susr7gBty7lXYzK extends l implements Function2<m0, d<? super Unit>, Object> {
        final /* synthetic */ Size B0fr7FxbJnISwe;
        final /* synthetic */ Bitmap JZGsHunypk7G5c2xy2nb0z;
        final /* synthetic */ String dP9JRAvS2rY2YffRj;
        final /* synthetic */ iJNefb8LtyDElPoR rhufr61DvVVf22Pd4Yxnl5Nae;
        int wrgwWYmEq4lCRZfeconmk;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        FARhA5Susr7gBty7lXYzK(iJNefb8LtyDElPoR ijnefb8ltydelpor, Bitmap bitmap, Size size, String str, d<? super FARhA5Susr7gBty7lXYzK> dVar) {
            super(2, dVar);
            this.rhufr61DvVVf22Pd4Yxnl5Nae = ijnefb8ltydelpor;
            this.JZGsHunypk7G5c2xy2nb0z = bitmap;
            this.B0fr7FxbJnISwe = size;
            this.dP9JRAvS2rY2YffRj = str;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new FARhA5Susr7gBty7lXYzK(this.rhufr61DvVVf22Pd4Yxnl5Nae, this.JZGsHunypk7G5c2xy2nb0z, this.B0fr7FxbJnISwe, this.dP9JRAvS2rY2YffRj, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.wrgwWYmEq4lCRZfeconmk;
            if (i10 == 0) {
                u.b(obj);
                w BdkkcUeGYWMKu5xpmIL = this.rhufr61DvVVf22Pd4Yxnl5Nae.xkOuTTxIKTqenyqsleZkUVG;
                sk.x xVar = new sk.x(this.JZGsHunypk7G5c2xy2nb0z, this.B0fr7FxbJnISwe, this.dP9JRAvS2rY2YffRj);
                this.wrgwWYmEq4lCRZfeconmk = 1;
                if (BdkkcUeGYWMKu5xpmIL.emit(xVar, this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.f39065a;
        }

        /* renamed from: wrgwWYmEq4lCRZfeconmk */
        public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
            return ((FARhA5Susr7gBty7lXYzK) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$GFWaOu9Re1afic;", "", "<init>", "()V", "iJNefb8LtyDElPoR", "mLLj39FEMvHLx2pTR8Xx", "QoFVcIjl0Mw4HXgC", "qc33DT97QYR3Gh", "o115Hh1pExJ4Ivs6kf", "kMlI2NSD6J3WeVPZ", "GFWaOu9Re1afic", "Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$GFWaOu9Re1afic$iJNefb8LtyDElPoR;", "Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$GFWaOu9Re1afic$mLLj39FEMvHLx2pTR8Xx;", "Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$GFWaOu9Re1afic$QoFVcIjl0Mw4HXgC;", "Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$GFWaOu9Re1afic$qc33DT97QYR3Gh;", "Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$GFWaOu9Re1afic$o115Hh1pExJ4Ivs6kf;", "Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$GFWaOu9Re1afic$kMlI2NSD6J3WeVPZ;", "Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$GFWaOu9Re1afic$GFWaOu9Re1afic;", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
    public static abstract class GFWaOu9Re1afic {

        @Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\r\u001a\u00020\b\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$GFWaOu9Re1afic$GFWaOu9Re1afic;", "Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$GFWaOu9Re1afic;", "", "toString", "", "hashCode", "", "other", "", "equals", "wrgwWYmEq4lCRZfeconmk", "Z", "()Z", "calibrationEnabled", "", "rhufr61DvVVf22Pd4Yxnl5Nae", "Ljava/lang/CharSequence;", "()Ljava/lang/CharSequence;", "hint", "<init>", "(ZLjava/lang/CharSequence;)V", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
        /* renamed from: com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR$GFWaOu9Re1afic$GFWaOu9Re1afic  reason: collision with other inner class name */
        public static final class C0638GFWaOu9Re1afic extends GFWaOu9Re1afic {
            private final CharSequence rhufr61DvVVf22Pd4Yxnl5Nae;
            private final boolean wrgwWYmEq4lCRZfeconmk;

            public C0638GFWaOu9Re1afic(boolean z10, CharSequence charSequence) {
                super((DefaultConstructorMarker) null);
                this.wrgwWYmEq4lCRZfeconmk = z10;
                this.rhufr61DvVVf22Pd4Yxnl5Nae = charSequence;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0638GFWaOu9Re1afic)) {
                    return false;
                }
                C0638GFWaOu9Re1afic gFWaOu9Re1afic = (C0638GFWaOu9Re1afic) obj;
                return this.wrgwWYmEq4lCRZfeconmk == gFWaOu9Re1afic.wrgwWYmEq4lCRZfeconmk && Intrinsics.a(this.rhufr61DvVVf22Pd4Yxnl5Nae, gFWaOu9Re1afic.rhufr61DvVVf22Pd4Yxnl5Nae);
            }

            public int hashCode() {
                boolean z10 = this.wrgwWYmEq4lCRZfeconmk;
                if (z10) {
                    z10 = true;
                }
                int i10 = (z10 ? 1 : 0) * true;
                CharSequence charSequence = this.rhufr61DvVVf22Pd4Yxnl5Nae;
                return i10 + (charSequence == null ? 0 : charSequence.hashCode());
            }

            public final CharSequence rhufr61DvVVf22Pd4Yxnl5Nae() {
                return this.rhufr61DvVVf22Pd4Yxnl5Nae;
            }

            @NotNull
            public String toString() {
                return "Started(calibrationEnabled=" + this.wrgwWYmEq4lCRZfeconmk + ", hint=" + this.rhufr61DvVVf22Pd4Yxnl5Nae + ')';
            }

            public final boolean wrgwWYmEq4lCRZfeconmk() {
                return this.wrgwWYmEq4lCRZfeconmk;
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$GFWaOu9Re1afic$QoFVcIjl0Mw4HXgC;", "Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$GFWaOu9Re1afic;", "", "toString", "", "hashCode", "", "other", "", "equals", "", "wrgwWYmEq4lCRZfeconmk", "F", "()F", "value", "<init>", "(F)V", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
        public static final class QoFVcIjl0Mw4HXgC extends GFWaOu9Re1afic {
            private final float wrgwWYmEq4lCRZfeconmk;

            public QoFVcIjl0Mw4HXgC(float f10) {
                super((DefaultConstructorMarker) null);
                this.wrgwWYmEq4lCRZfeconmk = f10;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof QoFVcIjl0Mw4HXgC) && Intrinsics.a(Float.valueOf(this.wrgwWYmEq4lCRZfeconmk), Float.valueOf(((QoFVcIjl0Mw4HXgC) obj).wrgwWYmEq4lCRZfeconmk));
            }

            public int hashCode() {
                return Float.floatToIntBits(this.wrgwWYmEq4lCRZfeconmk);
            }

            @NotNull
            public String toString() {
                return "EndCalibration(value=" + this.wrgwWYmEq4lCRZfeconmk + ')';
            }

            public final float wrgwWYmEq4lCRZfeconmk() {
                return this.wrgwWYmEq4lCRZfeconmk;
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$GFWaOu9Re1afic$iJNefb8LtyDElPoR;", "Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$GFWaOu9Re1afic;", "", "toString", "", "hashCode", "", "other", "", "equals", "", "wrgwWYmEq4lCRZfeconmk", "F", "()F", "value", "<init>", "(F)V", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
        /* renamed from: com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR$GFWaOu9Re1afic$iJNefb8LtyDElPoR  reason: collision with other inner class name */
        public static final class C0639iJNefb8LtyDElPoR extends GFWaOu9Re1afic {
            private final float wrgwWYmEq4lCRZfeconmk;

            public C0639iJNefb8LtyDElPoR(float f10) {
                super((DefaultConstructorMarker) null);
                this.wrgwWYmEq4lCRZfeconmk = f10;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0639iJNefb8LtyDElPoR) && Intrinsics.a(Float.valueOf(this.wrgwWYmEq4lCRZfeconmk), Float.valueOf(((C0639iJNefb8LtyDElPoR) obj).wrgwWYmEq4lCRZfeconmk));
            }

            public int hashCode() {
                return Float.floatToIntBits(this.wrgwWYmEq4lCRZfeconmk);
            }

            @NotNull
            public String toString() {
                return "Calibration(value=" + this.wrgwWYmEq4lCRZfeconmk + ')';
            }

            public final float wrgwWYmEq4lCRZfeconmk() {
                return this.wrgwWYmEq4lCRZfeconmk;
            }
        }

        @Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\n\b\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0018\u0010\u0019J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\r\u0010\u0011\u001a\u0004\b\u000b\u0010\u0012R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0012R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u001a"}, d2 = {"Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$GFWaOu9Re1afic$kMlI2NSD6J3WeVPZ;", "Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$GFWaOu9Re1afic;", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/sumsub/sns/prooface/data/jhxTtnFdZscKhHSo4;", "wrgwWYmEq4lCRZfeconmk", "Lcom/sumsub/sns/prooface/data/jhxTtnFdZscKhHSo4;", "rhufr61DvVVf22Pd4Yxnl5Nae", "()Lcom/sumsub/sns/prooface/data/jhxTtnFdZscKhHSo4;", "session", "", "Ljava/lang/CharSequence;", "()Ljava/lang/CharSequence;", "retryText", "JZGsHunypk7G5c2xy2nb0z", "B0fr7FxbJnISwe", "title", "text", "<init>", "(Lcom/sumsub/sns/prooface/data/jhxTtnFdZscKhHSo4;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
        public static final class kMlI2NSD6J3WeVPZ extends GFWaOu9Re1afic {
            private final CharSequence B0fr7FxbJnISwe;
            private final CharSequence JZGsHunypk7G5c2xy2nb0z;
            private final CharSequence rhufr61DvVVf22Pd4Yxnl5Nae;
            private final com.sumsub.sns.prooface.data.jhxTtnFdZscKhHSo4 wrgwWYmEq4lCRZfeconmk;

            public kMlI2NSD6J3WeVPZ(com.sumsub.sns.prooface.data.jhxTtnFdZscKhHSo4 jhxttnfdzsckhhso4, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
                super((DefaultConstructorMarker) null);
                this.wrgwWYmEq4lCRZfeconmk = jhxttnfdzsckhhso4;
                this.rhufr61DvVVf22Pd4Yxnl5Nae = charSequence;
                this.JZGsHunypk7G5c2xy2nb0z = charSequence2;
                this.B0fr7FxbJnISwe = charSequence3;
            }

            public final CharSequence B0fr7FxbJnISwe() {
                return this.JZGsHunypk7G5c2xy2nb0z;
            }

            public final CharSequence JZGsHunypk7G5c2xy2nb0z() {
                return this.B0fr7FxbJnISwe;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof kMlI2NSD6J3WeVPZ)) {
                    return false;
                }
                kMlI2NSD6J3WeVPZ kmli2nsd6j3wevpz = (kMlI2NSD6J3WeVPZ) obj;
                return Intrinsics.a(this.wrgwWYmEq4lCRZfeconmk, kmli2nsd6j3wevpz.wrgwWYmEq4lCRZfeconmk) && Intrinsics.a(this.rhufr61DvVVf22Pd4Yxnl5Nae, kmli2nsd6j3wevpz.rhufr61DvVVf22Pd4Yxnl5Nae) && Intrinsics.a(this.JZGsHunypk7G5c2xy2nb0z, kmli2nsd6j3wevpz.JZGsHunypk7G5c2xy2nb0z) && Intrinsics.a(this.B0fr7FxbJnISwe, kmli2nsd6j3wevpz.B0fr7FxbJnISwe);
            }

            public int hashCode() {
                com.sumsub.sns.prooface.data.jhxTtnFdZscKhHSo4 jhxttnfdzsckhhso4 = this.wrgwWYmEq4lCRZfeconmk;
                int i10 = 0;
                int hashCode = (jhxttnfdzsckhhso4 == null ? 0 : jhxttnfdzsckhhso4.hashCode()) * 31;
                CharSequence charSequence = this.rhufr61DvVVf22Pd4Yxnl5Nae;
                int hashCode2 = (hashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
                CharSequence charSequence2 = this.JZGsHunypk7G5c2xy2nb0z;
                int hashCode3 = (hashCode2 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
                CharSequence charSequence3 = this.B0fr7FxbJnISwe;
                if (charSequence3 != null) {
                    i10 = charSequence3.hashCode();
                }
                return hashCode3 + i10;
            }

            public final com.sumsub.sns.prooface.data.jhxTtnFdZscKhHSo4 rhufr61DvVVf22Pd4Yxnl5Nae() {
                return this.wrgwWYmEq4lCRZfeconmk;
            }

            @NotNull
            public String toString() {
                return "SessionResult(session=" + this.wrgwWYmEq4lCRZfeconmk + ", retryText=" + this.rhufr61DvVVf22Pd4Yxnl5Nae + ", title=" + this.JZGsHunypk7G5c2xy2nb0z + ", text=" + this.B0fr7FxbJnISwe + ')';
            }

            public final CharSequence wrgwWYmEq4lCRZfeconmk() {
                return this.rhufr61DvVVf22Pd4Yxnl5Nae;
            }
        }

        @Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$GFWaOu9Re1afic$mLLj39FEMvHLx2pTR8Xx;", "Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$GFWaOu9Re1afic;", "", "toString", "", "hashCode", "", "other", "", "equals", "Landroid/graphics/Bitmap;", "wrgwWYmEq4lCRZfeconmk", "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "blurredLastImage", "", "rhufr61DvVVf22Pd4Yxnl5Nae", "Ljava/lang/CharSequence;", "()Ljava/lang/CharSequence;", "hint", "<init>", "(Landroid/graphics/Bitmap;Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
        public static final class mLLj39FEMvHLx2pTR8Xx extends GFWaOu9Re1afic {
            private final CharSequence rhufr61DvVVf22Pd4Yxnl5Nae;
            private final Bitmap wrgwWYmEq4lCRZfeconmk;

            public mLLj39FEMvHLx2pTR8Xx(Bitmap bitmap, CharSequence charSequence) {
                super((DefaultConstructorMarker) null);
                this.wrgwWYmEq4lCRZfeconmk = bitmap;
                this.rhufr61DvVVf22Pd4Yxnl5Nae = charSequence;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof mLLj39FEMvHLx2pTR8Xx)) {
                    return false;
                }
                mLLj39FEMvHLx2pTR8Xx mllj39femvhlx2ptr8xx = (mLLj39FEMvHLx2pTR8Xx) obj;
                return Intrinsics.a(this.wrgwWYmEq4lCRZfeconmk, mllj39femvhlx2ptr8xx.wrgwWYmEq4lCRZfeconmk) && Intrinsics.a(this.rhufr61DvVVf22Pd4Yxnl5Nae, mllj39femvhlx2ptr8xx.rhufr61DvVVf22Pd4Yxnl5Nae);
            }

            public int hashCode() {
                Bitmap bitmap = this.wrgwWYmEq4lCRZfeconmk;
                int i10 = 0;
                int hashCode = (bitmap == null ? 0 : bitmap.hashCode()) * 31;
                CharSequence charSequence = this.rhufr61DvVVf22Pd4Yxnl5Nae;
                if (charSequence != null) {
                    i10 = charSequence.hashCode();
                }
                return hashCode + i10;
            }

            public final CharSequence rhufr61DvVVf22Pd4Yxnl5Nae() {
                return this.rhufr61DvVVf22Pd4Yxnl5Nae;
            }

            @NotNull
            public String toString() {
                return "Completed(blurredLastImage=" + this.wrgwWYmEq4lCRZfeconmk + ", hint=" + this.rhufr61DvVVf22Pd4Yxnl5Nae + ')';
            }

            public final Bitmap wrgwWYmEq4lCRZfeconmk() {
                return this.wrgwWYmEq4lCRZfeconmk;
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$GFWaOu9Re1afic$o115Hh1pExJ4Ivs6kf;", "Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$GFWaOu9Re1afic;", "", "toString", "", "hashCode", "", "other", "", "equals", "", "wrgwWYmEq4lCRZfeconmk", "F", "getProgress", "()F", "progress", "<init>", "(F)V", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
        public static final class o115Hh1pExJ4Ivs6kf extends GFWaOu9Re1afic {
            private final float wrgwWYmEq4lCRZfeconmk;

            public o115Hh1pExJ4Ivs6kf(float f10) {
                super((DefaultConstructorMarker) null);
                this.wrgwWYmEq4lCRZfeconmk = f10;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof o115Hh1pExJ4Ivs6kf) && Intrinsics.a(Float.valueOf(this.wrgwWYmEq4lCRZfeconmk), Float.valueOf(((o115Hh1pExJ4Ivs6kf) obj).wrgwWYmEq4lCRZfeconmk));
            }

            public int hashCode() {
                return Float.floatToIntBits(this.wrgwWYmEq4lCRZfeconmk);
            }

            @NotNull
            public String toString() {
                return "Progress(progress=" + this.wrgwWYmEq4lCRZfeconmk + ')';
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$GFWaOu9Re1afic$qc33DT97QYR3Gh;", "Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$GFWaOu9Re1afic;", "", "toString", "", "hashCode", "", "other", "", "equals", "", "wrgwWYmEq4lCRZfeconmk", "Ljava/lang/CharSequence;", "()Ljava/lang/CharSequence;", "hint", "<init>", "(Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
        public static final class qc33DT97QYR3Gh extends GFWaOu9Re1afic {
            private final CharSequence wrgwWYmEq4lCRZfeconmk;

            public qc33DT97QYR3Gh(CharSequence charSequence) {
                super((DefaultConstructorMarker) null);
                this.wrgwWYmEq4lCRZfeconmk = charSequence;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof qc33DT97QYR3Gh) && Intrinsics.a(this.wrgwWYmEq4lCRZfeconmk, ((qc33DT97QYR3Gh) obj).wrgwWYmEq4lCRZfeconmk);
            }

            public int hashCode() {
                CharSequence charSequence = this.wrgwWYmEq4lCRZfeconmk;
                if (charSequence == null) {
                    return 0;
                }
                return charSequence.hashCode();
            }

            @NotNull
            public String toString() {
                return "LowConnection(hint=" + this.wrgwWYmEq4lCRZfeconmk + ')';
            }

            public final CharSequence wrgwWYmEq4lCRZfeconmk() {
                return this.wrgwWYmEq4lCRZfeconmk;
            }
        }

        private GFWaOu9Re1afic() {
        }

        public /* synthetic */ GFWaOu9Re1afic(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.sns.prooface.presentation.SNSLiveness3dFaceViewModel$onCameraPermissionDenied$1", f = "SNSLiveness3dFaceViewModel.kt", l = {761, 762, 763}, m = "invokeSuspend")
    static final class Gp5uIq7JLTKhW5xmjRbQ extends l implements Function2<m0, d<? super Unit>, Object> {
        int B0fr7FxbJnISwe;
        Object JZGsHunypk7G5c2xy2nb0z;
        final /* synthetic */ iJNefb8LtyDElPoR ZVOwgrJnWYxfRxrtocAaPD;
        int dP9JRAvS2rY2YffRj;
        Object rhufr61DvVVf22Pd4Yxnl5Nae;
        Object wrgwWYmEq4lCRZfeconmk;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        Gp5uIq7JLTKhW5xmjRbQ(iJNefb8LtyDElPoR ijnefb8ltydelpor, d<? super Gp5uIq7JLTKhW5xmjRbQ> dVar) {
            super(2, dVar);
            this.ZVOwgrJnWYxfRxrtocAaPD = ijnefb8ltydelpor;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new Gp5uIq7JLTKhW5xmjRbQ(this.ZVOwgrJnWYxfRxrtocAaPD, dVar);
        }

        /* JADX WARNING: Removed duplicated region for block: B:20:0x008d A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:21:0x008e  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r9.dP9JRAvS2rY2YffRj
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L_0x0047
                if (r1 == r4) goto L_0x003d
                if (r1 == r3) goto L_0x002f
                if (r1 != r2) goto L_0x0027
                int r0 = r9.B0fr7FxbJnISwe
                java.lang.Object r1 = r9.JZGsHunypk7G5c2xy2nb0z
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                java.lang.Object r2 = r9.rhufr61DvVVf22Pd4Yxnl5Nae
                java.lang.CharSequence r2 = (java.lang.CharSequence) r2
                java.lang.Object r3 = r9.wrgwWYmEq4lCRZfeconmk
                com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR r3 = (com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR) r3
                sk.u.b(r10)
                r7 = r3
                r3 = r1
                r1 = r0
                goto L_0x0093
            L_0x0027:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L_0x002f:
                int r1 = r9.B0fr7FxbJnISwe
                java.lang.Object r3 = r9.rhufr61DvVVf22Pd4Yxnl5Nae
                java.lang.CharSequence r3 = (java.lang.CharSequence) r3
                java.lang.Object r4 = r9.wrgwWYmEq4lCRZfeconmk
                com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR r4 = (com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR) r4
                sk.u.b(r10)
                goto L_0x0077
            L_0x003d:
                int r1 = r9.B0fr7FxbJnISwe
                java.lang.Object r4 = r9.wrgwWYmEq4lCRZfeconmk
                com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR r4 = (com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR) r4
                sk.u.b(r10)
                goto L_0x005f
            L_0x0047:
                sk.u.b(r10)
                com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR r10 = r9.ZVOwgrJnWYxfRxrtocAaPD
                r1 = 0
                r9.wrgwWYmEq4lCRZfeconmk = r10
                r9.B0fr7FxbJnISwe = r1
                r9.dP9JRAvS2rY2YffRj = r4
                java.lang.String r4 = "sns_alert_lackOfCameraPermissions"
                java.lang.Object r4 = r10.getString(r4, r9)
                if (r4 != r0) goto L_0x005c
                return r0
            L_0x005c:
                r8 = r4
                r4 = r10
                r10 = r8
            L_0x005f:
                java.lang.CharSequence r10 = (java.lang.CharSequence) r10
                com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR r5 = r9.ZVOwgrJnWYxfRxrtocAaPD
                r9.wrgwWYmEq4lCRZfeconmk = r4
                r9.rhufr61DvVVf22Pd4Yxnl5Nae = r10
                r9.B0fr7FxbJnISwe = r1
                r9.dP9JRAvS2rY2YffRj = r3
                java.lang.String r3 = "sns_alert_action_settings"
                java.lang.Object r3 = r5.getString(r3, r9)
                if (r3 != r0) goto L_0x0074
                return r0
            L_0x0074:
                r8 = r3
                r3 = r10
                r10 = r8
            L_0x0077:
                java.lang.CharSequence r10 = (java.lang.CharSequence) r10
                com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR r5 = r9.ZVOwgrJnWYxfRxrtocAaPD
                r9.wrgwWYmEq4lCRZfeconmk = r4
                r9.rhufr61DvVVf22Pd4Yxnl5Nae = r3
                r9.JZGsHunypk7G5c2xy2nb0z = r10
                r9.B0fr7FxbJnISwe = r1
                r9.dP9JRAvS2rY2YffRj = r2
                java.lang.String r2 = "sns_alert_action_cancel"
                java.lang.Object r2 = r5.getString(r2, r9)
                if (r2 != r0) goto L_0x008e
                return r0
            L_0x008e:
                r7 = r4
                r8 = r3
                r3 = r10
                r10 = r2
                r2 = r8
            L_0x0093:
                r4 = r10
                java.lang.CharSequence r4 = (java.lang.CharSequence) r4
                com.sumsub.sns.core.presentation.base.SNSViewModel$ShowPermissionDialog r10 = new com.sumsub.sns.core.presentation.base.SNSViewModel$ShowPermissionDialog
                r5 = 1
                r6 = 0
                r0 = r10
                r0.<init>(r1, r2, r3, r4, r5, r6)
                r7.fireEvent(r10)
                kotlin.Unit r10 = kotlin.Unit.f39065a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR.Gp5uIq7JLTKhW5xmjRbQ.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* renamed from: wrgwWYmEq4lCRZfeconmk */
        public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
            return ((Gp5uIq7JLTKhW5xmjRbQ) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$QOsEFeDVkUmfm", "Ljava/util/TimerTask;", "", "run", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
    public static final class QOsEFeDVkUmfm extends TimerTask {
        final /* synthetic */ iJNefb8LtyDElPoR wrgwWYmEq4lCRZfeconmk;

        QOsEFeDVkUmfm(iJNefb8LtyDElPoR ijnefb8ltydelpor) {
            this.wrgwWYmEq4lCRZfeconmk = ijnefb8ltydelpor;
        }

        public void run() {
            this.wrgwWYmEq4lCRZfeconmk.h43VruWc9ZY2W3nfWq7eaa8AeYyL();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.sns.prooface.presentation.SNSLiveness3dFaceViewModel$3", f = "SNSLiveness3dFaceViewModel.kt", l = {293}, m = "invokeSuspend")
    static final class QoFVcIjl0Mw4HXgC extends l implements Function2<m0, d<? super Unit>, Object> {
        final /* synthetic */ iJNefb8LtyDElPoR JZGsHunypk7G5c2xy2nb0z;
        private /* synthetic */ Object rhufr61DvVVf22Pd4Yxnl5Nae;
        int wrgwWYmEq4lCRZfeconmk;

        @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H@"}, d2 = {"Lcom/sumsub/sns/core/data/source/dynamic/b$a;", "data", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @f(c = "com.sumsub.sns.prooface.presentation.SNSLiveness3dFaceViewModel$3$1", f = "SNSLiveness3dFaceViewModel.kt", l = {}, m = "invokeSuspend")
        /* renamed from: com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR$QoFVcIjl0Mw4HXgC$iJNefb8LtyDElPoR  reason: collision with other inner class name */
        static final class C0640iJNefb8LtyDElPoR extends l implements Function2<b.a, d<? super Unit>, Object> {
            final /* synthetic */ iJNefb8LtyDElPoR B0fr7FxbJnISwe;
            final /* synthetic */ m0 JZGsHunypk7G5c2xy2nb0z;
            /* synthetic */ Object rhufr61DvVVf22Pd4Yxnl5Nae;
            int wrgwWYmEq4lCRZfeconmk;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0640iJNefb8LtyDElPoR(m0 m0Var, iJNefb8LtyDElPoR ijnefb8ltydelpor, d<? super C0640iJNefb8LtyDElPoR> dVar) {
                super(2, dVar);
                this.JZGsHunypk7G5c2xy2nb0z = m0Var;
                this.B0fr7FxbJnISwe = ijnefb8ltydelpor;
            }

            @NotNull
            public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
                C0640iJNefb8LtyDElPoR ijnefb8ltydelpor = new C0640iJNefb8LtyDElPoR(this.JZGsHunypk7G5c2xy2nb0z, this.B0fr7FxbJnISwe, dVar);
                ijnefb8ltydelpor.rhufr61DvVVf22Pd4Yxnl5Nae = obj;
                return ijnefb8ltydelpor;
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                String str;
                com.sumsub.sns.core.data.source.dynamic.d<s> h10;
                s d10;
                List<Document> d11;
                int i10;
                int i11;
                boolean z10;
                boolean z11;
                com.sumsub.sns.core.data.source.dynamic.d<com.sumsub.sns.core.data.model.e> g10;
                com.sumsub.sns.core.data.model.e d12;
                Object unused = d.f();
                if (this.wrgwWYmEq4lCRZfeconmk == 0) {
                    u.b(obj);
                    b.a aVar = (b.a) this.rhufr61DvVVf22Pd4Yxnl5Nae;
                    if (aVar == null || (g10 = aVar.g()) == null || (d12 = g10.d()) == null) {
                        str = null;
                    } else {
                        str = d12.p();
                    }
                    if (str != null) {
                        return Unit.f39065a;
                    }
                    if (aVar == null || (h10 = aVar.h()) == null || (d10 = h10.d()) == null || (d11 = d10.d()) == null) {
                        return Unit.f39065a;
                    }
                    com.sumsub.sns.core.data.model.g d13 = aVar.f().d();
                    if (d13 == null) {
                        return Unit.f39065a;
                    }
                    if (d11.isEmpty()) {
                        i10 = 0;
                    } else {
                        i10 = 0;
                        for (Document type : d11) {
                            if (r.R(type.getType().c(), "SELFIE", false, 2, (Object) null) && (i10 = i10 + 1) < 0) {
                                r.s();
                            }
                        }
                    }
                    List L0 = z.L0(d11, new com.sumsub.sns.core.data.model.l(d13));
                    ArrayList<Document> arrayList = new ArrayList<>();
                    for (Object next : L0) {
                        if (r.R(((Document) next).getType().c(), "SELFIE", false, 2, (Object) null)) {
                            arrayList.add(next);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        i11 = 0;
                    } else {
                        i11 = 0;
                        for (Document document : arrayList) {
                            if (!document.isSubmitted() || (!document.isApproved() && !document.isReviewing())) {
                                z11 = false;
                            } else {
                                z11 = true;
                            }
                            if (z11 && (i11 = i11 + 1) < 0) {
                                r.s();
                            }
                        }
                    }
                    if (i11 == i10) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        com.sumsub.sns.prooface.iJNefb8LtyDElPoR.wrgwWYmEq4lCRZfeconmk(c.a(this.JZGsHunypk7G5c2xy2nb0z), "Selfie already submitted, aborting liveness check", (Throwable) null, 4, (Object) null);
                        SNSViewModel.finish$default(this.B0fr7FxbJnISwe, new o.b(false, 1, (DefaultConstructorMarker) null), (Object) null, (Long) null, 6, (Object) null);
                    }
                    return Unit.f39065a;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /* renamed from: wrgwWYmEq4lCRZfeconmk */
            public final Object invoke(b.a aVar, d<? super Unit> dVar) {
                return ((C0640iJNefb8LtyDElPoR) create(aVar, dVar)).invokeSuspend(Unit.f39065a);
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        QoFVcIjl0Mw4HXgC(iJNefb8LtyDElPoR ijnefb8ltydelpor, d<? super QoFVcIjl0Mw4HXgC> dVar) {
            super(2, dVar);
            this.JZGsHunypk7G5c2xy2nb0z = ijnefb8ltydelpor;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            QoFVcIjl0Mw4HXgC qoFVcIjl0Mw4HXgC = new QoFVcIjl0Mw4HXgC(this.JZGsHunypk7G5c2xy2nb0z, dVar);
            qoFVcIjl0Mw4HXgC.rhufr61DvVVf22Pd4Yxnl5Nae = obj;
            return qoFVcIjl0Mw4HXgC;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.wrgwWYmEq4lCRZfeconmk;
            if (i10 == 0) {
                u.b(obj);
                l0<b.a> b10 = this.JZGsHunypk7G5c2xy2nb0z.TP8Es9tZkLy2tCN.b();
                C0640iJNefb8LtyDElPoR ijnefb8ltydelpor = new C0640iJNefb8LtyDElPoR((m0) this.rhufr61DvVVf22Pd4Yxnl5Nae, this.JZGsHunypk7G5c2xy2nb0z, (d<? super C0640iJNefb8LtyDElPoR>) null);
                this.wrgwWYmEq4lCRZfeconmk = 1;
                if (h.i(b10, ijnefb8ltydelpor, this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.f39065a;
        }

        /* renamed from: wrgwWYmEq4lCRZfeconmk */
        public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
            return ((QoFVcIjl0Mw4HXgC) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$JcJpBMa05gma4DwTY66mt5XdgOzL;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.sns.prooface.presentation.SNSLiveness3dFaceViewModel$onPrepared$1", f = "SNSLiveness3dFaceViewModel.kt", l = {319, 320, 321, 322}, m = "invokeSuspend")
    static final class UpxKYF80caerIOdD1 extends l implements Function2<JcJpBMa05gma4DwTY66mt5XdgOzL, d<? super JcJpBMa05gma4DwTY66mt5XdgOzL>, Object> {
        int B0fr7FxbJnISwe;
        Object JZGsHunypk7G5c2xy2nb0z;
        final /* synthetic */ iJNefb8LtyDElPoR ZVOwgrJnWYxfRxrtocAaPD;
        /* synthetic */ Object dP9JRAvS2rY2YffRj;
        Object rhufr61DvVVf22Pd4Yxnl5Nae;
        Object wrgwWYmEq4lCRZfeconmk;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        UpxKYF80caerIOdD1(iJNefb8LtyDElPoR ijnefb8ltydelpor, d<? super UpxKYF80caerIOdD1> dVar) {
            super(2, dVar);
            this.ZVOwgrJnWYxfRxrtocAaPD = ijnefb8ltydelpor;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            UpxKYF80caerIOdD1 upxKYF80caerIOdD1 = new UpxKYF80caerIOdD1(this.ZVOwgrJnWYxfRxrtocAaPD, dVar);
            upxKYF80caerIOdD1.dP9JRAvS2rY2YffRj = obj;
            return upxKYF80caerIOdD1;
        }

        /* JADX WARNING: Removed duplicated region for block: B:22:0x0099 A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:23:0x009a  */
        /* JADX WARNING: Removed duplicated region for block: B:26:0x00b4 A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:27:0x00b5  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r7.B0fr7FxbJnISwe
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L_0x0055
                if (r1 == r5) goto L_0x004d
                if (r1 == r4) goto L_0x0041
                if (r1 == r3) goto L_0x0031
                if (r1 != r2) goto L_0x0029
                java.lang.Object r0 = r7.JZGsHunypk7G5c2xy2nb0z
                java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                java.lang.Object r1 = r7.rhufr61DvVVf22Pd4Yxnl5Nae
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                java.lang.Object r2 = r7.wrgwWYmEq4lCRZfeconmk
                java.lang.CharSequence r2 = (java.lang.CharSequence) r2
                java.lang.Object r3 = r7.dP9JRAvS2rY2YffRj
                com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR$JcJpBMa05gma4DwTY66mt5XdgOzL r3 = (com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR.JcJpBMa05gma4DwTY66mt5XdgOzL) r3
                sk.u.b(r8)
                goto L_0x00b9
            L_0x0029:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L_0x0031:
                java.lang.Object r1 = r7.rhufr61DvVVf22Pd4Yxnl5Nae
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                java.lang.Object r3 = r7.wrgwWYmEq4lCRZfeconmk
                java.lang.CharSequence r3 = (java.lang.CharSequence) r3
                java.lang.Object r4 = r7.dP9JRAvS2rY2YffRj
                com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR$JcJpBMa05gma4DwTY66mt5XdgOzL r4 = (com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR.JcJpBMa05gma4DwTY66mt5XdgOzL) r4
                sk.u.b(r8)
                goto L_0x009e
            L_0x0041:
                java.lang.Object r1 = r7.wrgwWYmEq4lCRZfeconmk
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                java.lang.Object r4 = r7.dP9JRAvS2rY2YffRj
                com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR$JcJpBMa05gma4DwTY66mt5XdgOzL r4 = (com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR.JcJpBMa05gma4DwTY66mt5XdgOzL) r4
                sk.u.b(r8)
                goto L_0x0085
            L_0x004d:
                java.lang.Object r1 = r7.dP9JRAvS2rY2YffRj
                com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR$JcJpBMa05gma4DwTY66mt5XdgOzL r1 = (com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR.JcJpBMa05gma4DwTY66mt5XdgOzL) r1
                sk.u.b(r8)
                goto L_0x006e
            L_0x0055:
                sk.u.b(r8)
                java.lang.Object r8 = r7.dP9JRAvS2rY2YffRj
                com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR$JcJpBMa05gma4DwTY66mt5XdgOzL r8 = (com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR.JcJpBMa05gma4DwTY66mt5XdgOzL) r8
                com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR r1 = r7.ZVOwgrJnWYxfRxrtocAaPD
                r7.dP9JRAvS2rY2YffRj = r8
                r7.B0fr7FxbJnISwe = r5
                java.lang.String r5 = "sns_alert_lackOfSettingsPermissions"
                java.lang.Object r1 = r1.getString(r5, r7)
                if (r1 != r0) goto L_0x006b
                return r0
            L_0x006b:
                r6 = r1
                r1 = r8
                r8 = r6
            L_0x006e:
                java.lang.CharSequence r8 = (java.lang.CharSequence) r8
                com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR r5 = r7.ZVOwgrJnWYxfRxrtocAaPD
                r7.dP9JRAvS2rY2YffRj = r1
                r7.wrgwWYmEq4lCRZfeconmk = r8
                r7.B0fr7FxbJnISwe = r4
                java.lang.String r4 = "sns_alert_action_ok"
                java.lang.Object r4 = r5.getString(r4, r7)
                if (r4 != r0) goto L_0x0081
                return r0
            L_0x0081:
                r6 = r1
                r1 = r8
                r8 = r4
                r4 = r6
            L_0x0085:
                java.lang.CharSequence r8 = (java.lang.CharSequence) r8
                com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR r5 = r7.ZVOwgrJnWYxfRxrtocAaPD
                r7.dP9JRAvS2rY2YffRj = r4
                r7.wrgwWYmEq4lCRZfeconmk = r1
                r7.rhufr61DvVVf22Pd4Yxnl5Nae = r8
                r7.B0fr7FxbJnISwe = r3
                java.lang.String r3 = "sns_alert_action_dont_show"
                java.lang.Object r3 = r5.getString(r3, r7)
                if (r3 != r0) goto L_0x009a
                return r0
            L_0x009a:
                r6 = r1
                r1 = r8
                r8 = r3
                r3 = r6
            L_0x009e:
                java.lang.CharSequence r8 = (java.lang.CharSequence) r8
                com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR r5 = r7.ZVOwgrJnWYxfRxrtocAaPD
                r7.dP9JRAvS2rY2YffRj = r4
                r7.wrgwWYmEq4lCRZfeconmk = r3
                r7.rhufr61DvVVf22Pd4Yxnl5Nae = r1
                r7.JZGsHunypk7G5c2xy2nb0z = r8
                r7.B0fr7FxbJnISwe = r2
                java.lang.String r2 = "sns_alert_action_cancel"
                java.lang.Object r2 = r5.getString(r2, r7)
                if (r2 != r0) goto L_0x00b5
                return r0
            L_0x00b5:
                r0 = r8
                r8 = r2
                r2 = r3
                r3 = r4
            L_0x00b9:
                java.lang.CharSequence r8 = (java.lang.CharSequence) r8
                com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR$jhxTtnFdZscKhHSo4 r4 = new com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR$jhxTtnFdZscKhHSo4
                r4.<init>(r2, r1, r0, r8)
                com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR$JcJpBMa05gma4DwTY66mt5XdgOzL r8 = r3.wrgwWYmEq4lCRZfeconmk(r4)
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR.UpxKYF80caerIOdD1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* renamed from: wrgwWYmEq4lCRZfeconmk */
        public final Object invoke(@NotNull JcJpBMa05gma4DwTY66mt5XdgOzL jcJpBMa05gma4DwTY66mt5XdgOzL, d<? super JcJpBMa05gma4DwTY66mt5XdgOzL> dVar) {
            return ((UpxKYF80caerIOdD1) create(jcJpBMa05gma4DwTY66mt5XdgOzL, dVar)).invokeSuspend(Unit.f39065a);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/sumsub/sns/core/domain/g$a;", "result", "", "wrgwWYmEq4lCRZfeconmk", "(Lcom/sumsub/sns/core/domain/g$a;)V"}, k = 3, mv = {1, 7, 1})
    static final class YJok5l3P3dNOtknUi extends t implements Function1<g.a, Unit> {
        final /* synthetic */ Function0<Unit> rhufr61DvVVf22Pd4Yxnl5Nae;
        final /* synthetic */ iJNefb8LtyDElPoR wrgwWYmEq4lCRZfeconmk;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        YJok5l3P3dNOtknUi(iJNefb8LtyDElPoR ijnefb8ltydelpor, Function0<Unit> function0) {
            super(1);
            this.wrgwWYmEq4lCRZfeconmk = ijnefb8ltydelpor;
            this.rhufr61DvVVf22Pd4Yxnl5Nae = function0;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            wrgwWYmEq4lCRZfeconmk((g.a) obj);
            return Unit.f39065a;
        }

        public final void wrgwWYmEq4lCRZfeconmk(@NotNull g.a aVar) {
            if (!this.wrgwWYmEq4lCRZfeconmk.JZGsHunypk7G5c2xy2nb0z(aVar.a())) {
                this.wrgwWYmEq4lCRZfeconmk.wrgwWYmEq4lCRZfeconmk(aVar);
            }
            this.rhufr61DvVVf22Pd4Yxnl5Nae.invoke();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$YTz1yFczxr56uhjkcO1YnUZs2F;", "", "", "wrgwWYmEq4lCRZfeconmk", "()Ljava/lang/CharSequence;", "hint", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
    public interface YTz1yFczxr56uhjkcO1YnUZs2F {
        CharSequence wrgwWYmEq4lCRZfeconmk();
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$abzEyiNbmMoyYXmuo8Btia5MG", "Ljava/util/TimerTask;", "", "run", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
    public static final class abzEyiNbmMoyYXmuo8Btia5MG extends TimerTask {
        final /* synthetic */ iJNefb8LtyDElPoR wrgwWYmEq4lCRZfeconmk;

        @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @f(c = "com.sumsub.sns.prooface.presentation.SNSLiveness3dFaceViewModel$scheduleSlowConnectionTimer$1$1$run$1", f = "SNSLiveness3dFaceViewModel.kt", l = {729}, m = "invokeSuspend")
        /* renamed from: com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR$abzEyiNbmMoyYXmuo8Btia5MG$iJNefb8LtyDElPoR  reason: collision with other inner class name */
        static final class C0641iJNefb8LtyDElPoR extends l implements Function2<m0, d<? super Unit>, Object> {
            final /* synthetic */ iJNefb8LtyDElPoR JZGsHunypk7G5c2xy2nb0z;
            int rhufr61DvVVf22Pd4Yxnl5Nae;
            Object wrgwWYmEq4lCRZfeconmk;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0641iJNefb8LtyDElPoR(iJNefb8LtyDElPoR ijnefb8ltydelpor, d<? super C0641iJNefb8LtyDElPoR> dVar) {
                super(2, dVar);
                this.JZGsHunypk7G5c2xy2nb0z = ijnefb8ltydelpor;
            }

            @NotNull
            public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
                return new C0641iJNefb8LtyDElPoR(this.JZGsHunypk7G5c2xy2nb0z, dVar);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                d0<GFWaOu9Re1afic> d0Var;
                Object f10 = d.f();
                int i10 = this.rhufr61DvVVf22Pd4Yxnl5Nae;
                if (i10 == 0) {
                    u.b(obj);
                    d0<GFWaOu9Re1afic> dP9JRAvS2rY2YffRj = this.JZGsHunypk7G5c2xy2nb0z.dP9JRAvS2rY2YffRj();
                    iJNefb8LtyDElPoR ijnefb8ltydelpor = this.JZGsHunypk7G5c2xy2nb0z;
                    this.wrgwWYmEq4lCRZfeconmk = dP9JRAvS2rY2YffRj;
                    this.rhufr61DvVVf22Pd4Yxnl5Nae = 1;
                    Object wrgwWYmEq4lCRZfeconmk2 = ijnefb8ltydelpor.getString("sns_facescan_hint_processingTakesTooLong", this);
                    if (wrgwWYmEq4lCRZfeconmk2 == f10) {
                        return f10;
                    }
                    d0Var = dP9JRAvS2rY2YffRj;
                    obj = wrgwWYmEq4lCRZfeconmk2;
                } else if (i10 == 1) {
                    d0Var = (d0) this.wrgwWYmEq4lCRZfeconmk;
                    u.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                d0Var.postValue(new GFWaOu9Re1afic.qc33DT97QYR3Gh((CharSequence) obj));
                return Unit.f39065a;
            }

            /* renamed from: wrgwWYmEq4lCRZfeconmk */
            public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
                return ((C0641iJNefb8LtyDElPoR) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
            }
        }

        abzEyiNbmMoyYXmuo8Btia5MG(iJNefb8LtyDElPoR ijnefb8ltydelpor) {
            this.wrgwWYmEq4lCRZfeconmk = ijnefb8ltydelpor;
        }

        public void run() {
            y1 unused = k.d(v0.a(this.wrgwWYmEq4lCRZfeconmk), (CoroutineContext) null, (o0) null, new C0641iJNefb8LtyDElPoR(this.wrgwWYmEq4lCRZfeconmk, (d<? super C0641iJNefb8LtyDElPoR>) null), 3, (Object) null);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.sns.prooface.presentation.SNSLiveness3dFaceViewModel$refuseShowSettingsDialog$1", f = "SNSLiveness3dFaceViewModel.kt", l = {}, m = "invokeSuspend")
    static final class d3qQDh882PtvroztmEgN extends l implements Function2<m0, d<? super Unit>, Object> {
        final /* synthetic */ iJNefb8LtyDElPoR rhufr61DvVVf22Pd4Yxnl5Nae;
        int wrgwWYmEq4lCRZfeconmk;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d3qQDh882PtvroztmEgN(iJNefb8LtyDElPoR ijnefb8ltydelpor, d<? super d3qQDh882PtvroztmEgN> dVar) {
            super(2, dVar);
            this.rhufr61DvVVf22Pd4Yxnl5Nae = ijnefb8ltydelpor;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new d3qQDh882PtvroztmEgN(this.rhufr61DvVVf22Pd4Yxnl5Nae, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.wrgwWYmEq4lCRZfeconmk == 0) {
                u.b(obj);
                this.rhufr61DvVVf22Pd4Yxnl5Nae.dP9JRAvS2rY2YffRj.g();
                return Unit.f39065a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        /* renamed from: wrgwWYmEq4lCRZfeconmk */
        public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
            return ((d3qQDh882PtvroztmEgN) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "wrgwWYmEq4lCRZfeconmk", "()V"}, k = 3, mv = {1, 7, 1})
    static final class gF9GA8PBls extends t implements Function0<Unit> {
        final /* synthetic */ v1 wrgwWYmEq4lCRZfeconmk;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        gF9GA8PBls(v1 v1Var) {
            super(0);
            this.wrgwWYmEq4lCRZfeconmk = v1Var;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            wrgwWYmEq4lCRZfeconmk();
            return Unit.f39065a;
        }

        public final void wrgwWYmEq4lCRZfeconmk() {
            this.wrgwWYmEq4lCRZfeconmk.close();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.sns.prooface.presentation.SNSLiveness3dFaceViewModel$finishWithReason$1", f = "SNSLiveness3dFaceViewModel.kt", l = {}, m = "invokeSuspend")
    static final class gkPfn9VW1ybJ5rXB7 extends l implements Function2<m0, d<? super Unit>, Object> {
        final /* synthetic */ String B0fr7FxbJnISwe;
        final /* synthetic */ SNSLivenessReason JZGsHunypk7G5c2xy2nb0z;
        final /* synthetic */ iJNefb8LtyDElPoR rhufr61DvVVf22Pd4Yxnl5Nae;
        int wrgwWYmEq4lCRZfeconmk;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        gkPfn9VW1ybJ5rXB7(iJNefb8LtyDElPoR ijnefb8ltydelpor, SNSLivenessReason sNSLivenessReason, String str, d<? super gkPfn9VW1ybJ5rXB7> dVar) {
            super(2, dVar);
            this.rhufr61DvVVf22Pd4Yxnl5Nae = ijnefb8ltydelpor;
            this.JZGsHunypk7G5c2xy2nb0z = sNSLivenessReason;
            this.B0fr7FxbJnISwe = str;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new gkPfn9VW1ybJ5rXB7(this.rhufr61DvVVf22Pd4Yxnl5Nae, this.JZGsHunypk7G5c2xy2nb0z, this.B0fr7FxbJnISwe, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            boolean z10;
            t.c cVar;
            Object unused = d.f();
            if (this.wrgwWYmEq4lCRZfeconmk == 0) {
                u.b(obj);
                String rhufr61DvVVf22Pd4Yxnl5Nae2 = this.rhufr61DvVVf22Pd4Yxnl5Nae.Bvolmt2bjWuHe;
                if (rhufr61DvVVf22Pd4Yxnl5Nae2 == null || rhufr61DvVVf22Pd4Yxnl5Nae2.length() == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    cVar = new t.c(this.JZGsHunypk7G5c2xy2nb0z);
                } else {
                    String rhufr61DvVVf22Pd4Yxnl5Nae3 = this.rhufr61DvVVf22Pd4Yxnl5Nae.Bvolmt2bjWuHe;
                    a dP9JRAvS2rY2YffRj = this.rhufr61DvVVf22Pd4Yxnl5Nae.ZVOwgrJnWYxfRxrtocAaPD;
                    FlowActionType flowActionType = FlowActionType.Companion.get(this.rhufr61DvVVf22Pd4Yxnl5Nae.uCXhRULJ5rtUp7);
                    if (flowActionType == null) {
                        flowActionType = FlowActionType.FaceEnrollment;
                    }
                    dP9JRAvS2rY2YffRj.a((SNSSDKState) new SNSSDKState.ActionCompleted(rhufr61DvVVf22Pd4Yxnl5Nae3, flowActionType, this.B0fr7FxbJnISwe, m0.f(y.a("reason", this.JZGsHunypk7G5c2xy2nb0z))));
                    cVar = new t.b(rhufr61DvVVf22Pd4Yxnl5Nae3, this.rhufr61DvVVf22Pd4Yxnl5Nae.uCXhRULJ5rtUp7, this.JZGsHunypk7G5c2xy2nb0z, this.B0fr7FxbJnISwe);
                }
                com.sumsub.sns.prooface.iJNefb8LtyDElPoR.wrgwWYmEq4lCRZfeconmk("SumSubProoface", "finish: " + cVar, (Throwable) null, 4, (Object) null);
                SNSViewModel.finish$default(this.rhufr61DvVVf22Pd4Yxnl5Nae, (o) null, cVar, (Long) null, 5, (Object) null);
                return Unit.f39065a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        /* renamed from: wrgwWYmEq4lCRZfeconmk */
        public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
            return ((gkPfn9VW1ybJ5rXB7) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.sns.prooface.presentation.SNSLiveness3dFaceViewModel$1", f = "SNSLiveness3dFaceViewModel.kt", l = {277}, m = "invokeSuspend")
    /* renamed from: com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR$iJNefb8LtyDElPoR  reason: collision with other inner class name */
    static final class C0642iJNefb8LtyDElPoR extends l implements Function2<m0, d<? super Unit>, Object> {
        final /* synthetic */ iJNefb8LtyDElPoR rhufr61DvVVf22Pd4Yxnl5Nae;
        int wrgwWYmEq4lCRZfeconmk;

        @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/sumsub/sns/prooface/data/YTz1yFczxr56uhjkcO1YnUZs2F;", "it", "", "wrgwWYmEq4lCRZfeconmk", "(Lcom/sumsub/sns/prooface/data/YTz1yFczxr56uhjkcO1YnUZs2F;Lkotlin/coroutines/d;)Ljava/lang/Object;"}, k = 3, mv = {1, 7, 1})
        /* renamed from: com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR$iJNefb8LtyDElPoR$iJNefb8LtyDElPoR  reason: collision with other inner class name */
        static final class C0643iJNefb8LtyDElPoR<T> implements on.g {
            final /* synthetic */ iJNefb8LtyDElPoR wrgwWYmEq4lCRZfeconmk;

            C0643iJNefb8LtyDElPoR(iJNefb8LtyDElPoR ijnefb8ltydelpor) {
                this.wrgwWYmEq4lCRZfeconmk = ijnefb8ltydelpor;
            }

            /* renamed from: wrgwWYmEq4lCRZfeconmk */
            public final Object emit(@NotNull com.sumsub.sns.prooface.data.YTz1yFczxr56uhjkcO1YnUZs2F yTz1yFczxr56uhjkcO1YnUZs2F, @NotNull d<? super Unit> dVar) {
                this.wrgwWYmEq4lCRZfeconmk.B0fr7FxbJnISwe.wrgwWYmEq4lCRZfeconmk(yTz1yFczxr56uhjkcO1YnUZs2F);
                return Unit.f39065a;
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u0002H@"}, d2 = {"T", "R", "Lon/g;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @f(c = "com.sumsub.sns.prooface.presentation.SNSLiveness3dFaceViewModel$1$invokeSuspend$$inlined$transform$1", f = "SNSLiveness3dFaceViewModel.kt", l = {40}, m = "invokeSuspend")
        /* renamed from: com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR$iJNefb8LtyDElPoR$mLLj39FEMvHLx2pTR8Xx */
        public static final class mLLj39FEMvHLx2pTR8Xx extends l implements Function2<on.g<? super com.sumsub.sns.prooface.data.YTz1yFczxr56uhjkcO1YnUZs2F>, d<? super Unit>, Object> {
            final /* synthetic */ iJNefb8LtyDElPoR B0fr7FxbJnISwe;
            final /* synthetic */ on.f JZGsHunypk7G5c2xy2nb0z;
            private /* synthetic */ Object rhufr61DvVVf22Pd4Yxnl5Nae;
            int wrgwWYmEq4lCRZfeconmk;

            @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "R", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/d;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
            /* renamed from: com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR$iJNefb8LtyDElPoR$mLLj39FEMvHLx2pTR8Xx$iJNefb8LtyDElPoR  reason: collision with other inner class name */
            public static final class C0644iJNefb8LtyDElPoR<T> implements on.g {
                final /* synthetic */ iJNefb8LtyDElPoR rhufr61DvVVf22Pd4Yxnl5Nae;
                final /* synthetic */ on.g<com.sumsub.sns.prooface.data.YTz1yFczxr56uhjkcO1YnUZs2F> wrgwWYmEq4lCRZfeconmk;

                @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
                @f(c = "com.sumsub.sns.prooface.presentation.SNSLiveness3dFaceViewModel$1$invokeSuspend$$inlined$transform$1$1", f = "SNSLiveness3dFaceViewModel.kt", l = {228}, m = "emit")
                /* renamed from: com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR$iJNefb8LtyDElPoR$mLLj39FEMvHLx2pTR8Xx$iJNefb8LtyDElPoR$iJNefb8LtyDElPoR  reason: collision with other inner class name */
                public static final class C0645iJNefb8LtyDElPoR extends kotlin.coroutines.jvm.internal.d {
                    final /* synthetic */ C0644iJNefb8LtyDElPoR JZGsHunypk7G5c2xy2nb0z;
                    int rhufr61DvVVf22Pd4Yxnl5Nae;
                    /* synthetic */ Object wrgwWYmEq4lCRZfeconmk;

                    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                    public C0645iJNefb8LtyDElPoR(C0644iJNefb8LtyDElPoR ijnefb8ltydelpor, d dVar) {
                        super(dVar);
                        this.JZGsHunypk7G5c2xy2nb0z = ijnefb8ltydelpor;
                    }

                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.wrgwWYmEq4lCRZfeconmk = obj;
                        this.rhufr61DvVVf22Pd4Yxnl5Nae |= Integer.MIN_VALUE;
                        return this.JZGsHunypk7G5c2xy2nb0z.emit(null, this);
                    }
                }

                public C0644iJNefb8LtyDElPoR(on.g gVar, iJNefb8LtyDElPoR ijnefb8ltydelpor) {
                    this.rhufr61DvVVf22Pd4Yxnl5Nae = ijnefb8ltydelpor;
                    this.wrgwWYmEq4lCRZfeconmk = gVar;
                }

                /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
                /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                public final java.lang.Object emit(T r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r8) {
                    /*
                        r6 = this;
                        boolean r0 = r8 instanceof com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR.C0642iJNefb8LtyDElPoR.mLLj39FEMvHLx2pTR8Xx.C0644iJNefb8LtyDElPoR.C0645iJNefb8LtyDElPoR
                        if (r0 == 0) goto L_0x0013
                        r0 = r8
                        com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR$iJNefb8LtyDElPoR$mLLj39FEMvHLx2pTR8Xx$iJNefb8LtyDElPoR$iJNefb8LtyDElPoR r0 = (com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR.C0642iJNefb8LtyDElPoR.mLLj39FEMvHLx2pTR8Xx.C0644iJNefb8LtyDElPoR.C0645iJNefb8LtyDElPoR) r0
                        int r1 = r0.rhufr61DvVVf22Pd4Yxnl5Nae
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L_0x0013
                        int r1 = r1 - r2
                        r0.rhufr61DvVVf22Pd4Yxnl5Nae = r1
                        goto L_0x0018
                    L_0x0013:
                        com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR$iJNefb8LtyDElPoR$mLLj39FEMvHLx2pTR8Xx$iJNefb8LtyDElPoR$iJNefb8LtyDElPoR r0 = new com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR$iJNefb8LtyDElPoR$mLLj39FEMvHLx2pTR8Xx$iJNefb8LtyDElPoR$iJNefb8LtyDElPoR
                        r0.<init>(r6, r8)
                    L_0x0018:
                        java.lang.Object r8 = r0.wrgwWYmEq4lCRZfeconmk
                        java.lang.Object r1 = vk.d.f()
                        int r2 = r0.rhufr61DvVVf22Pd4Yxnl5Nae
                        r3 = 1
                        if (r2 == 0) goto L_0x0031
                        if (r2 != r3) goto L_0x0029
                        sk.u.b(r8)
                        goto L_0x0069
                    L_0x0029:
                        java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                        java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                        r7.<init>(r8)
                        throw r7
                    L_0x0031:
                        sk.u.b(r8)
                        on.g<com.sumsub.sns.prooface.data.YTz1yFczxr56uhjkcO1YnUZs2F> r8 = r6.wrgwWYmEq4lCRZfeconmk
                        sk.x r7 = (sk.x) r7
                        com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR r2 = r6.rhufr61DvVVf22Pd4Yxnl5Nae
                        int r2 = r2.lCEbTNOrrhWGJR
                        if (r2 == 0) goto L_0x0069
                        com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR r2 = r6.rhufr61DvVVf22Pd4Yxnl5Nae
                        java.lang.Object r4 = r7.d()
                        android.graphics.Bitmap r4 = (android.graphics.Bitmap) r4
                        java.lang.Object r5 = r7.e()
                        android.util.Size r5 = (android.util.Size) r5
                        java.lang.Object r7 = r7.f()
                        java.lang.String r7 = (java.lang.String) r7
                        com.sumsub.sns.prooface.data.YTz1yFczxr56uhjkcO1YnUZs2F r7 = r2.wrgwWYmEq4lCRZfeconmk((android.graphics.Bitmap) r4, (android.util.Size) r5, (java.lang.String) r7)
                        com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR r2 = r6.rhufr61DvVVf22Pd4Yxnl5Nae
                        int r2 = r2.lCEbTNOrrhWGJR
                        if (r2 == 0) goto L_0x0069
                        r0.rhufr61DvVVf22Pd4Yxnl5Nae = r3
                        java.lang.Object r7 = r8.emit(r7, r0)
                        if (r7 != r1) goto L_0x0069
                        return r1
                    L_0x0069:
                        kotlin.Unit r7 = kotlin.Unit.f39065a
                        return r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR.C0642iJNefb8LtyDElPoR.mLLj39FEMvHLx2pTR8Xx.C0644iJNefb8LtyDElPoR.emit(java.lang.Object, kotlin.coroutines.d):java.lang.Object");
                }
            }

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public mLLj39FEMvHLx2pTR8Xx(on.f fVar, d dVar, iJNefb8LtyDElPoR ijnefb8ltydelpor) {
                super(2, dVar);
                this.JZGsHunypk7G5c2xy2nb0z = fVar;
                this.B0fr7FxbJnISwe = ijnefb8ltydelpor;
            }

            @NotNull
            public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
                mLLj39FEMvHLx2pTR8Xx mllj39femvhlx2ptr8xx = new mLLj39FEMvHLx2pTR8Xx(this.JZGsHunypk7G5c2xy2nb0z, dVar, this.B0fr7FxbJnISwe);
                mllj39femvhlx2ptr8xx.rhufr61DvVVf22Pd4Yxnl5Nae = obj;
                return mllj39femvhlx2ptr8xx;
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object f10 = d.f();
                int i10 = this.wrgwWYmEq4lCRZfeconmk;
                if (i10 == 0) {
                    u.b(obj);
                    on.f fVar = this.JZGsHunypk7G5c2xy2nb0z;
                    C0644iJNefb8LtyDElPoR ijnefb8ltydelpor = new C0644iJNefb8LtyDElPoR((on.g) this.rhufr61DvVVf22Pd4Yxnl5Nae, this.B0fr7FxbJnISwe);
                    this.wrgwWYmEq4lCRZfeconmk = 1;
                    if (fVar.collect(ijnefb8ltydelpor, this) == f10) {
                        return f10;
                    }
                } else if (i10 == 1) {
                    u.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.f39065a;
            }

            /* renamed from: wrgwWYmEq4lCRZfeconmk */
            public final Object invoke(@NotNull on.g<? super com.sumsub.sns.prooface.data.YTz1yFczxr56uhjkcO1YnUZs2F> gVar, d<? super Unit> dVar) {
                return ((mLLj39FEMvHLx2pTR8Xx) create(gVar, dVar)).invokeSuspend(Unit.f39065a);
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0642iJNefb8LtyDElPoR(iJNefb8LtyDElPoR ijnefb8ltydelpor, d<? super C0642iJNefb8LtyDElPoR> dVar) {
            super(2, dVar);
            this.rhufr61DvVVf22Pd4Yxnl5Nae = ijnefb8ltydelpor;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new C0642iJNefb8LtyDElPoR(this.rhufr61DvVVf22Pd4Yxnl5Nae, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.wrgwWYmEq4lCRZfeconmk;
            if (i10 == 0) {
                u.b(obj);
                on.f z10 = h.z(new mLLj39FEMvHLx2pTR8Xx(this.rhufr61DvVVf22Pd4Yxnl5Nae.xkOuTTxIKTqenyqsleZkUVG, (d) null, this.rhufr61DvVVf22Pd4Yxnl5Nae));
                C0643iJNefb8LtyDElPoR ijnefb8ltydelpor = new C0643iJNefb8LtyDElPoR(this.rhufr61DvVVf22Pd4Yxnl5Nae);
                this.wrgwWYmEq4lCRZfeconmk = 1;
                if (z10.collect(ijnefb8ltydelpor, this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.f39065a;
        }

        /* renamed from: wrgwWYmEq4lCRZfeconmk */
        public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
            return ((C0642iJNefb8LtyDElPoR) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$jXHFUd1WIHDsEG2r", "Lcom/sumsub/sns/prooface/network/Liveness3dFaceRepository$iJNefb8LtyDElPoR;", "Lcom/sumsub/sns/prooface/network/Liveness3dFaceRepository$LivenessRepositoryResult;", "result", "", "wrgwWYmEq4lCRZfeconmk", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
    public static final class jXHFUd1WIHDsEG2r implements Liveness3dFaceRepository.iJNefb8LtyDElPoR {
        final /* synthetic */ iJNefb8LtyDElPoR wrgwWYmEq4lCRZfeconmk;

        @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @f(c = "com.sumsub.sns.prooface.presentation.SNSLiveness3dFaceViewModel$livenessCallback$1$onResult$4", f = "SNSLiveness3dFaceViewModel.kt", l = {176}, m = "invokeSuspend")
        static final class QoFVcIjl0Mw4HXgC extends l implements Function2<m0, d<? super Unit>, Object> {
            final /* synthetic */ iJNefb8LtyDElPoR B0fr7FxbJnISwe;
            int JZGsHunypk7G5c2xy2nb0z;
            Object rhufr61DvVVf22Pd4Yxnl5Nae;
            Object wrgwWYmEq4lCRZfeconmk;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            QoFVcIjl0Mw4HXgC(iJNefb8LtyDElPoR ijnefb8ltydelpor, d<? super QoFVcIjl0Mw4HXgC> dVar) {
                super(2, dVar);
                this.B0fr7FxbJnISwe = ijnefb8ltydelpor;
            }

            @NotNull
            public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
                return new QoFVcIjl0Mw4HXgC(this.B0fr7FxbJnISwe, dVar);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                d0<GFWaOu9Re1afic> d0Var;
                Bitmap bitmap;
                Object f10 = d.f();
                int i10 = this.JZGsHunypk7G5c2xy2nb0z;
                if (i10 == 0) {
                    u.b(obj);
                    d0Var = this.B0fr7FxbJnISwe.dP9JRAvS2rY2YffRj();
                    Bitmap LMDG4xnZyTFw6ZNDXezZzRr = this.B0fr7FxbJnISwe.JsMfxNzMbK;
                    iJNefb8LtyDElPoR ijnefb8ltydelpor = this.B0fr7FxbJnISwe;
                    this.wrgwWYmEq4lCRZfeconmk = d0Var;
                    this.rhufr61DvVVf22Pd4Yxnl5Nae = LMDG4xnZyTFw6ZNDXezZzRr;
                    this.JZGsHunypk7G5c2xy2nb0z = 1;
                    Object wrgwWYmEq4lCRZfeconmk2 = ijnefb8ltydelpor.getString("sns_facescan_hint_processing", this);
                    if (wrgwWYmEq4lCRZfeconmk2 == f10) {
                        return f10;
                    }
                    bitmap = LMDG4xnZyTFw6ZNDXezZzRr;
                    obj = wrgwWYmEq4lCRZfeconmk2;
                } else if (i10 == 1) {
                    bitmap = (Bitmap) this.rhufr61DvVVf22Pd4Yxnl5Nae;
                    d0Var = (d0) this.wrgwWYmEq4lCRZfeconmk;
                    u.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                d0Var.postValue(new GFWaOu9Re1afic.mLLj39FEMvHLx2pTR8Xx(bitmap, (CharSequence) obj));
                return Unit.f39065a;
            }

            /* renamed from: wrgwWYmEq4lCRZfeconmk */
            public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
                return ((QoFVcIjl0Mw4HXgC) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @f(c = "com.sumsub.sns.prooface.presentation.SNSLiveness3dFaceViewModel$livenessCallback$1$onResult$2", f = "SNSLiveness3dFaceViewModel.kt", l = {152}, m = "invokeSuspend")
        /* renamed from: com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR$jXHFUd1WIHDsEG2r$iJNefb8LtyDElPoR  reason: collision with other inner class name */
        static final class C0646iJNefb8LtyDElPoR extends l implements Function2<m0, d<? super Unit>, Object> {
            final /* synthetic */ iJNefb8LtyDElPoR B0fr7FxbJnISwe;
            int JZGsHunypk7G5c2xy2nb0z;
            final /* synthetic */ boolean dP9JRAvS2rY2YffRj;
            boolean rhufr61DvVVf22Pd4Yxnl5Nae;
            Object wrgwWYmEq4lCRZfeconmk;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0646iJNefb8LtyDElPoR(iJNefb8LtyDElPoR ijnefb8ltydelpor, boolean z10, d<? super C0646iJNefb8LtyDElPoR> dVar) {
                super(2, dVar);
                this.B0fr7FxbJnISwe = ijnefb8ltydelpor;
                this.dP9JRAvS2rY2YffRj = z10;
            }

            @NotNull
            public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
                return new C0646iJNefb8LtyDElPoR(this.B0fr7FxbJnISwe, this.dP9JRAvS2rY2YffRj, dVar);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                d0<GFWaOu9Re1afic> d0Var;
                boolean z10;
                Object f10 = d.f();
                int i10 = this.JZGsHunypk7G5c2xy2nb0z;
                if (i10 == 0) {
                    u.b(obj);
                    d0Var = this.B0fr7FxbJnISwe.dP9JRAvS2rY2YffRj();
                    boolean z11 = this.dP9JRAvS2rY2YffRj;
                    iJNefb8LtyDElPoR ijnefb8ltydelpor = this.B0fr7FxbJnISwe;
                    this.wrgwWYmEq4lCRZfeconmk = d0Var;
                    this.rhufr61DvVVf22Pd4Yxnl5Nae = z11;
                    this.JZGsHunypk7G5c2xy2nb0z = 1;
                    Object wrgwWYmEq4lCRZfeconmk2 = ijnefb8ltydelpor.getString("sns_facescan_hint_facePosition", this);
                    if (wrgwWYmEq4lCRZfeconmk2 == f10) {
                        return f10;
                    }
                    z10 = z11;
                    obj = wrgwWYmEq4lCRZfeconmk2;
                } else if (i10 == 1) {
                    z10 = this.rhufr61DvVVf22Pd4Yxnl5Nae;
                    d0Var = (d0) this.wrgwWYmEq4lCRZfeconmk;
                    u.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                d0Var.postValue(new GFWaOu9Re1afic.C0638GFWaOu9Re1afic(z10, (CharSequence) obj));
                return Unit.f39065a;
            }

            /* renamed from: wrgwWYmEq4lCRZfeconmk */
            public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
                return ((C0646iJNefb8LtyDElPoR) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @f(c = "com.sumsub.sns.prooface.presentation.SNSLiveness3dFaceViewModel$livenessCallback$1$onResult$3", f = "SNSLiveness3dFaceViewModel.kt", l = {164}, m = "invokeSuspend")
        static final class mLLj39FEMvHLx2pTR8Xx extends l implements Function2<m0, d<? super Unit>, Object> {
            final /* synthetic */ iJNefb8LtyDElPoR B0fr7FxbJnISwe;
            int JZGsHunypk7G5c2xy2nb0z;
            int rhufr61DvVVf22Pd4Yxnl5Nae;
            Object wrgwWYmEq4lCRZfeconmk;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            mLLj39FEMvHLx2pTR8Xx(iJNefb8LtyDElPoR ijnefb8ltydelpor, d<? super mLLj39FEMvHLx2pTR8Xx> dVar) {
                super(2, dVar);
                this.B0fr7FxbJnISwe = ijnefb8ltydelpor;
            }

            @NotNull
            public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
                return new mLLj39FEMvHLx2pTR8Xx(this.B0fr7FxbJnISwe, dVar);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                d0<GFWaOu9Re1afic> d0Var;
                int i10;
                Object f10 = d.f();
                int i11 = this.JZGsHunypk7G5c2xy2nb0z;
                boolean z10 = false;
                if (i11 == 0) {
                    u.b(obj);
                    d0Var = this.B0fr7FxbJnISwe.dP9JRAvS2rY2YffRj();
                    iJNefb8LtyDElPoR ijnefb8ltydelpor = this.B0fr7FxbJnISwe;
                    this.wrgwWYmEq4lCRZfeconmk = d0Var;
                    this.rhufr61DvVVf22Pd4Yxnl5Nae = 0;
                    this.JZGsHunypk7G5c2xy2nb0z = 1;
                    obj = ijnefb8ltydelpor.getString("sns_facescan_hint_facePosition", this);
                    if (obj == f10) {
                        return f10;
                    }
                    i10 = 0;
                } else if (i11 == 1) {
                    i10 = this.rhufr61DvVVf22Pd4Yxnl5Nae;
                    d0Var = (d0) this.wrgwWYmEq4lCRZfeconmk;
                    u.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                CharSequence charSequence = (CharSequence) obj;
                if (i10 != 0) {
                    z10 = true;
                }
                d0Var.postValue(new GFWaOu9Re1afic.C0638GFWaOu9Re1afic(z10, charSequence));
                return Unit.f39065a;
            }

            /* renamed from: wrgwWYmEq4lCRZfeconmk */
            public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
                return ((mLLj39FEMvHLx2pTR8Xx) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @f(c = "com.sumsub.sns.prooface.presentation.SNSLiveness3dFaceViewModel$livenessCallback$1$onResult$6", f = "SNSLiveness3dFaceViewModel.kt", l = {208, 209, 215}, m = "invokeSuspend")
        static final class qc33DT97QYR3Gh extends l implements Function2<m0, d<? super Unit>, Object> {
            Object B0fr7FxbJnISwe;
            Object JZGsHunypk7G5c2xy2nb0z;
            final /* synthetic */ Liveness3dFaceRepository.LivenessRepositoryResult TP8Es9tZkLy2tCN;
            final /* synthetic */ iJNefb8LtyDElPoR ZVOwgrJnWYxfRxrtocAaPD;
            int dP9JRAvS2rY2YffRj;
            Object rhufr61DvVVf22Pd4Yxnl5Nae;
            Object wrgwWYmEq4lCRZfeconmk;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            qc33DT97QYR3Gh(iJNefb8LtyDElPoR ijnefb8ltydelpor, Liveness3dFaceRepository.LivenessRepositoryResult livenessRepositoryResult, d<? super qc33DT97QYR3Gh> dVar) {
                super(2, dVar);
                this.ZVOwgrJnWYxfRxrtocAaPD = ijnefb8ltydelpor;
                this.TP8Es9tZkLy2tCN = livenessRepositoryResult;
            }

            @NotNull
            public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
                return new qc33DT97QYR3Gh(this.ZVOwgrJnWYxfRxrtocAaPD, this.TP8Es9tZkLy2tCN, dVar);
            }

            /* JADX WARNING: Removed duplicated region for block: B:19:0x00d0 A[RETURN] */
            /* JADX WARNING: Removed duplicated region for block: B:20:0x00d1  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r12) {
                /*
                    r11 = this;
                    java.lang.Object r0 = vk.d.f()
                    int r1 = r11.dP9JRAvS2rY2YffRj
                    r2 = 0
                    r3 = 3
                    r4 = 2
                    r5 = 1
                    if (r1 == 0) goto L_0x004b
                    if (r1 == r5) goto L_0x003f
                    if (r1 == r4) goto L_0x002f
                    if (r1 != r3) goto L_0x0027
                    java.lang.Object r0 = r11.B0fr7FxbJnISwe
                    java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                    java.lang.Object r1 = r11.JZGsHunypk7G5c2xy2nb0z
                    java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                    java.lang.Object r2 = r11.rhufr61DvVVf22Pd4Yxnl5Nae
                    com.sumsub.sns.prooface.data.jhxTtnFdZscKhHSo4 r2 = (com.sumsub.sns.prooface.data.jhxTtnFdZscKhHSo4) r2
                    java.lang.Object r3 = r11.wrgwWYmEq4lCRZfeconmk
                    androidx.lifecycle.d0 r3 = (androidx.lifecycle.d0) r3
                    sk.u.b(r12)
                    goto L_0x00d5
                L_0x0027:
                    java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r12.<init>(r0)
                    throw r12
                L_0x002f:
                    java.lang.Object r1 = r11.JZGsHunypk7G5c2xy2nb0z
                    java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                    java.lang.Object r4 = r11.rhufr61DvVVf22Pd4Yxnl5Nae
                    com.sumsub.sns.prooface.data.jhxTtnFdZscKhHSo4 r4 = (com.sumsub.sns.prooface.data.jhxTtnFdZscKhHSo4) r4
                    java.lang.Object r6 = r11.wrgwWYmEq4lCRZfeconmk
                    androidx.lifecycle.d0 r6 = (androidx.lifecycle.d0) r6
                    sk.u.b(r12)
                    goto L_0x00a0
                L_0x003f:
                    java.lang.Object r1 = r11.rhufr61DvVVf22Pd4Yxnl5Nae
                    com.sumsub.sns.prooface.data.jhxTtnFdZscKhHSo4 r1 = (com.sumsub.sns.prooface.data.jhxTtnFdZscKhHSo4) r1
                    java.lang.Object r6 = r11.wrgwWYmEq4lCRZfeconmk
                    androidx.lifecycle.d0 r6 = (androidx.lifecycle.d0) r6
                    sk.u.b(r12)
                    goto L_0x006d
                L_0x004b:
                    sk.u.b(r12)
                    com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR r12 = r11.ZVOwgrJnWYxfRxrtocAaPD
                    androidx.lifecycle.d0 r6 = r12.dP9JRAvS2rY2YffRj()
                    com.sumsub.sns.prooface.network.Liveness3dFaceRepository$LivenessRepositoryResult r12 = r11.TP8Es9tZkLy2tCN
                    com.sumsub.sns.prooface.network.Liveness3dFaceRepository$LivenessRepositoryResult$GFWaOu9Re1afic r12 = (com.sumsub.sns.prooface.network.Liveness3dFaceRepository.LivenessRepositoryResult.GFWaOu9Re1afic) r12
                    com.sumsub.sns.prooface.data.jhxTtnFdZscKhHSo4 r1 = r12.wrgwWYmEq4lCRZfeconmk()
                    com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR r12 = r11.ZVOwgrJnWYxfRxrtocAaPD
                    r11.wrgwWYmEq4lCRZfeconmk = r6
                    r11.rhufr61DvVVf22Pd4Yxnl5Nae = r1
                    r11.dP9JRAvS2rY2YffRj = r5
                    java.lang.String r7 = "sns_facescan_action_retry"
                    java.lang.Object r12 = r12.getString(r7, r11)
                    if (r12 != r0) goto L_0x006d
                    return r0
                L_0x006d:
                    java.lang.CharSequence r12 = (java.lang.CharSequence) r12
                    com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR r7 = r11.ZVOwgrJnWYxfRxrtocAaPD
                    kotlin.jvm.internal.s0 r8 = kotlin.jvm.internal.s0.f39155a
                    java.lang.Object[] r8 = new java.lang.Object[r5]
                    com.sumsub.sns.prooface.network.Liveness3dFaceRepository$LivenessRepositoryResult r9 = r11.TP8Es9tZkLy2tCN
                    com.sumsub.sns.prooface.network.Liveness3dFaceRepository$LivenessRepositoryResult$GFWaOu9Re1afic r9 = (com.sumsub.sns.prooface.network.Liveness3dFaceRepository.LivenessRepositoryResult.GFWaOu9Re1afic) r9
                    com.sumsub.sns.prooface.data.jhxTtnFdZscKhHSo4 r9 = r9.wrgwWYmEq4lCRZfeconmk()
                    java.lang.String r9 = r7.wrgwWYmEq4lCRZfeconmk((com.sumsub.sns.prooface.data.jhxTtnFdZscKhHSo4) r9)
                    r8[r2] = r9
                    java.lang.Object[] r8 = java.util.Arrays.copyOf(r8, r5)
                    java.lang.String r9 = "sns_facescan_result_%s_title"
                    java.lang.String r8 = java.lang.String.format(r9, r8)
                    r11.wrgwWYmEq4lCRZfeconmk = r6
                    r11.rhufr61DvVVf22Pd4Yxnl5Nae = r1
                    r11.JZGsHunypk7G5c2xy2nb0z = r12
                    r11.dP9JRAvS2rY2YffRj = r4
                    java.lang.Object r4 = r7.getString(r8, r11)
                    if (r4 != r0) goto L_0x009c
                    return r0
                L_0x009c:
                    r10 = r1
                    r1 = r12
                    r12 = r4
                    r4 = r10
                L_0x00a0:
                    java.lang.CharSequence r12 = (java.lang.CharSequence) r12
                    com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR r7 = r11.ZVOwgrJnWYxfRxrtocAaPD
                    kotlin.jvm.internal.s0 r8 = kotlin.jvm.internal.s0.f39155a
                    java.lang.Object[] r8 = new java.lang.Object[r5]
                    com.sumsub.sns.prooface.network.Liveness3dFaceRepository$LivenessRepositoryResult r9 = r11.TP8Es9tZkLy2tCN
                    com.sumsub.sns.prooface.network.Liveness3dFaceRepository$LivenessRepositoryResult$GFWaOu9Re1afic r9 = (com.sumsub.sns.prooface.network.Liveness3dFaceRepository.LivenessRepositoryResult.GFWaOu9Re1afic) r9
                    com.sumsub.sns.prooface.data.jhxTtnFdZscKhHSo4 r9 = r9.wrgwWYmEq4lCRZfeconmk()
                    java.lang.String r9 = r7.wrgwWYmEq4lCRZfeconmk((com.sumsub.sns.prooface.data.jhxTtnFdZscKhHSo4) r9)
                    r8[r2] = r9
                    java.lang.Object[] r2 = java.util.Arrays.copyOf(r8, r5)
                    java.lang.String r5 = "sns_facescan_result_%s_text"
                    java.lang.String r2 = java.lang.String.format(r5, r2)
                    r11.wrgwWYmEq4lCRZfeconmk = r6
                    r11.rhufr61DvVVf22Pd4Yxnl5Nae = r4
                    r11.JZGsHunypk7G5c2xy2nb0z = r1
                    r11.B0fr7FxbJnISwe = r12
                    r11.dP9JRAvS2rY2YffRj = r3
                    java.lang.Object r2 = r7.getString(r2, r11)
                    if (r2 != r0) goto L_0x00d1
                    return r0
                L_0x00d1:
                    r0 = r12
                    r12 = r2
                    r2 = r4
                    r3 = r6
                L_0x00d5:
                    java.lang.CharSequence r12 = (java.lang.CharSequence) r12
                    com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR$GFWaOu9Re1afic$kMlI2NSD6J3WeVPZ r4 = new com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR$GFWaOu9Re1afic$kMlI2NSD6J3WeVPZ
                    r4.<init>(r2, r1, r0, r12)
                    r3.postValue(r4)
                    kotlin.Unit r12 = kotlin.Unit.f39065a
                    return r12
                */
                throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR.jXHFUd1WIHDsEG2r.qc33DT97QYR3Gh.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            /* renamed from: wrgwWYmEq4lCRZfeconmk */
            public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
                return ((qc33DT97QYR3Gh) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
            }
        }

        jXHFUd1WIHDsEG2r(iJNefb8LtyDElPoR ijnefb8ltydelpor) {
            this.wrgwWYmEq4lCRZfeconmk = ijnefb8ltydelpor;
        }

        public void wrgwWYmEq4lCRZfeconmk(@NotNull Liveness3dFaceRepository.LivenessRepositoryResult livenessRepositoryResult) {
            SNSActionResult sNSActionResult;
            String str;
            String str2;
            String str3;
            int i10;
            boolean z10;
            com.sumsub.sns.prooface.data.iJNefb8LtyDElPoR ijnefb8ltydelpor;
            String B0fr7FxbJnISwe;
            Integer JZGsHunypk7G5c2xy2nb0z;
            com.sumsub.sns.prooface.iJNefb8LtyDElPoR.wrgwWYmEq4lCRZfeconmk("SumSubProoface", "repository callback " + livenessRepositoryResult, (Throwable) null, 4, (Object) null);
            this.wrgwWYmEq4lCRZfeconmk.wrgwWYmEq4lCRZfeconmk();
            boolean z11 = false;
            if (livenessRepositoryResult instanceof Liveness3dFaceRepository.LivenessRepositoryResult.kMlI2NSD6J3WeVPZ) {
                iJNefb8LtyDElPoR ijnefb8ltydelpor2 = this.wrgwWYmEq4lCRZfeconmk;
                Liveness3dFaceRepository.LivenessRepositoryResult.kMlI2NSD6J3WeVPZ kmli2nsd6j3wevpz = (Liveness3dFaceRepository.LivenessRepositoryResult.kMlI2NSD6J3WeVPZ) livenessRepositoryResult;
                com.sumsub.sns.prooface.data.jhxTtnFdZscKhHSo4 wrgwWYmEq4lCRZfeconmk2 = kmli2nsd6j3wevpz.wrgwWYmEq4lCRZfeconmk();
                if (wrgwWYmEq4lCRZfeconmk2 == null || (JZGsHunypk7G5c2xy2nb0z = wrgwWYmEq4lCRZfeconmk2.JZGsHunypk7G5c2xy2nb0z()) == null) {
                    i10 = 0;
                } else {
                    i10 = JZGsHunypk7G5c2xy2nb0z.intValue();
                }
                ijnefb8ltydelpor2.lCEbTNOrrhWGJR = i10;
                this.wrgwWYmEq4lCRZfeconmk.Bt9WIKMAmtAYeRKSpIs = 0;
                com.sumsub.sns.prooface.data.jhxTtnFdZscKhHSo4 wrgwWYmEq4lCRZfeconmk3 = kmli2nsd6j3wevpz.wrgwWYmEq4lCRZfeconmk();
                if (!(wrgwWYmEq4lCRZfeconmk3 == null || (B0fr7FxbJnISwe = wrgwWYmEq4lCRZfeconmk3.B0fr7FxbJnISwe()) == null)) {
                    iJNefb8LtyDElPoR ijnefb8ltydelpor3 = this.wrgwWYmEq4lCRZfeconmk;
                    try {
                        ijnefb8ltydelpor3.JZGsHunypk7G5c2xy2nb0z.wrgwWYmEq4lCRZfeconmk(B0fr7FxbJnISwe);
                        ijnefb8ltydelpor3.hwo7dgnKO0YV = B0fr7FxbJnISwe;
                    } catch (Exception e10) {
                        ijnefb8ltydelpor3.wrgwWYmEq4lCRZfeconmk((Throwable) e10);
                    }
                }
                com.sumsub.sns.prooface.data.jhxTtnFdZscKhHSo4 wrgwWYmEq4lCRZfeconmk4 = kmli2nsd6j3wevpz.wrgwWYmEq4lCRZfeconmk();
                if (wrgwWYmEq4lCRZfeconmk4 != null) {
                    z10 = Intrinsics.a(wrgwWYmEq4lCRZfeconmk4.dP9JRAvS2rY2YffRj(), Boolean.TRUE);
                } else {
                    z10 = false;
                }
                boolean z12 = !z10;
                iJNefb8LtyDElPoR ijnefb8ltydelpor4 = this.wrgwWYmEq4lCRZfeconmk;
                if (!z12) {
                    ijnefb8ltydelpor4.showProgress(false);
                    ijnefb8ltydelpor = com.sumsub.sns.prooface.data.iJNefb8LtyDElPoR.Companion.wrgwWYmEq4lCRZfeconmk();
                } else {
                    ijnefb8ltydelpor = new com.sumsub.sns.prooface.data.iJNefb8LtyDElPoR((String) null, (List) new ArrayList(), (String) null, 4, (DefaultConstructorMarker) null);
                }
                ijnefb8ltydelpor4.cE9NYo72CArkFY1lH = ijnefb8ltydelpor;
                y1 unused = k.d(v0.a(this.wrgwWYmEq4lCRZfeconmk), (CoroutineContext) null, (o0) null, new C0646iJNefb8LtyDElPoR(this.wrgwWYmEq4lCRZfeconmk, z12, (d<? super C0646iJNefb8LtyDElPoR>) null), 3, (Object) null);
            } else if (livenessRepositoryResult instanceof Liveness3dFaceRepository.LivenessRepositoryResult.qc33DT97QYR3Gh) {
                com.sumsub.sns.prooface.data.jhxTtnFdZscKhHSo4 wrgwWYmEq4lCRZfeconmk5 = ((Liveness3dFaceRepository.LivenessRepositoryResult.qc33DT97QYR3Gh) livenessRepositoryResult).wrgwWYmEq4lCRZfeconmk();
                if (wrgwWYmEq4lCRZfeconmk5 != null) {
                    str3 = wrgwWYmEq4lCRZfeconmk5.rhufr61DvVVf22Pd4Yxnl5Nae();
                } else {
                    str3 = null;
                }
                if (Intrinsics.a(str3, AnswerType.Yellow.getValue())) {
                    this.wrgwWYmEq4lCRZfeconmk.YFtP3jmvjev8OESWo53tBK0MM = 0;
                    y1 unused2 = k.d(v0.a(this.wrgwWYmEq4lCRZfeconmk), (CoroutineContext) null, (o0) null, new mLLj39FEMvHLx2pTR8Xx(this.wrgwWYmEq4lCRZfeconmk, (d<? super mLLj39FEMvHLx2pTR8Xx>) null), 3, (Object) null);
                }
            } else if (livenessRepositoryResult instanceof Liveness3dFaceRepository.LivenessRepositoryResult.mLLj39FEMvHLx2pTR8Xx) {
                this.wrgwWYmEq4lCRZfeconmk.lCEbTNOrrhWGJR = 0;
                y1 unused3 = k.d(v0.a(this.wrgwWYmEq4lCRZfeconmk), (CoroutineContext) null, (o0) null, new QoFVcIjl0Mw4HXgC(this.wrgwWYmEq4lCRZfeconmk, (d<? super QoFVcIjl0Mw4HXgC>) null), 3, (Object) null);
            } else if (livenessRepositoryResult instanceof Liveness3dFaceRepository.LivenessRepositoryResult.GFWaOu9Re1afic) {
                this.wrgwWYmEq4lCRZfeconmk.lCEbTNOrrhWGJR = 0;
                String rhufr61DvVVf22Pd4Yxnl5Nae = this.wrgwWYmEq4lCRZfeconmk.Bvolmt2bjWuHe;
                if (rhufr61DvVVf22Pd4Yxnl5Nae != null) {
                    iJNefb8LtyDElPoR ijnefb8ltydelpor5 = this.wrgwWYmEq4lCRZfeconmk;
                    try {
                        SNSActionResultHandler actionResultHandler = b0.f33428a.getActionResultHandler();
                        if (actionResultHandler != null) {
                            String JZGsHunypk7G5c2xy2nb0z2 = ijnefb8ltydelpor5.uCXhRULJ5rtUp7;
                            if (JZGsHunypk7G5c2xy2nb0z2 == null) {
                                JZGsHunypk7G5c2xy2nb0z2 = "";
                            }
                            com.sumsub.sns.prooface.data.jhxTtnFdZscKhHSo4 wrgwWYmEq4lCRZfeconmk6 = ((Liveness3dFaceRepository.LivenessRepositoryResult.GFWaOu9Re1afic) livenessRepositoryResult).wrgwWYmEq4lCRZfeconmk();
                            if (wrgwWYmEq4lCRZfeconmk6 != null) {
                                str2 = wrgwWYmEq4lCRZfeconmk6.rhufr61DvVVf22Pd4Yxnl5Nae();
                            } else {
                                str2 = null;
                            }
                            com.sumsub.sns.prooface.data.jhxTtnFdZscKhHSo4 wrgwWYmEq4lCRZfeconmk7 = ((Liveness3dFaceRepository.LivenessRepositoryResult.GFWaOu9Re1afic) livenessRepositoryResult).wrgwWYmEq4lCRZfeconmk();
                            if (wrgwWYmEq4lCRZfeconmk7 != null) {
                                z11 = Intrinsics.a(wrgwWYmEq4lCRZfeconmk7.wrgwWYmEq4lCRZfeconmk(), Boolean.TRUE);
                            }
                            sNSActionResult = actionResultHandler.onActionResult(rhufr61DvVVf22Pd4Yxnl5Nae, JZGsHunypk7G5c2xy2nb0z2, str2, z11);
                        } else {
                            sNSActionResult = null;
                        }
                        if (sNSActionResult == SNSActionResult.Cancel) {
                            SNSLivenessReason.CancelledByHostApplication cancelledByHostApplication = SNSLivenessReason.CancelledByHostApplication.INSTANCE;
                            com.sumsub.sns.prooface.data.jhxTtnFdZscKhHSo4 wrgwWYmEq4lCRZfeconmk8 = ((Liveness3dFaceRepository.LivenessRepositoryResult.GFWaOu9Re1afic) livenessRepositoryResult).wrgwWYmEq4lCRZfeconmk();
                            if (wrgwWYmEq4lCRZfeconmk8 != null) {
                                str = wrgwWYmEq4lCRZfeconmk8.rhufr61DvVVf22Pd4Yxnl5Nae();
                            } else {
                                str = null;
                            }
                            ijnefb8ltydelpor5.wrgwWYmEq4lCRZfeconmk((SNSLivenessReason) cancelledByHostApplication, str);
                            return;
                        }
                    } catch (Exception e11) {
                        ijnefb8ltydelpor5.wrgwWYmEq4lCRZfeconmk((Throwable) e11);
                    }
                }
                y1 unused4 = k.d(v0.a(this.wrgwWYmEq4lCRZfeconmk), (CoroutineContext) null, (o0) null, new qc33DT97QYR3Gh(this.wrgwWYmEq4lCRZfeconmk, livenessRepositoryResult, (d<? super qc33DT97QYR3Gh>) null), 3, (Object) null);
            } else if (livenessRepositoryResult instanceof Liveness3dFaceRepository.LivenessRepositoryResult.YTz1yFczxr56uhjkcO1YnUZs2F) {
            } else {
                if (livenessRepositoryResult instanceof Liveness3dFaceRepository.LivenessRepositoryResult.QoFVcIjl0Mw4HXgC) {
                    this.wrgwWYmEq4lCRZfeconmk.lCEbTNOrrhWGJR = 0;
                    SNSException.Network network = new SNSException.Network((Exception) ((Liveness3dFaceRepository.LivenessRepositoryResult.QoFVcIjl0Mw4HXgC) livenessRepositoryResult).wrgwWYmEq4lCRZfeconmk());
                    iJNefb8LtyDElPoR.wrgwWYmEq4lCRZfeconmk(this.wrgwWYmEq4lCRZfeconmk, new SNSLivenessReason.NetworkError(network), (String) null, 2, (Object) null);
                    this.wrgwWYmEq4lCRZfeconmk.wrgwWYmEq4lCRZfeconmk((Throwable) network);
                } else if (Intrinsics.a(livenessRepositoryResult, Liveness3dFaceRepository.LivenessRepositoryResult.iJNefb8LtyDElPoR.wrgwWYmEq4lCRZfeconmk)) {
                    this.wrgwWYmEq4lCRZfeconmk.lCEbTNOrrhWGJR = 0;
                    iJNefb8LtyDElPoR.wrgwWYmEq4lCRZfeconmk(this.wrgwWYmEq4lCRZfeconmk, new SNSLivenessReason.NetworkError(new IOException()), (String) null, 2, (Object) null);
                } else if (Intrinsics.a(livenessRepositoryResult, Liveness3dFaceRepository.LivenessRepositoryResult.o115Hh1pExJ4Ivs6kf.wrgwWYmEq4lCRZfeconmk)) {
                    this.wrgwWYmEq4lCRZfeconmk.lCEbTNOrrhWGJR = 0;
                }
            }
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0002\b\r\b\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u0010\u0010\rR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\n\u0010\rR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\f\u0010\u000b\u001a\u0004\b\u000f\u0010\r¨\u0006\u0016"}, d2 = {"Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$jhxTtnFdZscKhHSo4;", "", "", "toString", "", "hashCode", "other", "", "equals", "", "wrgwWYmEq4lCRZfeconmk", "Ljava/lang/CharSequence;", "B0fr7FxbJnISwe", "()Ljava/lang/CharSequence;", "message", "rhufr61DvVVf22Pd4Yxnl5Nae", "JZGsHunypk7G5c2xy2nb0z", "buttonPositive", "buttonNegative", "buttonNeutral", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
    public static final class jhxTtnFdZscKhHSo4 {
        private final CharSequence B0fr7FxbJnISwe;
        private final CharSequence JZGsHunypk7G5c2xy2nb0z;
        private final CharSequence rhufr61DvVVf22Pd4Yxnl5Nae;
        private final CharSequence wrgwWYmEq4lCRZfeconmk;

        public jhxTtnFdZscKhHSo4(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4) {
            this.wrgwWYmEq4lCRZfeconmk = charSequence;
            this.rhufr61DvVVf22Pd4Yxnl5Nae = charSequence2;
            this.JZGsHunypk7G5c2xy2nb0z = charSequence3;
            this.B0fr7FxbJnISwe = charSequence4;
        }

        public final CharSequence B0fr7FxbJnISwe() {
            return this.wrgwWYmEq4lCRZfeconmk;
        }

        public final CharSequence JZGsHunypk7G5c2xy2nb0z() {
            return this.rhufr61DvVVf22Pd4Yxnl5Nae;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof jhxTtnFdZscKhHSo4)) {
                return false;
            }
            jhxTtnFdZscKhHSo4 jhxttnfdzsckhhso4 = (jhxTtnFdZscKhHSo4) obj;
            return Intrinsics.a(this.wrgwWYmEq4lCRZfeconmk, jhxttnfdzsckhhso4.wrgwWYmEq4lCRZfeconmk) && Intrinsics.a(this.rhufr61DvVVf22Pd4Yxnl5Nae, jhxttnfdzsckhhso4.rhufr61DvVVf22Pd4Yxnl5Nae) && Intrinsics.a(this.JZGsHunypk7G5c2xy2nb0z, jhxttnfdzsckhhso4.JZGsHunypk7G5c2xy2nb0z) && Intrinsics.a(this.B0fr7FxbJnISwe, jhxttnfdzsckhhso4.B0fr7FxbJnISwe);
        }

        public int hashCode() {
            CharSequence charSequence = this.wrgwWYmEq4lCRZfeconmk;
            int i10 = 0;
            int hashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
            CharSequence charSequence2 = this.rhufr61DvVVf22Pd4Yxnl5Nae;
            int hashCode2 = (hashCode + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
            CharSequence charSequence3 = this.JZGsHunypk7G5c2xy2nb0z;
            int hashCode3 = (hashCode2 + (charSequence3 == null ? 0 : charSequence3.hashCode())) * 31;
            CharSequence charSequence4 = this.B0fr7FxbJnISwe;
            if (charSequence4 != null) {
                i10 = charSequence4.hashCode();
            }
            return hashCode3 + i10;
        }

        public final CharSequence rhufr61DvVVf22Pd4Yxnl5Nae() {
            return this.B0fr7FxbJnISwe;
        }

        @NotNull
        public String toString() {
            return "WriteSettingsDialog(message=" + this.wrgwWYmEq4lCRZfeconmk + ", buttonPositive=" + this.rhufr61DvVVf22Pd4Yxnl5Nae + ", buttonNegative=" + this.JZGsHunypk7G5c2xy2nb0z + ", buttonNeutral=" + this.B0fr7FxbJnISwe + ')';
        }

        public final CharSequence wrgwWYmEq4lCRZfeconmk() {
            return this.JZGsHunypk7G5c2xy2nb0z;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$kMlI2NSD6J3WeVPZ;", "Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$YTz1yFczxr56uhjkcO1YnUZs2F;", "<init>", "()V", "iJNefb8LtyDElPoR", "mLLj39FEMvHLx2pTR8Xx", "QoFVcIjl0Mw4HXgC", "qc33DT97QYR3Gh", "Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$kMlI2NSD6J3WeVPZ$iJNefb8LtyDElPoR;", "Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$kMlI2NSD6J3WeVPZ$mLLj39FEMvHLx2pTR8Xx;", "Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$kMlI2NSD6J3WeVPZ$QoFVcIjl0Mw4HXgC;", "Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$kMlI2NSD6J3WeVPZ$qc33DT97QYR3Gh;", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
    public static abstract class kMlI2NSD6J3WeVPZ implements YTz1yFczxr56uhjkcO1YnUZs2F {

        @Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0006\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u000f\u001a\u00020\n\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0016X\u0004¢\u0006\f\n\u0004\b\r\u0010\u0011\u001a\u0004\b\u000b\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$kMlI2NSD6J3WeVPZ$QoFVcIjl0Mw4HXgC;", "Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$kMlI2NSD6J3WeVPZ;", "", "toString", "", "hashCode", "", "other", "", "equals", "Landroid/graphics/RectF;", "wrgwWYmEq4lCRZfeconmk", "Landroid/graphics/RectF;", "rhufr61DvVVf22Pd4Yxnl5Nae", "()Landroid/graphics/RectF;", "faceRectangle", "", "Ljava/lang/CharSequence;", "()Ljava/lang/CharSequence;", "hint", "<init>", "(Landroid/graphics/RectF;Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
        public static final class QoFVcIjl0Mw4HXgC extends kMlI2NSD6J3WeVPZ {
            private final CharSequence rhufr61DvVVf22Pd4Yxnl5Nae;
            @NotNull
            private final RectF wrgwWYmEq4lCRZfeconmk;

            public QoFVcIjl0Mw4HXgC(@NotNull RectF rectF, CharSequence charSequence) {
                super((DefaultConstructorMarker) null);
                this.wrgwWYmEq4lCRZfeconmk = rectF;
                this.rhufr61DvVVf22Pd4Yxnl5Nae = charSequence;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof QoFVcIjl0Mw4HXgC)) {
                    return false;
                }
                QoFVcIjl0Mw4HXgC qoFVcIjl0Mw4HXgC = (QoFVcIjl0Mw4HXgC) obj;
                return Intrinsics.a(this.wrgwWYmEq4lCRZfeconmk, qoFVcIjl0Mw4HXgC.wrgwWYmEq4lCRZfeconmk) && Intrinsics.a(wrgwWYmEq4lCRZfeconmk(), qoFVcIjl0Mw4HXgC.wrgwWYmEq4lCRZfeconmk());
            }

            public int hashCode() {
                return (this.wrgwWYmEq4lCRZfeconmk.hashCode() * 31) + (wrgwWYmEq4lCRZfeconmk() == null ? 0 : wrgwWYmEq4lCRZfeconmk().hashCode());
            }

            @NotNull
            public final RectF rhufr61DvVVf22Pd4Yxnl5Nae() {
                return this.wrgwWYmEq4lCRZfeconmk;
            }

            @NotNull
            public String toString() {
                return "NotInCapturingBox(faceRectangle=" + this.wrgwWYmEq4lCRZfeconmk + ", hint=" + wrgwWYmEq4lCRZfeconmk() + ')';
            }

            public CharSequence wrgwWYmEq4lCRZfeconmk() {
                return this.rhufr61DvVVf22Pd4Yxnl5Nae;
            }
        }

        @Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0006\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u000f\u001a\u00020\n\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0016X\u0004¢\u0006\f\n\u0004\b\r\u0010\u0011\u001a\u0004\b\u000b\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$kMlI2NSD6J3WeVPZ$iJNefb8LtyDElPoR;", "Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$kMlI2NSD6J3WeVPZ;", "", "toString", "", "hashCode", "", "other", "", "equals", "Landroid/graphics/RectF;", "wrgwWYmEq4lCRZfeconmk", "Landroid/graphics/RectF;", "rhufr61DvVVf22Pd4Yxnl5Nae", "()Landroid/graphics/RectF;", "faceRectangle", "", "Ljava/lang/CharSequence;", "()Ljava/lang/CharSequence;", "hint", "<init>", "(Landroid/graphics/RectF;Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
        /* renamed from: com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR$kMlI2NSD6J3WeVPZ$iJNefb8LtyDElPoR  reason: collision with other inner class name */
        public static final class C0647iJNefb8LtyDElPoR extends kMlI2NSD6J3WeVPZ {
            private final CharSequence rhufr61DvVVf22Pd4Yxnl5Nae;
            @NotNull
            private final RectF wrgwWYmEq4lCRZfeconmk;

            public C0647iJNefb8LtyDElPoR(@NotNull RectF rectF, CharSequence charSequence) {
                super((DefaultConstructorMarker) null);
                this.wrgwWYmEq4lCRZfeconmk = rectF;
                this.rhufr61DvVVf22Pd4Yxnl5Nae = charSequence;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0647iJNefb8LtyDElPoR)) {
                    return false;
                }
                C0647iJNefb8LtyDElPoR ijnefb8ltydelpor = (C0647iJNefb8LtyDElPoR) obj;
                return Intrinsics.a(this.wrgwWYmEq4lCRZfeconmk, ijnefb8ltydelpor.wrgwWYmEq4lCRZfeconmk) && Intrinsics.a(wrgwWYmEq4lCRZfeconmk(), ijnefb8ltydelpor.wrgwWYmEq4lCRZfeconmk());
            }

            public int hashCode() {
                return (this.wrgwWYmEq4lCRZfeconmk.hashCode() * 31) + (wrgwWYmEq4lCRZfeconmk() == null ? 0 : wrgwWYmEq4lCRZfeconmk().hashCode());
            }

            @NotNull
            public final RectF rhufr61DvVVf22Pd4Yxnl5Nae() {
                return this.wrgwWYmEq4lCRZfeconmk;
            }

            @NotNull
            public String toString() {
                return "FaceRecognized(faceRectangle=" + this.wrgwWYmEq4lCRZfeconmk + ", hint=" + wrgwWYmEq4lCRZfeconmk() + ')';
            }

            public CharSequence wrgwWYmEq4lCRZfeconmk() {
                return this.rhufr61DvVVf22Pd4Yxnl5Nae;
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\n8\u0016X\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$kMlI2NSD6J3WeVPZ$mLLj39FEMvHLx2pTR8Xx;", "Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$kMlI2NSD6J3WeVPZ;", "", "toString", "", "hashCode", "", "other", "", "equals", "", "wrgwWYmEq4lCRZfeconmk", "Ljava/lang/CharSequence;", "()Ljava/lang/CharSequence;", "hint", "<init>", "(Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
        public static final class mLLj39FEMvHLx2pTR8Xx extends kMlI2NSD6J3WeVPZ {
            private final CharSequence wrgwWYmEq4lCRZfeconmk;

            public mLLj39FEMvHLx2pTR8Xx(CharSequence charSequence) {
                super((DefaultConstructorMarker) null);
                this.wrgwWYmEq4lCRZfeconmk = charSequence;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof mLLj39FEMvHLx2pTR8Xx) && Intrinsics.a(wrgwWYmEq4lCRZfeconmk(), ((mLLj39FEMvHLx2pTR8Xx) obj).wrgwWYmEq4lCRZfeconmk());
            }

            public int hashCode() {
                if (wrgwWYmEq4lCRZfeconmk() == null) {
                    return 0;
                }
                return wrgwWYmEq4lCRZfeconmk().hashCode();
            }

            @NotNull
            public String toString() {
                return "NoFace(hint=" + wrgwWYmEq4lCRZfeconmk() + ')';
            }

            public CharSequence wrgwWYmEq4lCRZfeconmk() {
                return this.wrgwWYmEq4lCRZfeconmk;
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\n8\u0016X\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$kMlI2NSD6J3WeVPZ$qc33DT97QYR3Gh;", "Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$kMlI2NSD6J3WeVPZ;", "", "toString", "", "hashCode", "", "other", "", "equals", "", "wrgwWYmEq4lCRZfeconmk", "Ljava/lang/CharSequence;", "()Ljava/lang/CharSequence;", "hint", "<init>", "(Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
        public static final class qc33DT97QYR3Gh extends kMlI2NSD6J3WeVPZ {
            private final CharSequence wrgwWYmEq4lCRZfeconmk;

            public qc33DT97QYR3Gh(CharSequence charSequence) {
                super((DefaultConstructorMarker) null);
                this.wrgwWYmEq4lCRZfeconmk = charSequence;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof qc33DT97QYR3Gh) && Intrinsics.a(wrgwWYmEq4lCRZfeconmk(), ((qc33DT97QYR3Gh) obj).wrgwWYmEq4lCRZfeconmk());
            }

            public int hashCode() {
                if (wrgwWYmEq4lCRZfeconmk() == null) {
                    return 0;
                }
                return wrgwWYmEq4lCRZfeconmk().hashCode();
            }

            @NotNull
            public String toString() {
                return "TooManyFaces(hint=" + wrgwWYmEq4lCRZfeconmk() + ')';
            }

            public CharSequence wrgwWYmEq4lCRZfeconmk() {
                return this.wrgwWYmEq4lCRZfeconmk;
            }
        }

        private kMlI2NSD6J3WeVPZ() {
        }

        public /* synthetic */ kMlI2NSD6J3WeVPZ(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.sns.prooface.presentation.SNSLiveness3dFaceViewModel$startCalibration$1", f = "SNSLiveness3dFaceViewModel.kt", l = {543, 545, 547, 549, 551}, m = "invokeSuspend")
    static final class m7YEJBtt4XjfCK extends l implements Function2<m0, d<? super Unit>, Object> {
        final /* synthetic */ float B0fr7FxbJnISwe;
        final /* synthetic */ float JZGsHunypk7G5c2xy2nb0z;
        final /* synthetic */ float dP9JRAvS2rY2YffRj;
        final /* synthetic */ iJNefb8LtyDElPoR rhufr61DvVVf22Pd4Yxnl5Nae;
        int wrgwWYmEq4lCRZfeconmk;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        m7YEJBtt4XjfCK(iJNefb8LtyDElPoR ijnefb8ltydelpor, float f10, float f11, float f12, d<? super m7YEJBtt4XjfCK> dVar) {
            super(2, dVar);
            this.rhufr61DvVVf22Pd4Yxnl5Nae = ijnefb8ltydelpor;
            this.JZGsHunypk7G5c2xy2nb0z = f10;
            this.B0fr7FxbJnISwe = f11;
            this.dP9JRAvS2rY2YffRj = f12;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new m7YEJBtt4XjfCK(this.rhufr61DvVVf22Pd4Yxnl5Nae, this.JZGsHunypk7G5c2xy2nb0z, this.B0fr7FxbJnISwe, this.dP9JRAvS2rY2YffRj, dVar);
        }

        /* JADX WARNING: Removed duplicated region for block: B:20:0x006d  */
        /* JADX WARNING: Removed duplicated region for block: B:25:0x008e A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:29:0x009c  */
        /* JADX WARNING: Removed duplicated region for block: B:34:0x00bd A[RETURN] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r14) {
            /*
                r13 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r13.wrgwWYmEq4lCRZfeconmk
                r2 = 100
                r4 = 5
                r5 = 3
                r6 = 2
                r7 = 250(0xfa, double:1.235E-321)
                r9 = 0
                r10 = 4
                r11 = 1
                if (r1 == 0) goto L_0x0039
                if (r1 == r11) goto L_0x0035
                if (r1 == r6) goto L_0x0031
                if (r1 == r5) goto L_0x002d
                if (r1 == r10) goto L_0x0029
                if (r1 != r4) goto L_0x0021
                sk.u.b(r14)
                goto L_0x00be
            L_0x0021:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r0)
                throw r14
            L_0x0029:
                sk.u.b(r14)
                goto L_0x0094
            L_0x002d:
                sk.u.b(r14)
                goto L_0x008f
            L_0x0031:
                sk.u.b(r14)
                goto L_0x0065
            L_0x0035:
                sk.u.b(r14)
                goto L_0x0060
            L_0x0039:
                sk.u.b(r14)
                com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR r14 = r13.rhufr61DvVVf22Pd4Yxnl5Nae
                java.lang.String r14 = com.sumsub.log.c.a(r14)
                java.lang.String r1 = "Calibration started"
                com.sumsub.sns.prooface.iJNefb8LtyDElPoR.wrgwWYmEq4lCRZfeconmk(r14, r1, r9, r10, r9)
                com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR r14 = r13.rhufr61DvVVf22Pd4Yxnl5Nae
                androidx.lifecycle.d0 r14 = r14.dP9JRAvS2rY2YffRj()
                com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR$GFWaOu9Re1afic$iJNefb8LtyDElPoR r1 = new com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR$GFWaOu9Re1afic$iJNefb8LtyDElPoR
                float r12 = r13.JZGsHunypk7G5c2xy2nb0z
                r1.<init>(r12)
                r14.postValue(r1)
                r13.wrgwWYmEq4lCRZfeconmk = r11
                java.lang.Object r14 = ln.w0.a(r7, r13)
                if (r14 != r0) goto L_0x0060
                return r0
            L_0x0060:
                com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR r14 = r13.rhufr61DvVVf22Pd4Yxnl5Nae
                r14.u10bPt51EmfZDkp5Kz = r11
            L_0x0065:
                com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR r14 = r13.rhufr61DvVVf22Pd4Yxnl5Nae
                boolean r14 = r14.u10bPt51EmfZDkp5Kz
                if (r14 == 0) goto L_0x0076
                r13.wrgwWYmEq4lCRZfeconmk = r6
                java.lang.Object r14 = ln.w0.a(r2, r13)
                if (r14 != r0) goto L_0x0065
                return r0
            L_0x0076:
                com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR r14 = r13.rhufr61DvVVf22Pd4Yxnl5Nae
                androidx.lifecycle.d0 r14 = r14.dP9JRAvS2rY2YffRj()
                com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR$GFWaOu9Re1afic$iJNefb8LtyDElPoR r1 = new com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR$GFWaOu9Re1afic$iJNefb8LtyDElPoR
                float r6 = r13.B0fr7FxbJnISwe
                r1.<init>(r6)
                r14.postValue(r1)
                r13.wrgwWYmEq4lCRZfeconmk = r5
                java.lang.Object r14 = ln.w0.a(r7, r13)
                if (r14 != r0) goto L_0x008f
                return r0
            L_0x008f:
                com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR r14 = r13.rhufr61DvVVf22Pd4Yxnl5Nae
                r14.u10bPt51EmfZDkp5Kz = r11
            L_0x0094:
                com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR r14 = r13.rhufr61DvVVf22Pd4Yxnl5Nae
                boolean r14 = r14.u10bPt51EmfZDkp5Kz
                if (r14 == 0) goto L_0x00a5
                r13.wrgwWYmEq4lCRZfeconmk = r10
                java.lang.Object r14 = ln.w0.a(r2, r13)
                if (r14 != r0) goto L_0x0094
                return r0
            L_0x00a5:
                com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR r14 = r13.rhufr61DvVVf22Pd4Yxnl5Nae
                androidx.lifecycle.d0 r14 = r14.dP9JRAvS2rY2YffRj()
                com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR$GFWaOu9Re1afic$QoFVcIjl0Mw4HXgC r1 = new com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR$GFWaOu9Re1afic$QoFVcIjl0Mw4HXgC
                float r2 = r13.dP9JRAvS2rY2YffRj
                r1.<init>(r2)
                r14.postValue(r1)
                r13.wrgwWYmEq4lCRZfeconmk = r4
                java.lang.Object r14 = ln.w0.a(r7, r13)
                if (r14 != r0) goto L_0x00be
                return r0
            L_0x00be:
                com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR r14 = r13.rhufr61DvVVf22Pd4Yxnl5Nae
                r0 = 0
                r14.showProgress(r0)
                com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR r14 = r13.rhufr61DvVVf22Pd4Yxnl5Nae
                java.lang.String r14 = com.sumsub.log.c.a(r14)
                java.lang.String r0 = "Calibration finished"
                com.sumsub.sns.prooface.iJNefb8LtyDElPoR.wrgwWYmEq4lCRZfeconmk(r14, r0, r9, r10, r9)
                kotlin.Unit r14 = kotlin.Unit.f39065a
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR.m7YEJBtt4XjfCK.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* renamed from: wrgwWYmEq4lCRZfeconmk */
        public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
            return ((m7YEJBtt4XjfCK) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.sns.prooface.presentation.SNSLiveness3dFaceViewModel$2", f = "SNSLiveness3dFaceViewModel.kt", l = {285}, m = "invokeSuspend")
    static final class mLLj39FEMvHLx2pTR8Xx extends l implements Function2<m0, d<? super Unit>, Object> {
        final /* synthetic */ iJNefb8LtyDElPoR B0fr7FxbJnISwe;
        int JZGsHunypk7G5c2xy2nb0z;
        Object rhufr61DvVVf22Pd4Yxnl5Nae;
        Object wrgwWYmEq4lCRZfeconmk;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        mLLj39FEMvHLx2pTR8Xx(iJNefb8LtyDElPoR ijnefb8ltydelpor, d<? super mLLj39FEMvHLx2pTR8Xx> dVar) {
            super(2, dVar);
            this.B0fr7FxbJnISwe = ijnefb8ltydelpor;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new mLLj39FEMvHLx2pTR8Xx(this.B0fr7FxbJnISwe, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            iJNefb8LtyDElPoR ijnefb8ltydelpor;
            iJNefb8LtyDElPoR ijnefb8ltydelpor2;
            iJNefb8LtyDElPoR ijnefb8ltydelpor3;
            Object f10 = d.f();
            int i10 = this.JZGsHunypk7G5c2xy2nb0z;
            boolean z10 = false;
            if (i10 == 0) {
                u.b(obj);
                ijnefb8ltydelpor2 = this.B0fr7FxbJnISwe;
                try {
                    b TP8Es9tZkLy2tCN = ijnefb8ltydelpor2.TP8Es9tZkLy2tCN;
                    this.wrgwWYmEq4lCRZfeconmk = ijnefb8ltydelpor2;
                    this.rhufr61DvVVf22Pd4Yxnl5Nae = ijnefb8ltydelpor2;
                    this.JZGsHunypk7G5c2xy2nb0z = 1;
                    Object b10 = ih.a.b(TP8Es9tZkLy2tCN, false, this, 1, (Object) null);
                    if (b10 == f10) {
                        return f10;
                    }
                    ijnefb8ltydelpor = ijnefb8ltydelpor2;
                    obj = b10;
                    ijnefb8ltydelpor3 = ijnefb8ltydelpor;
                } catch (Exception unused) {
                    ijnefb8ltydelpor = ijnefb8ltydelpor2;
                    ijnefb8ltydelpor.BdkkcUeGYWMKu5xpmIL = z10;
                    return Unit.f39065a;
                }
            } else if (i10 == 1) {
                ijnefb8ltydelpor = (iJNefb8LtyDElPoR) this.rhufr61DvVVf22Pd4Yxnl5Nae;
                ijnefb8ltydelpor3 = (iJNefb8LtyDElPoR) this.wrgwWYmEq4lCRZfeconmk;
                try {
                    u.b(obj);
                } catch (Exception unused2) {
                    ijnefb8ltydelpor2 = ijnefb8ltydelpor3;
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = com.sumsub.sns.core.data.model.f.l((com.sumsub.sns.core.data.model.e) obj);
            ijnefb8ltydelpor.BdkkcUeGYWMKu5xpmIL = z10;
            return Unit.f39065a;
        }

        /* renamed from: wrgwWYmEq4lCRZfeconmk */
        public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
            return ((mLLj39FEMvHLx2pTR8Xx) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$o115Hh1pExJ4Ivs6kf;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/sumsub/sns/core/data/model/n;", "wrgwWYmEq4lCRZfeconmk", "Lcom/sumsub/sns/core/data/model/n;", "()Lcom/sumsub/sns/core/data/model/n;", "error", "<init>", "(Lcom/sumsub/sns/core/data/model/n;)V", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
    public static final class o115Hh1pExJ4Ivs6kf implements SNSViewModel.SNSViewModelEvent {
        @NotNull
        private final n wrgwWYmEq4lCRZfeconmk;

        public o115Hh1pExJ4Ivs6kf(@NotNull n nVar) {
            this.wrgwWYmEq4lCRZfeconmk = nVar;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof o115Hh1pExJ4Ivs6kf) && Intrinsics.a(this.wrgwWYmEq4lCRZfeconmk, ((o115Hh1pExJ4Ivs6kf) obj).wrgwWYmEq4lCRZfeconmk);
        }

        public int hashCode() {
            return this.wrgwWYmEq4lCRZfeconmk.hashCode();
        }

        @NotNull
        public String toString() {
            return "HandleErrorEvent(error=" + this.wrgwWYmEq4lCRZfeconmk + ')';
        }

        @NotNull
        public final n wrgwWYmEq4lCRZfeconmk() {
            return this.wrgwWYmEq4lCRZfeconmk;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u0014\u0010\t\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\u0007R\u0014\u0010\r\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\r\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$qc33DT97QYR3Gh;", "", "", "COMPLETE_TIMEOUT", "J", "", "DEBUG_FRAGMENT_SEND_DELAY", "I", "DEBUG_FRAGMENT_SEND_START_DELAY", "DEFAULT_FRAME_DELAY", "FRAGMENT_SEND_DELAY", "FRAGMENT_SEND_START_DELAY", "OPTIMAL_JPEG_QUALITY", "SLOW_CONNECTION_TIMEOUT", "Ljava/text/SimpleDateFormat;", "dateFormatter", "Ljava/text/SimpleDateFormat;", "<init>", "()V", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
    public static final class qc33DT97QYR3Gh {
        private qc33DT97QYR3Gh() {
        }

        public /* synthetic */ qc33DT97QYR3Gh(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "wrgwWYmEq4lCRZfeconmk", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
    static final class vwrnnCcAqC2OQlW77KRuHEK extends kotlin.jvm.internal.t implements Function0<Boolean> {
        public static final vwrnnCcAqC2OQlW77KRuHEK wrgwWYmEq4lCRZfeconmk = new vwrnnCcAqC2OQlW77KRuHEK();

        vwrnnCcAqC2OQlW77KRuHEK() {
            super(0);
        }

        @NotNull
        /* renamed from: wrgwWYmEq4lCRZfeconmk */
        public final Boolean invoke() {
            boolean z10;
            Boolean f10 = new com.sumsub.sns.core.common.f().f();
            if (f10 != null) {
                z10 = f10.booleanValue();
            } else {
                z10 = false;
            }
            return Boolean.valueOf(z10);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "w", "h", "Landroid/graphics/Bitmap;", "wrgwWYmEq4lCRZfeconmk", "(II)Landroid/graphics/Bitmap;"}, k = 3, mv = {1, 7, 1})
    static final class wpqI6u5BRHANxCDM1ngs8rrbeU63 extends kotlin.jvm.internal.t implements Function2<Integer, Integer, Bitmap> {
        final /* synthetic */ iJNefb8LtyDElPoR wrgwWYmEq4lCRZfeconmk;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        wpqI6u5BRHANxCDM1ngs8rrbeU63(iJNefb8LtyDElPoR ijnefb8ltydelpor) {
            super(2);
            this.wrgwWYmEq4lCRZfeconmk = ijnefb8ltydelpor;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return wrgwWYmEq4lCRZfeconmk(((Number) obj).intValue(), ((Number) obj2).intValue());
        }

        @NotNull
        public final Bitmap wrgwWYmEq4lCRZfeconmk(int i10, int i11) {
            return this.wrgwWYmEq4lCRZfeconmk.JQCL1C9IeKANvBRn.a(i10, i11);
        }
    }

    public iJNefb8LtyDElPoR(@NotNull g gVar, @NotNull zn.a aVar, @NotNull com.sumsub.sns.prooface.network.iJNefb8LtyDElPoR ijnefb8ltydelpor, @NotNull Liveness3dFaceRepository liveness3dFaceRepository, @NotNull com.sumsub.sns.core.data.source.settings.b bVar, @NotNull a aVar2, @NotNull b bVar2) {
        super(aVar2, bVar2);
        this.wrgwWYmEq4lCRZfeconmk = gVar;
        this.rhufr61DvVVf22Pd4Yxnl5Nae = aVar;
        this.JZGsHunypk7G5c2xy2nb0z = ijnefb8ltydelpor;
        this.B0fr7FxbJnISwe = liveness3dFaceRepository;
        this.dP9JRAvS2rY2YffRj = bVar;
        this.ZVOwgrJnWYxfRxrtocAaPD = aVar2;
        this.TP8Es9tZkLy2tCN = bVar2;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("msdk2 / 1.27.1 (Android ");
        sb2.append(Build.VERSION.RELEASE);
        sb2.append(") - App ");
        b0 b0Var = b0.f33428a;
        sb2.append(b0Var.getPackageName());
        sb2.append(' ');
        sb2.append(b0Var.getVersionName());
        sb2.append(" / ");
        sb2.append(b0Var.getVersionCode());
        this.h43VruWc9ZY2W3nfWq7eaa8AeYyL = sb2.toString();
        o1 b10 = q1.b(Executors.newSingleThreadExecutor());
        this.TonBKBCWxqaI0L = b10;
        this.nbXHlVxxkCq89skWJdbsWf = new jXHFUd1WIHDsEG2r(this);
        this.YFtP3jmvjev8OESWo53tBK0MM = Integer.MAX_VALUE;
        this.hwo7dgnKO0YV = "";
        x<kMlI2NSD6J3WeVPZ> a10 = n0.a(null);
        this.RaN8jIN3BmA8DiJxIihehquZND1Si = a10;
        this.xJvF9HcfpQYED9x = a10;
        this.hwRI9u7DQ8AvkIIJwW1oZwjvu = new d0<>();
        this.JQCL1C9IeKANvBRn = new e(Bitmap.Config.ARGB_8888);
        y1 unused = k.d(v0.a(this), b10, (o0) null, new C0642iJNefb8LtyDElPoR(this, (d<? super C0642iJNefb8LtyDElPoR>) null), 2, (Object) null);
        y1 unused2 = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new mLLj39FEMvHLx2pTR8Xx(this, (d<? super mLLj39FEMvHLx2pTR8Xx>) null), 3, (Object) null);
        this.Y56NP3c21QqCPt18beHZtnoR2qs = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new QoFVcIjl0Mw4HXgC(this, (d<? super QoFVcIjl0Mw4HXgC>) null), 3, (Object) null);
        this.kSS0bxdETqgx = o.a(vwrnnCcAqC2OQlW77KRuHEK.wrgwWYmEq4lCRZfeconmk);
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        this.OTvkXgr59DMxmtuh7uUE3i = null;
    }

    public void onHandleError(@NotNull n nVar) {
        com.sumsub.sns.prooface.iJNefb8LtyDElPoR.wrgwWYmEq4lCRZfeconmk("SumSubProoface", "onHandleError " + nVar, (Throwable) null, 4, (Object) null);
        super.onHandleError(nVar);
        fireEvent(new o115Hh1pExJ4Ivs6kf(nVar));
    }

    /* access modifiers changed from: protected */
    public void onPrepared() {
        super.onPrepared();
        SNSViewModel.updateState$default(this, false, new UpxKYF80caerIOdD1(this, (d<? super UpxKYF80caerIOdD1>) null), 1, (Object) null);
    }

    public final void xkOuTTxIKTqenyqsleZkUVG() {
        com.sumsub.sns.prooface.iJNefb8LtyDElPoR.wrgwWYmEq4lCRZfeconmk("SumSubProoface", "stopSession()", (Throwable) null, 4, (Object) null);
        y1 y1Var = this.dessBcKEuW;
        if (y1Var != null) {
            y1.a.a(y1Var, (CancellationException) null, 1, (Object) null);
        }
        this.wrgwWYmEq4lCRZfeconmk.b();
        this.B0fr7FxbJnISwe.rhufr61DvVVf22Pd4Yxnl5Nae();
        this.JQCL1C9IeKANvBRn.a();
    }

    @Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0004\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001J\t\u0010\u0006\u001a\u00020\u0005HÖ\u0001J\t\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0013\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u0004\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$JcJpBMa05gma4DwTY66mt5XdgOzL;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;", "Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$jhxTtnFdZscKhHSo4;", "warningDialog", "wrgwWYmEq4lCRZfeconmk", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$jhxTtnFdZscKhHSo4;", "()Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$jhxTtnFdZscKhHSo4;", "<init>", "(Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$jhxTtnFdZscKhHSo4;)V", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
    public static final class JcJpBMa05gma4DwTY66mt5XdgOzL implements SNSViewModel.SNSViewModelState {
        private final jhxTtnFdZscKhHSo4 wrgwWYmEq4lCRZfeconmk;

        public JcJpBMa05gma4DwTY66mt5XdgOzL() {
            this((jhxTtnFdZscKhHSo4) null, 1, (DefaultConstructorMarker) null);
        }

        public JcJpBMa05gma4DwTY66mt5XdgOzL(jhxTtnFdZscKhHSo4 jhxttnfdzsckhhso4) {
            this.wrgwWYmEq4lCRZfeconmk = jhxttnfdzsckhhso4;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof JcJpBMa05gma4DwTY66mt5XdgOzL) && Intrinsics.a(this.wrgwWYmEq4lCRZfeconmk, ((JcJpBMa05gma4DwTY66mt5XdgOzL) obj).wrgwWYmEq4lCRZfeconmk);
        }

        public int hashCode() {
            jhxTtnFdZscKhHSo4 jhxttnfdzsckhhso4 = this.wrgwWYmEq4lCRZfeconmk;
            if (jhxttnfdzsckhhso4 == null) {
                return 0;
            }
            return jhxttnfdzsckhhso4.hashCode();
        }

        @NotNull
        public String toString() {
            return "ViewState(warningDialog=" + this.wrgwWYmEq4lCRZfeconmk + ')';
        }

        @NotNull
        public final JcJpBMa05gma4DwTY66mt5XdgOzL wrgwWYmEq4lCRZfeconmk(jhxTtnFdZscKhHSo4 jhxttnfdzsckhhso4) {
            return new JcJpBMa05gma4DwTY66mt5XdgOzL(jhxttnfdzsckhhso4);
        }

        public final jhxTtnFdZscKhHSo4 wrgwWYmEq4lCRZfeconmk() {
            return this.wrgwWYmEq4lCRZfeconmk;
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ JcJpBMa05gma4DwTY66mt5XdgOzL(jhxTtnFdZscKhHSo4 jhxttnfdzsckhhso4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : jhxttnfdzsckhhso4);
        }
    }

    private final long B0fr7FxbJnISwe() {
        try {
            return new JSONObject(com.sumsub.ff.a.f32415a.e().f()).optLong("frameDelay", 500);
        } catch (Exception e10) {
            com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
            String a10 = c.a(this);
            com.sumsub.log.b.b(aVar, a10, "Failed to parse config: " + com.sumsub.ff.a.f32415a.e().f(), e10);
            return 500;
        }
    }

    private final boolean BdkkcUeGYWMKu5xpmIL() {
        return ((Boolean) this.kSS0bxdETqgx.getValue()).booleanValue();
    }

    private final byte[] ZVOwgrJnWYxfRxrtocAaPD() {
        try {
            return com.sumsub.sns.prooface.network.qc33DT97QYR3Gh.wrgwWYmEq4lCRZfeconmk.wrgwWYmEq4lCRZfeconmk(ByteBuffer.wrap(Base64.decode(this.hwo7dgnKO0YV, 2)).getLong(0));
        } catch (Exception e10) {
            String message = e10.getMessage();
            if (message == null) {
                message = "";
            }
            com.sumsub.sns.prooface.iJNefb8LtyDElPoR.wrgwWYmEq4lCRZfeconmk("SumSubProoface", message, e10);
            wrgwWYmEq4lCRZfeconmk((Throwable) e10);
            return com.sumsub.sns.prooface.network.qc33DT97QYR3Gh.wrgwWYmEq4lCRZfeconmk.wrgwWYmEq4lCRZfeconmk(System.nanoTime());
        }
    }

    /* access modifiers changed from: private */
    public final void h43VruWc9ZY2W3nfWq7eaa8AeYyL() {
        if (this.LMDG4xnZyTFw6ZNDXezZzRr == null) {
            Timer timer = new Timer();
            timer.schedule(new abzEyiNbmMoyYXmuo8Btia5MG(this), TimeUnit.SECONDS.toMillis(2));
            this.LMDG4xnZyTFw6ZNDXezZzRr = timer;
        }
    }

    private final void uCXhRULJ5rtUp7() {
        if (this.T8dwhkWqcMeDMnYOfrNt7CixtP == null) {
            Timer timer = new Timer();
            timer.schedule(new QOsEFeDVkUmfm(this), TimeUnit.SECONDS.toMillis(2));
            this.T8dwhkWqcMeDMnYOfrNt7CixtP = timer;
        }
    }

    public final void Bvolmt2bjWuHe() {
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new d3qQDh882PtvroztmEgN(this, (d<? super d3qQDh882PtvroztmEgN>) null), 3, (Object) null);
    }

    public final boolean JZGsHunypk7G5c2xy2nb0z() {
        return this.dP9JRAvS2rY2YffRj.c();
    }

    public final void LMDG4xnZyTFw6ZNDXezZzRr() {
        wrgwWYmEq4lCRZfeconmk(this, SNSLivenessReason.UserCancelled.INSTANCE, (String) null, 2, (Object) null);
    }

    public final void OhZt9CLoe3p4c() {
        float f10;
        float f11;
        com.sumsub.sns.prooface.iJNefb8LtyDElPoR.wrgwWYmEq4lCRZfeconmk(c.a(this), "Stop calibration", (Throwable) null, 4, (Object) null);
        com.sumsub.sns.prooface.data.iJNefb8LtyDElPoR ijnefb8ltydelpor = this.cE9NYo72CArkFY1lH;
        if (ijnefb8ltydelpor != null) {
            List<com.sumsub.sns.prooface.data.mLLj39FEMvHLx2pTR8Xx> JZGsHunypk7G5c2xy2nb0z2 = ijnefb8ltydelpor.JZGsHunypk7G5c2xy2nb0z();
            if (JZGsHunypk7G5c2xy2nb0z2 != null) {
                Iterator<T> it = JZGsHunypk7G5c2xy2nb0z2.iterator();
                if (it.hasNext()) {
                    f10 = ((com.sumsub.sns.prooface.data.mLLj39FEMvHLx2pTR8Xx) it.next()).wrgwWYmEq4lCRZfeconmk();
                    while (it.hasNext()) {
                        f10 = Math.max(f10, ((com.sumsub.sns.prooface.data.mLLj39FEMvHLx2pTR8Xx) it.next()).wrgwWYmEq4lCRZfeconmk());
                    }
                } else {
                    throw new NoSuchElementException();
                }
            } else {
                f10 = 0.0f;
            }
            List<com.sumsub.sns.prooface.data.mLLj39FEMvHLx2pTR8Xx> JZGsHunypk7G5c2xy2nb0z3 = ijnefb8ltydelpor.JZGsHunypk7G5c2xy2nb0z();
            if (JZGsHunypk7G5c2xy2nb0z3 != null) {
                Iterator<T> it2 = JZGsHunypk7G5c2xy2nb0z3.iterator();
                if (it2.hasNext()) {
                    f11 = ((com.sumsub.sns.prooface.data.mLLj39FEMvHLx2pTR8Xx) it2.next()).wrgwWYmEq4lCRZfeconmk();
                    while (it2.hasNext()) {
                        f11 = Math.min(f11, ((com.sumsub.sns.prooface.data.mLLj39FEMvHLx2pTR8Xx) it2.next()).wrgwWYmEq4lCRZfeconmk());
                    }
                } else {
                    throw new NoSuchElementException();
                }
            } else {
                f11 = 0.0f;
            }
            ijnefb8ltydelpor.wrgwWYmEq4lCRZfeconmk((f10 <= 0.0f || (f10 - f11) / f10 <= 0.3f) ? "fail" : mpsrvConstants.PYRBEButtonNameOk);
        }
    }

    public final void T8dwhkWqcMeDMnYOfrNt7CixtP() {
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new Gp5uIq7JLTKhW5xmjRbQ(this, (d<? super Gp5uIq7JLTKhW5xmjRbQ>) null), 3, (Object) null);
    }

    @NotNull
    public final l0<kMlI2NSD6J3WeVPZ> TP8Es9tZkLy2tCN() {
        return this.xJvF9HcfpQYED9x;
    }

    @NotNull
    public final d0<GFWaOu9Re1afic> dP9JRAvS2rY2YffRj() {
        return this.hwRI9u7DQ8AvkIIJwW1oZwjvu;
    }

    /* access modifiers changed from: private */
    public final boolean JZGsHunypk7G5c2xy2nb0z(Bitmap bitmap) {
        if (this.YFtP3jmvjev8OESWo53tBK0MM > 0 || this.lCEbTNOrrhWGJR == 0 || System.currentTimeMillis() - this.spVdugWhcQmo4xRUjhJTafSo0 < 0) {
            return false;
        }
        rhufr61DvVVf22Pd4Yxnl5Nae(bitmap, new Size(bitmap.getWidth(), bitmap.getHeight()), "NOT_ALIGNED");
        this.spVdugWhcQmo4xRUjhJTafSo0 = System.currentTimeMillis() + ((long) 8000);
        return true;
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "wrgwWYmEq4lCRZfeconmk", "()V"}, k = 3, mv = {1, 7, 1})
    static final class Y7LKgYLs2IlZb5XvUyb524gn extends kotlin.jvm.internal.t implements Function0<Unit> {
        final /* synthetic */ Handler B0fr7FxbJnISwe;
        final /* synthetic */ Function0<Unit> JZGsHunypk7G5c2xy2nb0z;
        final /* synthetic */ long rhufr61DvVVf22Pd4Yxnl5Nae;
        final /* synthetic */ long wrgwWYmEq4lCRZfeconmk;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        Y7LKgYLs2IlZb5XvUyb524gn(long j10, long j11, Function0<Unit> function0, Handler handler) {
            super(0);
            this.wrgwWYmEq4lCRZfeconmk = j10;
            this.rhufr61DvVVf22Pd4Yxnl5Nae = j11;
            this.JZGsHunypk7G5c2xy2nb0z = function0;
            this.B0fr7FxbJnISwe = handler;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            wrgwWYmEq4lCRZfeconmk();
            return Unit.f39065a;
        }

        public final void wrgwWYmEq4lCRZfeconmk() {
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.wrgwWYmEq4lCRZfeconmk;
            if (elapsedRealtime >= this.rhufr61DvVVf22Pd4Yxnl5Nae) {
                this.JZGsHunypk7G5c2xy2nb0z.invoke();
            } else {
                this.B0fr7FxbJnISwe.postDelayed(new a(this.JZGsHunypk7G5c2xy2nb0z), this.rhufr61DvVVf22Pd4Yxnl5Nae - elapsedRealtime);
            }
        }

        /* access modifiers changed from: private */
        public static final void wrgwWYmEq4lCRZfeconmk(Function0 function0) {
            function0.invoke();
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: rhufr61DvVVf22Pd4Yxnl5Nae */
    public JcJpBMa05gma4DwTY66mt5XdgOzL getDefaultState() {
        return new JcJpBMa05gma4DwTY66mt5XdgOzL((jhxTtnFdZscKhHSo4) null, 1, (DefaultConstructorMarker) null);
    }

    private final void rhufr61DvVVf22Pd4Yxnl5Nae(Bitmap bitmap, Size size, String str) {
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new FARhA5Susr7gBty7lXYzK(this, bitmap, size, str, (d<? super FARhA5Susr7gBty7lXYzK>) null), 3, (Object) null);
    }

    private final void rhufr61DvVVf22Pd4Yxnl5Nae(Bitmap bitmap) {
        try {
            Matrix matrix = new Matrix();
            matrix.setScale(0.2f, 0.2f);
            matrix.postScale(-1.0f, 1.0f);
            this.JsMfxNzMbK = com.sumsub.sns.core.common.n.f33491a.a(Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true), 20, true);
        } catch (Throwable th2) {
            wrgwWYmEq4lCRZfeconmk(th2);
        }
    }

    public final void rhufr61DvVVf22Pd4Yxnl5Nae(@NotNull Exception exc) {
        SNSViewModel.throwError$default(this, exc, (Object) null, 2, (Object) null);
    }

    public final void wrgwWYmEq4lCRZfeconmk(boolean z10) {
        this.uCNlOXULPjoCJKt4Ycf = z10;
    }

    /* access modifiers changed from: private */
    public final String wrgwWYmEq4lCRZfeconmk(com.sumsub.sns.prooface.data.jhxTtnFdZscKhHSo4 jhxttnfdzsckhhso4) {
        String rhufr61DvVVf22Pd4Yxnl5Nae2 = jhxttnfdzsckhhso4 != null ? jhxttnfdzsckhhso4.rhufr61DvVVf22Pd4Yxnl5Nae() : null;
        AnswerType answerType = AnswerType.Green;
        if (Intrinsics.a(rhufr61DvVVf22Pd4Yxnl5Nae2, answerType.getValue())) {
            return answerType.getValue();
        }
        if (!(jhxttnfdzsckhhso4 != null ? Intrinsics.a(jhxttnfdzsckhhso4.wrgwWYmEq4lCRZfeconmk(), Boolean.TRUE) : false) || Intrinsics.a(jhxttnfdzsckhhso4.rhufr61DvVVf22Pd4Yxnl5Nae(), answerType.getValue())) {
            return AnswerType.Red.getValue();
        }
        return AnswerType.Yellow.getValue();
    }

    public final void wrgwWYmEq4lCRZfeconmk(@NotNull Exception exc) {
        wrgwWYmEq4lCRZfeconmk(this, new SNSLivenessReason.InitializationError(exc), (String) null, 2, (Object) null);
        wrgwWYmEq4lCRZfeconmk((Throwable) exc);
    }

    static /* synthetic */ void wrgwWYmEq4lCRZfeconmk(iJNefb8LtyDElPoR ijnefb8ltydelpor, SNSLivenessReason sNSLivenessReason, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        ijnefb8ltydelpor.wrgwWYmEq4lCRZfeconmk(sNSLivenessReason, str);
    }

    /* access modifiers changed from: private */
    public final void wrgwWYmEq4lCRZfeconmk(SNSLivenessReason sNSLivenessReason, String str) {
        com.sumsub.sns.prooface.iJNefb8LtyDElPoR.wrgwWYmEq4lCRZfeconmk("SumSubProoface", "finishWithReason: " + sNSLivenessReason, (Throwable) null, 4, (Object) null);
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new gkPfn9VW1ybJ5rXB7(this, sNSLivenessReason, str, (d<? super gkPfn9VW1ybJ5rXB7>) null), 3, (Object) null);
    }

    public final void wrgwWYmEq4lCRZfeconmk(boolean z10, String str) {
        SNSLivenessReason sNSLivenessReason;
        com.sumsub.sns.prooface.iJNefb8LtyDElPoR.wrgwWYmEq4lCRZfeconmk("SumSubProoface", "finishSession()", (Throwable) null, 4, (Object) null);
        if (Intrinsics.a(str, AnswerType.Green.getValue())) {
            sNSLivenessReason = SNSLivenessReason.VeritifcationSuccessfully.INSTANCE;
        } else if (!Intrinsics.a(str, AnswerType.Red.getValue()) || !z10) {
            sNSLivenessReason = SNSLivenessReason.UnknownInternalError.INSTANCE;
        } else {
            sNSLivenessReason = SNSLivenessReason.CompletedUnsuccessfullyAllowContinue.INSTANCE;
        }
        wrgwWYmEq4lCRZfeconmk(sNSLivenessReason, str);
    }

    public final void wrgwWYmEq4lCRZfeconmk(String str, String str2, @NotNull String str3) {
        com.sumsub.sns.prooface.iJNefb8LtyDElPoR.wrgwWYmEq4lCRZfeconmk("SumSubProoface", "startSession()", (Throwable) null, 4, (Object) null);
        v1 v1Var = this.OTvkXgr59DMxmtuh7uUE3i;
        if (v1Var != null) {
            v1Var.close();
        }
        if (BdkkcUeGYWMKu5xpmIL()) {
            wrgwWYmEq4lCRZfeconmk(this, new SNSLivenessReason.InitializationError(new IllegalArgumentException("Can't run on emulator")), (String) null, 2, (Object) null);
        }
        showProgress(true);
        this.OhZt9CLoe3p4c = str3;
        this.Bvolmt2bjWuHe = str;
        this.uCXhRULJ5rtUp7 = str2;
        this.B0fr7FxbJnISwe.wrgwWYmEq4lCRZfeconmk((Liveness3dFaceRepository.iJNefb8LtyDElPoR) this.nbXHlVxxkCq89skWJdbsWf);
        this.wrgwWYmEq4lCRZfeconmk.a();
        wrgwWYmEq4lCRZfeconmk("Face Detector used: " + this.wrgwWYmEq4lCRZfeconmk.getName());
        this.spVdugWhcQmo4xRUjhJTafSo0 = System.currentTimeMillis() + ((long) 100);
    }

    /* access modifiers changed from: private */
    public final void wrgwWYmEq4lCRZfeconmk(g.a aVar) {
        com.sumsub.sns.prooface.iJNefb8LtyDElPoR.wrgwWYmEq4lCRZfeconmk("SumSubProoface", "onResult " + aVar, (Throwable) null, 4, (Object) null);
        if (aVar instanceof g.a.c) {
            this.RaN8jIN3BmA8DiJxIihehquZND1Si.setValue(new kMlI2NSD6J3WeVPZ.mLLj39FEMvHLx2pTR8Xx(getStrings().a("sns_facescan_hint_facePosition")));
        } else if (aVar instanceof g.a.e) {
            this.RaN8jIN3BmA8DiJxIihehquZND1Si.setValue(new kMlI2NSD6J3WeVPZ.qc33DT97QYR3Gh(getStrings().a("sns_facescan_hint_facePosition")));
        } else if (aVar instanceof g.a.d) {
            this.RaN8jIN3BmA8DiJxIihehquZND1Si.setValue(new kMlI2NSD6J3WeVPZ.QoFVcIjl0Mw4HXgC(((g.a.d) aVar).b(), getStrings().a("sns_facescan_hint_facePosition")));
        } else if (aVar instanceof g.a.C0580a) {
            String a10 = c.a(this);
            com.sumsub.sns.prooface.iJNefb8LtyDElPoR.wrgwWYmEq4lCRZfeconmk(a10, "FaceDetectorResult: " + ((g.a.C0580a) aVar).b(), (Throwable) null, 4, (Object) null);
        } else if (aVar instanceof g.a.b) {
            g.a.b bVar = (g.a.b) aVar;
            this.RaN8jIN3BmA8DiJxIihehquZND1Si.setValue(new kMlI2NSD6J3WeVPZ.C0647iJNefb8LtyDElPoR(bVar.b(), getStrings().a("sns_facescan_hint_lookStraight")));
            wrgwWYmEq4lCRZfeconmk(bVar);
        }
    }

    private final Function0<Unit> wrgwWYmEq4lCRZfeconmk(long j10, Function0<Unit> function0) {
        return new Y7LKgYLs2IlZb5XvUyb524gn(SystemClock.elapsedRealtime(), j10, function0, new Handler(Looper.getMainLooper()));
    }

    public final void wrgwWYmEq4lCRZfeconmk(@NotNull v1 v1Var, @NotNull RectF rectF, float f10) {
        List<com.sumsub.sns.prooface.data.mLLj39FEMvHLx2pTR8Xx> JZGsHunypk7G5c2xy2nb0z2;
        this.OTvkXgr59DMxmtuh7uUE3i = v1Var;
        Function0<Unit> wrgwWYmEq4lCRZfeconmk2 = wrgwWYmEq4lCRZfeconmk(B0fr7FxbJnISwe(), (Function0<Unit>) new gF9GA8PBls(v1Var));
        Bitmap a10 = com.sumsub.sns.core.common.t.a(v1Var, new wpqI6u5BRHANxCDM1ngs8rrbeU63(this));
        com.sumsub.sns.prooface.data.iJNefb8LtyDElPoR ijnefb8ltydelpor = this.cE9NYo72CArkFY1lH;
        if (ijnefb8ltydelpor != null && !ijnefb8ltydelpor.B0fr7FxbJnISwe()) {
            if (!this.CXxbnd494eEUbmDD4iFPSgpTZKQM9) {
                com.sumsub.sns.prooface.iJNefb8LtyDElPoR.wrgwWYmEq4lCRZfeconmk("SumSubProoface", "processImage(), Calibration is not completed", (Throwable) null, 4, (Object) null);
            }
            this.CXxbnd494eEUbmDD4iFPSgpTZKQM9 = true;
            if (this.u10bPt51EmfZDkp5Kz) {
                this.u10bPt51EmfZDkp5Kz = false;
                Pair<Integer, Float> wrgwWYmEq4lCRZfeconmk3 = com.sumsub.sns.prooface.domain.iJNefb8LtyDElPoR.wrgwWYmEq4lCRZfeconmk.wrgwWYmEq4lCRZfeconmk(a10);
                s0 s0Var = s0.f39155a;
                String format = String.format("#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(wrgwWYmEq4lCRZfeconmk3.c().intValue() & FlexItem.MAX_SIZE)}, 1));
                com.sumsub.sns.prooface.iJNefb8LtyDElPoR.wrgwWYmEq4lCRZfeconmk("SumSubProoface", "Calibrate, color=" + format + ", brightness=" + wrgwWYmEq4lCRZfeconmk3 + ", expositionBias=" + f10, (Throwable) null, 4, (Object) null);
                com.sumsub.sns.prooface.data.iJNefb8LtyDElPoR ijnefb8ltydelpor2 = this.cE9NYo72CArkFY1lH;
                if (!(ijnefb8ltydelpor2 == null || (JZGsHunypk7G5c2xy2nb0z2 = ijnefb8ltydelpor2.JZGsHunypk7G5c2xy2nb0z()) == null)) {
                    JZGsHunypk7G5c2xy2nb0z2.add(new com.sumsub.sns.prooface.data.mLLj39FEMvHLx2pTR8Xx(f10, wrgwWYmEq4lCRZfeconmk3.d().floatValue(), format));
                }
            }
            a10.recycle();
            wrgwWYmEq4lCRZfeconmk2.invoke();
            return;
        }
        this.CXxbnd494eEUbmDD4iFPSgpTZKQM9 = false;
        this.wrgwWYmEq4lCRZfeconmk.a(a10, rectF, new YJok5l3P3dNOtknUi(this, wrgwWYmEq4lCRZfeconmk2));
    }

    /* access modifiers changed from: private */
    public final void wrgwWYmEq4lCRZfeconmk(Throwable th2) {
        com.sumsub.sns.prooface.iJNefb8LtyDElPoR.wrgwWYmEq4lCRZfeconmk("SumSubProoface", "error " + th2.getMessage(), th2);
        Logger a10 = com.sumsub.log.a.f32454a.a(LoggerType.KIBANA);
        String a11 = c.a(this);
        String message = th2.getMessage();
        if (message == null) {
            message = "";
        }
        a10.e(a11, message, th2);
    }

    private final void wrgwWYmEq4lCRZfeconmk(String str) {
        com.sumsub.sns.prooface.iJNefb8LtyDElPoR.wrgwWYmEq4lCRZfeconmk("SumSubProoface", WebComponentsConstants.StarsWebConstants.MESSAGE, (Throwable) null, 4, (Object) null);
        wg.a.a(com.sumsub.log.a.f32454a.a(LoggerType.KIBANA), c.a(this), str, (Throwable) null, 4, (Object) null);
    }

    public final void wrgwWYmEq4lCRZfeconmk(float f10, float f11, float f12) {
        com.sumsub.sns.prooface.iJNefb8LtyDElPoR.wrgwWYmEq4lCRZfeconmk(c.a(this), "Start calibration", (Throwable) null, 4, (Object) null);
        y1 y1Var = this.dessBcKEuW;
        boolean z10 = true;
        if (y1Var != null) {
            y1.a.a(y1Var, (CancellationException) null, 1, (Object) null);
        }
        if (f11 != f12) {
            z10 = false;
        }
        if (z10) {
            com.sumsub.sns.prooface.iJNefb8LtyDElPoR.wrgwWYmEq4lCRZfeconmk(c.a(this), "Calibration, exposure min=max", (Throwable) null, 4, (Object) null);
            this.cE9NYo72CArkFY1lH = com.sumsub.sns.prooface.data.iJNefb8LtyDElPoR.Companion.rhufr61DvVVf22Pd4Yxnl5Nae();
            return;
        }
        this.dessBcKEuW = k.d(v0.a(this), c1.b(), (o0) null, new m7YEJBtt4XjfCK(this, f11, f12, f10, (d<? super m7YEJBtt4XjfCK>) null), 2, (Object) null);
    }

    private final void wrgwWYmEq4lCRZfeconmk(g.a.b bVar) {
        if (!this.uCNlOXULPjoCJKt4Ycf) {
            this.Bt9WIKMAmtAYeRKSpIs = System.currentTimeMillis() + ((long) 200);
            return;
        }
        int i10 = this.YFtP3jmvjev8OESWo53tBK0MM;
        if (i10 == this.lCEbTNOrrhWGJR && i10 > 0) {
            uCXhRULJ5rtUp7();
        }
        if (this.YFtP3jmvjev8OESWo53tBK0MM >= this.lCEbTNOrrhWGJR) {
            y1 y1Var = this.Y56NP3c21QqCPt18beHZtnoR2qs;
            if (y1Var != null) {
                y1.a.a(y1Var, (CancellationException) null, 1, (Object) null);
            }
        } else if (System.currentTimeMillis() - this.Bt9WIKMAmtAYeRKSpIs >= 0) {
            this.YFtP3jmvjev8OESWo53tBK0MM++;
            rhufr61DvVVf22Pd4Yxnl5Nae(bVar.a(), bVar.c(), "OK");
            this.Bt9WIKMAmtAYeRKSpIs = System.currentTimeMillis() + ((long) 200);
            this.hwRI9u7DQ8AvkIIJwW1oZwjvu.postValue(new GFWaOu9Re1afic.o115Hh1pExJ4Ivs6kf(((float) this.YFtP3jmvjev8OESWo53tBK0MM) / ((float) this.lCEbTNOrrhWGJR)));
        }
    }

    private final String wrgwWYmEq4lCRZfeconmk(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        ByteBuffer allocate = ByteBuffer.allocate(bArr.length + bArr2.length + 4 + 4);
        allocate.putInt(bArr.length);
        allocate.put(bArr);
        allocate.putInt(bArr2.length);
        allocate.put(bArr2);
        return Base64.encodeToString(this.JZGsHunypk7G5c2xy2nb0z.wrgwWYmEq4lCRZfeconmk(allocate.array(), bArr3), 2);
    }

    /* access modifiers changed from: private */
    public final com.sumsub.sns.prooface.data.YTz1yFczxr56uhjkcO1YnUZs2F wrgwWYmEq4lCRZfeconmk(Bitmap bitmap, Size size, String str) {
        byte[] ZVOwgrJnWYxfRxrtocAaPD2 = ZVOwgrJnWYxfRxrtocAaPD();
        boolean z10 = false;
        byte b10 = ZVOwgrJnWYxfRxrtocAaPD2[0];
        long j10 = ByteBuffer.wrap(ZVOwgrJnWYxfRxrtocAaPD2).getLong(0);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        g.b wrgwWYmEq4lCRZfeconmk2 = wrgwWYmEq4lCRZfeconmk(bitmap);
        if (this.YFtP3jmvjev8OESWo53tBK0MM == this.lCEbTNOrrhWGJR) {
            rhufr61DvVVf22Pd4Yxnl5Nae(bitmap);
        }
        bitmap.recycle();
        zn.a aVar = this.rhufr61DvVVf22Pd4Yxnl5Nae;
        String str2 = this.h43VruWc9ZY2W3nfWq7eaa8AeYyL;
        String str3 = this.OhZt9CLoe3p4c;
        String b11 = com.sumsub.sns.core.common.h.b();
        Integer valueOf = Integer.valueOf(size.getWidth());
        Integer valueOf2 = Integer.valueOf(size.getHeight());
        String format = vfHDstJ3EKRQ9qiWxipzS.format(Calendar.getInstance().getTime());
        Integer valueOf3 = Integer.valueOf(width);
        Integer valueOf4 = Integer.valueOf(height);
        com.sumsub.sns.prooface.data.qc33DT97QYR3Gh qc33dt97qyr3gh = new com.sumsub.sns.prooface.data.qc33DT97QYR3Gh(str, (com.sumsub.sns.prooface.data.QoFVcIjl0Mw4HXgC) null, 2, (DefaultConstructorMarker) null);
        com.sumsub.sns.prooface.data.iJNefb8LtyDElPoR ijnefb8ltydelpor = this.cE9NYo72CArkFY1lH;
        byte[] bytes = aVar.c(wn.n.c(aVar.a(), kotlin.jvm.internal.n0.n(com.sumsub.sns.prooface.data.GFWaOu9Re1afic.class)), new com.sumsub.sns.prooface.data.GFWaOu9Re1afic(str2, str3, b11, valueOf, valueOf2, "user", (Double) null, format, valueOf3, valueOf4, qc33dt97qyr3gh, (ijnefb8ltydelpor == null || !ijnefb8ltydelpor.B0fr7FxbJnISwe()) ? null : ijnefb8ltydelpor, 64, (DefaultConstructorMarker) null)).getBytes(kotlin.text.b.f43366b);
        com.sumsub.sns.prooface.data.iJNefb8LtyDElPoR ijnefb8ltydelpor2 = this.cE9NYo72CArkFY1lH;
        if (ijnefb8ltydelpor2 != null && ijnefb8ltydelpor2.B0fr7FxbJnISwe()) {
            z10 = true;
        }
        if (z10) {
            this.cE9NYo72CArkFY1lH = null;
        }
        com.sumsub.sns.prooface.network.qc33DT97QYR3Gh qc33dt97qyr3gh2 = com.sumsub.sns.prooface.network.qc33DT97QYR3Gh.wrgwWYmEq4lCRZfeconmk;
        byte b12 = b10;
        long j11 = j10;
        return com.sumsub.sns.prooface.data.JcJpBMa05gma4DwTY66mt5XdgOzL.wrgwWYmEq4lCRZfeconmk(wrgwWYmEq4lCRZfeconmk(qc33dt97qyr3gh2.wrgwWYmEq4lCRZfeconmk(bytes, 0, bytes.length, b12, j11), qc33dt97qyr3gh2.wrgwWYmEq4lCRZfeconmk(wrgwWYmEq4lCRZfeconmk2.b(), 0, wrgwWYmEq4lCRZfeconmk2.b().length, b12, j11), ZVOwgrJnWYxfRxrtocAaPD2));
    }

    private final g.b wrgwWYmEq4lCRZfeconmk(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 92, byteArrayOutputStream);
        g.b bVar = new g.b(bitmap.getWidth(), bitmap.getHeight(), byteArrayOutputStream.toByteArray());
        byteArrayOutputStream.close();
        return bVar;
    }

    /* access modifiers changed from: private */
    public final void wrgwWYmEq4lCRZfeconmk() {
        Timer timer = this.T8dwhkWqcMeDMnYOfrNt7CixtP;
        if (timer != null) {
            timer.cancel();
        }
        this.T8dwhkWqcMeDMnYOfrNt7CixtP = null;
        Timer timer2 = this.LMDG4xnZyTFw6ZNDXezZzRr;
        if (timer2 != null) {
            timer2.cancel();
        }
        this.LMDG4xnZyTFw6ZNDXezZzRr = null;
    }
}
