package com.geocomply.internal;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.geocomply.client.getCode;

public final class IsUpdatingLocationException$31249$BuildConfig implements Parcelable {
    public static final Parcelable.Creator<IsUpdatingLocationException$31249$BuildConfig> CREATOR = new Parcelable.Creator<IsUpdatingLocationException$31249$BuildConfig>() {
        public final /* synthetic */ Object createFromParcel(Parcel parcel) {
            return new IsUpdatingLocationException$31249$BuildConfig(parcel, (byte) 0);
        }

        public final /* bridge */ /* synthetic */ Object[] newArray(int i10) {
            return new IsUpdatingLocationException$31249$BuildConfig[i10];
        }
    };
    private static int DisabledIndoorGeolocationException = 0;
    private static long Error = 0;
    private static int toString = 1;
    private String BuildConfig;
    private int CancelReason;
    private int ClientDeviceConfigListenerNotFoundException;
    private int CustomFields;
    private long DependenciesNotFoundException;
    private long DisabledBluetoothException;
    private String EncryptRequestException;
    private String clear;
    private int fromCode;
    private int get;
    private int getCode;
    private String getCustomFields;
    private long getMessage;
    private String keySet;
    private int put;
    private String remove;
    private int valueOf;
    private long values;

    static {
        getCode();
        int i10 = DisabledIndoorGeolocationException + 83;
        toString = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    /* synthetic */ IsUpdatingLocationException$31249$BuildConfig(Parcel parcel, byte b10) {
        this(parcel);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v6, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v7, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void CancelReason(java.lang.String r8, int r9, java.lang.Object[] r10) {
        /*
            if (r8 == 0) goto L_0x0006
            char[] r8 = r8.toCharArray()
        L_0x0006:
            char[] r8 = (char[]) r8
            java.lang.Object r0 = com.geocomply.internal.OneTimeWorkRequest.values
            monitor-enter(r0)
            long r1 = Error     // Catch:{ all -> 0x0046 }
            char[] r8 = com.geocomply.internal.OneTimeWorkRequest.CancelReason(r1, r8, r9)     // Catch:{ all -> 0x0046 }
            r9 = 4
            com.geocomply.internal.OneTimeWorkRequest.getCode = r9     // Catch:{ all -> 0x0046 }
        L_0x0014:
            int r1 = com.geocomply.internal.OneTimeWorkRequest.getCode     // Catch:{ all -> 0x0046 }
            int r2 = r8.length     // Catch:{ all -> 0x0046 }
            if (r1 >= r2) goto L_0x003a
            int r1 = r1 + -4
            com.geocomply.internal.OneTimeWorkRequest.CancelReason = r1     // Catch:{ all -> 0x0046 }
            int r1 = com.geocomply.internal.OneTimeWorkRequest.getCode     // Catch:{ all -> 0x0046 }
            char r2 = r8[r1]     // Catch:{ all -> 0x0046 }
            int r3 = r1 % 4
            char r3 = r8[r3]     // Catch:{ all -> 0x0046 }
            r2 = r2 ^ r3
            long r2 = (long) r2     // Catch:{ all -> 0x0046 }
            int r4 = com.geocomply.internal.OneTimeWorkRequest.CancelReason     // Catch:{ all -> 0x0046 }
            long r4 = (long) r4     // Catch:{ all -> 0x0046 }
            long r6 = Error     // Catch:{ all -> 0x0046 }
            long r4 = r4 * r6
            long r2 = r2 ^ r4
            int r3 = (int) r2     // Catch:{ all -> 0x0046 }
            char r2 = (char) r3     // Catch:{ all -> 0x0046 }
            r8[r1] = r2     // Catch:{ all -> 0x0046 }
            int r1 = com.geocomply.internal.OneTimeWorkRequest.getCode     // Catch:{ all -> 0x0046 }
            int r1 = r1 + 1
            com.geocomply.internal.OneTimeWorkRequest.getCode = r1     // Catch:{ all -> 0x0046 }
            goto L_0x0014
        L_0x003a:
            java.lang.String r1 = new java.lang.String     // Catch:{ all -> 0x0046 }
            int r2 = r8.length     // Catch:{ all -> 0x0046 }
            int r2 = r2 - r9
            r1.<init>(r8, r9, r2)     // Catch:{ all -> 0x0046 }
            monitor-exit(r0)     // Catch:{ all -> 0x0046 }
            r8 = 0
            r10[r8] = r1
            return
        L_0x0046:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.IsUpdatingLocationException$31249$BuildConfig.CancelReason(java.lang.String, int, java.lang.Object[]):void");
    }

    static void getCode() {
        Error = 2348945399866812309L;
    }

    public final int describeContents() {
        int i10 = DisabledIndoorGeolocationException + 85;
        int i11 = i10 % 128;
        toString = i11;
        int i12 = i10 % 2;
        int i13 = i11 + 55;
        DisabledIndoorGeolocationException = i13 % 128;
        if (i13 % 2 == 0) {
            return 0;
        }
        throw null;
    }

    public final String valueOf() {
        char c10;
        char c11;
        int i10 = toString + 17;
        DisabledIndoorGeolocationException = i10 % 128;
        int i11 = i10 % 2;
        try {
            if (!this.BuildConfig.matches((String) ((Class) getCode.CancelReason(56 - TextUtils.indexOf("", "", 0, 0), 10513 - (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)), (char) (2757 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1))))).getDeclaredMethod("valueOf", (Class[]) null).invoke((Object) null, (Object[]) null))) {
                int i12 = toString + 99;
                DisabledIndoorGeolocationException = i12 % 128;
                if (i12 % 2 == 0) {
                    return null;
                }
                throw null;
            }
            String str = this.EncryptRequestException;
            Object[] objArr = new Object[1];
            CancelReason("Ɥꞷ뤀➪", (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)), objArr);
            if (str.contains(((String) objArr[0]).intern())) {
                c10 = 'T';
            } else {
                c10 = '*';
            }
            if (c10 == '*') {
                return this.EncryptRequestException;
            }
            int i13 = DisabledIndoorGeolocationException + 65;
            toString = i13 % 128;
            if (i13 % 2 == 0) {
                c11 = 12;
            } else {
                c11 = 20;
            }
            if (c11 != 12) {
                String str2 = this.EncryptRequestException;
                Object[] objArr2 = new Object[1];
                CancelReason("Ɥꞷ뤀➪", 1 - View.getDefaultSize(0, 0), objArr2);
                return str2.split(((String) objArr2[0]).intern())[0];
            }
            String str3 = this.EncryptRequestException;
            Object[] objArr3 = new Object[1];
            CancelReason("Ɥꞷ뤀➪", 1 >> View.getDefaultSize(1, 1), objArr3);
            return str3.split(((String) objArr3[0]).intern())[1];
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = DisabledIndoorGeolocationException + 57;
        toString = i11 % 128;
        int i12 = i11 % 2;
        parcel.writeString(this.BuildConfig);
        parcel.writeInt(this.valueOf);
        parcel.writeInt(this.getCode);
        parcel.writeInt(this.CancelReason);
        parcel.writeLong(this.values);
        parcel.writeLong(this.getMessage);
        parcel.writeInt(this.ClientDeviceConfigListenerNotFoundException);
        parcel.writeInt(this.fromCode);
        parcel.writeInt(this.put);
        parcel.writeInt(this.CustomFields);
        parcel.writeInt(this.get);
        parcel.writeString(this.getCustomFields);
        parcel.writeString(this.keySet);
        parcel.writeString(this.clear);
        parcel.writeString(this.remove);
        parcel.writeString(this.EncryptRequestException);
        parcel.writeLong(this.DisabledBluetoothException);
        parcel.writeLong(this.DependenciesNotFoundException);
        int i13 = DisabledIndoorGeolocationException + 111;
        toString = i13 % 128;
        int i14 = i13 % 2;
    }

    public /* synthetic */ IsUpdatingLocationException$31249$BuildConfig(String str, byte b10) {
        this(str);
    }

    private IsUpdatingLocationException$31249$BuildConfig(String str) {
        Object[] objArr = new Object[1];
        CancelReason("잘쟄搇ϡቷ?㒗", View.resolveSize(0, 0) + 1, objArr);
        String[] split = str.split(((String) objArr[0]).intern());
        String str2 = split[0];
        this.BuildConfig = str2;
        this.valueOf = Process.getUidForName(str2);
        this.getCode = Integer.parseInt(split[1]);
        this.CancelReason = Integer.parseInt(split[2]);
        this.values = (long) (Integer.parseInt(split[3]) << 10);
        this.getMessage = (long) (Integer.parseInt(split[4]) << 10);
        this.ClientDeviceConfigListenerNotFoundException = Integer.parseInt(split[5]);
        this.fromCode = Integer.parseInt(split[6]);
        this.put = Integer.parseInt(split[7]);
        this.CustomFields = Integer.parseInt(split[8]);
        this.get = Integer.parseInt(split[9]);
        if (split.length == 16) {
            this.getCustomFields = "";
            this.keySet = split[10];
            this.clear = split[11];
            this.remove = split[12];
            this.EncryptRequestException = split[13];
            String str3 = split[14];
            Object[] objArr2 = new Object[1];
            CancelReason("Ɥꞷ뤀➪", (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 1, objArr2);
            String str4 = str3.split(((String) objArr2[0]).intern())[1];
            Object[] objArr3 = new Object[1];
            CancelReason("?碓꯺", Color.red(0) + 1, objArr3);
            this.DisabledBluetoothException = (long) (Integer.parseInt(str4.replace(((String) objArr3[0]).intern(), "")) * 1000);
            String str5 = split[15];
            Object[] objArr4 = new Object[1];
            CancelReason("Ɥꞷ뤀➪", 1 - Drawable.resolveOpacity(0, 0), objArr4);
            String str6 = str5.split(((String) objArr4[0]).intern())[1];
            Object[] objArr5 = new Object[1];
            CancelReason("坷坞짰巌腁", TextUtils.getTrimmedLength("") + 1, objArr5);
            this.DependenciesNotFoundException = (long) (Integer.parseInt(str6.replace(((String) objArr5[0]).intern(), "")) * 1000);
            return;
        }
        this.getCustomFields = split[10];
        this.keySet = split[11];
        this.clear = split[12];
        this.remove = split[13];
        this.EncryptRequestException = split[14];
        String str7 = split[15];
        Object[] objArr6 = new Object[1];
        CancelReason("Ɥꞷ뤀➪", 1 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), objArr6);
        String str8 = str7.split(((String) objArr6[0]).intern())[1];
        Object[] objArr7 = new Object[1];
        CancelReason("?碓꯺", 1 - View.resolveSize(0, 0), objArr7);
        this.DisabledBluetoothException = (long) (Integer.parseInt(str8.replace(((String) objArr7[0]).intern(), "")) * 1000);
        String str9 = split[16];
        Object[] objArr8 = new Object[1];
        CancelReason("Ɥꞷ뤀➪", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), objArr8);
        String str10 = str9.split(((String) objArr8[0]).intern())[1];
        Object[] objArr9 = new Object[1];
        CancelReason("坷坞짰巌腁", -MotionEvent.axisFromString(""), objArr9);
        this.DependenciesNotFoundException = (long) (Integer.parseInt(str10.replace(((String) objArr9[0]).intern(), "")) * 1000);
    }

    private IsUpdatingLocationException$31249$BuildConfig(Parcel parcel) {
        this.BuildConfig = parcel.readString();
        this.valueOf = parcel.readInt();
        this.getCode = parcel.readInt();
        this.CancelReason = parcel.readInt();
        this.values = parcel.readLong();
        this.getMessage = parcel.readLong();
        this.ClientDeviceConfigListenerNotFoundException = parcel.readInt();
        this.fromCode = parcel.readInt();
        this.put = parcel.readInt();
        this.CustomFields = parcel.readInt();
        this.get = parcel.readInt();
        this.getCustomFields = parcel.readString();
        this.keySet = parcel.readString();
        this.clear = parcel.readString();
        this.remove = parcel.readString();
        this.EncryptRequestException = parcel.readString();
        this.DisabledBluetoothException = parcel.readLong();
        this.DependenciesNotFoundException = parcel.readLong();
    }
}
