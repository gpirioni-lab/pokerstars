package androidx.profileinstaller;

import java.util.Arrays;
import net.sf.scuba.smartcards.ISO7816;

public class o {

    /* renamed from: a  reason: collision with root package name */
    static final byte[] f6154a = {ISO7816.INS_DECREASE, 49, 53, 0};

    /* renamed from: b  reason: collision with root package name */
    static final byte[] f6155b = {ISO7816.INS_DECREASE, 49, ISO7816.INS_DECREASE, 0};

    /* renamed from: c  reason: collision with root package name */
    static final byte[] f6156c = {ISO7816.INS_DECREASE, ISO7816.INS_DECREASE, 57, 0};

    /* renamed from: d  reason: collision with root package name */
    static final byte[] f6157d = {ISO7816.INS_DECREASE, ISO7816.INS_DECREASE, 53, 0};

    /* renamed from: e  reason: collision with root package name */
    static final byte[] f6158e = {ISO7816.INS_DECREASE, ISO7816.INS_DECREASE, 49, 0};

    /* renamed from: f  reason: collision with root package name */
    static final byte[] f6159f = {ISO7816.INS_DECREASE, ISO7816.INS_DECREASE, 49, 0};

    /* renamed from: g  reason: collision with root package name */
    static final byte[] f6160g = {ISO7816.INS_DECREASE, ISO7816.INS_DECREASE, ISO7816.INS_INCREASE, 0};

    static String a(byte[] bArr) {
        if (!Arrays.equals(bArr, f6158e) && !Arrays.equals(bArr, f6157d)) {
            return "!";
        }
        return ":";
    }
}
