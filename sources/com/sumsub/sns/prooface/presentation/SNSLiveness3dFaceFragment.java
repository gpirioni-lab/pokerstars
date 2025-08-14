package com.sumsub.sns.prooface.presentation;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Keep;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.c;
import androidx.camera.core.v;
import androidx.camera.core.v1;
import androidx.camera.view.PreviewView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.x0;
import androidx.lifecycle.a1;
import androidx.lifecycle.b1;
import androidx.lifecycle.x0;
import androidx.transition.p;
import androidx.transition.r;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.sumsub.idensic_mobile_sdk_liveness_3dface.R$id;
import com.sumsub.idensic_mobile_sdk_liveness_3dface.R$layout;
import com.sumsub.sns.core.analytics.Control;
import com.sumsub.sns.core.analytics.PermissionPayload;
import com.sumsub.sns.core.analytics.Screen;
import com.sumsub.sns.core.common.LifecycleAwareFindView;
import com.sumsub.sns.core.common.b0;
import com.sumsub.sns.core.common.h0;
import com.sumsub.sns.core.common.i;
import com.sumsub.sns.core.common.o;
import com.sumsub.sns.core.common.w;
import com.sumsub.sns.core.common.x;
import com.sumsub.sns.core.data.listener.SNSIconHandler;
import com.sumsub.sns.core.data.model.AnswerType;
import com.sumsub.sns.core.data.model.Document;
import com.sumsub.sns.core.data.model.SNSCompletionResult;
import com.sumsub.sns.core.data.model.SNSLivenessReason;
import com.sumsub.sns.core.data.model.t;
import com.sumsub.sns.core.domain.camera.CameraX;
import com.sumsub.sns.core.domain.camera.a;
import com.sumsub.sns.core.domain.camera.b;
import com.sumsub.sns.core.presentation.BaseFragment;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import com.sumsub.sns.core.widget.SNSLivenessFaceView;
import com.sumsub.sns.core.widget.SNSStepState;
import com.sumsub.sns.core.widget.SNSStepStateKt;
import com.sumsub.sns.prooface.data.jhxTtnFdZscKhHSo4;
import com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR;
import java.io.File;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import kh.e;
import ki.g;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlin.reflect.l;
import ln.m0;
import ln.o0;
import ln.w0;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import sk.m;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000 \u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 ¯\u00012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0002¯\u0001B\t¢\u0006\u0006\b­\u0001\u0010®\u0001J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\u001c\u0010\u000b\u001a\u00020\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0002J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0002J\b\u0010\u000e\u001a\u00020\u0005H\u0002J\b\u0010\u000f\u001a\u00020\u0005H\u0002J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\u0010\u0010\u000b\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0002J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0016H\u0002J\b\u0010\u0018\u001a\u00020\u0005H\u0002J\b\u0010\u0019\u001a\u00020\u0005H\u0002J \u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0012\u0004\u0012\u00020\u001e0\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002J\b\u0010\u001f\u001a\u00020\u0005H\u0002J\b\u0010 \u001a\u00020\u0005H\u0002J\b\u0010\u000b\u001a\u00020\u0005H\u0002J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!H\u0002J\b\u0010#\u001a\u00020\u0005H\u0002J\b\u0010$\u001a\u00020\u0005H\u0002J\u0012\u0010\u000b\u001a\u00020\u00052\b\u0010&\u001a\u0004\u0018\u00010%H\u0003J,\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020)0\u001c2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)H\u0002J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010(\u001a\u00020'H\u0003J\b\u0010,\u001a\u00020)H\u0014J+\u00102\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020-2\b\u0010/\u001a\u0004\u0018\u00010.2\b\u00101\u001a\u0004\u0018\u000100H\u0014¢\u0006\u0004\b2\u00103J\u0010\u00105\u001a\u00020\t2\u0006\u00104\u001a\u00020-H\u0016J\u001a\u0010:\u001a\u00020\u00052\u0006\u00107\u001a\u0002062\b\u00109\u001a\u0004\u0018\u000108H\u0016J\u0012\u0010;\u001a\u00020\u00052\b\u00109\u001a\u0004\u0018\u000108H\u0014J\u0010\u0010=\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020<H\u0014J\u001a\u0010\u000b\u001a\u00020\u00052\u0006\u0010>\u001a\u00020\u00022\b\u00109\u001a\u0004\u0018\u000108H\u0014J\b\u0010?\u001a\u00020\u0005H\u0016J\b\u0010@\u001a\u00020\u0005H\u0016J\b\u0010A\u001a\u00020\u0005H\u0016J\b\u0010B\u001a\u00020\u0005H\u0016J\b\u0010C\u001a\u00020\u0005H\u0016J\u0010\u0010E\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020DH\u0016J\u001a\u0010I\u001a\u00020\u00052\b\u0010G\u001a\u0004\u0018\u00010F2\u0006\u0010H\u001a\u00020)H\u0016R\u001b\u0010M\u001a\u00020\u00038TX\u0002¢\u0006\f\n\u0004\b\u000b\u0010J\u001a\u0004\bK\u0010LR\u001a\u0010R\u001a\u00020N8\u0016X\u0004¢\u0006\f\n\u0004\b\u000f\u0010O\u001a\u0004\bP\u0010QR\u001d\u0010W\u001a\u0004\u0018\u0001068BX\u0002¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u001d\u0010\\\u001a\u0004\u0018\u00010X8BX\u0002¢\u0006\f\n\u0004\bY\u0010T\u001a\u0004\bZ\u0010[R\u001d\u0010a\u001a\u0004\u0018\u00010]8BX\u0002¢\u0006\f\n\u0004\b^\u0010T\u001a\u0004\b_\u0010`R\u001d\u0010e\u001a\u0004\u0018\u00010b8BX\u0002¢\u0006\f\n\u0004\bU\u0010T\u001a\u0004\bc\u0010dR\u001d\u0010h\u001a\u0004\u0018\u00010b8BX\u0002¢\u0006\f\n\u0004\bf\u0010T\u001a\u0004\bg\u0010dR\u001d\u0010l\u001a\u0004\u0018\u00010i8BX\u0002¢\u0006\f\n\u0004\bj\u0010T\u001a\u0004\bS\u0010kR\u001d\u0010p\u001a\u0004\u0018\u00010m8BX\u0002¢\u0006\f\n\u0004\bn\u0010T\u001a\u0004\bj\u0010oR\u001d\u0010r\u001a\u0004\u0018\u00010b8BX\u0002¢\u0006\f\n\u0004\b_\u0010T\u001a\u0004\bq\u0010dR\u001d\u0010u\u001a\u0004\u0018\u00010b8BX\u0002¢\u0006\f\n\u0004\bs\u0010T\u001a\u0004\bt\u0010dR\u001d\u0010v\u001a\u0004\u0018\u00010]8BX\u0002¢\u0006\f\n\u0004\bt\u0010T\u001a\u0004\bn\u0010`R\u001d\u0010x\u001a\u0004\u0018\u00010b8TX\u0002¢\u0006\f\n\u0004\bq\u0010T\u001a\u0004\bw\u0010dR\u001d\u0010{\u001a\u0004\u0018\u00010y8BX\u0002¢\u0006\f\n\u0004\bg\u0010T\u001a\u0004\bY\u0010zR\u0014\u0010~\u001a\u00020|8\u0002X\u0004¢\u0006\u0006\n\u0004\bc\u0010}R\u0017\u0010\u0001\u001a\u00020)8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bZ\u0010R\u0017\u0010\u0001\u001a\u00020)8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bK\u0010R\u0018\u0010\u0001\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u001f\u0010\u0001R\u0019\u0010\u0001\u001a\u00030\u00018\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0006\u0010\u0001R\u001b\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b#\u0010\u0001R\u001b\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b$\u0010\u0001R\u001b\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b \u0010\u0001R\u001a\u0010\u0001\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0018\u0010\u0001R\u0018\u0010\u0001\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u000e\u0010\u0001R\u0018\u0010\u0001\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0019\u0010\u0001R\u0017\u0010\u0001\u001a\u00020\t8\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0017\u0010\u0001\u001a\u00020\t8\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R)\u0010\u0001\u001a\u0012\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\b0\u0001\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010 \u0001\u001a\u0005\u0018\u00010\u00018BX\u0004¢\u0006\u0007\u001a\u0005\bf\u0010\u0001R\u0016\u0010¢\u0001\u001a\u00020\u00148BX\u0004¢\u0006\u0007\u001a\u0005\b^\u0010¡\u0001R\"\u0010¤\u0001\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020.0\u00078BX\u0004¢\u0006\u0007\u001a\u0005\bs\u0010£\u0001R#\u0010¦\u0001\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020.0\u00078VX\u0004¢\u0006\b\u001a\u0006\b¥\u0001\u0010£\u0001R#\u0010¨\u0001\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020.0\u00078VX\u0004¢\u0006\b\u001a\u0006\b§\u0001\u0010£\u0001R#\u0010ª\u0001\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020.0\u00078VX\u0004¢\u0006\b\u001a\u0006\b©\u0001\u0010£\u0001R#\u0010¬\u0001\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020.0\u00078VX\u0004¢\u0006\b\u001a\u0006\b«\u0001\u0010£\u0001¨\u0006°\u0001"}, d2 = {"Lcom/sumsub/sns/prooface/presentation/SNSLiveness3dFaceFragment;", "Lcom/sumsub/sns/core/presentation/BaseFragment;", "Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$JcJpBMa05gma4DwTY66mt5XdgOzL;", "Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR;", "Landroid/hardware/SensorEventListener;", "", "dessBcKEuW", "", "", "", "grantResults", "wrgwWYmEq4lCRZfeconmk", "Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$kMlI2NSD6J3WeVPZ;", "status", "YFtP3jmvjev8OESWo53tBK0MM", "rhufr61DvVVf22Pd4Yxnl5Nae", "Lcom/sumsub/sns/core/data/model/t$b;", "finishEvent", "Lcom/sumsub/sns/core/data/model/SNSLivenessReason;", "reason", "Landroid/graphics/RectF;", "faceBox", "Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$GFWaOu9Re1afic$kMlI2NSD6J3WeVPZ;", "result", "lCEbTNOrrhWGJR", "Bt9WIKMAmtAYeRKSpIs", "Lcom/sumsub/sns/prooface/data/jhxTtnFdZscKhHSo4;", "session", "Lkotlin/Pair;", "Landroid/graphics/drawable/Drawable;", "Lcom/sumsub/sns/core/widget/SNSStepState;", "u10bPt51EmfZDkp5Kz", "nbXHlVxxkCq89skWJdbsWf", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$ShowPermissionDialog;", "event", "OTvkXgr59DMxmtuh7uUE3i", "CXxbnd494eEUbmDD4iFPSgpTZKQM9", "Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$jhxTtnFdZscKhHSo4;", "dialog", "Landroid/content/Context;", "context", "", "screenBrightnessMode", "screenBrightnessValue", "getLayoutId", "Lcom/sumsub/sns/core/common/o;", "", "payload", "", "delay", "finish", "(Lcom/sumsub/sns/core/common/o;Ljava/lang/Object;Ljava/lang/Long;)V", "finishReason", "onFinishCalled", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "onViewReady", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "handleEvent", "state", "onStart", "onDestroyView", "onStop", "onResume", "onPause", "Landroid/hardware/SensorEvent;", "onSensorChanged", "Landroid/hardware/Sensor;", "sensor", "accuracy", "onAccuracyChanged", "Lsk/m;", "cE9NYo72CArkFY1lH", "()Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR;", "viewModel", "Lcom/sumsub/sns/core/analytics/Screen;", "Lcom/sumsub/sns/core/analytics/Screen;", "getScreen", "()Lcom/sumsub/sns/core/analytics/Screen;", "screen", "JZGsHunypk7G5c2xy2nb0z", "Lcom/sumsub/sns/core/common/LifecycleAwareFindView;", "ZVOwgrJnWYxfRxrtocAaPD", "()Landroid/view/View;", "content", "Landroid/view/ViewGroup;", "B0fr7FxbJnISwe", "TonBKBCWxqaI0L", "()Landroid/view/ViewGroup;", "vgResult", "Landroid/widget/ImageView;", "dP9JRAvS2rY2YffRj", "T8dwhkWqcMeDMnYOfrNt7CixtP", "()Landroid/widget/ImageView;", "ivIcon", "Landroid/widget/TextView;", "xkOuTTxIKTqenyqsleZkUVG", "()Landroid/widget/TextView;", "tvTitle", "TP8Es9tZkLy2tCN", "OhZt9CLoe3p4c", "tvSubTitle", "Landroid/widget/Button;", "BdkkcUeGYWMKu5xpmIL", "()Landroid/widget/Button;", "btnTryAgain", "Lcom/sumsub/sns/core/widget/SNSLivenessFaceView;", "LMDG4xnZyTFw6ZNDXezZzRr", "()Lcom/sumsub/sns/core/widget/SNSLivenessFaceView;", "faceView", "h43VruWc9ZY2W3nfWq7eaa8AeYyL", "tvHint", "Bvolmt2bjWuHe", "uCXhRULJ5rtUp7", "tvDebug", "ivCompleteImage", "getPoweredByText", "poweredByText", "Landroidx/camera/view/PreviewView;", "()Landroidx/camera/view/PreviewView;", "cameraView", "Lcom/sumsub/sns/core/domain/camera/CameraX;", "Lcom/sumsub/sns/core/domain/camera/CameraX;", "cameraX", "I", "brightnessMode", "brightnessValue", "Z", "needRestoreBrightness", "", "F", "illumination", "Landroidx/appcompat/app/c;", "Landroidx/appcompat/app/c;", "lackOfPermissionDialog", "writeSettingDialog", "Landroid/hardware/SensorManager;", "Landroid/hardware/SensorManager;", "sensorManager", "Landroid/hardware/Sensor;", "lightSensor", "isLivenessStarted", "writeSettingDialogShown", "spVdugWhcQmo4xRUjhJTafSo0", "isDebug", "hwo7dgnKO0YV", "allowSettingsDialog", "Landroidx/activity/result/c;", "", "JsMfxNzMbK", "Landroidx/activity/result/c;", "permissionLauncher", "uCNlOXULPjoCJKt4Ycf", "Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$kMlI2NSD6J3WeVPZ;", "previousFaceDetectorStatus", "Lcom/sumsub/sns/core/data/model/Document;", "()Lcom/sumsub/sns/core/data/model/Document;", "document", "()Landroid/graphics/RectF;", "capturingBox", "()Ljava/util/Map;", "permissionsPayload", "getOpenPayload", "openPayload", "getCancelPayload", "cancelPayload", "getClosePayload", "closePayload", "getAppearPayload", "appearPayload", "<init>", "()V", "Companion", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
public final class SNSLiveness3dFaceFragment extends BaseFragment<iJNefb8LtyDElPoR.JcJpBMa05gma4DwTY66mt5XdgOzL, iJNefb8LtyDElPoR> implements SensorEventListener {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    static final /* synthetic */ l<Object>[] RaN8jIN3BmA8DiJxIihehquZND1Si = {n0.j(new e0(SNSLiveness3dFaceFragment.class, "content", "getContent()Landroid/view/View;", 0)), n0.j(new e0(SNSLiveness3dFaceFragment.class, "vgResult", "getVgResult()Landroid/view/ViewGroup;", 0)), n0.j(new e0(SNSLiveness3dFaceFragment.class, "ivIcon", "getIvIcon()Landroid/widget/ImageView;", 0)), n0.j(new e0(SNSLiveness3dFaceFragment.class, "tvTitle", "getTvTitle()Landroid/widget/TextView;", 0)), n0.j(new e0(SNSLiveness3dFaceFragment.class, "tvSubTitle", "getTvSubTitle()Landroid/widget/TextView;", 0)), n0.j(new e0(SNSLiveness3dFaceFragment.class, "btnTryAgain", "getBtnTryAgain()Landroid/widget/Button;", 0)), n0.j(new e0(SNSLiveness3dFaceFragment.class, "faceView", "getFaceView()Lcom/sumsub/sns/core/widget/SNSLivenessFaceView;", 0)), n0.j(new e0(SNSLiveness3dFaceFragment.class, "tvHint", "getTvHint()Landroid/widget/TextView;", 0)), n0.j(new e0(SNSLiveness3dFaceFragment.class, "tvDebug", "getTvDebug()Landroid/widget/TextView;", 0)), n0.j(new e0(SNSLiveness3dFaceFragment.class, "ivCompleteImage", "getIvCompleteImage()Landroid/widget/ImageView;", 0)), n0.j(new e0(SNSLiveness3dFaceFragment.class, "poweredByText", "getPoweredByText()Landroid/widget/TextView;", 0)), n0.j(new e0(SNSLiveness3dFaceFragment.class, "cameraView", "getCameraView()Landroidx/camera/view/PreviewView;", 0))};
    @NotNull
    private static final String[] xJvF9HcfpQYED9x = {"android.permission.CAMERA"};
    @NotNull
    private final LifecycleAwareFindView B0fr7FxbJnISwe = w.a(this, R$id.sns_container);
    @NotNull
    private final LifecycleAwareFindView BdkkcUeGYWMKu5xpmIL = w.a(this, R$id.sns_primary_button);
    private boolean Bt9WIKMAmtAYeRKSpIs;
    @NotNull
    private final LifecycleAwareFindView Bvolmt2bjWuHe = w.a(this, R$id.sns_debug);
    private c CXxbnd494eEUbmDD4iFPSgpTZKQM9;
    @NotNull
    private final LifecycleAwareFindView JZGsHunypk7G5c2xy2nb0z = w.a(this, R$id.sns_content);
    private androidx.activity.result.c<String[]> JsMfxNzMbK;
    @NotNull
    private final LifecycleAwareFindView LMDG4xnZyTFw6ZNDXezZzRr = w.a(this, R$id.sns_face_view);
    /* access modifiers changed from: private */
    public c OTvkXgr59DMxmtuh7uUE3i;
    @NotNull
    private final LifecycleAwareFindView OhZt9CLoe3p4c = w.a(this, R$id.sns_camera_preview);
    @NotNull
    private final LifecycleAwareFindView T8dwhkWqcMeDMnYOfrNt7CixtP = w.a(this, R$id.sns_hint);
    @NotNull
    private final LifecycleAwareFindView TP8Es9tZkLy2tCN = w.a(this, R$id.sns_subtitle);
    private int TonBKBCWxqaI0L;
    private boolean YFtP3jmvjev8OESWo53tBK0MM;
    @NotNull
    private final LifecycleAwareFindView ZVOwgrJnWYxfRxrtocAaPD = w.a(this, R$id.sns_title);
    private int cE9NYo72CArkFY1lH = 255;
    @NotNull
    private final LifecycleAwareFindView dP9JRAvS2rY2YffRj = w.a(this, R$id.sns_icon);
    private float dessBcKEuW = Float.MAX_VALUE;
    @NotNull
    private final LifecycleAwareFindView h43VruWc9ZY2W3nfWq7eaa8AeYyL = w.a(this, R$id.sns_powered);
    private final boolean hwo7dgnKO0YV;
    private Sensor lCEbTNOrrhWGJR;
    private SensorManager nbXHlVxxkCq89skWJdbsWf;
    @NotNull
    private final Screen rhufr61DvVVf22Pd4Yxnl5Nae = Screen.LivenessScreen;
    private final boolean spVdugWhcQmo4xRUjhJTafSo0;
    private boolean u10bPt51EmfZDkp5Kz;
    private iJNefb8LtyDElPoR.kMlI2NSD6J3WeVPZ uCNlOXULPjoCJKt4Ycf;
    @NotNull
    private final LifecycleAwareFindView uCXhRULJ5rtUp7 = w.a(this, R$id.sns_complete_icon);
    @NotNull
    private final m wrgwWYmEq4lCRZfeconmk = x0.c(this, n0.b(iJNefb8LtyDElPoR.class), new GFWaOu9Re1afic(new kMlI2NSD6J3WeVPZ(this)), new x0.a(this), new YTz1yFczxr56uhjkcO1YnUZs2F(this));
    @NotNull
    private final CameraX xkOuTTxIKTqenyqsleZkUVG = new CameraX(CameraX.Mode.ANALYZER, v.f2784b, new iJNefb8LtyDElPoR(this));

    @Keep
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J4\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tXT¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u000bX\u0004¢\u0006\u0004\n\u0002\u0010\fR\u000e\u0010\r\u001a\u00020\u000eXT¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/sumsub/sns/prooface/presentation/SNSLiveness3dFaceFragment$Companion;", "", "()V", "EXTRA_ACTION_ID", "", "EXTRA_ACTION_TYPE", "EXTRA_DOCUMENT", "EXTRA_ID_DOC_SET_TYPE", "MINIMUM_LIGHT", "", "REQUIRED_PERMISSIONS", "", "[Ljava/lang/String;", "RESULT_DELAY", "", "newInstance", "Landroidx/fragment/app/Fragment;", "idDocSetType", "document", "Lcom/sumsub/sns/core/data/model/Document;", "actionId", "actionType", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Fragment newInstance$default(Companion companion, String str, Document document, String str2, String str3, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                document = null;
            }
            if ((i10 & 4) != 0) {
                str2 = null;
            }
            if ((i10 & 8) != 0) {
                str3 = null;
            }
            return companion.newInstance(str, document, str2, str3);
        }

        @NotNull
        @Keep
        public final Fragment newInstance(@NotNull String str, Document document, String str2, String str3) {
            SNSLiveness3dFaceFragment sNSLiveness3dFaceFragment = new SNSLiveness3dFaceFragment();
            Bundle bundle = new Bundle();
            bundle.putString("EXTRA_ID_DOC_SET_TYPE", str);
            bundle.putParcelable("EXTRA_DOCUMENT", document);
            bundle.putString("EXTRA_ACTION_ID", str2);
            bundle.putString("EXTRA_ACTION_TYPE", str3);
            sNSLiveness3dFaceFragment.setArguments(bundle);
            return sNSLiveness3dFaceFragment;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/lifecycle/a1;", "wrgwWYmEq4lCRZfeconmk", "()Landroidx/lifecycle/a1;"}, k = 3, mv = {1, 7, 1})
    public static final class GFWaOu9Re1afic extends t implements Function0<a1> {
        final /* synthetic */ Function0 wrgwWYmEq4lCRZfeconmk;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public GFWaOu9Re1afic(Function0 function0) {
            super(0);
            this.wrgwWYmEq4lCRZfeconmk = function0;
        }

        @NotNull
        /* renamed from: wrgwWYmEq4lCRZfeconmk */
        public final a1 invoke() {
            return ((b1) this.wrgwWYmEq4lCRZfeconmk.invoke()).getViewModelStore();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/sumsub/sns/prooface/presentation/SNSLiveness3dFaceFragment$QoFVcIjl0Mw4HXgC", "Lcom/sumsub/sns/core/widget/SNSLivenessFaceView$SNSFaceStateListener;", "Lcom/sumsub/sns/core/widget/SNSLivenessFaceView$SNSFaceViewState;", "state", "", "onState", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
    public static final class QoFVcIjl0Mw4HXgC implements SNSLivenessFaceView.SNSFaceStateListener {
        final /* synthetic */ SNSLiveness3dFaceFragment wrgwWYmEq4lCRZfeconmk;

        QoFVcIjl0Mw4HXgC(SNSLiveness3dFaceFragment sNSLiveness3dFaceFragment) {
            this.wrgwWYmEq4lCRZfeconmk = sNSLiveness3dFaceFragment;
        }

        public void onState(@NotNull SNSLivenessFaceView.SNSFaceViewState sNSFaceViewState) {
            boolean z10;
            iJNefb8LtyDElPoR cE9NYo72CArkFY1lH = this.wrgwWYmEq4lCRZfeconmk.getViewModel();
            if (sNSFaceViewState == SNSLivenessFaceView.SNSFaceViewState.Recognized) {
                z10 = true;
            } else {
                z10 = false;
            }
            cE9NYo72CArkFY1lH.wrgwWYmEq4lCRZfeconmk(z10);
            if (sNSFaceViewState == SNSLivenessFaceView.SNSFaceViewState.Complete) {
                this.wrgwWYmEq4lCRZfeconmk.wrgwWYmEq4lCRZfeconmk();
            }
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/lifecycle/x0$b;", "wrgwWYmEq4lCRZfeconmk", "()Landroidx/lifecycle/x0$b;"}, k = 3, mv = {1, 7, 1})
    static final class YTz1yFczxr56uhjkcO1YnUZs2F extends t implements Function0<x0.b> {
        final /* synthetic */ SNSLiveness3dFaceFragment wrgwWYmEq4lCRZfeconmk;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        YTz1yFczxr56uhjkcO1YnUZs2F(SNSLiveness3dFaceFragment sNSLiveness3dFaceFragment) {
            super(0);
            this.wrgwWYmEq4lCRZfeconmk = sNSLiveness3dFaceFragment;
        }

        @NotNull
        /* renamed from: wrgwWYmEq4lCRZfeconmk */
        public final x0.b invoke() {
            SNSLiveness3dFaceFragment sNSLiveness3dFaceFragment = this.wrgwWYmEq4lCRZfeconmk;
            return new mLLj39FEMvHLx2pTR8Xx(sNSLiveness3dFaceFragment, sNSLiveness3dFaceFragment.getServiceLocator(), this.wrgwWYmEq4lCRZfeconmk.getArguments());
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\u0014\u0010\u0007\u001a\u00020\u00062\n\u0010\n\u001a\u00060\bj\u0002`\tH\u0016¨\u0006\u000b"}, d2 = {"com/sumsub/sns/prooface/presentation/SNSLiveness3dFaceFragment$iJNefb8LtyDElPoR", "Lcom/sumsub/sns/core/domain/camera/a;", "Landroidx/camera/core/v1;", "image", "Lcom/sumsub/sns/core/domain/camera/b;", "exposure", "", "a", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
    public static final class iJNefb8LtyDElPoR implements a {
        final /* synthetic */ SNSLiveness3dFaceFragment wrgwWYmEq4lCRZfeconmk;

        iJNefb8LtyDElPoR(SNSLiveness3dFaceFragment sNSLiveness3dFaceFragment) {
            this.wrgwWYmEq4lCRZfeconmk = sNSLiveness3dFaceFragment;
        }

        public void a(@NotNull v1 v1Var, @NotNull b bVar) {
            this.wrgwWYmEq4lCRZfeconmk.getViewModel().wrgwWYmEq4lCRZfeconmk(v1Var, this.wrgwWYmEq4lCRZfeconmk.dP9JRAvS2rY2YffRj(), bVar.d());
        }

        public /* synthetic */ void a(File file) {
            e.c(this, file);
        }

        public /* synthetic */ void b(File file) {
            e.e(this, file);
        }

        public void a() {
            com.sumsub.sns.prooface.iJNefb8LtyDElPoR.wrgwWYmEq4lCRZfeconmk("SumSubProoface", "onPreviewReady()", (Throwable) null, 4, (Object) null);
            this.wrgwWYmEq4lCRZfeconmk.lCEbTNOrrhWGJR();
            SNSLivenessFaceView JZGsHunypk7G5c2xy2nb0z = this.wrgwWYmEq4lCRZfeconmk.BdkkcUeGYWMKu5xpmIL();
            if (JZGsHunypk7G5c2xy2nb0z != null) {
                JZGsHunypk7G5c2xy2nb0z.setVisibility(0);
            }
            this.wrgwWYmEq4lCRZfeconmk.CXxbnd494eEUbmDD4iFPSgpTZKQM9();
        }

        public void a(@NotNull Exception exc) {
            this.wrgwWYmEq4lCRZfeconmk.getViewModel().wrgwWYmEq4lCRZfeconmk(exc);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/fragment/app/Fragment;", "wrgwWYmEq4lCRZfeconmk", "()Landroidx/fragment/app/Fragment;"}, k = 3, mv = {1, 7, 1})
    public static final class kMlI2NSD6J3WeVPZ extends t implements Function0<Fragment> {
        final /* synthetic */ Fragment wrgwWYmEq4lCRZfeconmk;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public kMlI2NSD6J3WeVPZ(Fragment fragment) {
            super(0);
            this.wrgwWYmEq4lCRZfeconmk = fragment;
        }

        @NotNull
        /* renamed from: wrgwWYmEq4lCRZfeconmk */
        public final Fragment invoke() {
            return this.wrgwWYmEq4lCRZfeconmk;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H@"}, d2 = {"Lcom/sumsub/sns/prooface/presentation/iJNefb8LtyDElPoR$kMlI2NSD6J3WeVPZ;", "status", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.sns.prooface.presentation.SNSLiveness3dFaceFragment$onViewReady$1", f = "SNSLiveness3dFaceFragment.kt", l = {}, m = "invokeSuspend")
    static final class mLLj39FEMvHLx2pTR8Xx extends kotlin.coroutines.jvm.internal.l implements Function2<iJNefb8LtyDElPoR.kMlI2NSD6J3WeVPZ, d<? super Unit>, Object> {
        final /* synthetic */ SNSLiveness3dFaceFragment JZGsHunypk7G5c2xy2nb0z;
        /* synthetic */ Object rhufr61DvVVf22Pd4Yxnl5Nae;
        int wrgwWYmEq4lCRZfeconmk;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        mLLj39FEMvHLx2pTR8Xx(SNSLiveness3dFaceFragment sNSLiveness3dFaceFragment, d<? super mLLj39FEMvHLx2pTR8Xx> dVar) {
            super(2, dVar);
            this.JZGsHunypk7G5c2xy2nb0z = sNSLiveness3dFaceFragment;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            mLLj39FEMvHLx2pTR8Xx mllj39femvhlx2ptr8xx = new mLLj39FEMvHLx2pTR8Xx(this.JZGsHunypk7G5c2xy2nb0z, dVar);
            mllj39femvhlx2ptr8xx.rhufr61DvVVf22Pd4Yxnl5Nae = obj;
            return mllj39femvhlx2ptr8xx;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.wrgwWYmEq4lCRZfeconmk == 0) {
                u.b(obj);
                iJNefb8LtyDElPoR.kMlI2NSD6J3WeVPZ kmli2nsd6j3wevpz = (iJNefb8LtyDElPoR.kMlI2NSD6J3WeVPZ) this.rhufr61DvVVf22Pd4Yxnl5Nae;
                if (kmli2nsd6j3wevpz != null) {
                    this.JZGsHunypk7G5c2xy2nb0z.wrgwWYmEq4lCRZfeconmk(kmli2nsd6j3wevpz);
                }
                return Unit.f39065a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        /* renamed from: wrgwWYmEq4lCRZfeconmk */
        public final Object invoke(iJNefb8LtyDElPoR.kMlI2NSD6J3WeVPZ kmli2nsd6j3wevpz, d<? super Unit> dVar) {
            return ((mLLj39FEMvHLx2pTR8Xx) create(kmli2nsd6j3wevpz, dVar)).invokeSuspend(Unit.f39065a);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.sns.prooface.presentation.SNSLiveness3dFaceFragment$showResult$1", f = "SNSLiveness3dFaceFragment.kt", l = {480}, m = "invokeSuspend")
    static final class o115Hh1pExJ4Ivs6kf extends kotlin.coroutines.jvm.internal.l implements Function2<m0, d<? super Unit>, Object> {
        final /* synthetic */ jhxTtnFdZscKhHSo4 JZGsHunypk7G5c2xy2nb0z;
        final /* synthetic */ SNSLiveness3dFaceFragment rhufr61DvVVf22Pd4Yxnl5Nae;
        int wrgwWYmEq4lCRZfeconmk;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        o115Hh1pExJ4Ivs6kf(SNSLiveness3dFaceFragment sNSLiveness3dFaceFragment, jhxTtnFdZscKhHSo4 jhxttnfdzsckhhso4, d<? super o115Hh1pExJ4Ivs6kf> dVar) {
            super(2, dVar);
            this.rhufr61DvVVf22Pd4Yxnl5Nae = sNSLiveness3dFaceFragment;
            this.JZGsHunypk7G5c2xy2nb0z = jhxttnfdzsckhhso4;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new o115Hh1pExJ4Ivs6kf(this.rhufr61DvVVf22Pd4Yxnl5Nae, this.JZGsHunypk7G5c2xy2nb0z, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            boolean z10;
            Object f10 = d.f();
            int i10 = this.wrgwWYmEq4lCRZfeconmk;
            if (i10 == 0) {
                u.b(obj);
                this.wrgwWYmEq4lCRZfeconmk = 1;
                if (w0.a(1000, this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ViewGroup dP9JRAvS2rY2YffRj = this.rhufr61DvVVf22Pd4Yxnl5Nae.TonBKBCWxqaI0L();
            if (dP9JRAvS2rY2YffRj != null) {
                dP9JRAvS2rY2YffRj.setVisibility(8);
            }
            iJNefb8LtyDElPoR cE9NYo72CArkFY1lH = this.rhufr61DvVVf22Pd4Yxnl5Nae.getViewModel();
            Boolean wrgwWYmEq4lCRZfeconmk2 = this.JZGsHunypk7G5c2xy2nb0z.wrgwWYmEq4lCRZfeconmk();
            if (wrgwWYmEq4lCRZfeconmk2 != null) {
                z10 = wrgwWYmEq4lCRZfeconmk2.booleanValue();
            } else {
                z10 = false;
            }
            cE9NYo72CArkFY1lH.wrgwWYmEq4lCRZfeconmk(z10, this.JZGsHunypk7G5c2xy2nb0z.rhufr61DvVVf22Pd4Yxnl5Nae());
            return Unit.f39065a;
        }

        /* renamed from: wrgwWYmEq4lCRZfeconmk */
        public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
            return ((o115Hh1pExJ4Ivs6kf) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "wrgwWYmEq4lCRZfeconmk", "()V"}, k = 3, mv = {1, 7, 1})
    static final class qc33DT97QYR3Gh extends t implements Function0<Unit> {
        final /* synthetic */ SNSLiveness3dFaceFragment wrgwWYmEq4lCRZfeconmk;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        qc33DT97QYR3Gh(SNSLiveness3dFaceFragment sNSLiveness3dFaceFragment) {
            super(0);
            this.wrgwWYmEq4lCRZfeconmk = sNSLiveness3dFaceFragment;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            wrgwWYmEq4lCRZfeconmk();
            return Unit.f39065a;
        }

        public final void wrgwWYmEq4lCRZfeconmk() {
            this.wrgwWYmEq4lCRZfeconmk.OTvkXgr59DMxmtuh7uUE3i = null;
            BaseFragment.finish$default(this.wrgwWYmEq4lCRZfeconmk, o.a.f33519a, (Object) null, (Long) null, 6, (Object) null);
        }
    }

    public SNSLiveness3dFaceFragment() {
        com.sumsub.ff.a aVar = com.sumsub.ff.a.f32415a;
        this.spVdugWhcQmo4xRUjhJTafSo0 = aVar.g().g();
        this.hwo7dgnKO0YV = aVar.h().g();
    }

    /* access modifiers changed from: private */
    public final SNSLivenessFaceView BdkkcUeGYWMKu5xpmIL() {
        return (SNSLivenessFaceView) this.LMDG4xnZyTFw6ZNDXezZzRr.a(this, RaN8jIN3BmA8DiJxIihehquZND1Si[6]);
    }

    private final void Bt9WIKMAmtAYeRKSpIs() {
        this.YFtP3jmvjev8OESWo53tBK0MM = false;
    }

    private final Map<String, Object> Bvolmt2bjWuHe() {
        Context context = getContext();
        if (context == null) {
            return n0.i();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(PermissionPayload.CAMERA_PERMISSION.toString(), Boolean.valueOf(i.a(context, "android.permission.CAMERA")));
        return linkedHashMap;
    }

    /* access modifiers changed from: private */
    public final void CXxbnd494eEUbmDD4iFPSgpTZKQM9() {
        if (Build.VERSION.SDK_INT >= 23 && this.dessBcKEuW < 10.0f && !this.u10bPt51EmfZDkp5Kz && wrgwWYmEq4lCRZfeconmk(requireContext())) {
            Pair<Integer, Integer> wrgwWYmEq4lCRZfeconmk2 = wrgwWYmEq4lCRZfeconmk(requireContext(), 0, 255);
            this.TonBKBCWxqaI0L = wrgwWYmEq4lCRZfeconmk2.c().intValue();
            this.cE9NYo72CArkFY1lH = wrgwWYmEq4lCRZfeconmk2.d().intValue();
            this.u10bPt51EmfZDkp5Kz = true;
        }
    }

    private final ImageView LMDG4xnZyTFw6ZNDXezZzRr() {
        return (ImageView) this.uCXhRULJ5rtUp7.a(this, RaN8jIN3BmA8DiJxIihehquZND1Si[9]);
    }

    private final void OTvkXgr59DMxmtuh7uUE3i() {
        if (Build.VERSION.SDK_INT >= 23 && this.u10bPt51EmfZDkp5Kz && wrgwWYmEq4lCRZfeconmk(requireContext())) {
            wrgwWYmEq4lCRZfeconmk(requireContext(), this.TonBKBCWxqaI0L, this.cE9NYo72CArkFY1lH);
            this.u10bPt51EmfZDkp5Kz = false;
        }
    }

    private final TextView OhZt9CLoe3p4c() {
        return (TextView) this.TP8Es9tZkLy2tCN.a(this, RaN8jIN3BmA8DiJxIihehquZND1Si[4]);
    }

    private final ImageView T8dwhkWqcMeDMnYOfrNt7CixtP() {
        return (ImageView) this.dP9JRAvS2rY2YffRj.a(this, RaN8jIN3BmA8DiJxIihehquZND1Si[2]);
    }

    /* access modifiers changed from: private */
    public final ViewGroup TonBKBCWxqaI0L() {
        return (ViewGroup) this.B0fr7FxbJnISwe.a(this, RaN8jIN3BmA8DiJxIihehquZND1Si[1]);
    }

    private final void YFtP3jmvjev8OESWo53tBK0MM() {
        getViewModel().xkOuTTxIKTqenyqsleZkUVG();
        this.xkOuTTxIKTqenyqsleZkUVG.d();
    }

    private final void dessBcKEuW() {
        com.sumsub.sns.prooface.iJNefb8LtyDElPoR.wrgwWYmEq4lCRZfeconmk("SumSubProoface", "Init camera", (Throwable) null, 4, (Object) null);
        this.xkOuTTxIKTqenyqsleZkUVG.a(getViewLifecycleOwner(), B0fr7FxbJnISwe());
    }

    private final TextView h43VruWc9ZY2W3nfWq7eaa8AeYyL() {
        return (TextView) this.T8dwhkWqcMeDMnYOfrNt7CixtP.a(this, RaN8jIN3BmA8DiJxIihehquZND1Si[7]);
    }

    /* access modifiers changed from: private */
    public final void lCEbTNOrrhWGJR() {
        ImageView LMDG4xnZyTFw6ZNDXezZzRr2 = LMDG4xnZyTFw6ZNDXezZzRr();
        if (LMDG4xnZyTFw6ZNDXezZzRr2 != null) {
            LMDG4xnZyTFw6ZNDXezZzRr2.setVisibility(8);
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            getViewModel().wrgwWYmEq4lCRZfeconmk(arguments.getString("EXTRA_ACTION_ID"), arguments.getString("EXTRA_ACTION_TYPE"), "Built-in front camera");
        }
        this.YFtP3jmvjev8OESWo53tBK0MM = true;
    }

    private final void nbXHlVxxkCq89skWJdbsWf() {
        SNSLivenessFaceView BdkkcUeGYWMKu5xpmIL2 = BdkkcUeGYWMKu5xpmIL();
        if (BdkkcUeGYWMKu5xpmIL2 != null) {
            BdkkcUeGYWMKu5xpmIL2.setScanCompleteState();
        }
    }

    private final void u10bPt51EmfZDkp5Kz() {
        TextView h43VruWc9ZY2W3nfWq7eaa8AeYyL2 = h43VruWc9ZY2W3nfWq7eaa8AeYyL();
        if (h43VruWc9ZY2W3nfWq7eaa8AeYyL2 != null) {
            h43VruWc9ZY2W3nfWq7eaa8AeYyL2.setAlpha(0.0f);
            h43VruWc9ZY2W3nfWq7eaa8AeYyL2.animate().alpha(1.0f).start();
        }
        SNSLivenessFaceView BdkkcUeGYWMKu5xpmIL2 = BdkkcUeGYWMKu5xpmIL();
        if (BdkkcUeGYWMKu5xpmIL2 != null) {
            BdkkcUeGYWMKu5xpmIL2.setRecognizingState();
        }
        ViewGroup TonBKBCWxqaI0L2 = TonBKBCWxqaI0L();
        if (TonBKBCWxqaI0L2 != null) {
            TonBKBCWxqaI0L2.setVisibility(8);
        }
    }

    private final TextView uCXhRULJ5rtUp7() {
        return (TextView) this.Bvolmt2bjWuHe.a(this, RaN8jIN3BmA8DiJxIihehquZND1Si[8]);
    }

    private final TextView xkOuTTxIKTqenyqsleZkUVG() {
        return (TextView) this.ZVOwgrJnWYxfRxrtocAaPD.a(this, RaN8jIN3BmA8DiJxIihehquZND1Si[3]);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: cE9NYo72CArkFY1lH */
    public iJNefb8LtyDElPoR getViewModel() {
        return (iJNefb8LtyDElPoR) this.wrgwWYmEq4lCRZfeconmk.getValue();
    }

    /* access modifiers changed from: protected */
    public void finish(@NotNull o oVar, Object obj, Long l10) {
        if (obj instanceof t.b) {
            wrgwWYmEq4lCRZfeconmk((t.b) obj);
        } else if (obj instanceof t.c) {
            wrgwWYmEq4lCRZfeconmk(((t.c) obj).a());
        } else {
            super.finish(oVar, obj, l10);
        }
    }

    @NotNull
    public Map<String, Object> getAppearPayload() {
        return Bvolmt2bjWuHe();
    }

    @NotNull
    public Map<String, Object> getCancelPayload() {
        return Bvolmt2bjWuHe();
    }

    @NotNull
    public Map<String, Object> getClosePayload() {
        return Bvolmt2bjWuHe();
    }

    /* access modifiers changed from: protected */
    public int getLayoutId() {
        return R$layout.sns_fragment_liveness_3dface;
    }

    @NotNull
    public Map<String, Object> getOpenPayload() {
        return Bvolmt2bjWuHe();
    }

    /* access modifiers changed from: protected */
    public TextView getPoweredByText() {
        return (TextView) this.h43VruWc9ZY2W3nfWq7eaa8AeYyL.a(this, RaN8jIN3BmA8DiJxIihehquZND1Si[10]);
    }

    @NotNull
    public Screen getScreen() {
        return this.rhufr61DvVVf22Pd4Yxnl5Nae;
    }

    /* access modifiers changed from: protected */
    public void handleEvent(@NotNull SNSViewModel.SNSViewModelEvent sNSViewModelEvent) {
        com.sumsub.sns.prooface.iJNefb8LtyDElPoR.wrgwWYmEq4lCRZfeconmk("SumSubProoface", "handleEvent: " + sNSViewModelEvent, (Throwable) null, 4, (Object) null);
        if (sNSViewModelEvent instanceof SNSViewModel.ShowPermissionDialog) {
            wrgwWYmEq4lCRZfeconmk((SNSViewModel.ShowPermissionDialog) sNSViewModelEvent);
        } else if (sNSViewModelEvent instanceof iJNefb8LtyDElPoR.o115Hh1pExJ4Ivs6kf) {
            com.sumsub.sns.prooface.iJNefb8LtyDElPoR.wrgwWYmEq4lCRZfeconmk("SumSubProoface", "HandleErrorEvent: " + ((iJNefb8LtyDElPoR.o115Hh1pExJ4Ivs6kf) sNSViewModelEvent).wrgwWYmEq4lCRZfeconmk(), (Throwable) null, 4, (Object) null);
            updateShowProgress(true);
            dessBcKEuW();
        } else if (sNSViewModelEvent instanceof SNSViewModel.ErrorEvent) {
            YFtP3jmvjev8OESWo53tBK0MM();
            SNSViewModel.ErrorEvent errorEvent = (SNSViewModel.ErrorEvent) sNSViewModelEvent;
            getBaseActivity().onError(errorEvent.getError(), errorEvent.getButtonText());
        } else {
            super.handleEvent(sNSViewModelEvent);
        }
    }

    public void onAccuracyChanged(Sensor sensor, int i10) {
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.xkOuTTxIKTqenyqsleZkUVG.d();
    }

    public boolean onFinishCalled(@NotNull o oVar) {
        if (!(oVar instanceof o.c)) {
            return super.onFinishCalled(oVar);
        }
        View ZVOwgrJnWYxfRxrtocAaPD2 = ZVOwgrJnWYxfRxrtocAaPD();
        if (ZVOwgrJnWYxfRxrtocAaPD2 != null) {
            ZVOwgrJnWYxfRxrtocAaPD2.setVisibility(4);
        }
        getViewModel().LMDG4xnZyTFw6ZNDXezZzRr();
        return false;
    }

    public void onPause() {
        super.onPause();
        SensorManager sensorManager = this.nbXHlVxxkCq89skWJdbsWf;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
        OTvkXgr59DMxmtuh7uUE3i();
    }

    public void onResume() {
        super.onResume();
        SensorManager sensorManager = this.nbXHlVxxkCq89skWJdbsWf;
        if (sensorManager != null) {
            sensorManager.registerListener(this, this.lCEbTNOrrhWGJR, 3);
        }
    }

    public void onSensorChanged(@NotNull SensorEvent sensorEvent) {
        this.dessBcKEuW = sensorEvent.values[0];
        CXxbnd494eEUbmDD4iFPSgpTZKQM9();
    }

    public void onStart() {
        super.onStart();
        if (isPrepared()) {
            rhufr61DvVVf22Pd4Yxnl5Nae();
        }
    }

    public void onStop() {
        c cVar = this.OTvkXgr59DMxmtuh7uUE3i;
        if (cVar != null) {
            cVar.dismiss();
        }
        this.OTvkXgr59DMxmtuh7uUE3i = null;
        c cVar2 = this.CXxbnd494eEUbmDD4iFPSgpTZKQM9;
        if (cVar2 != null) {
            cVar2.dismiss();
        }
        this.CXxbnd494eEUbmDD4iFPSgpTZKQM9 = null;
        getViewModel().xkOuTTxIKTqenyqsleZkUVG();
        super.onStop();
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.JsMfxNzMbK = registerForActivityResult(new b0.f(), new ki.b(this));
    }

    /* access modifiers changed from: protected */
    public void onViewReady(Bundle bundle) {
        Sensor sensor;
        int i10;
        super.onViewReady(bundle);
        SNSLivenessFaceView BdkkcUeGYWMKu5xpmIL2 = BdkkcUeGYWMKu5xpmIL();
        if (BdkkcUeGYWMKu5xpmIL2 != null) {
            BdkkcUeGYWMKu5xpmIL2.setVisibility(4);
        }
        SensorManager sensorManager = (SensorManager) requireContext().getSystemService("sensor");
        this.nbXHlVxxkCq89skWJdbsWf = sensorManager;
        if (sensorManager != null) {
            sensor = sensorManager.getDefaultSensor(5);
        } else {
            sensor = null;
        }
        this.lCEbTNOrrhWGJR = sensor;
        x.b(getViewModel().TP8Es9tZkLy2tCN(), (androidx.lifecycle.v) this, new mLLj39FEMvHLx2pTR8Xx(this, (d<? super mLLj39FEMvHLx2pTR8Xx>) null));
        getViewModel().dP9JRAvS2rY2YffRj().observe(getViewLifecycleOwner(), new ki.c(this));
        SNSLivenessFaceView BdkkcUeGYWMKu5xpmIL3 = BdkkcUeGYWMKu5xpmIL();
        if (BdkkcUeGYWMKu5xpmIL3 != null) {
            BdkkcUeGYWMKu5xpmIL3.setStateListener(new QoFVcIjl0Mw4HXgC(this));
        }
        TextView uCXhRULJ5rtUp72 = uCXhRULJ5rtUp7();
        if (uCXhRULJ5rtUp72 != null) {
            if (this.spVdugWhcQmo4xRUjhJTafSo0) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            uCXhRULJ5rtUp72.setVisibility(i10);
        }
        rhufr61DvVVf22Pd4Yxnl5Nae();
    }

    private final PreviewView B0fr7FxbJnISwe() {
        return (PreviewView) this.OhZt9CLoe3p4c.a(this, RaN8jIN3BmA8DiJxIihehquZND1Si[11]);
    }

    private final Button JZGsHunypk7G5c2xy2nb0z() {
        return (Button) this.BdkkcUeGYWMKu5xpmIL.a(this, RaN8jIN3BmA8DiJxIihehquZND1Si[5]);
    }

    private final Document TP8Es9tZkLy2tCN() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return (Document) arguments.getParcelable("EXTRA_DOCUMENT");
        }
        return null;
    }

    private final View ZVOwgrJnWYxfRxrtocAaPD() {
        return this.JZGsHunypk7G5c2xy2nb0z.a(this, RaN8jIN3BmA8DiJxIihehquZND1Si[0]);
    }

    /* access modifiers changed from: private */
    public final RectF dP9JRAvS2rY2YffRj() {
        Rect faceCapturingRect = BdkkcUeGYWMKu5xpmIL().getFaceCapturingRect();
        int[] iArr = new int[2];
        B0fr7FxbJnISwe().getLocationInWindow(iArr);
        int[] iArr2 = new int[2];
        BdkkcUeGYWMKu5xpmIL().getLocationInWindow(iArr2);
        return new RectF(((float) ((iArr2[0] - iArr[0]) + faceCapturingRect.left)) / ((float) B0fr7FxbJnISwe().getWidth()), ((float) ((iArr2[1] - iArr[1]) + faceCapturingRect.top)) / ((float) B0fr7FxbJnISwe().getHeight()), ((float) ((iArr2[0] - iArr[0]) + faceCapturingRect.right)) / ((float) B0fr7FxbJnISwe().getWidth()), ((float) ((iArr2[1] - iArr[1]) + faceCapturingRect.bottom)) / ((float) B0fr7FxbJnISwe().getHeight()));
    }

    private final void rhufr61DvVVf22Pd4Yxnl5Nae() {
        String[] strArr = xJvF9HcfpQYED9x;
        int length = strArr.length;
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                z10 = true;
                break;
            }
            if (!i.a(requireContext(), strArr[i10])) {
                break;
            }
            i10++;
        }
        com.sumsub.sns.prooface.iJNefb8LtyDElPoR.wrgwWYmEq4lCRZfeconmk("SumSubProoface", "checkPermissions: granted=" + z10, (Throwable) null, 4, (Object) null);
        if (!z10) {
            androidx.activity.result.c<String[]> cVar = this.JsMfxNzMbK;
            if (cVar != null) {
                cVar.a(xJvF9HcfpQYED9x);
                return;
            }
            return;
        }
        dessBcKEuW();
    }

    /* access modifiers changed from: private */
    public static final void JZGsHunypk7G5c2xy2nb0z(SNSLiveness3dFaceFragment sNSLiveness3dFaceFragment, DialogInterface dialogInterface, int i10) {
        sNSLiveness3dFaceFragment.CXxbnd494eEUbmDD4iFPSgpTZKQM9 = null;
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void wrgwWYmEq4lCRZfeconmk(SNSLiveness3dFaceFragment sNSLiveness3dFaceFragment, Map map) {
        sNSLiveness3dFaceFragment.wrgwWYmEq4lCRZfeconmk((Map<String, Boolean>) map);
    }

    /* access modifiers changed from: private */
    public static final void wrgwWYmEq4lCRZfeconmk(SNSLiveness3dFaceFragment sNSLiveness3dFaceFragment, iJNefb8LtyDElPoR.GFWaOu9Re1afic gFWaOu9Re1afic) {
        ImageView LMDG4xnZyTFw6ZNDXezZzRr2;
        View view = null;
        com.sumsub.sns.prooface.iJNefb8LtyDElPoR.wrgwWYmEq4lCRZfeconmk("SumSubProoface", "livenessResult: " + gFWaOu9Re1afic, (Throwable) null, 4, (Object) null);
        if (gFWaOu9Re1afic instanceof iJNefb8LtyDElPoR.GFWaOu9Re1afic.o115Hh1pExJ4Ivs6kf) {
            return;
        }
        if (gFWaOu9Re1afic instanceof iJNefb8LtyDElPoR.GFWaOu9Re1afic.kMlI2NSD6J3WeVPZ) {
            sNSLiveness3dFaceFragment.wrgwWYmEq4lCRZfeconmk((iJNefb8LtyDElPoR.GFWaOu9Re1afic.kMlI2NSD6J3WeVPZ) gFWaOu9Re1afic);
        } else if (gFWaOu9Re1afic instanceof iJNefb8LtyDElPoR.GFWaOu9Re1afic.C0638GFWaOu9Re1afic) {
            View view2 = sNSLiveness3dFaceFragment.getView();
            if (view2 != null) {
                view = view2.findViewById(R$id.sns_camera);
            }
            if (view != null) {
                view.setVisibility(0);
            }
            TextView h43VruWc9ZY2W3nfWq7eaa8AeYyL2 = sNSLiveness3dFaceFragment.h43VruWc9ZY2W3nfWq7eaa8AeYyL();
            if (h43VruWc9ZY2W3nfWq7eaa8AeYyL2 != null) {
                h43VruWc9ZY2W3nfWq7eaa8AeYyL2.setText(((iJNefb8LtyDElPoR.GFWaOu9Re1afic.C0638GFWaOu9Re1afic) gFWaOu9Re1afic).rhufr61DvVVf22Pd4Yxnl5Nae());
            }
            SNSLivenessFaceView BdkkcUeGYWMKu5xpmIL2 = sNSLiveness3dFaceFragment.BdkkcUeGYWMKu5xpmIL();
            if (BdkkcUeGYWMKu5xpmIL2 != null) {
                BdkkcUeGYWMKu5xpmIL2.setRecognizingState();
            }
            ImageView LMDG4xnZyTFw6ZNDXezZzRr3 = sNSLiveness3dFaceFragment.LMDG4xnZyTFw6ZNDXezZzRr();
            if (LMDG4xnZyTFw6ZNDXezZzRr3 != null) {
                LMDG4xnZyTFw6ZNDXezZzRr3.setVisibility(8);
            }
            if (((iJNefb8LtyDElPoR.GFWaOu9Re1afic.C0638GFWaOu9Re1afic) gFWaOu9Re1afic).wrgwWYmEq4lCRZfeconmk()) {
                b c10 = sNSLiveness3dFaceFragment.xkOuTTxIKTqenyqsleZkUVG.c();
                sNSLiveness3dFaceFragment.getViewModel().wrgwWYmEq4lCRZfeconmk(c10.d(), c10.f(), c10.e());
            }
        } else if (gFWaOu9Re1afic instanceof iJNefb8LtyDElPoR.GFWaOu9Re1afic.qc33DT97QYR3Gh) {
            TextView h43VruWc9ZY2W3nfWq7eaa8AeYyL3 = sNSLiveness3dFaceFragment.h43VruWc9ZY2W3nfWq7eaa8AeYyL();
            if (h43VruWc9ZY2W3nfWq7eaa8AeYyL3 != null) {
                h43VruWc9ZY2W3nfWq7eaa8AeYyL3.setText(((iJNefb8LtyDElPoR.GFWaOu9Re1afic.qc33DT97QYR3Gh) gFWaOu9Re1afic).wrgwWYmEq4lCRZfeconmk());
            }
        } else if (gFWaOu9Re1afic instanceof iJNefb8LtyDElPoR.GFWaOu9Re1afic.mLLj39FEMvHLx2pTR8Xx) {
            r rVar = new r();
            boolean z10 = true;
            androidx.transition.d dVar = new androidx.transition.d(1);
            rVar.h(dVar);
            androidx.transition.d dVar2 = new androidx.transition.d(2);
            dVar2.setStartDelay(dVar.getDuration());
            rVar.h(dVar2);
            p.b((ViewGroup) sNSLiveness3dFaceFragment.requireView().findViewById(R$id.sns_overlay), rVar);
            TextView h43VruWc9ZY2W3nfWq7eaa8AeYyL4 = sNSLiveness3dFaceFragment.h43VruWc9ZY2W3nfWq7eaa8AeYyL();
            if (h43VruWc9ZY2W3nfWq7eaa8AeYyL4 != null) {
                h43VruWc9ZY2W3nfWq7eaa8AeYyL4.setText(((iJNefb8LtyDElPoR.GFWaOu9Re1afic.mLLj39FEMvHLx2pTR8Xx) gFWaOu9Re1afic).rhufr61DvVVf22Pd4Yxnl5Nae());
            }
            sNSLiveness3dFaceFragment.Bt9WIKMAmtAYeRKSpIs();
            SNSLivenessFaceView BdkkcUeGYWMKu5xpmIL3 = sNSLiveness3dFaceFragment.BdkkcUeGYWMKu5xpmIL();
            if (BdkkcUeGYWMKu5xpmIL3 != null) {
                BdkkcUeGYWMKu5xpmIL3.setFaceAnalyzingState();
            }
            ImageView LMDG4xnZyTFw6ZNDXezZzRr4 = sNSLiveness3dFaceFragment.LMDG4xnZyTFw6ZNDXezZzRr();
            if (LMDG4xnZyTFw6ZNDXezZzRr4 == null || LMDG4xnZyTFw6ZNDXezZzRr4.getVisibility() != 0) {
                z10 = false;
            }
            if (!z10 && (LMDG4xnZyTFw6ZNDXezZzRr2 = sNSLiveness3dFaceFragment.LMDG4xnZyTFw6ZNDXezZzRr()) != null) {
                LMDG4xnZyTFw6ZNDXezZzRr2.setImageBitmap(((iJNefb8LtyDElPoR.GFWaOu9Re1afic.mLLj39FEMvHLx2pTR8Xx) gFWaOu9Re1afic).wrgwWYmEq4lCRZfeconmk());
                LMDG4xnZyTFw6ZNDXezZzRr2.setVisibility(0);
                LMDG4xnZyTFw6ZNDXezZzRr2.setAlpha(0.0f);
                LMDG4xnZyTFw6ZNDXezZzRr2.animate().alpha(1.0f).setDuration((long) LMDG4xnZyTFw6ZNDXezZzRr2.getResources().getInteger(17694720)).start();
            }
        } else if (gFWaOu9Re1afic instanceof iJNefb8LtyDElPoR.GFWaOu9Re1afic.C0639iJNefb8LtyDElPoR) {
            String a10 = com.sumsub.log.c.a(sNSLiveness3dFaceFragment);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Calibrate, set exposure = ");
            iJNefb8LtyDElPoR.GFWaOu9Re1afic.C0639iJNefb8LtyDElPoR ijnefb8ltydelpor = (iJNefb8LtyDElPoR.GFWaOu9Re1afic.C0639iJNefb8LtyDElPoR) gFWaOu9Re1afic;
            sb2.append(ijnefb8ltydelpor.wrgwWYmEq4lCRZfeconmk());
            com.sumsub.sns.prooface.iJNefb8LtyDElPoR.wrgwWYmEq4lCRZfeconmk(a10, sb2.toString(), (Throwable) null, 4, (Object) null);
            sNSLiveness3dFaceFragment.xkOuTTxIKTqenyqsleZkUVG.a(ijnefb8ltydelpor.wrgwWYmEq4lCRZfeconmk());
        } else if (gFWaOu9Re1afic instanceof iJNefb8LtyDElPoR.GFWaOu9Re1afic.QoFVcIjl0Mw4HXgC) {
            String a11 = com.sumsub.log.c.a(sNSLiveness3dFaceFragment);
            StringBuilder sb3 = new StringBuilder();
            sb3.append("Calibrate, set exposure = ");
            iJNefb8LtyDElPoR.GFWaOu9Re1afic.QoFVcIjl0Mw4HXgC qoFVcIjl0Mw4HXgC = (iJNefb8LtyDElPoR.GFWaOu9Re1afic.QoFVcIjl0Mw4HXgC) gFWaOu9Re1afic;
            sb3.append(qoFVcIjl0Mw4HXgC.wrgwWYmEq4lCRZfeconmk());
            com.sumsub.sns.prooface.iJNefb8LtyDElPoR.wrgwWYmEq4lCRZfeconmk(a11, sb3.toString(), (Throwable) null, 4, (Object) null);
            sNSLiveness3dFaceFragment.xkOuTTxIKTqenyqsleZkUVG.a(qoFVcIjl0Mw4HXgC.wrgwWYmEq4lCRZfeconmk());
            sNSLiveness3dFaceFragment.getViewModel().OhZt9CLoe3p4c();
        }
    }

    /* access modifiers changed from: private */
    public static final void rhufr61DvVVf22Pd4Yxnl5Nae(SNSLiveness3dFaceFragment sNSLiveness3dFaceFragment, DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        sNSLiveness3dFaceFragment.CXxbnd494eEUbmDD4iFPSgpTZKQM9 = null;
        sNSLiveness3dFaceFragment.getViewModel().Bvolmt2bjWuHe();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x004d, code lost:
        if ((r0.getVisibility() == 0) == true) goto L_0x0051;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void wrgwWYmEq4lCRZfeconmk(com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR.kMlI2NSD6J3WeVPZ r6) {
        /*
            r5 = this;
            com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR$kMlI2NSD6J3WeVPZ r0 = r5.uCNlOXULPjoCJKt4Ycf
            r1 = 1
            if (r0 == 0) goto L_0x001b
            java.lang.Class r2 = r6.getClass()
            kotlin.reflect.d r2 = kotlin.jvm.internal.n0.b(r2)
            java.lang.Class r0 = r0.getClass()
            kotlin.reflect.d r0 = kotlin.jvm.internal.n0.b(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.a(r2, r0)
            r0 = r0 ^ r1
            goto L_0x001c
        L_0x001b:
            r0 = 1
        L_0x001c:
            r2 = 0
            if (r0 == 0) goto L_0x0021
            r0 = r6
            goto L_0x0022
        L_0x0021:
            r0 = r2
        L_0x0022:
            if (r0 == 0) goto L_0x003b
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "face detector status: "
            r3.append(r4)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r3 = 4
            java.lang.String r4 = "SumSubProoface"
            com.sumsub.sns.prooface.iJNefb8LtyDElPoR.wrgwWYmEq4lCRZfeconmk(r4, r0, r2, r3, r2)
        L_0x003b:
            r5.uCNlOXULPjoCJKt4Ycf = r6
            android.view.ViewGroup r0 = r5.TonBKBCWxqaI0L()
            r3 = 0
            if (r0 == 0) goto L_0x0050
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L_0x004c
            r0 = 1
            goto L_0x004d
        L_0x004c:
            r0 = 0
        L_0x004d:
            if (r0 != r1) goto L_0x0050
            goto L_0x0051
        L_0x0050:
            r1 = 0
        L_0x0051:
            if (r1 == 0) goto L_0x005e
            com.sumsub.sns.core.widget.SNSLivenessFaceView r6 = r5.BdkkcUeGYWMKu5xpmIL()
            if (r6 == 0) goto L_0x00f5
            r6.setScanCompleteState()
            goto L_0x00f5
        L_0x005e:
            boolean r0 = r5.YFtP3jmvjev8OESWo53tBK0MM
            if (r0 == 0) goto L_0x00f5
            android.widget.TextView r0 = r5.h43VruWc9ZY2W3nfWq7eaa8AeYyL()
            if (r0 != 0) goto L_0x0069
            goto L_0x0070
        L_0x0069:
            java.lang.CharSequence r1 = r6.wrgwWYmEq4lCRZfeconmk()
            r0.setText(r1)
        L_0x0070:
            boolean r0 = r6 instanceof com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR.kMlI2NSD6J3WeVPZ.mLLj39FEMvHLx2pTR8Xx
            if (r0 == 0) goto L_0x008e
            com.sumsub.sns.core.widget.SNSLivenessFaceView r6 = r5.BdkkcUeGYWMKu5xpmIL()
            if (r6 == 0) goto L_0x007d
            r6.setRecognizingState()
        L_0x007d:
            boolean r6 = r5.spVdugWhcQmo4xRUjhJTafSo0
            if (r6 == 0) goto L_0x00f5
            com.sumsub.sns.core.widget.SNSLivenessFaceView r6 = r5.BdkkcUeGYWMKu5xpmIL()
            if (r6 != 0) goto L_0x0089
            goto L_0x00f5
        L_0x0089:
            r6.setFaceRectangle(r2)
            goto L_0x00f5
        L_0x008e:
            boolean r0 = r6 instanceof com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR.kMlI2NSD6J3WeVPZ.QoFVcIjl0Mw4HXgC
            if (r0 == 0) goto L_0x00b4
            com.sumsub.sns.core.widget.SNSLivenessFaceView r0 = r5.BdkkcUeGYWMKu5xpmIL()
            if (r0 == 0) goto L_0x009b
            r0.setRecognizingState()
        L_0x009b:
            boolean r0 = r5.spVdugWhcQmo4xRUjhJTafSo0
            if (r0 == 0) goto L_0x00f5
            com.sumsub.sns.core.widget.SNSLivenessFaceView r0 = r5.BdkkcUeGYWMKu5xpmIL()
            if (r0 != 0) goto L_0x00a6
            goto L_0x00f5
        L_0x00a6:
            com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR$kMlI2NSD6J3WeVPZ$QoFVcIjl0Mw4HXgC r6 = (com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR.kMlI2NSD6J3WeVPZ.QoFVcIjl0Mw4HXgC) r6
            android.graphics.RectF r6 = r6.rhufr61DvVVf22Pd4Yxnl5Nae()
            android.graphics.RectF r6 = r5.wrgwWYmEq4lCRZfeconmk((android.graphics.RectF) r6)
            r0.setFaceRectangle(r6)
            goto L_0x00f5
        L_0x00b4:
            boolean r0 = r6 instanceof com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR.kMlI2NSD6J3WeVPZ.qc33DT97QYR3Gh
            if (r0 == 0) goto L_0x00d0
            com.sumsub.sns.core.widget.SNSLivenessFaceView r6 = r5.BdkkcUeGYWMKu5xpmIL()
            if (r6 == 0) goto L_0x00c1
            r6.setRecognizingState()
        L_0x00c1:
            boolean r6 = r5.spVdugWhcQmo4xRUjhJTafSo0
            if (r6 == 0) goto L_0x00f5
            com.sumsub.sns.core.widget.SNSLivenessFaceView r6 = r5.BdkkcUeGYWMKu5xpmIL()
            if (r6 != 0) goto L_0x00cc
            goto L_0x00f5
        L_0x00cc:
            r6.setFaceRectangle(r2)
            goto L_0x00f5
        L_0x00d0:
            boolean r0 = r6 instanceof com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR.kMlI2NSD6J3WeVPZ.C0647iJNefb8LtyDElPoR
            if (r0 == 0) goto L_0x00f5
            com.sumsub.sns.core.widget.SNSLivenessFaceView r0 = r5.BdkkcUeGYWMKu5xpmIL()
            if (r0 == 0) goto L_0x00dd
            r0.setFaceDetectedState()
        L_0x00dd:
            boolean r0 = r5.spVdugWhcQmo4xRUjhJTafSo0
            if (r0 == 0) goto L_0x00f5
            com.sumsub.sns.core.widget.SNSLivenessFaceView r0 = r5.BdkkcUeGYWMKu5xpmIL()
            if (r0 != 0) goto L_0x00e8
            goto L_0x00f5
        L_0x00e8:
            com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR$kMlI2NSD6J3WeVPZ$iJNefb8LtyDElPoR r6 = (com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR.kMlI2NSD6J3WeVPZ.C0647iJNefb8LtyDElPoR) r6
            android.graphics.RectF r6 = r6.rhufr61DvVVf22Pd4Yxnl5Nae()
            android.graphics.RectF r6 = r5.wrgwWYmEq4lCRZfeconmk((android.graphics.RectF) r6)
            r0.setFaceRectangle(r6)
        L_0x00f5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.prooface.presentation.SNSLiveness3dFaceFragment.wrgwWYmEq4lCRZfeconmk(com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR$kMlI2NSD6J3WeVPZ):void");
    }

    /* access modifiers changed from: protected */
    /* renamed from: wrgwWYmEq4lCRZfeconmk */
    public void handleState(@NotNull iJNefb8LtyDElPoR.JcJpBMa05gma4DwTY66mt5XdgOzL jcJpBMa05gma4DwTY66mt5XdgOzL, Bundle bundle) {
        com.sumsub.sns.prooface.iJNefb8LtyDElPoR.wrgwWYmEq4lCRZfeconmk("SumSubProoface", "handleState: " + jcJpBMa05gma4DwTY66mt5XdgOzL, (Throwable) null, 4, (Object) null);
        if (Build.VERSION.SDK_INT >= 23 && !wrgwWYmEq4lCRZfeconmk(requireContext()) && this.hwo7dgnKO0YV && !getViewModel().JZGsHunypk7G5c2xy2nb0z()) {
            wrgwWYmEq4lCRZfeconmk(jcJpBMa05gma4DwTY66mt5XdgOzL.wrgwWYmEq4lCRZfeconmk());
        }
    }

    private final void wrgwWYmEq4lCRZfeconmk(t.b bVar) {
        SNSLivenessReason c10 = bVar.c();
        if (c10 instanceof SNSLivenessReason.NetworkError) {
            YFtP3jmvjev8OESWo53tBK0MM();
            Exception exception = ((SNSLivenessReason.NetworkError) c10).getException();
            if (exception != null) {
                getViewModel().rhufr61DvVVf22Pd4Yxnl5Nae(exception);
                return;
            }
            return;
        }
        BaseFragment.finish$default(this, new o.d(new SNSCompletionResult.SuccessTermination(c10)), (Object) null, (Long) null, 6, (Object) null);
    }

    private final void wrgwWYmEq4lCRZfeconmk(SNSLivenessReason sNSLivenessReason) {
        h0 appListener;
        if (sNSLivenessReason instanceof SNSLivenessReason.VeritifcationSuccessfully) {
            Document TP8Es9tZkLy2tCN2 = TP8Es9tZkLy2tCN();
            if (TP8Es9tZkLy2tCN2 != null && (appListener = getAppListener()) != null) {
                appListener.a(TP8Es9tZkLy2tCN2);
            }
        } else if (sNSLivenessReason instanceof SNSLivenessReason.CompletedUnsuccessfullyAllowContinue) {
            BaseFragment.finish$default(this, new o.b(false, 1, (DefaultConstructorMarker) null), (Object) null, (Long) null, 6, (Object) null);
        } else if (sNSLivenessReason instanceof SNSLivenessReason.UserCancelled) {
            BaseFragment.finish$default(this, o.a.f33519a, (Object) null, (Long) null, 6, (Object) null);
        } else if (sNSLivenessReason instanceof SNSLivenessReason.NetworkError) {
            YFtP3jmvjev8OESWo53tBK0MM();
            iJNefb8LtyDElPoR cE9NYo72CArkFY1lH2 = getViewModel();
            Throwable exception = ((SNSLivenessReason.NetworkError) sNSLivenessReason).getException();
            if (exception == null) {
                exception = new IOException();
            }
            SNSViewModel.throwError$default(cE9NYo72CArkFY1lH2, exception, (Object) null, 2, (Object) null);
        } else if (sNSLivenessReason instanceof SNSLivenessReason.InitializationError) {
            YFtP3jmvjev8OESWo53tBK0MM();
            SNSViewModel.throwError$default(getViewModel(), ((SNSLivenessReason.InitializationError) sNSLivenessReason).getException(), (Object) null, 2, (Object) null);
        } else {
            BaseFragment.finish$default(this, o.a.f33519a, (Object) null, (Long) null, 6, (Object) null);
        }
    }

    private final RectF wrgwWYmEq4lCRZfeconmk(RectF rectF) {
        int[] iArr = new int[2];
        PreviewView B0fr7FxbJnISwe2 = B0fr7FxbJnISwe();
        if (B0fr7FxbJnISwe2 != null) {
            B0fr7FxbJnISwe2.getLocationInWindow(iArr);
        }
        int[] iArr2 = new int[2];
        SNSLivenessFaceView BdkkcUeGYWMKu5xpmIL2 = BdkkcUeGYWMKu5xpmIL();
        if (BdkkcUeGYWMKu5xpmIL2 != null) {
            BdkkcUeGYWMKu5xpmIL2.getLocationInWindow(iArr2);
        }
        return new RectF(((rectF.left * ((float) B0fr7FxbJnISwe().getWidth())) - ((float) iArr2[0])) + ((float) iArr[0]), ((rectF.top * ((float) B0fr7FxbJnISwe().getHeight())) - ((float) iArr2[1])) + ((float) iArr[1]), ((rectF.right * ((float) B0fr7FxbJnISwe().getWidth())) - ((float) iArr2[0])) + ((float) iArr[0]), ((rectF.bottom * ((float) B0fr7FxbJnISwe().getHeight())) - ((float) iArr2[1])) + ((float) iArr[1]));
    }

    private final void wrgwWYmEq4lCRZfeconmk(iJNefb8LtyDElPoR.GFWaOu9Re1afic.kMlI2NSD6J3WeVPZ kmli2nsd6j3wevpz) {
        jhxTtnFdZscKhHSo4 rhufr61DvVVf22Pd4Yxnl5Nae2 = kmli2nsd6j3wevpz.rhufr61DvVVf22Pd4Yxnl5Nae();
        Pair<Drawable, SNSStepState> wrgwWYmEq4lCRZfeconmk2 = wrgwWYmEq4lCRZfeconmk(rhufr61DvVVf22Pd4Yxnl5Nae2);
        Drawable a10 = wrgwWYmEq4lCRZfeconmk2.a();
        SNSStepState b10 = wrgwWYmEq4lCRZfeconmk2.b();
        ImageView T8dwhkWqcMeDMnYOfrNt7CixtP2 = T8dwhkWqcMeDMnYOfrNt7CixtP();
        if (T8dwhkWqcMeDMnYOfrNt7CixtP2 != null) {
            SNSStepStateKt.setSnsStepState(T8dwhkWqcMeDMnYOfrNt7CixtP2, b10);
        }
        ImageView T8dwhkWqcMeDMnYOfrNt7CixtP3 = T8dwhkWqcMeDMnYOfrNt7CixtP();
        if (T8dwhkWqcMeDMnYOfrNt7CixtP3 != null) {
            T8dwhkWqcMeDMnYOfrNt7CixtP3.setImageDrawable(a10);
        }
        TextView xkOuTTxIKTqenyqsleZkUVG2 = xkOuTTxIKTqenyqsleZkUVG();
        if (xkOuTTxIKTqenyqsleZkUVG2 != null) {
            xkOuTTxIKTqenyqsleZkUVG2.setText(kmli2nsd6j3wevpz.B0fr7FxbJnISwe());
        }
        TextView OhZt9CLoe3p4c2 = OhZt9CLoe3p4c();
        if (OhZt9CLoe3p4c2 != null) {
            OhZt9CLoe3p4c2.setText(kmli2nsd6j3wevpz.JZGsHunypk7G5c2xy2nb0z());
        }
        if (!Intrinsics.a(rhufr61DvVVf22Pd4Yxnl5Nae2 != null ? rhufr61DvVVf22Pd4Yxnl5Nae2.rhufr61DvVVf22Pd4Yxnl5Nae() : null, AnswerType.Green.getValue())) {
            if (!(rhufr61DvVVf22Pd4Yxnl5Nae2 != null ? Intrinsics.a(rhufr61DvVVf22Pd4Yxnl5Nae2.wrgwWYmEq4lCRZfeconmk(), Boolean.TRUE) : false)) {
                Button JZGsHunypk7G5c2xy2nb0z2 = JZGsHunypk7G5c2xy2nb0z();
                if (JZGsHunypk7G5c2xy2nb0z2 != null) {
                    JZGsHunypk7G5c2xy2nb0z2.setVisibility(0);
                }
                Button JZGsHunypk7G5c2xy2nb0z3 = JZGsHunypk7G5c2xy2nb0z();
                if (JZGsHunypk7G5c2xy2nb0z3 != null) {
                    JZGsHunypk7G5c2xy2nb0z3.setText(kmli2nsd6j3wevpz.wrgwWYmEq4lCRZfeconmk());
                }
                Button JZGsHunypk7G5c2xy2nb0z4 = JZGsHunypk7G5c2xy2nb0z();
                if (JZGsHunypk7G5c2xy2nb0z4 != null) {
                    JZGsHunypk7G5c2xy2nb0z4.setOnClickListener(new ki.d(this));
                }
                nbXHlVxxkCq89skWJdbsWf();
            }
        }
        Button JZGsHunypk7G5c2xy2nb0z5 = JZGsHunypk7G5c2xy2nb0z();
        if (JZGsHunypk7G5c2xy2nb0z5 != null) {
            JZGsHunypk7G5c2xy2nb0z5.setVisibility(8);
        }
        y1 unused = k.d(androidx.lifecycle.w.a(getViewLifecycleOwner()), (CoroutineContext) null, (o0) null, new o115Hh1pExJ4Ivs6kf(this, rhufr61DvVVf22Pd4Yxnl5Nae2, (d<? super o115Hh1pExJ4Ivs6kf>) null), 3, (Object) null);
        nbXHlVxxkCq89skWJdbsWf();
    }

    /* access modifiers changed from: private */
    public static final void wrgwWYmEq4lCRZfeconmk(SNSLiveness3dFaceFragment sNSLiveness3dFaceFragment, View view) {
        com.sumsub.sns.core.analytics.c.a(sNSLiveness3dFaceFragment.getAnalyticsDelegate(), Screen.LivenessScreen, Control.RetryButton, (Map) null, 4, (Object) null);
        sNSLiveness3dFaceFragment.u10bPt51EmfZDkp5Kz();
        sNSLiveness3dFaceFragment.lCEbTNOrrhWGJR();
        sNSLiveness3dFaceFragment.CXxbnd494eEUbmDD4iFPSgpTZKQM9();
    }

    private final Pair<Drawable, SNSStepState> wrgwWYmEq4lCRZfeconmk(jhxTtnFdZscKhHSo4 jhxttnfdzsckhhso4) {
        String rhufr61DvVVf22Pd4Yxnl5Nae2 = jhxttnfdzsckhhso4 != null ? jhxttnfdzsckhhso4.rhufr61DvVVf22Pd4Yxnl5Nae() : null;
        AnswerType answerType = AnswerType.Green;
        if (Intrinsics.a(rhufr61DvVVf22Pd4Yxnl5Nae2, answerType.getValue())) {
            return new Pair<>(b0.f33428a.getIconHandler().onResolveIcon(requireContext(), SNSIconHandler.SNSResultIcons.SUCCESS.getImageName()), SNSStepState.APPROVED);
        }
        if (!(jhxttnfdzsckhhso4 != null ? Intrinsics.a(jhxttnfdzsckhhso4.wrgwWYmEq4lCRZfeconmk(), Boolean.TRUE) : false) || Intrinsics.a(jhxttnfdzsckhhso4.rhufr61DvVVf22Pd4Yxnl5Nae(), answerType.getValue())) {
            return new Pair<>(b0.f33428a.getIconHandler().onResolveIcon(requireContext(), SNSIconHandler.SNSResultIcons.FAILURE.getImageName()), SNSStepState.REJECTED);
        }
        return new Pair<>(b0.f33428a.getIconHandler().onResolveIcon(requireContext(), SNSIconHandler.SNSResultIcons.SUBMITTED.getImageName()), SNSStepState.PENDING);
    }

    /* access modifiers changed from: private */
    public final void wrgwWYmEq4lCRZfeconmk() {
        ViewGroup TonBKBCWxqaI0L2 = TonBKBCWxqaI0L();
        if (!(TonBKBCWxqaI0L2 != null && TonBKBCWxqaI0L2.getVisibility() == 0)) {
            ViewGroup TonBKBCWxqaI0L3 = TonBKBCWxqaI0L();
            if (TonBKBCWxqaI0L3 != null) {
                TonBKBCWxqaI0L3.setVisibility(0);
            }
            ImageView T8dwhkWqcMeDMnYOfrNt7CixtP2 = T8dwhkWqcMeDMnYOfrNt7CixtP();
            if (T8dwhkWqcMeDMnYOfrNt7CixtP2 != null) {
                T8dwhkWqcMeDMnYOfrNt7CixtP2.setScaleX(0.0f);
            }
            androidx.dynamicanimation.animation.d dVar = new androidx.dynamicanimation.animation.d(T8dwhkWqcMeDMnYOfrNt7CixtP(), androidx.dynamicanimation.animation.b.f5281p, 1.0f);
            dVar.t().f(200.0f);
            dVar.t().d(0.75f);
            dVar.o();
            ImageView T8dwhkWqcMeDMnYOfrNt7CixtP3 = T8dwhkWqcMeDMnYOfrNt7CixtP();
            if (T8dwhkWqcMeDMnYOfrNt7CixtP3 != null) {
                T8dwhkWqcMeDMnYOfrNt7CixtP3.setScaleY(0.0f);
            }
            androidx.dynamicanimation.animation.d dVar2 = new androidx.dynamicanimation.animation.d(T8dwhkWqcMeDMnYOfrNt7CixtP(), androidx.dynamicanimation.animation.b.f5282q, 1.0f);
            dVar2.t().f(200.0f);
            dVar2.t().d(0.75f);
            dVar2.o();
            Button JZGsHunypk7G5c2xy2nb0z2 = JZGsHunypk7G5c2xy2nb0z();
            if (JZGsHunypk7G5c2xy2nb0z2 != null && JZGsHunypk7G5c2xy2nb0z2.getVisibility() == 0) {
                JZGsHunypk7G5c2xy2nb0z2.setAlpha(0.0f);
                JZGsHunypk7G5c2xy2nb0z2.animate().alpha(1.0f).start();
            }
            TextView h43VruWc9ZY2W3nfWq7eaa8AeYyL2 = h43VruWc9ZY2W3nfWq7eaa8AeYyL();
            if (h43VruWc9ZY2W3nfWq7eaa8AeYyL2 != null) {
                h43VruWc9ZY2W3nfWq7eaa8AeYyL2.setAlpha(1.0f);
                h43VruWc9ZY2W3nfWq7eaa8AeYyL2.animate().alpha(0.0f).start();
            }
            OTvkXgr59DMxmtuh7uUE3i();
        }
    }

    private final void wrgwWYmEq4lCRZfeconmk(SNSViewModel.ShowPermissionDialog showPermissionDialog) {
        c a10 = com.sumsub.sns.core.android.b.a(com.sumsub.sns.core.android.b.f33405a, requireActivity(), showPermissionDialog.getMessage(), showPermissionDialog.getPositiveButton(), showPermissionDialog.getNegativeButton(), new qc33DT97QYR3Gh(this), (Function0) null, 32, (Object) null);
        a10.show();
        this.OTvkXgr59DMxmtuh7uUE3i = a10;
    }

    @RequiresApi
    private final void wrgwWYmEq4lCRZfeconmk(iJNefb8LtyDElPoR.jhxTtnFdZscKhHSo4 jhxttnfdzsckhhso4) {
        if (jhxttnfdzsckhhso4 != null && !this.Bt9WIKMAmtAYeRKSpIs) {
            this.Bt9WIKMAmtAYeRKSpIs = true;
            this.CXxbnd494eEUbmDD4iFPSgpTZKQM9 = new MaterialAlertDialogBuilder(requireContext()).setMessage(jhxttnfdzsckhhso4.B0fr7FxbJnISwe()).setPositiveButton(jhxttnfdzsckhhso4.JZGsHunypk7G5c2xy2nb0z(), (DialogInterface.OnClickListener) new ki.e(this)).setNegativeButton(jhxttnfdzsckhhso4.wrgwWYmEq4lCRZfeconmk(), (DialogInterface.OnClickListener) new ki.f(this)).setNeutralButton(jhxttnfdzsckhhso4.rhufr61DvVVf22Pd4Yxnl5Nae(), (DialogInterface.OnClickListener) new g(this)).create();
        }
    }

    /* access modifiers changed from: private */
    public static final void wrgwWYmEq4lCRZfeconmk(SNSLiveness3dFaceFragment sNSLiveness3dFaceFragment, DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        sNSLiveness3dFaceFragment.CXxbnd494eEUbmDD4iFPSgpTZKQM9 = null;
        sNSLiveness3dFaceFragment.startActivity(new Intent("android.settings.action.MANAGE_WRITE_SETTINGS").addFlags(268435456));
    }

    private final Pair<Integer, Integer> wrgwWYmEq4lCRZfeconmk(Context context, int i10, int i11) {
        int i12 = Settings.System.getInt(context.getContentResolver(), "screen_brightness_mode", -1);
        int i13 = Settings.System.getInt(context.getContentResolver(), "screen_brightness", -1);
        if (!(i12 == -1 || i13 == -1)) {
            Settings.System.putInt(context.getContentResolver(), "screen_brightness_mode", i10);
            Settings.System.putInt(context.getContentResolver(), "screen_brightness", i11);
            WindowManager.LayoutParams attributes = requireActivity().getWindow().getAttributes();
            attributes.screenBrightness = ((float) i11) / 255.0f;
            requireActivity().getWindow().setAttributes(attributes);
        }
        return new Pair<>(Integer.valueOf(i12), Integer.valueOf(i13));
    }

    @RequiresApi
    private final boolean wrgwWYmEq4lCRZfeconmk(Context context) {
        return Settings.System.canWrite(context);
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0050  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x007d  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00a6  */
    /* JADX WARNING: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void wrgwWYmEq4lCRZfeconmk(java.util.Map<java.lang.String, java.lang.Boolean> r9) {
        /*
            r8 = this;
            boolean r0 = r9.isEmpty()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x0009
            goto L_0x002b
        L_0x0009:
            java.util.Set r0 = r9.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x0011:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x002b
            java.lang.Object r3 = r0.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r3 = r3.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 != 0) goto L_0x0011
            r0 = 0
            goto L_0x002c
        L_0x002b:
            r0 = 1
        L_0x002c:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "handlePermissionResults: granted="
            r3.append(r4)
            r3.append(r9)
            java.lang.String r4 = ".all { it.value }"
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r4 = 4
            java.lang.String r5 = "SumSubProoface"
            r6 = 0
            com.sumsub.sns.prooface.iJNefb8LtyDElPoR.wrgwWYmEq4lCRZfeconmk(r5, r3, r6, r4, r6)
            boolean r3 = r9.isEmpty()
            r3 = r3 ^ r2
            if (r3 == 0) goto L_0x00a4
            boolean r3 = r9.isEmpty()
            if (r3 == 0) goto L_0x0057
            goto L_0x007a
        L_0x0057:
            java.util.Set r9 = r9.entrySet()
            java.util.Iterator r9 = r9.iterator()
        L_0x005f:
            boolean r3 = r9.hasNext()
            if (r3 == 0) goto L_0x007a
            java.lang.Object r3 = r9.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r3 = r3.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            r3 = r3 ^ r2
            if (r3 == 0) goto L_0x005f
            r9 = 1
            goto L_0x007b
        L_0x007a:
            r9 = 0
        L_0x007b:
            if (r9 == 0) goto L_0x00a4
            java.lang.String[] r9 = xJvF9HcfpQYED9x
            int r3 = r9.length
            r4 = 0
        L_0x0081:
            if (r4 >= r3) goto L_0x0090
            r5 = r9[r4]
            boolean r5 = r8.shouldShowRequestPermissionRationale(r5)
            if (r5 == 0) goto L_0x008d
            r1 = 1
            goto L_0x0090
        L_0x008d:
            int r4 = r4 + 1
            goto L_0x0081
        L_0x0090:
            if (r1 == 0) goto L_0x009d
            com.sumsub.sns.core.common.o$a r3 = com.sumsub.sns.core.common.o.a.f33519a
            r4 = 0
            r5 = 0
            r6 = 6
            r7 = 0
            r2 = r8
            com.sumsub.sns.core.presentation.BaseFragment.finish$default(r2, r3, r4, r5, r6, r7)
            goto L_0x00a4
        L_0x009d:
            com.sumsub.sns.prooface.presentation.iJNefb8LtyDElPoR r9 = r8.getViewModel()
            r9.T8dwhkWqcMeDMnYOfrNt7CixtP()
        L_0x00a4:
            if (r0 == 0) goto L_0x00a9
            r8.dessBcKEuW()
        L_0x00a9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.prooface.presentation.SNSLiveness3dFaceFragment.wrgwWYmEq4lCRZfeconmk(java.util.Map):void");
    }
}
