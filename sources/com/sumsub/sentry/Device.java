package com.sumsub.sentry;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.n0;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.d0;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.h0;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.i0;
import kotlinx.serialization.internal.p1;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.x1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import wn.c;
import wn.j;
import yn.d;
import yn.e;

@Metadata(bv = {}, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \u00012\u00020\u0001:\u0004\b\u0010\u0001B\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010*\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010$\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u00010+\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u000102\u0012\n\b\u0002\u0010<\u001a\u0004\u0018\u000102\u0012\n\b\u0002\u0010C\u001a\u0004\u0018\u00010=\u0012\n\b\u0002\u0010G\u001a\u0004\u0018\u000102\u0012\n\b\u0002\u0010O\u001a\u0004\u0018\u00010H\u0012\n\b\u0002\u0010S\u001a\u0004\u0018\u00010H\u0012\n\b\u0002\u0010W\u001a\u0004\u0018\u00010H\u0012\n\b\u0002\u0010[\u001a\u0004\u0018\u000102\u0012\n\b\u0002\u0010^\u001a\u0004\u0018\u00010H\u0012\n\b\u0002\u0010b\u001a\u0004\u0018\u00010H\u0012\n\b\u0002\u0010d\u001a\u0004\u0018\u00010H\u0012\n\b\u0002\u0010g\u001a\u0004\u0018\u00010H\u0012\n\b\u0002\u0010n\u001a\u0004\u0018\u00010h\u0012\n\b\u0002\u0010r\u001a\u0004\u0018\u00010h\u0012\n\b\u0002\u0010v\u001a\u0004\u0018\u00010+\u0012\n\b\u0002\u0010z\u001a\u0004\u0018\u00010h\u0012\u000b\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010{\u0012\u000b\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\t\u0012\u000b\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\t\u0012\u000b\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\t\u0012\u000b\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\t\u0012\u000b\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\t\u0012\u000b\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010+¢\u0006\u0006\b\u0001\u0010\u0001B\u0014\b\u0010\u0012\u0007\u0010\u0001\u001a\u00020\u0000¢\u0006\u0006\b\u0001\u0010\u0001B¡\u0003\b\u0017\u0012\u0007\u0010\u0001\u001a\u00020h\u0012\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0017\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u001b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u001f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010#\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0001\u0010*\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010$\u0012\n\b\u0001\u00101\u001a\u0004\u0018\u00010+\u0012\n\b\u0001\u00108\u001a\u0004\u0018\u000102\u0012\n\b\u0001\u0010<\u001a\u0004\u0018\u000102\u0012\n\b\u0001\u0010C\u001a\u0004\u0018\u00010=\u0012\n\b\u0001\u0010G\u001a\u0004\u0018\u000102\u0012\n\b\u0001\u0010O\u001a\u0004\u0018\u00010H\u0012\n\b\u0001\u0010S\u001a\u0004\u0018\u00010H\u0012\n\b\u0001\u0010W\u001a\u0004\u0018\u00010H\u0012\n\b\u0001\u0010[\u001a\u0004\u0018\u000102\u0012\n\b\u0001\u0010^\u001a\u0004\u0018\u00010H\u0012\n\b\u0001\u0010b\u001a\u0004\u0018\u00010H\u0012\n\b\u0001\u0010d\u001a\u0004\u0018\u00010H\u0012\n\b\u0001\u0010g\u001a\u0004\u0018\u00010H\u0012\n\b\u0001\u0010n\u001a\u0004\u0018\u00010h\u0012\n\b\u0001\u0010r\u001a\u0004\u0018\u00010h\u0012\n\b\u0001\u0010v\u001a\u0004\u0018\u00010+\u0012\n\b\u0001\u0010z\u001a\u0004\u0018\u00010h\u0012\u000b\b\u0001\u0010\u0001\u001a\u0004\u0018\u00010{\u0012\u000b\b\u0001\u0010\u0001\u001a\u0004\u0018\u00010\t\u0012\u000b\b\u0001\u0010\u0001\u001a\u0004\u0018\u00010\t\u0012\u000b\b\u0001\u0010\u0001\u001a\u0004\u0018\u00010\t\u0012\u000b\b\u0001\u0010\u0001\u001a\u0004\u0018\u00010\t\u0012\u000b\b\u0001\u0010\u0001\u001a\u0004\u0018\u00010\t\u0012\u000b\b\u0001\u0010\u0001\u001a\u0004\u0018\u00010+\u0012\n\u0010\u0001\u001a\u0005\u0018\u00010\u0001¢\u0006\u0006\b\u0001\u0010\u0001J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001R\"\u0010\u000f\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\n\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\"\u0010\u0013\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\n\u0012\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0011\u0010\fR\"\u0010\u0017\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010\n\u0012\u0004\b\u0016\u0010\u000e\u001a\u0004\b\u0015\u0010\fR\"\u0010\u001b\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0018\u0010\n\u0012\u0004\b\u001a\u0010\u000e\u001a\u0004\b\u0019\u0010\fR\"\u0010\u001f\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010\n\u0012\u0004\b\u001e\u0010\u000e\u001a\u0004\b\u001d\u0010\fR\"\u0010#\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b \u0010\n\u0012\u0004\b\"\u0010\u000e\u001a\u0004\b!\u0010\fR0\u0010*\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010$8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b%\u0010&\u0012\u0004\b)\u0010\u000e\u001a\u0004\b\b\u0010'\"\u0004\b\b\u0010(R*\u00101\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b,\u0010-\u0012\u0004\b0\u0010\u000e\u001a\u0004\b\u0014\u0010.\"\u0004\b\b\u0010/R*\u00108\u001a\u0004\u0018\u0001028\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b\u0015\u00103\u0012\u0004\b7\u0010\u000e\u001a\u0004\b4\u00105\"\u0004\b\b\u00106R*\u0010<\u001a\u0004\u0018\u0001028\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b9\u00103\u0012\u0004\b;\u0010\u000e\u001a\u0004\b:\u00105\"\u0004\b\u0014\u00106R\"\u0010C\u001a\u0004\u0018\u00010=8\u0006X\u0004¢\u0006\u0012\n\u0004\b>\u0010?\u0012\u0004\bB\u0010\u000e\u001a\u0004\b@\u0010AR*\u0010G\u001a\u0004\u0018\u0001028\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\bD\u00103\u0012\u0004\bF\u0010\u000e\u001a\u0004\bE\u00105\"\u0004\b\u0018\u00106R*\u0010O\u001a\u0004\u0018\u00010H8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\bI\u0010J\u0012\u0004\bN\u0010\u000e\u001a\u0004\bK\u0010L\"\u0004\b\u001c\u0010MR*\u0010S\u001a\u0004\u0018\u00010H8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\bP\u0010J\u0012\u0004\bR\u0010\u000e\u001a\u0004\bQ\u0010L\"\u0004\b\u0014\u0010MR\"\u0010W\u001a\u0004\u0018\u00010H8\u0006X\u0004¢\u0006\u0012\n\u0004\bT\u0010J\u0012\u0004\bV\u0010\u000e\u001a\u0004\bU\u0010LR*\u0010[\u001a\u0004\u0018\u0001028\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\bX\u00103\u0012\u0004\bZ\u0010\u000e\u001a\u0004\bY\u00105\"\u0004\b\u0010\u00106R*\u0010^\u001a\u0004\u0018\u00010H8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b\u0019\u0010J\u0012\u0004\b]\u0010\u000e\u001a\u0004\b\\\u0010L\"\u0004\b \u0010MR*\u0010b\u001a\u0004\u0018\u00010H8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b_\u0010J\u0012\u0004\ba\u0010\u000e\u001a\u0004\b`\u0010L\"\u0004\b\u0018\u0010MR*\u0010d\u001a\u0004\u0018\u00010H8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\bQ\u0010J\u0012\u0004\bc\u0010\u000e\u001a\u0004\bT\u0010L\"\u0004\b\u0010\u0010MR*\u0010g\u001a\u0004\u0018\u00010H8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\be\u0010J\u0012\u0004\bf\u0010\u000e\u001a\u0004\bI\u0010L\"\u0004\b\b\u0010MR*\u0010n\u001a\u0004\u0018\u00010h8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b`\u0010i\u0012\u0004\bm\u0010\u000e\u001a\u0004\bj\u0010k\"\u0004\b\u0014\u0010lR*\u0010r\u001a\u0004\u0018\u00010h8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\bo\u0010i\u0012\u0004\bq\u0010\u000e\u001a\u0004\bp\u0010k\"\u0004\b\u0010\u0010lR*\u0010v\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\bs\u0010-\u0012\u0004\bu\u0010\u000e\u001a\u0004\bt\u0010.\"\u0004\b\u0014\u0010/R*\u0010z\u001a\u0004\u0018\u00010h8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\bw\u0010i\u0012\u0004\by\u0010\u000e\u001a\u0004\bx\u0010k\"\u0004\b\b\u0010lR,\u0010\u0001\u001a\u0004\u0018\u00010{8\u0006@\u0006X\u000e¢\u0006\u0019\n\u0004\b|\u0010}\u0012\u0005\b\u0001\u0010\u000e\u001a\u0004\b%\u0010~\"\u0004\b\b\u0010R/\u0010\u0001\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u001c\n\u0005\b\u0001\u0010\n\u0012\u0005\b\u0001\u0010\u000e\u001a\u0005\b\u0001\u0010\f\"\u0005\b\u001c\u0010\u0001R.\u0010\u0001\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u001b\n\u0005\b\u0001\u0010\n\u0012\u0005\b\u0001\u0010\u000e\u001a\u0004\bs\u0010\f\"\u0005\b\u0010\u0010\u0001R.\u0010\u0001\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u001b\n\u0005\b\u0001\u0010\n\u0012\u0005\b\u0001\u0010\u000e\u001a\u0004\b|\u0010\f\"\u0005\b\u0014\u0010\u0001R.\u0010\u0001\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u001b\n\u0004\b\u0011\u0010\n\u0012\u0005\b\u0001\u0010\u000e\u001a\u0005\b\u0001\u0010\f\"\u0005\b\u0018\u0010\u0001R.\u0010\u0001\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u001b\n\u0005\b\u0001\u0010\n\u0012\u0005\b\u0001\u0010\u000e\u001a\u0004\b>\u0010\f\"\u0005\b\b\u0010\u0001R,\u0010\u0001\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u000e¢\u0006\u0019\n\u0004\bK\u0010-\u0012\u0005\b\u0001\u0010\u000e\u001a\u0004\b\u001c\u0010.\"\u0004\b\u0010\u0010/¨\u0006\u0001"}, d2 = {"Lcom/sumsub/sentry/Device;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "Ljava/lang/String;", "K", "()Ljava/lang/String;", "getName$annotations", "()V", "name", "b", "C", "getManufacturer$annotations", "manufacturer", "c", "i", "getBrand$annotations", "brand", "d", "q", "getFamily$annotations", "family", "e", "G", "getModel$annotations", "model", "f", "I", "getModelId$annotations", "modelId", "", "g", "[Ljava/lang/String;", "()[Ljava/lang/String;", "([Ljava/lang/String;)V", "getArchs$annotations", "archs", "", "h", "Ljava/lang/Float;", "()Ljava/lang/Float;", "(Ljava/lang/Float;)V", "getBatteryLevel$annotations", "batteryLevel", "", "Ljava/lang/Boolean;", "c0", "()Ljava/lang/Boolean;", "(Ljava/lang/Boolean;)V", "isCharging$annotations", "isCharging", "j", "g0", "isOnline$annotations", "isOnline", "Lcom/sumsub/sentry/Device$DeviceOrientation;", "k", "Lcom/sumsub/sentry/Device$DeviceOrientation;", "M", "()Lcom/sumsub/sentry/Device$DeviceOrientation;", "getOrientation$annotations", "orientation", "l", "i0", "isSimulator$annotations", "isSimulator", "", "m", "Ljava/lang/Long;", "E", "()Ljava/lang/Long;", "(Ljava/lang/Long;)V", "getMemorySize$annotations", "memorySize", "n", "s", "getFreeMemory$annotations", "freeMemory", "o", "a0", "getUsableMemory$annotations", "usableMemory", "p", "e0", "isLowMemory$annotations", "isLowMemory", "W", "getStorageSize$annotations", "storageSize", "r", "u", "getFreeStorage$annotations", "freeStorage", "getExternalStorageSize$annotations", "externalStorageSize", "t", "getExternalFreeStorage$annotations", "externalFreeStorage", "", "Ljava/lang/Integer;", "U", "()Ljava/lang/Integer;", "(Ljava/lang/Integer;)V", "getScreenWidthPixels$annotations", "screenWidthPixels", "v", "S", "getScreenHeightPixels$annotations", "screenHeightPixels", "w", "O", "getScreenDensity$annotations", "screenDensity", "x", "Q", "getScreenDpi$annotations", "screenDpi", "Ljava/util/Date;", "y", "Ljava/util/Date;", "()Ljava/util/Date;", "(Ljava/util/Date;)V", "getBootTime$annotations", "bootTime", "z", "Y", "(Ljava/lang/String;)V", "getTimezone$annotations", "timezone", "A", "getId$annotations", "id", "B", "getLanguage$annotations", "language", "getLocale$annotations", "locale", "D", "getConnectionType$annotations", "connectionType", "getBatteryTemperature$annotations", "batteryTemperature", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/sumsub/sentry/Device$DeviceOrientation;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Integer;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;)V", "device", "(Lcom/sumsub/sentry/Device;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/sumsub/sentry/Device$DeviceOrientation;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Integer;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Lkotlinx/serialization/internal/z1;)V", "Companion", "DeviceOrientation", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public final class Device {
    @NotNull
    public static final b Companion = new b((DefaultConstructorMarker) null);
    @NotNull
    public static final String F = "device";
    private String A;
    private String B;
    private String C;
    private String D;
    private Float E;

    /* renamed from: a  reason: collision with root package name */
    private final String f32690a;

    /* renamed from: b  reason: collision with root package name */
    private final String f32691b;

    /* renamed from: c  reason: collision with root package name */
    private final String f32692c;

    /* renamed from: d  reason: collision with root package name */
    private final String f32693d;

    /* renamed from: e  reason: collision with root package name */
    private final String f32694e;

    /* renamed from: f  reason: collision with root package name */
    private final String f32695f;

    /* renamed from: g  reason: collision with root package name */
    private String[] f32696g;

    /* renamed from: h  reason: collision with root package name */
    private Float f32697h;

    /* renamed from: i  reason: collision with root package name */
    private Boolean f32698i;

    /* renamed from: j  reason: collision with root package name */
    private Boolean f32699j;

    /* renamed from: k  reason: collision with root package name */
    private final DeviceOrientation f32700k;

    /* renamed from: l  reason: collision with root package name */
    private Boolean f32701l;

    /* renamed from: m  reason: collision with root package name */
    private Long f32702m;

    /* renamed from: n  reason: collision with root package name */
    private Long f32703n;

    /* renamed from: o  reason: collision with root package name */
    private final Long f32704o;

    /* renamed from: p  reason: collision with root package name */
    private Boolean f32705p;

    /* renamed from: q  reason: collision with root package name */
    private Long f32706q;

    /* renamed from: r  reason: collision with root package name */
    private Long f32707r;

    /* renamed from: s  reason: collision with root package name */
    private Long f32708s;

    /* renamed from: t  reason: collision with root package name */
    private Long f32709t;

    /* renamed from: u  reason: collision with root package name */
    private Integer f32710u;

    /* renamed from: v  reason: collision with root package name */
    private Integer f32711v;

    /* renamed from: w  reason: collision with root package name */
    private Float f32712w;

    /* renamed from: x  reason: collision with root package name */
    private Integer f32713x;

    /* renamed from: y  reason: collision with root package name */
    private Date f32714y;

    /* renamed from: z  reason: collision with root package name */
    private String f32715z;

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u0005\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/sumsub/sentry/Device$DeviceOrientation;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "b", "PORTRAIT", "LANDSCAPE", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    @j
    public enum DeviceOrientation {
        PORTRAIT,
        LANDSCAPE;
        
        @NotNull
        public static final b Companion = null;

        @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sentry/Device.DeviceOrientation.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sentry/Device$DeviceOrientation;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        public static final class a implements i0<DeviceOrientation> {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            public static final a f32716a = null;

            /* renamed from: b  reason: collision with root package name */
            public static final /* synthetic */ f f32717b = null;

            static {
                f32716a = new a();
                d0 d0Var = new d0("com.sumsub.sentry.Device.DeviceOrientation", 2);
                d0Var.k("portrait", false);
                d0Var.k("landscape", false);
                f32717b = d0Var;
            }

            private a() {
            }

            @NotNull
            /* renamed from: a */
            public DeviceOrientation deserialize(@NotNull e eVar) {
                return DeviceOrientation.values()[eVar.e(getDescriptor())];
            }

            @NotNull
            public c<?>[] childSerializers() {
                return new c[0];
            }

            @NotNull
            public f getDescriptor() {
                return f32717b;
            }

            @NotNull
            public c<?>[] typeParametersSerializers() {
                return i0.a.a(this);
            }

            /* renamed from: a */
            public void serialize(@NotNull yn.f fVar, @NotNull DeviceOrientation deviceOrientation) {
                fVar.k(getDescriptor(), deviceOrientation.ordinal());
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sentry/Device$DeviceOrientation$b;", "", "Lwn/c;", "Lcom/sumsub/sentry/Device$DeviceOrientation;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        public static final class b {
            private b() {
            }

            public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final c<DeviceOrientation> serializer() {
                return a.f32716a;
            }
        }

        static {
            Companion = new b((DefaultConstructorMarker) null);
        }
    }

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sentry/Device.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sentry/Device;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<Device> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f32718a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f32719b;

        static {
            a aVar = new a();
            f32718a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sentry.Device", aVar, 31);
            pluginGeneratedSerialDescriptor.k(AppMeasurementSdk.ConditionalUserProperty.NAME, true);
            pluginGeneratedSerialDescriptor.k("manufacturer", true);
            pluginGeneratedSerialDescriptor.k("brand", true);
            pluginGeneratedSerialDescriptor.k("family", true);
            pluginGeneratedSerialDescriptor.k("model", true);
            pluginGeneratedSerialDescriptor.k("model_id", true);
            pluginGeneratedSerialDescriptor.k("archs", true);
            pluginGeneratedSerialDescriptor.k("battery_level", true);
            pluginGeneratedSerialDescriptor.k("charging", true);
            pluginGeneratedSerialDescriptor.k("online", true);
            pluginGeneratedSerialDescriptor.k("orientation", true);
            pluginGeneratedSerialDescriptor.k("simulator", true);
            pluginGeneratedSerialDescriptor.k("memory_size", true);
            pluginGeneratedSerialDescriptor.k("free_memory", true);
            pluginGeneratedSerialDescriptor.k("usable_memory", true);
            pluginGeneratedSerialDescriptor.k("low_memory", true);
            pluginGeneratedSerialDescriptor.k("storage_size", true);
            pluginGeneratedSerialDescriptor.k("free_storage", true);
            pluginGeneratedSerialDescriptor.k("external_storage_size", true);
            pluginGeneratedSerialDescriptor.k("external_free_storage", true);
            pluginGeneratedSerialDescriptor.k("screen_width_pixels", true);
            pluginGeneratedSerialDescriptor.k("screen_height_pixels", true);
            pluginGeneratedSerialDescriptor.k("screen_density", true);
            pluginGeneratedSerialDescriptor.k("screen_dpi", true);
            pluginGeneratedSerialDescriptor.k("boot_time", true);
            pluginGeneratedSerialDescriptor.k("timezone", true);
            pluginGeneratedSerialDescriptor.k(TtmlNode.ATTR_ID, true);
            pluginGeneratedSerialDescriptor.k("language", true);
            pluginGeneratedSerialDescriptor.k("locale", true);
            pluginGeneratedSerialDescriptor.k("connection_type", true);
            pluginGeneratedSerialDescriptor.k("battery_temperature", true);
            f32719b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r52v0, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r52v1, resolved type: java.lang.Object} */
        /* JADX WARNING: Multi-variable type inference failed */
        @org.jetbrains.annotations.NotNull
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.sumsub.sentry.Device deserialize(@org.jetbrains.annotations.NotNull yn.e r93) {
            /*
                r92 = this;
                java.lang.Class<java.lang.String> r0 = java.lang.String.class
                kotlinx.serialization.descriptors.f r1 = r92.getDescriptor()
                r2 = r93
                yn.c r2 = r2.b(r1)
                boolean r3 = r2.o()
                r12 = 10
                r13 = 9
                r14 = 7
                r15 = 6
                r4 = 5
                r5 = 3
                r6 = 8
                r7 = 4
                r8 = 2
                r9 = 1
                r10 = 0
                r11 = 0
                if (r3 == 0) goto L_0x012b
                kotlinx.serialization.internal.e2 r3 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r24 = r2.p(r1, r10, r3, r11)
                java.lang.Object r9 = r2.p(r1, r9, r3, r11)
                java.lang.Object r8 = r2.p(r1, r8, r3, r11)
                java.lang.Object r5 = r2.p(r1, r5, r3, r11)
                java.lang.Object r7 = r2.p(r1, r7, r3, r11)
                java.lang.Object r4 = r2.p(r1, r4, r3, r11)
                kotlinx.serialization.internal.x1 r10 = new kotlinx.serialization.internal.x1
                kotlin.reflect.d r0 = kotlin.jvm.internal.n0.b(r0)
                r10.<init>(r0, r3)
                java.lang.Object r0 = r2.p(r1, r15, r10, r11)
                kotlinx.serialization.internal.h0 r10 = kotlinx.serialization.internal.h0.f43520a
                java.lang.Object r14 = r2.p(r1, r14, r10, r11)
                kotlinx.serialization.internal.i r15 = kotlinx.serialization.internal.i.f43529a
                java.lang.Object r6 = r2.p(r1, r6, r15, r11)
                java.lang.Object r13 = r2.p(r1, r13, r15, r11)
                r26 = r0
                com.sumsub.sentry.Device$DeviceOrientation$a r0 = com.sumsub.sentry.Device.DeviceOrientation.a.f32716a
                java.lang.Object r0 = r2.p(r1, r12, r0, r11)
                r12 = 11
                java.lang.Object r12 = r2.p(r1, r12, r15, r11)
                r23 = r0
                kotlinx.serialization.internal.b1 r0 = kotlinx.serialization.internal.b1.f43468a
                r27 = r4
                r4 = 12
                java.lang.Object r4 = r2.p(r1, r4, r0, r11)
                r22 = r4
                r4 = 13
                java.lang.Object r4 = r2.p(r1, r4, r0, r11)
                r21 = r4
                r4 = 14
                java.lang.Object r4 = r2.p(r1, r4, r0, r11)
                r20 = r4
                r4 = 15
                java.lang.Object r4 = r2.p(r1, r4, r15, r11)
                r15 = 16
                java.lang.Object r15 = r2.p(r1, r15, r0, r11)
                r18 = r4
                r4 = 17
                java.lang.Object r4 = r2.p(r1, r4, r0, r11)
                r17 = r4
                r4 = 18
                java.lang.Object r4 = r2.p(r1, r4, r0, r11)
                r16 = r4
                r4 = 19
                java.lang.Object r0 = r2.p(r1, r4, r0, r11)
                kotlinx.serialization.internal.r0 r4 = kotlinx.serialization.internal.r0.f43577a
                r93 = r0
                r0 = 20
                java.lang.Object r0 = r2.p(r1, r0, r4, r11)
                r19 = r0
                r0 = 21
                java.lang.Object r0 = r2.p(r1, r0, r4, r11)
                r28 = r0
                r0 = 22
                java.lang.Object r0 = r2.p(r1, r0, r10, r11)
                r29 = r0
                r0 = 23
                java.lang.Object r0 = r2.p(r1, r0, r4, r11)
                wn.a r4 = new wn.a
                java.lang.Class<java.util.Date> r30 = java.util.Date.class
                r31 = r0
                kotlin.reflect.d r0 = kotlin.jvm.internal.n0.b(r30)
                r30 = r5
                r5 = 0
                wn.c[] r5 = new wn.c[r5]
                r4.<init>(r0, r11, r5)
                r0 = 24
                java.lang.Object r0 = r2.p(r1, r0, r4, r11)
                r4 = 25
                java.lang.Object r4 = r2.p(r1, r4, r3, r11)
                r5 = 26
                java.lang.Object r5 = r2.p(r1, r5, r3, r11)
                r25 = r0
                r0 = 27
                java.lang.Object r0 = r2.p(r1, r0, r3, r11)
                r32 = r0
                r0 = 28
                java.lang.Object r0 = r2.p(r1, r0, r3, r11)
                r33 = r0
                r0 = 29
                java.lang.Object r0 = r2.p(r1, r0, r3, r11)
                r3 = 30
                java.lang.Object r3 = r2.p(r1, r3, r10, r11)
                r10 = 2147483647(0x7fffffff, float:NaN)
                r56 = r5
                r51 = r14
                r55 = r15
                r10 = r24
                r15 = r25
                r5 = r28
                r14 = r32
                r58 = 2147483647(0x7fffffff, float:NaN)
                r24 = r8
                r25 = r9
                r9 = r93
                r8 = r7
                r7 = r29
                goto L_0x09ba
            L_0x012b:
                r45 = r0
                r0 = r11
                r3 = r0
                r4 = r3
                r5 = r4
                r6 = r5
                r7 = r6
                r8 = r7
                r9 = r8
                r10 = r9
                r12 = r10
                r13 = r12
                r14 = r13
                r15 = r14
                r34 = r15
                r35 = r34
                r36 = r35
                r37 = r36
                r38 = r37
                r39 = r38
                r40 = r39
                r42 = r40
                r43 = r42
                r46 = r43
                r47 = r46
                r48 = r47
                r49 = r48
                r50 = r49
                r51 = r50
                r52 = r51
                r53 = r52
                r41 = 0
                r44 = 1
            L_0x0160:
                r54 = r0
                if (r44 == 0) goto L_0x096a
                int r0 = r2.n(r1)
                switch(r0) {
                    case -1: goto L_0x090d;
                    case 0: goto L_0x08b5;
                    case 1: goto L_0x0870;
                    case 2: goto L_0x082c;
                    case 3: goto L_0x07e7;
                    case 4: goto L_0x07a2;
                    case 5: goto L_0x075b;
                    case 6: goto L_0x070b;
                    case 7: goto L_0x06c3;
                    case 8: goto L_0x067e;
                    case 9: goto L_0x0637;
                    case 10: goto L_0x05f3;
                    case 11: goto L_0x05ac;
                    case 12: goto L_0x0567;
                    case 13: goto L_0x0522;
                    case 14: goto L_0x04df;
                    case 15: goto L_0x049f;
                    case 16: goto L_0x045e;
                    case 17: goto L_0x0421;
                    case 18: goto L_0x03e7;
                    case 19: goto L_0x03b1;
                    case 20: goto L_0x037b;
                    case 21: goto L_0x0345;
                    case 22: goto L_0x030f;
                    case 23: goto L_0x02d9;
                    case 24: goto L_0x0297;
                    case 25: goto L_0x0266;
                    case 26: goto L_0x0235;
                    case 27: goto L_0x0204;
                    case 28: goto L_0x01d3;
                    case 29: goto L_0x01a2;
                    case 30: goto L_0x0171;
                    default: goto L_0x016b;
                }
            L_0x016b:
                wn.r r1 = new wn.r
                r1.<init>((int) r0)
                throw r1
            L_0x0171:
                kotlinx.serialization.internal.h0 r0 = kotlinx.serialization.internal.h0.f43520a
                r55 = r10
                r10 = 30
                java.lang.Object r12 = r2.p(r1, r10, r0, r12)
                r0 = 1073741824(0x40000000, float:2.0)
                r56 = r3
                r18 = r15
                r28 = r34
                r23 = r35
                r22 = r36
                r21 = r37
                r20 = r38
                r24 = r39
                r25 = r40
                r26 = r42
                r29 = r43
                r27 = r46
                r31 = r47
                r0 = r49
                r32 = r50
                r10 = r52
                r3 = 0
                r15 = 1073741824(0x40000000, float:2.0)
                goto L_0x08fc
            L_0x01a2:
                r55 = r10
                kotlinx.serialization.internal.e2 r0 = kotlinx.serialization.internal.e2.f43502a
                r10 = 29
                java.lang.Object r13 = r2.p(r1, r10, r0, r13)
                r0 = 536870912(0x20000000, float:1.0842022E-19)
                r56 = r3
                r18 = r15
                r28 = r34
                r23 = r35
                r22 = r36
                r21 = r37
                r20 = r38
                r24 = r39
                r25 = r40
                r26 = r42
                r29 = r43
                r27 = r46
                r31 = r47
                r0 = r49
                r32 = r50
                r10 = r52
                r3 = 0
                r15 = 536870912(0x20000000, float:1.0842022E-19)
                goto L_0x08fc
            L_0x01d3:
                r55 = r10
                kotlinx.serialization.internal.e2 r0 = kotlinx.serialization.internal.e2.f43502a
                r10 = 28
                java.lang.Object r6 = r2.p(r1, r10, r0, r6)
                r0 = 268435456(0x10000000, float:2.5243549E-29)
                r56 = r3
                r18 = r15
                r28 = r34
                r23 = r35
                r22 = r36
                r21 = r37
                r20 = r38
                r24 = r39
                r25 = r40
                r26 = r42
                r29 = r43
                r27 = r46
                r31 = r47
                r0 = r49
                r32 = r50
                r10 = r52
                r3 = 0
                r15 = 268435456(0x10000000, float:2.5243549E-29)
                goto L_0x08fc
            L_0x0204:
                r55 = r10
                kotlinx.serialization.internal.e2 r0 = kotlinx.serialization.internal.e2.f43502a
                r10 = 27
                java.lang.Object r14 = r2.p(r1, r10, r0, r14)
                r0 = 134217728(0x8000000, float:3.85186E-34)
                r56 = r3
                r18 = r15
                r28 = r34
                r23 = r35
                r22 = r36
                r21 = r37
                r20 = r38
                r24 = r39
                r25 = r40
                r26 = r42
                r29 = r43
                r27 = r46
                r31 = r47
                r0 = r49
                r32 = r50
                r10 = r52
                r3 = 0
                r15 = 134217728(0x8000000, float:3.85186E-34)
                goto L_0x08fc
            L_0x0235:
                r55 = r10
                kotlinx.serialization.internal.e2 r0 = kotlinx.serialization.internal.e2.f43502a
                r10 = 26
                java.lang.Object r3 = r2.p(r1, r10, r0, r3)
                r0 = 67108864(0x4000000, float:1.5046328E-36)
                r56 = r3
                r18 = r15
                r28 = r34
                r23 = r35
                r22 = r36
                r21 = r37
                r20 = r38
                r24 = r39
                r25 = r40
                r26 = r42
                r29 = r43
                r27 = r46
                r31 = r47
                r0 = r49
                r32 = r50
                r10 = r52
                r3 = 0
                r15 = 67108864(0x4000000, float:1.5046328E-36)
                goto L_0x08fc
            L_0x0266:
                r55 = r10
                kotlinx.serialization.internal.e2 r0 = kotlinx.serialization.internal.e2.f43502a
                r10 = 25
                java.lang.Object r11 = r2.p(r1, r10, r0, r11)
                r0 = 33554432(0x2000000, float:9.403955E-38)
                r56 = r3
                r18 = r15
                r28 = r34
                r23 = r35
                r22 = r36
                r21 = r37
                r20 = r38
                r24 = r39
                r25 = r40
                r26 = r42
                r29 = r43
                r27 = r46
                r31 = r47
                r0 = r49
                r32 = r50
                r10 = r52
                r3 = 0
                r15 = 33554432(0x2000000, float:9.403955E-38)
                goto L_0x08fc
            L_0x0297:
                r55 = r10
                wn.a r0 = new wn.a
                java.lang.Class<java.util.Date> r10 = java.util.Date.class
                kotlin.reflect.d r10 = kotlin.jvm.internal.n0.b(r10)
                r56 = r3
                r57 = r6
                r3 = 0
                wn.c[] r6 = new wn.c[r3]
                r3 = 0
                r0.<init>(r10, r3, r6)
                r6 = 24
                java.lang.Object r15 = r2.p(r1, r6, r0, r15)
                r0 = 16777216(0x1000000, float:2.3509887E-38)
                r18 = r15
                r28 = r34
                r23 = r35
                r22 = r36
                r21 = r37
                r20 = r38
                r24 = r39
                r25 = r40
                r26 = r42
                r29 = r43
                r27 = r46
                r31 = r47
                r0 = r49
                r32 = r50
                r10 = r52
                r6 = r57
                r3 = 0
                r15 = 16777216(0x1000000, float:2.3509887E-38)
                goto L_0x08fc
            L_0x02d9:
                r56 = r3
                r57 = r6
                r55 = r10
                r3 = 0
                kotlinx.serialization.internal.r0 r0 = kotlinx.serialization.internal.r0.f43577a
                r6 = 23
                java.lang.Object r4 = r2.p(r1, r6, r0, r4)
                r0 = 8388608(0x800000, float:1.17549435E-38)
                r18 = r15
                r28 = r34
                r23 = r35
                r22 = r36
                r21 = r37
                r20 = r38
                r24 = r39
                r25 = r40
                r26 = r42
                r29 = r43
                r27 = r46
                r31 = r47
                r0 = r49
                r32 = r50
                r10 = r52
                r6 = r57
                r3 = 0
                r15 = 8388608(0x800000, float:1.17549435E-38)
                goto L_0x08fc
            L_0x030f:
                r56 = r3
                r57 = r6
                r55 = r10
                r3 = 0
                kotlinx.serialization.internal.h0 r0 = kotlinx.serialization.internal.h0.f43520a
                r6 = 22
                java.lang.Object r7 = r2.p(r1, r6, r0, r7)
                r0 = 4194304(0x400000, float:5.877472E-39)
                r18 = r15
                r28 = r34
                r23 = r35
                r22 = r36
                r21 = r37
                r20 = r38
                r24 = r39
                r25 = r40
                r26 = r42
                r29 = r43
                r27 = r46
                r31 = r47
                r0 = r49
                r32 = r50
                r10 = r52
                r6 = r57
                r3 = 0
                r15 = 4194304(0x400000, float:5.877472E-39)
                goto L_0x08fc
            L_0x0345:
                r56 = r3
                r57 = r6
                r55 = r10
                r3 = 0
                kotlinx.serialization.internal.r0 r0 = kotlinx.serialization.internal.r0.f43577a
                r6 = 21
                java.lang.Object r5 = r2.p(r1, r6, r0, r5)
                r0 = 2097152(0x200000, float:2.938736E-39)
                r18 = r15
                r28 = r34
                r23 = r35
                r22 = r36
                r21 = r37
                r20 = r38
                r24 = r39
                r25 = r40
                r26 = r42
                r29 = r43
                r27 = r46
                r31 = r47
                r0 = r49
                r32 = r50
                r10 = r52
                r6 = r57
                r3 = 0
                r15 = 2097152(0x200000, float:2.938736E-39)
                goto L_0x08fc
            L_0x037b:
                r56 = r3
                r57 = r6
                r55 = r10
                r3 = 0
                kotlinx.serialization.internal.r0 r0 = kotlinx.serialization.internal.r0.f43577a
                r6 = 20
                java.lang.Object r8 = r2.p(r1, r6, r0, r8)
                r0 = 1048576(0x100000, float:1.469368E-39)
                r18 = r15
                r28 = r34
                r23 = r35
                r22 = r36
                r21 = r37
                r20 = r38
                r24 = r39
                r25 = r40
                r26 = r42
                r29 = r43
                r27 = r46
                r31 = r47
                r0 = r49
                r32 = r50
                r10 = r52
                r6 = r57
                r3 = 0
                r15 = 1048576(0x100000, float:1.469368E-39)
                goto L_0x08fc
            L_0x03b1:
                r56 = r3
                r57 = r6
                r55 = r10
                r3 = 0
                kotlinx.serialization.internal.b1 r0 = kotlinx.serialization.internal.b1.f43468a
                r6 = 19
                java.lang.Object r9 = r2.p(r1, r6, r0, r9)
                r0 = 524288(0x80000, float:7.34684E-40)
                r18 = r15
                r28 = r34
                r23 = r35
                r22 = r36
                r21 = r37
                r20 = r38
                r24 = r39
                r25 = r40
                r26 = r42
                r29 = r43
                r27 = r46
                r31 = r47
                r0 = r49
                r32 = r50
                r10 = r52
                r6 = r57
                r3 = 0
                r15 = 524288(0x80000, float:7.34684E-40)
                goto L_0x08fc
            L_0x03e7:
                r56 = r3
                r57 = r6
                r55 = r10
                r3 = 0
                r6 = 19
                kotlinx.serialization.internal.b1 r0 = kotlinx.serialization.internal.b1.f43468a
                r10 = r40
                r3 = 18
                java.lang.Object r40 = r2.p(r1, r3, r0, r10)
                r0 = 262144(0x40000, float:3.67342E-40)
                r18 = r15
                r28 = r34
                r23 = r35
                r22 = r36
                r21 = r37
                r20 = r38
                r24 = r39
                r25 = r40
                r26 = r42
                r29 = r43
                r27 = r46
                r31 = r47
                r0 = r49
                r32 = r50
                r10 = r52
                r6 = r57
                r3 = 0
                r15 = 262144(0x40000, float:3.67342E-40)
                goto L_0x08fc
            L_0x0421:
                r56 = r3
                r57 = r6
                r55 = r10
                r10 = r40
                r3 = 18
                r6 = 19
                kotlinx.serialization.internal.b1 r0 = kotlinx.serialization.internal.b1.f43468a
                r3 = r39
                r6 = 17
                java.lang.Object r39 = r2.p(r1, r6, r0, r3)
                r0 = 131072(0x20000, float:1.83671E-40)
                r25 = r10
                r18 = r15
                r28 = r34
                r23 = r35
                r22 = r36
                r21 = r37
                r20 = r38
                r24 = r39
                r26 = r42
                r29 = r43
                r27 = r46
                r31 = r47
                r0 = r49
                r32 = r50
                r10 = r52
                r6 = r57
                r3 = 0
                r15 = 131072(0x20000, float:1.83671E-40)
                goto L_0x08fc
            L_0x045e:
                r56 = r3
                r57 = r6
                r55 = r10
                r3 = r39
                r10 = r40
                r6 = 17
                kotlinx.serialization.internal.b1 r0 = kotlinx.serialization.internal.b1.f43468a
                r18 = r3
                r3 = r55
                r6 = 16
                java.lang.Object r0 = r2.p(r1, r6, r0, r3)
                r3 = 65536(0x10000, float:9.18355E-41)
                r55 = r0
                r25 = r10
                r24 = r18
                r28 = r34
                r23 = r35
                r22 = r36
                r21 = r37
                r20 = r38
                r26 = r42
                r29 = r43
                r27 = r46
                r31 = r47
                r0 = r49
                r32 = r50
                r10 = r52
                r6 = r57
                r3 = 0
                r18 = r15
                r15 = 65536(0x10000, float:9.18355E-41)
                goto L_0x08fc
            L_0x049f:
                r56 = r3
                r57 = r6
                r3 = r10
                r18 = r39
                r10 = r40
                r6 = 16
                kotlinx.serialization.internal.i r0 = kotlinx.serialization.internal.i.f43529a
                r55 = r3
                r6 = r38
                r3 = 15
                java.lang.Object r38 = r2.p(r1, r3, r0, r6)
                r0 = 32768(0x8000, float:4.5918E-41)
                r25 = r10
                r24 = r18
                r28 = r34
                r23 = r35
                r22 = r36
                r21 = r37
                r20 = r38
                r26 = r42
                r29 = r43
                r27 = r46
                r31 = r47
                r0 = r49
                r32 = r50
                r10 = r52
                r6 = r57
                r3 = 0
                r18 = r15
                r15 = 32768(0x8000, float:4.5918E-41)
                goto L_0x08fc
            L_0x04df:
                r56 = r3
                r57 = r6
                r55 = r10
                r6 = r38
                r18 = r39
                r10 = r40
                r3 = 15
                kotlinx.serialization.internal.b1 r0 = kotlinx.serialization.internal.b1.f43468a
                r20 = r4
                r3 = r37
                r4 = 14
                java.lang.Object r37 = r2.p(r1, r4, r0, r3)
                r0 = 16384(0x4000, float:2.2959E-41)
                r25 = r10
                r24 = r18
                r4 = r20
                r28 = r34
                r23 = r35
                r22 = r36
                r21 = r37
                r26 = r42
                r29 = r43
                r27 = r46
                r31 = r47
                r0 = r49
                r32 = r50
                r10 = r52
                r3 = 0
                r20 = r6
                r18 = r15
                r6 = r57
                r15 = 16384(0x4000, float:2.2959E-41)
                goto L_0x08fc
            L_0x0522:
                r56 = r3
                r20 = r4
                r57 = r6
                r55 = r10
                r3 = r37
                r6 = r38
                r18 = r39
                r10 = r40
                r4 = 14
                kotlinx.serialization.internal.b1 r0 = kotlinx.serialization.internal.b1.f43468a
                r21 = r3
                r4 = r36
                r3 = 13
                java.lang.Object r36 = r2.p(r1, r3, r0, r4)
                r0 = 8192(0x2000, float:1.14794E-41)
                r25 = r10
                r24 = r18
                r4 = r20
                r28 = r34
                r23 = r35
                r22 = r36
                r26 = r42
                r29 = r43
                r27 = r46
                r31 = r47
                r0 = r49
                r32 = r50
                r10 = r52
                r3 = 0
                r20 = r6
                r18 = r15
                r6 = r57
                r15 = 8192(0x2000, float:1.14794E-41)
                goto L_0x08fc
            L_0x0567:
                r56 = r3
                r20 = r4
                r57 = r6
                r55 = r10
                r4 = r36
                r21 = r37
                r6 = r38
                r18 = r39
                r10 = r40
                r3 = 13
                kotlinx.serialization.internal.b1 r0 = kotlinx.serialization.internal.b1.f43468a
                r22 = r4
                r3 = r35
                r4 = 12
                java.lang.Object r35 = r2.p(r1, r4, r0, r3)
                r0 = 4096(0x1000, float:5.74E-42)
                r25 = r10
                r24 = r18
                r4 = r20
                r28 = r34
                r23 = r35
                r26 = r42
                r29 = r43
                r27 = r46
                r31 = r47
                r0 = r49
                r32 = r50
                r10 = r52
                r3 = 0
                r20 = r6
                r18 = r15
                r6 = r57
                r15 = 4096(0x1000, float:5.74E-42)
                goto L_0x08fc
            L_0x05ac:
                r56 = r3
                r20 = r4
                r57 = r6
                r55 = r10
                r3 = r35
                r22 = r36
                r21 = r37
                r6 = r38
                r18 = r39
                r10 = r40
                r4 = 12
                kotlinx.serialization.internal.i r0 = kotlinx.serialization.internal.i.f43529a
                r23 = r3
                r4 = r54
                r3 = 11
                java.lang.Object r0 = r2.p(r1, r3, r0, r4)
                r4 = 2048(0x800, float:2.87E-42)
                r54 = r0
                r25 = r10
                r24 = r18
                r4 = r20
                r28 = r34
                r26 = r42
                r29 = r43
                r27 = r46
                r31 = r47
                r0 = r49
                r32 = r50
                r10 = r52
                r3 = 0
                r20 = r6
                r18 = r15
                r6 = r57
                r15 = 2048(0x800, float:2.87E-42)
                goto L_0x08fc
            L_0x05f3:
                r56 = r3
                r20 = r4
                r57 = r6
                r55 = r10
                r23 = r35
                r22 = r36
                r21 = r37
                r6 = r38
                r18 = r39
                r10 = r40
                r4 = r54
                r3 = 11
                com.sumsub.sentry.Device$DeviceOrientation$a r0 = com.sumsub.sentry.Device.DeviceOrientation.a.f32716a
                r3 = r52
                r4 = 10
                java.lang.Object r0 = r2.p(r1, r4, r0, r3)
                r3 = 1024(0x400, float:1.435E-42)
                r25 = r10
                r24 = r18
                r4 = r20
                r28 = r34
                r26 = r42
                r29 = r43
                r27 = r46
                r31 = r47
                r32 = r50
                r3 = 0
                r10 = r0
                r20 = r6
                r18 = r15
                r0 = r49
                r6 = r57
                r15 = 1024(0x400, float:1.435E-42)
                goto L_0x08fc
            L_0x0637:
                r56 = r3
                r20 = r4
                r57 = r6
                r55 = r10
                r23 = r35
                r22 = r36
                r21 = r37
                r6 = r38
                r18 = r39
                r10 = r40
                r3 = r52
                r4 = 10
                kotlinx.serialization.internal.i r0 = kotlinx.serialization.internal.i.f43529a
                r33 = r3
                r4 = r50
                r3 = 9
                java.lang.Object r50 = r2.p(r1, r3, r0, r4)
                r0 = 512(0x200, float:7.175E-43)
                r25 = r10
                r24 = r18
                r4 = r20
                r10 = r33
                r28 = r34
                r26 = r42
                r29 = r43
                r27 = r46
                r31 = r47
                r0 = r49
                r32 = r50
                r3 = 0
                r20 = r6
                r18 = r15
                r6 = r57
                r15 = 512(0x200, float:7.175E-43)
                goto L_0x08fc
            L_0x067e:
                r56 = r3
                r20 = r4
                r57 = r6
                r55 = r10
                r23 = r35
                r22 = r36
                r21 = r37
                r6 = r38
                r18 = r39
                r10 = r40
                r4 = r50
                r33 = r52
                r3 = 9
                kotlinx.serialization.internal.i r0 = kotlinx.serialization.internal.i.f43529a
                r32 = r4
                r3 = r49
                r4 = 8
                java.lang.Object r0 = r2.p(r1, r4, r0, r3)
                r3 = 256(0x100, float:3.59E-43)
                r25 = r10
                r24 = r18
                r4 = r20
                r10 = r33
                r28 = r34
                r26 = r42
                r29 = r43
                r27 = r46
                r31 = r47
                r3 = 0
                r20 = r6
                r18 = r15
                r6 = r57
                r15 = 256(0x100, float:3.59E-43)
                goto L_0x08fc
            L_0x06c3:
                r56 = r3
                r20 = r4
                r57 = r6
                r55 = r10
                r23 = r35
                r22 = r36
                r21 = r37
                r6 = r38
                r18 = r39
                r10 = r40
                r3 = r49
                r32 = r50
                r33 = r52
                r4 = 8
                kotlinx.serialization.internal.h0 r0 = kotlinx.serialization.internal.h0.f43520a
                r31 = r3
                r4 = r51
                r3 = 7
                java.lang.Object r51 = r2.p(r1, r3, r0, r4)
                r0 = 128(0x80, float:1.794E-43)
                r25 = r10
                r24 = r18
                r4 = r20
                r0 = r31
                r10 = r33
                r28 = r34
                r26 = r42
                r29 = r43
                r27 = r46
                r31 = r47
                r3 = 0
                r20 = r6
                r18 = r15
                r6 = r57
                r15 = 128(0x80, float:1.794E-43)
                goto L_0x08fc
            L_0x070b:
                r56 = r3
                r20 = r4
                r57 = r6
                r55 = r10
                r23 = r35
                r22 = r36
                r21 = r37
                r6 = r38
                r18 = r39
                r10 = r40
                r31 = r49
                r32 = r50
                r4 = r51
                r33 = r52
                r3 = 7
                kotlinx.serialization.internal.x1 r0 = new kotlinx.serialization.internal.x1
                kotlin.reflect.d r3 = kotlin.jvm.internal.n0.b(r45)
                kotlinx.serialization.internal.e2 r4 = kotlinx.serialization.internal.e2.f43502a
                r0.<init>(r3, r4)
                r3 = r43
                r4 = 6
                java.lang.Object r3 = r2.p(r1, r4, r0, r3)
                r0 = 64
                r29 = r3
                r25 = r10
                r24 = r18
                r4 = r20
                r0 = r31
                r10 = r33
                r28 = r34
                r26 = r42
                r27 = r46
                r31 = r47
                r3 = 0
                r20 = r6
                r18 = r15
                r6 = r57
                r15 = 64
                goto L_0x08fc
            L_0x075b:
                r56 = r3
                r20 = r4
                r57 = r6
                r55 = r10
                r23 = r35
                r22 = r36
                r21 = r37
                r6 = r38
                r18 = r39
                r10 = r40
                r3 = r43
                r31 = r49
                r32 = r50
                r33 = r52
                r4 = 6
                kotlinx.serialization.internal.e2 r0 = kotlinx.serialization.internal.e2.f43502a
                r29 = r3
                r4 = r34
                r3 = 5
                java.lang.Object r34 = r2.p(r1, r3, r0, r4)
                r0 = 32
                r25 = r10
                r24 = r18
                r4 = r20
                r0 = r31
                r10 = r33
                r28 = r34
                r26 = r42
                r27 = r46
                r31 = r47
                r3 = 0
                r20 = r6
                r18 = r15
                r6 = r57
                r15 = 32
                goto L_0x08fc
            L_0x07a2:
                r56 = r3
                r20 = r4
                r57 = r6
                r55 = r10
                r4 = r34
                r23 = r35
                r22 = r36
                r21 = r37
                r6 = r38
                r18 = r39
                r10 = r40
                r29 = r43
                r31 = r49
                r32 = r50
                r33 = r52
                r3 = 5
                kotlinx.serialization.internal.e2 r0 = kotlinx.serialization.internal.e2.f43502a
                r28 = r4
                r3 = r46
                r4 = 4
                java.lang.Object r46 = r2.p(r1, r4, r0, r3)
                r25 = r10
                r24 = r18
                r4 = r20
                r0 = r31
                r10 = r33
                r26 = r42
                r27 = r46
                r31 = r47
                r3 = 0
                r20 = r6
                r18 = r15
                r6 = r57
                r15 = 16
                goto L_0x08fc
            L_0x07e7:
                r56 = r3
                r20 = r4
                r57 = r6
                r55 = r10
                r28 = r34
                r23 = r35
                r22 = r36
                r21 = r37
                r6 = r38
                r18 = r39
                r10 = r40
                r29 = r43
                r3 = r46
                r31 = r49
                r32 = r50
                r33 = r52
                r4 = 4
                kotlinx.serialization.internal.e2 r0 = kotlinx.serialization.internal.e2.f43502a
                r27 = r3
                r4 = r42
                r3 = 3
                java.lang.Object r42 = r2.p(r1, r3, r0, r4)
                r25 = r10
                r24 = r18
                r4 = r20
                r0 = r31
                r10 = r33
                r26 = r42
                r31 = r47
                r3 = 0
                r20 = r6
                r18 = r15
                r6 = r57
                r15 = 8
                goto L_0x08fc
            L_0x082c:
                r56 = r3
                r20 = r4
                r57 = r6
                r55 = r10
                r28 = r34
                r23 = r35
                r22 = r36
                r21 = r37
                r6 = r38
                r18 = r39
                r10 = r40
                r4 = r42
                r29 = r43
                r27 = r46
                r31 = r49
                r32 = r50
                r33 = r52
                r3 = 3
                kotlinx.serialization.internal.e2 r0 = kotlinx.serialization.internal.e2.f43502a
                r26 = r4
                r3 = r47
                r4 = 2
                java.lang.Object r47 = r2.p(r1, r4, r0, r3)
                r25 = r10
                r24 = r18
                r4 = r20
                r0 = r31
                r10 = r33
                r31 = r47
                r3 = 0
                r20 = r6
                r18 = r15
                r6 = r57
                r15 = 4
                goto L_0x08fc
            L_0x0870:
                r56 = r3
                r20 = r4
                r57 = r6
                r55 = r10
                r28 = r34
                r23 = r35
                r22 = r36
                r21 = r37
                r6 = r38
                r18 = r39
                r10 = r40
                r26 = r42
                r29 = r43
                r27 = r46
                r3 = r47
                r31 = r49
                r32 = r50
                r33 = r52
                r4 = 2
                kotlinx.serialization.internal.e2 r0 = kotlinx.serialization.internal.e2.f43502a
                r24 = r3
                r4 = r48
                r3 = 1
                java.lang.Object r48 = r2.p(r1, r3, r0, r4)
                r25 = r10
                r4 = r20
                r0 = r31
                r10 = r33
                r3 = 0
                r20 = r6
                r31 = r24
                r6 = r57
                r24 = r18
                r18 = r15
                r15 = 2
                goto L_0x08fc
            L_0x08b5:
                r56 = r3
                r20 = r4
                r57 = r6
                r55 = r10
                r28 = r34
                r23 = r35
                r22 = r36
                r21 = r37
                r6 = r38
                r18 = r39
                r10 = r40
                r26 = r42
                r29 = r43
                r27 = r46
                r24 = r47
                r4 = r48
                r31 = r49
                r32 = r50
                r33 = r52
                r3 = 1
                kotlinx.serialization.internal.e2 r0 = kotlinx.serialization.internal.e2.f43502a
                r25 = r4
                r4 = r53
                r3 = 0
                java.lang.Object r53 = r2.p(r1, r3, r0, r4)
                r4 = r20
                r48 = r25
                r0 = r31
                r20 = r6
                r25 = r10
                r31 = r24
                r10 = r33
                r6 = r57
                r24 = r18
                r18 = r15
                r15 = 1
            L_0x08fc:
                r15 = r41 | r15
                r52 = r10
                r41 = r15
                r15 = r18
                r18 = r24
                r10 = r55
                r24 = r0
                r0 = r54
                goto L_0x094a
            L_0x090d:
                r56 = r3
                r20 = r4
                r57 = r6
                r55 = r10
                r28 = r34
                r23 = r35
                r22 = r36
                r21 = r37
                r6 = r38
                r18 = r39
                r10 = r40
                r26 = r42
                r29 = r43
                r27 = r46
                r24 = r47
                r25 = r48
                r31 = r49
                r32 = r50
                r33 = r52
                r4 = r53
                r3 = 0
                r4 = r20
                r0 = r54
                r44 = 0
                r20 = r6
                r25 = r10
                r10 = r55
                r6 = r57
                r91 = r31
                r31 = r24
                r24 = r91
            L_0x094a:
                kotlin.Unit r33 = kotlin.Unit.f39065a
                r39 = r18
                r38 = r20
                r37 = r21
                r36 = r22
                r35 = r23
                r49 = r24
                r40 = r25
                r42 = r26
                r46 = r27
                r34 = r28
                r43 = r29
                r47 = r31
                r50 = r32
                r3 = r56
                goto L_0x0160
            L_0x096a:
                r56 = r3
                r20 = r4
                r57 = r6
                r55 = r10
                r28 = r34
                r23 = r35
                r22 = r36
                r21 = r37
                r6 = r38
                r18 = r39
                r10 = r40
                r26 = r42
                r29 = r43
                r27 = r46
                r24 = r47
                r25 = r48
                r31 = r49
                r32 = r50
                r33 = r52
                r4 = r53
                r19 = r8
                r16 = r10
                r3 = r12
                r0 = r13
                r17 = r18
                r30 = r26
                r8 = r27
                r27 = r28
                r26 = r29
                r13 = r32
                r58 = r41
                r12 = r54
                r10 = r4
                r18 = r6
                r4 = r11
                r6 = r31
                r31 = r20
                r20 = r21
                r21 = r22
                r22 = r23
                r23 = r33
                r33 = r57
            L_0x09ba:
                r2.c(r1)
                com.sumsub.sentry.Device r1 = new com.sumsub.sentry.Device
                r57 = r1
                r59 = r10
                java.lang.String r59 = (java.lang.String) r59
                r60 = r25
                java.lang.String r60 = (java.lang.String) r60
                r61 = r24
                java.lang.String r61 = (java.lang.String) r61
                r62 = r30
                java.lang.String r62 = (java.lang.String) r62
                r63 = r8
                java.lang.String r63 = (java.lang.String) r63
                r64 = r27
                java.lang.String r64 = (java.lang.String) r64
                r65 = r26
                java.lang.String[] r65 = (java.lang.String[]) r65
                r66 = r51
                java.lang.Float r66 = (java.lang.Float) r66
                r67 = r6
                java.lang.Boolean r67 = (java.lang.Boolean) r67
                r68 = r13
                java.lang.Boolean r68 = (java.lang.Boolean) r68
                r69 = r23
                com.sumsub.sentry.Device$DeviceOrientation r69 = (com.sumsub.sentry.Device.DeviceOrientation) r69
                r70 = r12
                java.lang.Boolean r70 = (java.lang.Boolean) r70
                r71 = r22
                java.lang.Long r71 = (java.lang.Long) r71
                r72 = r21
                java.lang.Long r72 = (java.lang.Long) r72
                r73 = r20
                java.lang.Long r73 = (java.lang.Long) r73
                r74 = r18
                java.lang.Boolean r74 = (java.lang.Boolean) r74
                r75 = r55
                java.lang.Long r75 = (java.lang.Long) r75
                r76 = r17
                java.lang.Long r76 = (java.lang.Long) r76
                r77 = r16
                java.lang.Long r77 = (java.lang.Long) r77
                r78 = r9
                java.lang.Long r78 = (java.lang.Long) r78
                r79 = r19
                java.lang.Integer r79 = (java.lang.Integer) r79
                r80 = r5
                java.lang.Integer r80 = (java.lang.Integer) r80
                r81 = r7
                java.lang.Float r81 = (java.lang.Float) r81
                r82 = r31
                java.lang.Integer r82 = (java.lang.Integer) r82
                r83 = r15
                java.util.Date r83 = (java.util.Date) r83
                r84 = r4
                java.lang.String r84 = (java.lang.String) r84
                r85 = r56
                java.lang.String r85 = (java.lang.String) r85
                r86 = r14
                java.lang.String r86 = (java.lang.String) r86
                r87 = r33
                java.lang.String r87 = (java.lang.String) r87
                r88 = r0
                java.lang.String r88 = (java.lang.String) r88
                r89 = r3
                java.lang.Float r89 = (java.lang.Float) r89
                r90 = 0
                r57.<init>((int) r58, (java.lang.String) r59, (java.lang.String) r60, (java.lang.String) r61, (java.lang.String) r62, (java.lang.String) r63, (java.lang.String) r64, (java.lang.String[]) r65, (java.lang.Float) r66, (java.lang.Boolean) r67, (java.lang.Boolean) r68, (com.sumsub.sentry.Device.DeviceOrientation) r69, (java.lang.Boolean) r70, (java.lang.Long) r71, (java.lang.Long) r72, (java.lang.Long) r73, (java.lang.Boolean) r74, (java.lang.Long) r75, (java.lang.Long) r76, (java.lang.Long) r77, (java.lang.Long) r78, (java.lang.Integer) r79, (java.lang.Integer) r80, (java.lang.Float) r81, (java.lang.Integer) r82, (java.util.Date) r83, (java.lang.String) r84, (java.lang.String) r85, (java.lang.String) r86, (java.lang.String) r87, (java.lang.String) r88, (java.lang.Float) r89, (kotlinx.serialization.internal.z1) r90)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.Device.a.deserialize(yn.e):com.sumsub.sentry.Device");
        }

        @NotNull
        public c<?>[] childSerializers() {
            e2 e2Var = e2.f43502a;
            h0 h0Var = h0.f43520a;
            i iVar = i.f43529a;
            b1 b1Var = b1.f43468a;
            r0 r0Var = r0.f43577a;
            return new c[]{xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(new x1(n0.b(String.class), e2Var)), xn.a.t(h0Var), xn.a.t(iVar), xn.a.t(iVar), xn.a.t(DeviceOrientation.a.f32716a), xn.a.t(iVar), xn.a.t(b1Var), xn.a.t(b1Var), xn.a.t(b1Var), xn.a.t(iVar), xn.a.t(b1Var), xn.a.t(b1Var), xn.a.t(b1Var), xn.a.t(b1Var), xn.a.t(r0Var), xn.a.t(r0Var), xn.a.t(h0Var), xn.a.t(r0Var), xn.a.t(new wn.a(n0.b(Date.class), (c) null, new c[0])), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(h0Var)};
        }

        @NotNull
        public f getDescriptor() {
            return f32719b;
        }

        @NotNull
        public c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull Device device) {
            f descriptor = getDescriptor();
            d b10 = fVar.b(descriptor);
            Device.a(device, b10, descriptor);
            b10.c(descriptor);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001R\u0014\u0010\u0006\u001a\u00020\u00058\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/sumsub/sentry/Device$b;", "", "Lwn/c;", "Lcom/sumsub/sentry/Device;", "serializer", "", "TYPE", "Ljava/lang/String;", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c<Device> serializer() {
            return a.f32718a;
        }
    }

    public Device() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String[]) null, (Float) null, (Boolean) null, (Boolean) null, (DeviceOrientation) null, (Boolean) null, (Long) null, (Long) null, (Long) null, (Boolean) null, (Long) null, (Long) null, (Long) null, (Long) null, (Integer) null, (Integer) null, (Float) null, (Integer) null, (Date) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Float) null, Integer.MAX_VALUE, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ Device(int i10, String str, String str2, String str3, String str4, String str5, String str6, String[] strArr, Float f10, Boolean bool, Boolean bool2, DeviceOrientation deviceOrientation, Boolean bool3, Long l10, Long l11, Long l12, Boolean bool4, Long l13, Long l14, Long l15, Long l16, Integer num, Integer num2, Float f11, Integer num3, Date date, String str7, String str8, String str9, String str10, String str11, Float f12, z1 z1Var) {
        int i11 = i10;
        if ((i11 & 0) != 0) {
            p1.a(i10, 0, a.f32718a.getDescriptor());
        }
        if ((i11 & 1) == 0) {
            this.f32690a = null;
        } else {
            this.f32690a = str;
        }
        if ((i11 & 2) == 0) {
            this.f32691b = null;
        } else {
            this.f32691b = str2;
        }
        if ((i11 & 4) == 0) {
            this.f32692c = null;
        } else {
            this.f32692c = str3;
        }
        if ((i11 & 8) == 0) {
            this.f32693d = null;
        } else {
            this.f32693d = str4;
        }
        if ((i11 & 16) == 0) {
            this.f32694e = null;
        } else {
            this.f32694e = str5;
        }
        if ((i11 & 32) == 0) {
            this.f32695f = null;
        } else {
            this.f32695f = str6;
        }
        if ((i11 & 64) == 0) {
            this.f32696g = null;
        } else {
            this.f32696g = strArr;
        }
        if ((i11 & 128) == 0) {
            this.f32697h = null;
        } else {
            this.f32697h = f10;
        }
        if ((i11 & 256) == 0) {
            this.f32698i = null;
        } else {
            this.f32698i = bool;
        }
        if ((i11 & 512) == 0) {
            this.f32699j = null;
        } else {
            this.f32699j = bool2;
        }
        if ((i11 & 1024) == 0) {
            this.f32700k = null;
        } else {
            this.f32700k = deviceOrientation;
        }
        if ((i11 & 2048) == 0) {
            this.f32701l = null;
        } else {
            this.f32701l = bool3;
        }
        if ((i11 & 4096) == 0) {
            this.f32702m = null;
        } else {
            this.f32702m = l10;
        }
        if ((i11 & 8192) == 0) {
            this.f32703n = null;
        } else {
            this.f32703n = l11;
        }
        if ((i11 & 16384) == 0) {
            this.f32704o = null;
        } else {
            this.f32704o = l12;
        }
        if ((32768 & i11) == 0) {
            this.f32705p = null;
        } else {
            this.f32705p = bool4;
        }
        if ((65536 & i11) == 0) {
            this.f32706q = null;
        } else {
            this.f32706q = l13;
        }
        if ((131072 & i11) == 0) {
            this.f32707r = null;
        } else {
            this.f32707r = l14;
        }
        if ((262144 & i11) == 0) {
            this.f32708s = null;
        } else {
            this.f32708s = l15;
        }
        if ((524288 & i11) == 0) {
            this.f32709t = null;
        } else {
            this.f32709t = l16;
        }
        if ((1048576 & i11) == 0) {
            this.f32710u = null;
        } else {
            this.f32710u = num;
        }
        if ((2097152 & i11) == 0) {
            this.f32711v = null;
        } else {
            this.f32711v = num2;
        }
        if ((4194304 & i11) == 0) {
            this.f32712w = null;
        } else {
            this.f32712w = f11;
        }
        if ((8388608 & i11) == 0) {
            this.f32713x = null;
        } else {
            this.f32713x = num3;
        }
        if ((16777216 & i11) == 0) {
            this.f32714y = null;
        } else {
            this.f32714y = date;
        }
        if ((33554432 & i11) == 0) {
            this.f32715z = null;
        } else {
            this.f32715z = str7;
        }
        if ((67108864 & i11) == 0) {
            this.A = null;
        } else {
            this.A = str8;
        }
        if ((134217728 & i11) == 0) {
            this.B = null;
        } else {
            this.B = str9;
        }
        if ((268435456 & i11) == 0) {
            this.C = null;
        } else {
            this.C = str10;
        }
        if ((536870912 & i11) == 0) {
            this.D = null;
        } else {
            this.D = str11;
        }
        if ((i11 & 1073741824) == 0) {
            this.E = null;
        } else {
            this.E = f12;
        }
    }

    public static /* synthetic */ void B() {
    }

    public static /* synthetic */ void D() {
    }

    public static /* synthetic */ void F() {
    }

    public static /* synthetic */ void H() {
    }

    public static /* synthetic */ void J() {
    }

    public static /* synthetic */ void L() {
    }

    public static /* synthetic */ void N() {
    }

    public static /* synthetic */ void P() {
    }

    public static /* synthetic */ void R() {
    }

    public static /* synthetic */ void T() {
    }

    public static /* synthetic */ void V() {
    }

    public static /* synthetic */ void X() {
    }

    public static /* synthetic */ void Z() {
    }

    public static final void a(@NotNull Device device, @NotNull d dVar, @NotNull f fVar) {
        boolean z10 = false;
        if (dVar.z(fVar, 0) || device.f32690a != null) {
            dVar.i(fVar, 0, e2.f43502a, device.f32690a);
        }
        if (dVar.z(fVar, 1) || device.f32691b != null) {
            dVar.i(fVar, 1, e2.f43502a, device.f32691b);
        }
        if (dVar.z(fVar, 2) || device.f32692c != null) {
            dVar.i(fVar, 2, e2.f43502a, device.f32692c);
        }
        if (dVar.z(fVar, 3) || device.f32693d != null) {
            dVar.i(fVar, 3, e2.f43502a, device.f32693d);
        }
        if (dVar.z(fVar, 4) || device.f32694e != null) {
            dVar.i(fVar, 4, e2.f43502a, device.f32694e);
        }
        if (dVar.z(fVar, 5) || device.f32695f != null) {
            dVar.i(fVar, 5, e2.f43502a, device.f32695f);
        }
        if (dVar.z(fVar, 6) || device.f32696g != null) {
            dVar.i(fVar, 6, new x1(n0.b(String.class), e2.f43502a), device.f32696g);
        }
        if (dVar.z(fVar, 7) || device.f32697h != null) {
            dVar.i(fVar, 7, h0.f43520a, device.f32697h);
        }
        if (dVar.z(fVar, 8) || device.f32698i != null) {
            dVar.i(fVar, 8, i.f43529a, device.f32698i);
        }
        if (dVar.z(fVar, 9) || device.f32699j != null) {
            dVar.i(fVar, 9, i.f43529a, device.f32699j);
        }
        if (dVar.z(fVar, 10) || device.f32700k != null) {
            dVar.i(fVar, 10, DeviceOrientation.a.f32716a, device.f32700k);
        }
        if (dVar.z(fVar, 11) || device.f32701l != null) {
            dVar.i(fVar, 11, i.f43529a, device.f32701l);
        }
        if (dVar.z(fVar, 12) || device.f32702m != null) {
            dVar.i(fVar, 12, b1.f43468a, device.f32702m);
        }
        if (dVar.z(fVar, 13) || device.f32703n != null) {
            dVar.i(fVar, 13, b1.f43468a, device.f32703n);
        }
        if (dVar.z(fVar, 14) || device.f32704o != null) {
            dVar.i(fVar, 14, b1.f43468a, device.f32704o);
        }
        if (dVar.z(fVar, 15) || device.f32705p != null) {
            dVar.i(fVar, 15, i.f43529a, device.f32705p);
        }
        if (dVar.z(fVar, 16) || device.f32706q != null) {
            dVar.i(fVar, 16, b1.f43468a, device.f32706q);
        }
        if (dVar.z(fVar, 17) || device.f32707r != null) {
            dVar.i(fVar, 17, b1.f43468a, device.f32707r);
        }
        if (dVar.z(fVar, 18) || device.f32708s != null) {
            dVar.i(fVar, 18, b1.f43468a, device.f32708s);
        }
        if (dVar.z(fVar, 19) || device.f32709t != null) {
            dVar.i(fVar, 19, b1.f43468a, device.f32709t);
        }
        if (dVar.z(fVar, 20) || device.f32710u != null) {
            dVar.i(fVar, 20, r0.f43577a, device.f32710u);
        }
        if (dVar.z(fVar, 21) || device.f32711v != null) {
            dVar.i(fVar, 21, r0.f43577a, device.f32711v);
        }
        if (dVar.z(fVar, 22) || device.f32712w != null) {
            dVar.i(fVar, 22, h0.f43520a, device.f32712w);
        }
        if (dVar.z(fVar, 23) || device.f32713x != null) {
            dVar.i(fVar, 23, r0.f43577a, device.f32713x);
        }
        if (dVar.z(fVar, 24) || device.f32714y != null) {
            dVar.i(fVar, 24, new wn.a(n0.b(Date.class), (c) null, new c[0]), device.f32714y);
        }
        if (dVar.z(fVar, 25) || device.f32715z != null) {
            dVar.i(fVar, 25, e2.f43502a, device.f32715z);
        }
        if (dVar.z(fVar, 26) || device.A != null) {
            dVar.i(fVar, 26, e2.f43502a, device.A);
        }
        if (dVar.z(fVar, 27) || device.B != null) {
            dVar.i(fVar, 27, e2.f43502a, device.B);
        }
        if (dVar.z(fVar, 28) || device.C != null) {
            dVar.i(fVar, 28, e2.f43502a, device.C);
        }
        if (dVar.z(fVar, 29) || device.D != null) {
            dVar.i(fVar, 29, e2.f43502a, device.D);
        }
        if (dVar.z(fVar, 30) || device.E != null) {
            z10 = true;
        }
        if (z10) {
            dVar.i(fVar, 30, h0.f43520a, device.E);
        }
    }

    public static /* synthetic */ void b() {
    }

    public static /* synthetic */ void b0() {
    }

    public static /* synthetic */ void d() {
    }

    public static /* synthetic */ void d0() {
    }

    public static /* synthetic */ void f() {
    }

    public static /* synthetic */ void f0() {
    }

    public static /* synthetic */ void h() {
    }

    public static /* synthetic */ void h0() {
    }

    public static /* synthetic */ void j() {
    }

    public static /* synthetic */ void j0() {
    }

    public static /* synthetic */ void l() {
    }

    public static /* synthetic */ void n() {
    }

    public static /* synthetic */ void p() {
    }

    public static /* synthetic */ void r() {
    }

    public static /* synthetic */ void t() {
    }

    public static /* synthetic */ void v() {
    }

    public static /* synthetic */ void x() {
    }

    public static /* synthetic */ void z() {
    }

    public final String A() {
        return this.C;
    }

    public final String C() {
        return this.f32691b;
    }

    public final Long E() {
        return this.f32702m;
    }

    public final String G() {
        return this.f32694e;
    }

    public final String I() {
        return this.f32695f;
    }

    public final String K() {
        return this.f32690a;
    }

    public final DeviceOrientation M() {
        return this.f32700k;
    }

    public final Float O() {
        return this.f32712w;
    }

    public final Integer Q() {
        return this.f32713x;
    }

    public final Integer S() {
        return this.f32711v;
    }

    public final Integer U() {
        return this.f32710u;
    }

    public final Long W() {
        return this.f32706q;
    }

    public final String Y() {
        return this.f32715z;
    }

    public final Long a0() {
        return this.f32704o;
    }

    public final void b(Boolean bool) {
        this.f32705p = bool;
    }

    public final Float c() {
        return this.f32697h;
    }

    public final Boolean c0() {
        return this.f32698i;
    }

    public final void d(Boolean bool) {
        this.f32701l = bool;
    }

    public final void e(Long l10) {
        this.f32702m = l10;
    }

    public final Boolean e0() {
        return this.f32705p;
    }

    public final void f(Long l10) {
        this.f32706q = l10;
    }

    public final Date g() {
        return this.f32714y;
    }

    public final Boolean g0() {
        return this.f32699j;
    }

    public final String i() {
        return this.f32692c;
    }

    public final Boolean i0() {
        return this.f32701l;
    }

    public final String k() {
        return this.D;
    }

    public final Long m() {
        return this.f32709t;
    }

    public final Long o() {
        return this.f32708s;
    }

    public final String q() {
        return this.f32693d;
    }

    public final Long s() {
        return this.f32703n;
    }

    public final Long u() {
        return this.f32707r;
    }

    public final String w() {
        return this.A;
    }

    public final String y() {
        return this.B;
    }

    public Device(String str, String str2, String str3, String str4, String str5, String str6, String[] strArr, Float f10, Boolean bool, Boolean bool2, DeviceOrientation deviceOrientation, Boolean bool3, Long l10, Long l11, Long l12, Boolean bool4, Long l13, Long l14, Long l15, Long l16, Integer num, Integer num2, Float f11, Integer num3, Date date, String str7, String str8, String str9, String str10, String str11, Float f12) {
        this.f32690a = str;
        this.f32691b = str2;
        this.f32692c = str3;
        this.f32693d = str4;
        this.f32694e = str5;
        this.f32695f = str6;
        this.f32696g = strArr;
        this.f32697h = f10;
        this.f32698i = bool;
        this.f32699j = bool2;
        this.f32700k = deviceOrientation;
        this.f32701l = bool3;
        this.f32702m = l10;
        this.f32703n = l11;
        this.f32704o = l12;
        this.f32705p = bool4;
        this.f32706q = l13;
        this.f32707r = l14;
        this.f32708s = l15;
        this.f32709t = l16;
        this.f32710u = num;
        this.f32711v = num2;
        this.f32712w = f11;
        this.f32713x = num3;
        this.f32714y = date;
        this.f32715z = str7;
        this.A = str8;
        this.B = str9;
        this.C = str10;
        this.D = str11;
        this.E = f12;
    }

    public final String[] a() {
        return this.f32696g;
    }

    public final void b(Long l10) {
        this.f32708s = l10;
    }

    public final void c(Boolean bool) {
        this.f32699j = bool;
    }

    public final void d(Long l10) {
        this.f32707r = l10;
    }

    public final void e(String str) {
        this.f32715z = str;
    }

    public final void a(String[] strArr) {
        this.f32696g = strArr;
    }

    public final void b(Integer num) {
        this.f32711v = num;
    }

    public final void c(Long l10) {
        this.f32703n = l10;
    }

    public final void d(String str) {
        this.C = str;
    }

    public final Float e() {
        return this.E;
    }

    public final void a(Float f10) {
        this.f32697h = f10;
    }

    public final void b(String str) {
        this.A = str;
    }

    public final void c(Integer num) {
        this.f32710u = num;
    }

    public final void a(Boolean bool) {
        this.f32698i = bool;
    }

    public final void b(Float f10) {
        this.E = f10;
    }

    public final void c(Float f10) {
        this.f32712w = f10;
    }

    public final void a(Long l10) {
        this.f32709t = l10;
    }

    public final void c(String str) {
        this.B = str;
    }

    public final void a(Integer num) {
        this.f32713x = num;
    }

    public final void a(Date date) {
        this.f32714y = date;
    }

    public final void a(String str) {
        this.D = str;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ Device(java.lang.String r33, java.lang.String r34, java.lang.String r35, java.lang.String r36, java.lang.String r37, java.lang.String r38, java.lang.String[] r39, java.lang.Float r40, java.lang.Boolean r41, java.lang.Boolean r42, com.sumsub.sentry.Device.DeviceOrientation r43, java.lang.Boolean r44, java.lang.Long r45, java.lang.Long r46, java.lang.Long r47, java.lang.Boolean r48, java.lang.Long r49, java.lang.Long r50, java.lang.Long r51, java.lang.Long r52, java.lang.Integer r53, java.lang.Integer r54, java.lang.Float r55, java.lang.Integer r56, java.util.Date r57, java.lang.String r58, java.lang.String r59, java.lang.String r60, java.lang.String r61, java.lang.String r62, java.lang.Float r63, int r64, kotlin.jvm.internal.DefaultConstructorMarker r65) {
        /*
            r32 = this;
            r0 = r64
            r1 = r0 & 1
            if (r1 == 0) goto L_0x0008
            r1 = 0
            goto L_0x000a
        L_0x0008:
            r1 = r33
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = 0
            goto L_0x0012
        L_0x0010:
            r3 = r34
        L_0x0012:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0018
            r4 = 0
            goto L_0x001a
        L_0x0018:
            r4 = r35
        L_0x001a:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x0020
            r5 = 0
            goto L_0x0022
        L_0x0020:
            r5 = r36
        L_0x0022:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0028
            r6 = 0
            goto L_0x002a
        L_0x0028:
            r6 = r37
        L_0x002a:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x0030
            r7 = 0
            goto L_0x0032
        L_0x0030:
            r7 = r38
        L_0x0032:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0038
            r8 = 0
            goto L_0x003a
        L_0x0038:
            r8 = r39
        L_0x003a:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x0040
            r9 = 0
            goto L_0x0042
        L_0x0040:
            r9 = r40
        L_0x0042:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x0048
            r10 = 0
            goto L_0x004a
        L_0x0048:
            r10 = r41
        L_0x004a:
            r11 = r0 & 512(0x200, float:7.175E-43)
            if (r11 == 0) goto L_0x0050
            r11 = 0
            goto L_0x0052
        L_0x0050:
            r11 = r42
        L_0x0052:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L_0x0058
            r12 = 0
            goto L_0x005a
        L_0x0058:
            r12 = r43
        L_0x005a:
            r13 = r0 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L_0x0060
            r13 = 0
            goto L_0x0062
        L_0x0060:
            r13 = r44
        L_0x0062:
            r14 = r0 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L_0x0068
            r14 = 0
            goto L_0x006a
        L_0x0068:
            r14 = r45
        L_0x006a:
            r15 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r15 == 0) goto L_0x0070
            r15 = 0
            goto L_0x0072
        L_0x0070:
            r15 = r46
        L_0x0072:
            r2 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r2 == 0) goto L_0x0078
            r2 = 0
            goto L_0x007a
        L_0x0078:
            r2 = r47
        L_0x007a:
            r16 = 32768(0x8000, float:4.5918E-41)
            r16 = r0 & r16
            if (r16 == 0) goto L_0x0084
            r16 = 0
            goto L_0x0086
        L_0x0084:
            r16 = r48
        L_0x0086:
            r17 = 65536(0x10000, float:9.18355E-41)
            r17 = r0 & r17
            if (r17 == 0) goto L_0x008f
            r17 = 0
            goto L_0x0091
        L_0x008f:
            r17 = r49
        L_0x0091:
            r18 = 131072(0x20000, float:1.83671E-40)
            r18 = r0 & r18
            if (r18 == 0) goto L_0x009a
            r18 = 0
            goto L_0x009c
        L_0x009a:
            r18 = r50
        L_0x009c:
            r19 = 262144(0x40000, float:3.67342E-40)
            r19 = r0 & r19
            if (r19 == 0) goto L_0x00a5
            r19 = 0
            goto L_0x00a7
        L_0x00a5:
            r19 = r51
        L_0x00a7:
            r20 = 524288(0x80000, float:7.34684E-40)
            r20 = r0 & r20
            if (r20 == 0) goto L_0x00b0
            r20 = 0
            goto L_0x00b2
        L_0x00b0:
            r20 = r52
        L_0x00b2:
            r21 = 1048576(0x100000, float:1.469368E-39)
            r21 = r0 & r21
            if (r21 == 0) goto L_0x00bb
            r21 = 0
            goto L_0x00bd
        L_0x00bb:
            r21 = r53
        L_0x00bd:
            r22 = 2097152(0x200000, float:2.938736E-39)
            r22 = r0 & r22
            if (r22 == 0) goto L_0x00c6
            r22 = 0
            goto L_0x00c8
        L_0x00c6:
            r22 = r54
        L_0x00c8:
            r23 = 4194304(0x400000, float:5.877472E-39)
            r23 = r0 & r23
            if (r23 == 0) goto L_0x00d1
            r23 = 0
            goto L_0x00d3
        L_0x00d1:
            r23 = r55
        L_0x00d3:
            r24 = 8388608(0x800000, float:1.17549435E-38)
            r24 = r0 & r24
            if (r24 == 0) goto L_0x00dc
            r24 = 0
            goto L_0x00de
        L_0x00dc:
            r24 = r56
        L_0x00de:
            r25 = 16777216(0x1000000, float:2.3509887E-38)
            r25 = r0 & r25
            if (r25 == 0) goto L_0x00e7
            r25 = 0
            goto L_0x00e9
        L_0x00e7:
            r25 = r57
        L_0x00e9:
            r26 = 33554432(0x2000000, float:9.403955E-38)
            r26 = r0 & r26
            if (r26 == 0) goto L_0x00f2
            r26 = 0
            goto L_0x00f4
        L_0x00f2:
            r26 = r58
        L_0x00f4:
            r27 = 67108864(0x4000000, float:1.5046328E-36)
            r27 = r0 & r27
            if (r27 == 0) goto L_0x00fd
            r27 = 0
            goto L_0x00ff
        L_0x00fd:
            r27 = r59
        L_0x00ff:
            r28 = 134217728(0x8000000, float:3.85186E-34)
            r28 = r0 & r28
            if (r28 == 0) goto L_0x0108
            r28 = 0
            goto L_0x010a
        L_0x0108:
            r28 = r60
        L_0x010a:
            r29 = 268435456(0x10000000, float:2.5243549E-29)
            r29 = r0 & r29
            if (r29 == 0) goto L_0x0113
            r29 = 0
            goto L_0x0115
        L_0x0113:
            r29 = r61
        L_0x0115:
            r30 = 536870912(0x20000000, float:1.0842022E-19)
            r30 = r0 & r30
            if (r30 == 0) goto L_0x011e
            r30 = 0
            goto L_0x0120
        L_0x011e:
            r30 = r62
        L_0x0120:
            r31 = 1073741824(0x40000000, float:2.0)
            r0 = r0 & r31
            if (r0 == 0) goto L_0x0128
            r0 = 0
            goto L_0x012a
        L_0x0128:
            r0 = r63
        L_0x012a:
            r33 = r32
            r34 = r1
            r35 = r3
            r36 = r4
            r37 = r5
            r38 = r6
            r39 = r7
            r40 = r8
            r41 = r9
            r42 = r10
            r43 = r11
            r44 = r12
            r45 = r13
            r46 = r14
            r47 = r15
            r48 = r2
            r49 = r16
            r50 = r17
            r51 = r18
            r52 = r19
            r53 = r20
            r54 = r21
            r55 = r22
            r56 = r23
            r57 = r24
            r58 = r25
            r59 = r26
            r60 = r27
            r61 = r28
            r62 = r29
            r63 = r30
            r64 = r0
            r33.<init>(r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.Device.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String[], java.lang.Float, java.lang.Boolean, java.lang.Boolean, com.sumsub.sentry.Device$DeviceOrientation, java.lang.Boolean, java.lang.Long, java.lang.Long, java.lang.Long, java.lang.Boolean, java.lang.Long, java.lang.Long, java.lang.Long, java.lang.Long, java.lang.Integer, java.lang.Integer, java.lang.Float, java.lang.Integer, java.util.Date, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Float, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public Device(@org.jetbrains.annotations.NotNull com.sumsub.sentry.Device r37) {
        /*
            r36 = this;
            r0 = r37
            java.lang.String r1 = r0.f32690a
            java.lang.String r2 = r0.f32691b
            java.lang.String r3 = r0.f32692c
            java.lang.String r4 = r0.f32693d
            java.lang.String r5 = r0.f32694e
            java.lang.String r6 = r0.f32695f
            java.lang.Boolean r9 = r0.f32698i
            java.lang.Boolean r10 = r0.f32699j
            com.sumsub.sentry.Device$DeviceOrientation r11 = r0.f32700k
            java.lang.Boolean r12 = r0.f32701l
            java.lang.Long r13 = r0.f32702m
            java.lang.Long r14 = r0.f32703n
            java.lang.Long r15 = r0.f32704o
            java.lang.Boolean r8 = r0.f32705p
            java.lang.Long r7 = r0.f32706q
            r16 = r15
            java.lang.Long r15 = r0.f32707r
            r17 = r15
            java.lang.Long r15 = r0.f32708s
            r18 = r15
            java.lang.Long r15 = r0.f32709t
            r19 = r15
            java.lang.Integer r15 = r0.f32710u
            r20 = r15
            java.lang.Integer r15 = r0.f32711v
            r21 = r15
            java.lang.Float r15 = r0.f32712w
            r22 = r15
            java.lang.Integer r15 = r0.f32713x
            r23 = r7
            java.util.Date r7 = r0.f32714y
            r24 = 0
            if (r7 == 0) goto L_0x004b
            java.lang.Object r7 = r7.clone()
            r25 = r8
            goto L_0x004f
        L_0x004b:
            r25 = r8
            r7 = r24
        L_0x004f:
            boolean r8 = r7 instanceof java.util.Date
            if (r8 == 0) goto L_0x0058
            java.util.Date r7 = (java.util.Date) r7
            r26 = r7
            goto L_0x005a
        L_0x0058:
            r26 = r24
        L_0x005a:
            java.lang.String r8 = r0.A
            java.lang.String r7 = r0.D
            r27 = r15
            java.lang.Float r15 = r0.E
            r29 = r8
            java.lang.Float r8 = r0.f32697h
            r30 = r7
            java.lang.String[] r7 = r0.f32696g
            if (r7 == 0) goto L_0x0075
            java.lang.Object r7 = r7.clone()
            java.lang.String[] r7 = (java.lang.String[]) r7
            r31 = r15
            goto L_0x0079
        L_0x0075:
            r31 = r15
            r7 = r24
        L_0x0079:
            java.lang.String r15 = r0.C
            java.lang.String r0 = r0.f32715z
            r34 = r15
            if (r0 == 0) goto L_0x008d
            java.lang.StringBuffer r15 = new java.lang.StringBuffer
            r15.<init>(r0)
            java.lang.String r0 = r15.toString()
            r35 = r0
            goto L_0x008f
        L_0x008d:
            r35 = r24
        L_0x008f:
            r28 = 0
            r32 = 134217728(0x8000000, float:3.85186E-34)
            r33 = 0
            r0 = r36
            r24 = r25
            r25 = r22
            r22 = r21
            r21 = r20
            r20 = r19
            r19 = r18
            r18 = r17
            r15 = r16
            r16 = r24
            r17 = r23
            r23 = r25
            r24 = r27
            r25 = r26
            r26 = r35
            r27 = r29
            r29 = r34
            r0.<init>((java.lang.String) r1, (java.lang.String) r2, (java.lang.String) r3, (java.lang.String) r4, (java.lang.String) r5, (java.lang.String) r6, (java.lang.String[]) r7, (java.lang.Float) r8, (java.lang.Boolean) r9, (java.lang.Boolean) r10, (com.sumsub.sentry.Device.DeviceOrientation) r11, (java.lang.Boolean) r12, (java.lang.Long) r13, (java.lang.Long) r14, (java.lang.Long) r15, (java.lang.Boolean) r16, (java.lang.Long) r17, (java.lang.Long) r18, (java.lang.Long) r19, (java.lang.Long) r20, (java.lang.Integer) r21, (java.lang.Integer) r22, (java.lang.Float) r23, (java.lang.Integer) r24, (java.util.Date) r25, (java.lang.String) r26, (java.lang.String) r27, (java.lang.String) r28, (java.lang.String) r29, (java.lang.String) r30, (java.lang.Float) r31, (int) r32, (kotlin.jvm.internal.DefaultConstructorMarker) r33)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.Device.<init>(com.sumsub.sentry.Device):void");
    }
}
