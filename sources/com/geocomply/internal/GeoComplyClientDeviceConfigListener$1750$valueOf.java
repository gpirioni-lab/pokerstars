package com.geocomply.internal;

import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.geocomply.client.getCode;
import net.sf.scuba.smartcards.ISO7816;
import net.sf.scuba.smartcards.ISOFileInfo;
import org.jmrtd.lds.CVCAFile;

public final class GeoComplyClientDeviceConfigListener$1750$valueOf extends GeoComplyClientDeviceConfigListener$1750$values {
    private static final byte[] ClientDeviceConfigListenerNotFoundException = {65, CVCAFile.CAR_TAG, 67, ISO7816.INS_REHABILITATE_CHV, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, ISOFileInfo.FCP_BYTE, 99, ISOFileInfo.FMD_BYTE, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, ISOFileInfo.FCI_BYTE, ISO7816.INS_MANAGE_CHANNEL, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, ISO7816.INS_DECREASE, 49, ISO7816.INS_INCREASE, 51, ISO7816.INS_DECREASE_STAMPED, 53, 54, 55, 56, 57, 43, 47};
    private static /* synthetic */ boolean get = true;
    private static final byte[] put = {65, CVCAFile.CAR_TAG, 67, ISO7816.INS_REHABILITATE_CHV, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, ISOFileInfo.FCP_BYTE, 99, ISOFileInfo.FMD_BYTE, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, ISOFileInfo.FCI_BYTE, ISO7816.INS_MANAGE_CHANNEL, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, ISO7816.INS_DECREASE, 49, ISO7816.INS_INCREASE, 51, ISO7816.INS_DECREASE_STAMPED, 53, 54, 55, 56, 57, 45, 95};
    public final boolean BuildConfig;
    public final boolean CancelReason;
    private int CustomFields;
    private int fromCode;
    private final byte[] getMessage;
    private final byte[] keySet;
    public final boolean values;

    static {
        Class cls = (Class) getCode.CancelReason((ViewConfiguration.getEdgeSlop() >> 16) + 63, (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 9476, (char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 12583));
    }

    public GeoComplyClientDeviceConfigListener$1750$valueOf(int i10, byte[] bArr) {
        boolean z10;
        boolean z11;
        byte[] bArr2;
        int i11;
        this.valueOf = bArr;
        boolean z12 = true;
        if ((i10 & 1) == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.BuildConfig = z10;
        if ((i10 & 2) == 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.CancelReason = z11;
        this.values = (i10 & 4) == 0 ? false : z12;
        if ((i10 & 8) == 0) {
            bArr2 = ClientDeviceConfigListenerNotFoundException;
        } else {
            bArr2 = put;
        }
        this.keySet = bArr2;
        this.getMessage = new byte[2];
        this.CustomFields = 0;
        if (z11) {
            i11 = 19;
        } else {
            i11 = -1;
        }
        this.fromCode = i11;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00f0  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0138  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x01c2  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x01c8  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x00e6 A[SYNTHETIC] */
    public final boolean BuildConfig(byte[] r19, int r20, int r21) {
        /*
            r18 = this;
            r0 = r18
            byte[] r1 = r0.keySet
            byte[] r2 = r0.valueOf
            int r3 = r0.fromCode
            int r4 = r21 + r20
            int r5 = r0.CustomFields
            r6 = -1
            r7 = 2
            r8 = 0
            r9 = 1
            if (r5 == r9) goto L_0x0030
            if (r5 == r7) goto L_0x0015
            goto L_0x0050
        L_0x0015:
            int r5 = r20 + 1
            if (r5 > r4) goto L_0x0050
            byte[] r10 = r0.getMessage
            byte r11 = r10[r8]
            r11 = r11 & 255(0xff, float:3.57E-43)
            int r11 = r11 << 16
            byte r10 = r10[r9]
            r10 = r10 & 255(0xff, float:3.57E-43)
            int r10 = r10 << 8
            r10 = r10 | r11
            byte r11 = r19[r20]
            r11 = r11 & 255(0xff, float:3.57E-43)
            r10 = r10 | r11
            r0.CustomFields = r8
            goto L_0x0053
        L_0x0030:
            int r5 = r20 + 2
            if (r5 > r4) goto L_0x0050
            byte[] r5 = r0.getMessage
            byte r5 = r5[r8]
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r5 = r5 << 16
            int r10 = r20 + 1
            byte r11 = r19[r20]
            r11 = r11 & 255(0xff, float:3.57E-43)
            int r11 = r11 << 8
            r5 = r5 | r11
            int r11 = r10 + 1
            byte r10 = r19[r10]
            r10 = r10 & 255(0xff, float:3.57E-43)
            r10 = r10 | r5
            r0.CustomFields = r8
            r5 = r11
            goto L_0x0053
        L_0x0050:
            r5 = r20
            r10 = -1
        L_0x0053:
            r12 = 4
            r13 = 13
            r14 = 10
            if (r10 == r6) goto L_0x008f
            int r6 = r10 >> 18
            r6 = r6 & 63
            byte r6 = r1[r6]
            r2[r8] = r6
            int r6 = r10 >> 12
            r6 = r6 & 63
            byte r6 = r1[r6]
            r2[r9] = r6
            int r6 = r10 >> 6
            r6 = r6 & 63
            byte r6 = r1[r6]
            r2[r7] = r6
            r6 = r10 & 63
            byte r6 = r1[r6]
            r10 = 3
            r2[r10] = r6
            int r3 = r3 + -1
            if (r3 != 0) goto L_0x008d
            boolean r3 = r0.values
            if (r3 == 0) goto L_0x0085
            r3 = 5
            r2[r12] = r13
            goto L_0x0086
        L_0x0085:
            r3 = 4
        L_0x0086:
            int r6 = r3 + 1
            r2[r3] = r14
        L_0x008a:
            r3 = 19
            goto L_0x0090
        L_0x008d:
            r6 = 4
            goto L_0x0090
        L_0x008f:
            r6 = 0
        L_0x0090:
            int r10 = r5 + 3
            if (r10 > r4) goto L_0x00e6
            byte r15 = r19[r5]
            r15 = r15 & 255(0xff, float:3.57E-43)
            int r15 = r15 << 16
            int r16 = r5 + 1
            byte r11 = r19[r16]
            r11 = r11 & 255(0xff, float:3.57E-43)
            int r11 = r11 << 8
            r11 = r11 | r15
            int r5 = r5 + 2
            byte r5 = r19[r5]
            r5 = r5 & 255(0xff, float:3.57E-43)
            r5 = r5 | r11
            int r11 = r5 >> 18
            r11 = r11 & 63
            byte r11 = r1[r11]
            r2[r6] = r11
            int r11 = r6 + 1
            int r15 = r5 >> 12
            r15 = r15 & 63
            byte r15 = r1[r15]
            r2[r11] = r15
            int r11 = r6 + 2
            int r15 = r5 >> 6
            r15 = r15 & 63
            byte r15 = r1[r15]
            r2[r11] = r15
            int r11 = r6 + 3
            r5 = r5 & 63
            byte r5 = r1[r5]
            r2[r11] = r5
            int r6 = r6 + 4
            int r3 = r3 + -1
            if (r3 != 0) goto L_0x00e4
            boolean r3 = r0.values
            if (r3 == 0) goto L_0x00dd
            int r3 = r6 + 1
            r2[r6] = r13
            r6 = r3
        L_0x00dd:
            int r3 = r6 + 1
            r2[r6] = r14
            r6 = r3
            r5 = r10
            goto L_0x008a
        L_0x00e4:
            r5 = r10
            goto L_0x0090
        L_0x00e6:
            int r10 = r0.CustomFields
            int r11 = r5 - r10
            int r15 = r4 + -1
            r16 = 61
            if (r11 != r15) goto L_0x0138
            if (r10 <= 0) goto L_0x00f8
            byte[] r7 = r0.getMessage
            byte r7 = r7[r8]
            r8 = 1
            goto L_0x0101
        L_0x00f8:
            int r7 = r5 + 1
            byte r5 = r19[r5]
            r17 = r7
            r7 = r5
            r5 = r17
        L_0x0101:
            r7 = r7 & 255(0xff, float:3.57E-43)
            int r7 = r7 << r12
            int r10 = r10 - r8
            r0.CustomFields = r10
            int r8 = r6 + 1
            int r10 = r7 >> 6
            r10 = r10 & 63
            byte r10 = r1[r10]
            r2[r6] = r10
            int r6 = r8 + 1
            r7 = r7 & 63
            byte r1 = r1[r7]
            r2[r8] = r1
            boolean r1 = r0.BuildConfig
            if (r1 == 0) goto L_0x0125
            int r1 = r6 + 1
            r2[r6] = r16
            int r6 = r1 + 1
            r2[r1] = r16
        L_0x0125:
            boolean r1 = r0.CancelReason
            if (r1 == 0) goto L_0x01b9
            boolean r1 = r0.values
            if (r1 == 0) goto L_0x0132
            int r1 = r6 + 1
            r2[r6] = r13
            r6 = r1
        L_0x0132:
            int r1 = r6 + 1
            r2[r6] = r14
            goto L_0x01b8
        L_0x0138:
            int r11 = r5 - r10
            int r12 = r4 + -2
            if (r11 != r12) goto L_0x01a1
            if (r10 <= r9) goto L_0x0146
            byte[] r11 = r0.getMessage
            byte r8 = r11[r8]
            r11 = 1
            goto L_0x014d
        L_0x0146:
            int r11 = r5 + 1
            byte r5 = r19[r5]
            r8 = r5
            r5 = r11
            r11 = 0
        L_0x014d:
            r8 = r8 & 255(0xff, float:3.57E-43)
            int r8 = r8 << r14
            if (r10 <= 0) goto L_0x0159
            byte[] r12 = r0.getMessage
            int r15 = r11 + 1
            byte r11 = r12[r11]
            goto L_0x0160
        L_0x0159:
            int r12 = r5 + 1
            byte r5 = r19[r5]
            r15 = r11
            r11 = r5
            r5 = r12
        L_0x0160:
            r11 = r11 & 255(0xff, float:3.57E-43)
            int r7 = r11 << 2
            r7 = r7 | r8
            int r10 = r10 - r15
            r0.CustomFields = r10
            int r8 = r6 + 1
            int r10 = r7 >> 12
            r10 = r10 & 63
            byte r10 = r1[r10]
            r2[r6] = r10
            int r6 = r8 + 1
            int r10 = r7 >> 6
            r10 = r10 & 63
            byte r10 = r1[r10]
            r2[r8] = r10
            int r8 = r6 + 1
            r7 = r7 & 63
            byte r1 = r1[r7]
            r2[r6] = r1
            boolean r1 = r0.BuildConfig
            if (r1 == 0) goto L_0x018d
            int r1 = r8 + 1
            r2[r8] = r16
            r8 = r1
        L_0x018d:
            boolean r1 = r0.CancelReason
            if (r1 == 0) goto L_0x019f
            boolean r1 = r0.values
            if (r1 == 0) goto L_0x019a
            int r1 = r8 + 1
            r2[r8] = r13
            r8 = r1
        L_0x019a:
            int r1 = r8 + 1
            r2[r8] = r14
            goto L_0x01b8
        L_0x019f:
            r6 = r8
            goto L_0x01b9
        L_0x01a1:
            boolean r1 = r0.CancelReason
            if (r1 == 0) goto L_0x01b9
            if (r6 <= 0) goto L_0x01b9
            r1 = 19
            if (r3 == r1) goto L_0x01b9
            boolean r1 = r0.values
            if (r1 == 0) goto L_0x01b4
            int r1 = r6 + 1
            r2[r6] = r13
            r6 = r1
        L_0x01b4:
            int r1 = r6 + 1
            r2[r6] = r14
        L_0x01b8:
            r6 = r1
        L_0x01b9:
            boolean r1 = get
            if (r1 != 0) goto L_0x01c8
            int r2 = r0.CustomFields
            if (r2 != 0) goto L_0x01c2
            goto L_0x01c8
        L_0x01c2:
            java.lang.AssertionError r1 = new java.lang.AssertionError
            r1.<init>()
            throw r1
        L_0x01c8:
            if (r1 != 0) goto L_0x01d3
            if (r5 != r4) goto L_0x01cd
            goto L_0x01d3
        L_0x01cd:
            java.lang.AssertionError r1 = new java.lang.AssertionError
            r1.<init>()
            throw r1
        L_0x01d3:
            r0.getCode = r6
            r0.fromCode = r3
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.GeoComplyClientDeviceConfigListener$1750$valueOf.BuildConfig(byte[], int, int):boolean");
    }
}
