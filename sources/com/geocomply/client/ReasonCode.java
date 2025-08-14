package com.geocomply.client;

import android.graphics.Color;
import android.os.Process;
import android.view.View;
import android.widget.ExpandableListView;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;

public class ReasonCode {
    public static final ReasonCode ACCOUNT_CHANGES_CONTACTS_ADD = new ReasonCode("9p", "Account changes - Contacts - Add");
    public static final ReasonCode ACCOUNT_CHANGES_CONTACTS_CHANGE = new ReasonCode("9q", "Account changes - Contacts - Change");
    public static final ReasonCode ACCOUNT_CHANGES_CONTACTS_REMOVE = new ReasonCode("9r", "Account changes - Contacts - Remove");
    public static final ReasonCode ACCOUNT_CHANGES_EMAIL_ADD = new ReasonCode("9g", "Account changes - Email - Add");
    public static final ReasonCode ACCOUNT_CHANGES_EMAIL_CHANGE = new ReasonCode("9h", "Account changes - Email - Change");
    public static final ReasonCode ACCOUNT_CHANGES_EMAIL_REMOVE = new ReasonCode("9i", "Account changes - Email - Remove");
    public static final ReasonCode ACCOUNT_CHANGES_NAME_ADD = new ReasonCode("9a", "Account changes - Name - Add");
    public static final ReasonCode ACCOUNT_CHANGES_NAME_CHANGE = new ReasonCode("9b", "Account changes - Name - Change");
    public static final ReasonCode ACCOUNT_CHANGES_NAME_REMOVE = new ReasonCode("9c", "Account changes - Name - Remove");
    public static final ReasonCode ACCOUNT_CHANGES_PASSWORD = new ReasonCode("9j", "Account changes - Password");
    public static final ReasonCode ACCOUNT_CHANGES_PHONE_ADD = new ReasonCode("9d", "Account changes - Phone - Add");
    public static final ReasonCode ACCOUNT_CHANGES_PHONE_CHANGE = new ReasonCode("9e", "Account changes - Phone - Change");
    public static final ReasonCode ACCOUNT_CHANGES_PHONE_REMOVE = new ReasonCode("9f", "Account changes - Phone - Remove");
    public static final ReasonCode ACCOUNT_CHANGES_PHYSICAL_ADDRESS_ADD = new ReasonCode("9m", "Account changes - Physical Address - Add");
    public static final ReasonCode ACCOUNT_CHANGES_PHYSICAL_ADDRESS_CHANGE = new ReasonCode("9n", "Account changes - Physical Address - Change");
    public static final ReasonCode ACCOUNT_CHANGES_PHYSICAL_ADDRESS_REMOVE = new ReasonCode("9o", "Account changes - Physical Address - Remove");
    public static final ReasonCode ACCOUNT_CHANGES_SECURITY_ADD = new ReasonCode("9k", "Account changes - Security - Add");
    public static final ReasonCode ACCOUNT_CHANGES_SECURITY_REMOVE = new ReasonCode("9l", "Account changes - Security - Remove");
    private static boolean BuildConfig = false;
    private static int ClientDeviceConfigListenerNotFoundException = 0;
    private static int CustomFields = 1;
    public static final ReasonCode GAME_LAUNCH_SWITCH;
    public static final ReasonCode INTERVAL;
    public static final ReasonCode IP_CHANGE;
    public static final ReasonCode LOGIN;
    public static final ReasonCode PAYMENT_INFORMATION_ADD_FUNDING_METHOD = new ReasonCode("10a", "Payment information - Add funding method");
    public static final ReasonCode PAYMENT_INFORMATION_ADD_WITHDRAWAL_METHOD = new ReasonCode("10d", "Payment information - Add withdrawal method");
    public static final ReasonCode PAYMENT_INFORMATION_CHANGE_FUNDING_METHOD = new ReasonCode("10b", "Payment information - Change funding method");
    public static final ReasonCode PAYMENT_INFORMATION_CHANGE_WITHDRAWAL_METHOD = new ReasonCode("10e", "Payment information - Change withdrawal method");
    public static final ReasonCode PAYMENT_INFORMATION_REMOVE_FUNDING_METHOD = new ReasonCode("10c", "Payment information - Remove funding method");
    public static final ReasonCode PAYMENT_INFORMATION_REMOVE_WITHDRAWAL_METHOD = new ReasonCode("10f", "Payment information - Remove withdrawal method");
    public static final ReasonCode POST_INTERVAL_FOREGROUND = new ReasonCode("6", "Post Interval - Foreground");
    public static final ReasonCode PRE_WAGER;
    public static final ReasonCode REGISTRATION;
    public static final ReasonCode TRANSACTION_DEPOSIT = new ReasonCode("11a", "Transaction - Deposit");
    public static final ReasonCode TRANSACTION_NAVIGATION_BALANCE = new ReasonCode("12a", "Transaction - Navigation - Balance");
    public static final ReasonCode TRANSACTION_NAVIGATION_CONTACTS = new ReasonCode("12g", "Transaction - Navigation - Contacts");
    public static final ReasonCode TRANSACTION_NAVIGATION_HELP_CENTER = new ReasonCode("12e", "Transaction - Navigation - Help Center");
    public static final ReasonCode TRANSACTION_NAVIGATION_PROFILE = new ReasonCode("12d", "Transaction - Navigation - Profile");
    public static final ReasonCode TRANSACTION_NAVIGATION_TERMS_OF_USE = new ReasonCode("12f", "Transaction - Navigation - Terms of use");
    public static final ReasonCode TRANSACTION_NAVIGATION_TRANSACTION_DETAILS = new ReasonCode("12c", "Transaction - Navigation - Transaction details");
    public static final ReasonCode TRANSACTION_NAVIGATION_TRANSACTION_HISTORY = new ReasonCode("12b", "Transaction - Navigation - Transaction History");
    public static final ReasonCode TRANSACTION_PURCHASE_WAGER = new ReasonCode("11c", "Transaction - Purchase / Wager");
    public static final ReasonCode TRANSACTION_TRANSFER_DIFFERENT_USER = new ReasonCode("11f", "Transaction - Transfer - Different user");
    public static final ReasonCode TRANSACTION_TRANSFER_SAME_USER = new ReasonCode("11e", "Transaction - Transfer - Same user");
    public static final ReasonCode TRANSACTION_TRANSFER_SELL = new ReasonCode("11d", "Transaction - Sell");
    public static final ReasonCode TRANSACTION_WITHDRAWAL = new ReasonCode("11b", "Transaction - Withdrawal");
    public static final ReasonCode USER_DRIVEN_RETRY;
    private static boolean getMessage;
    private static int valueOf;
    private static char[] values;
    private final String CancelReason;
    private final String getCode;

    static {
        boolean z10;
        boolean z11;
        BuildConfig();
        Object[] objArr = new Object[1];
        BuildConfig((int[]) null, 127 - Color.green(0), (String) null, "", objArr);
        LOGIN = new ReasonCode(((String) objArr[0]).intern(), "Login");
        Object[] objArr2 = new Object[1];
        BuildConfig((int[]) null, Color.blue(0) + 127, (String) null, "", objArr2);
        PRE_WAGER = new ReasonCode(((String) objArr2[0]).intern(), "Pre-wager");
        Object[] objArr3 = new Object[1];
        BuildConfig((int[]) null, 126 - Process.getGidForName(""), (String) null, "", objArr3);
        INTERVAL = new ReasonCode(((String) objArr3[0]).intern(), "Interval");
        Object[] objArr4 = new Object[1];
        BuildConfig((int[]) null, (Process.myTid() >> 22) + 127, (String) null, "", objArr4);
        IP_CHANGE = new ReasonCode(((String) objArr4[0]).intern(), "IP Change");
        Object[] objArr5 = new Object[1];
        BuildConfig((int[]) null, View.getDefaultSize(0, 0) + 127, (String) null, "", objArr5);
        USER_DRIVEN_RETRY = new ReasonCode(((String) objArr5[0]).intern(), "UserDrivenRetry");
        Object[] objArr6 = new Object[1];
        BuildConfig((int[]) null, (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)) + 127, (String) null, "", objArr6);
        GAME_LAUNCH_SWITCH = new ReasonCode(((String) objArr6[0]).intern(), "Game Launch/Switch");
        Object[] objArr7 = new Object[1];
        BuildConfig((int[]) null, -16777089 - Color.rgb(0, 0, 0), (String) null, "", objArr7);
        REGISTRATION = new ReasonCode(((String) objArr7[0]).intern(), "Registration");
        int i10 = ClientDeviceConfigListenerNotFoundException + 49;
        CustomFields = i10 % 128;
        if (i10 % 2 == 0) {
            z11 = true;
            z10 = false;
        } else {
            z11 = true;
            z10 = true;
        }
        if (z10 != z11) {
            try {
                throw null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private ReasonCode(String str, String str2) {
        this.CancelReason = str;
        this.getCode = str2;
    }

    static void BuildConfig() {
        BuildConfig = true;
        values = new char[]{'Q', Matrix.MATRIX_TYPE_RANDOM_REGULAR, 'S', 'T', Matrix.MATRIX_TYPE_RANDOM_UT, 'W', 'X'};
        getMessage = true;
        valueOf = 32;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v7, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v8, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v8, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v9, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v9, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void BuildConfig(int[] r6, int r7, java.lang.String r8, java.lang.String r9, java.lang.Object[] r10) {
        /*
            if (r9 == 0) goto L_0x0008
            java.lang.String r0 = "ISO-8859-1"
            byte[] r9 = r9.getBytes(r0)
        L_0x0008:
            byte[] r9 = (byte[]) r9
            if (r8 == 0) goto L_0x0010
            char[] r8 = r8.toCharArray()
        L_0x0010:
            char[] r8 = (char[]) r8
            java.lang.Object r0 = com.geocomply.internal.getWorkInfosLiveData.CancelReason
            monitor-enter(r0)
            char[] r1 = values     // Catch:{ all -> 0x00a9 }
            int r2 = valueOf     // Catch:{ all -> 0x00a9 }
            boolean r3 = getMessage     // Catch:{ all -> 0x00a9 }
            r4 = 0
            if (r3 == 0) goto L_0x004b
            int r6 = r9.length     // Catch:{ all -> 0x00a9 }
            com.geocomply.internal.getWorkInfosLiveData.BuildConfig = r6     // Catch:{ all -> 0x00a9 }
            char[] r6 = new char[r6]     // Catch:{ all -> 0x00a9 }
            com.geocomply.internal.getWorkInfosLiveData.values = r4     // Catch:{ all -> 0x00a9 }
        L_0x0025:
            int r8 = com.geocomply.internal.getWorkInfosLiveData.values     // Catch:{ all -> 0x00a9 }
            int r3 = com.geocomply.internal.getWorkInfosLiveData.BuildConfig     // Catch:{ all -> 0x00a9 }
            if (r8 >= r3) goto L_0x0042
            int r8 = com.geocomply.internal.getWorkInfosLiveData.values     // Catch:{ all -> 0x00a9 }
            int r3 = com.geocomply.internal.getWorkInfosLiveData.BuildConfig     // Catch:{ all -> 0x00a9 }
            int r3 = r3 + -1
            int r5 = com.geocomply.internal.getWorkInfosLiveData.values     // Catch:{ all -> 0x00a9 }
            int r3 = r3 - r5
            byte r3 = r9[r3]     // Catch:{ all -> 0x00a9 }
            int r3 = r3 + r7
            char r3 = r1[r3]     // Catch:{ all -> 0x00a9 }
            int r3 = r3 - r2
            char r3 = (char) r3     // Catch:{ all -> 0x00a9 }
            r6[r8] = r3     // Catch:{ all -> 0x00a9 }
            int r5 = r5 + 1
            com.geocomply.internal.getWorkInfosLiveData.values = r5     // Catch:{ all -> 0x00a9 }
            goto L_0x0025
        L_0x0042:
            java.lang.String r7 = new java.lang.String     // Catch:{ all -> 0x00a9 }
            r7.<init>(r6)     // Catch:{ all -> 0x00a9 }
            monitor-exit(r0)     // Catch:{ all -> 0x00a9 }
            r10[r4] = r7
            return
        L_0x004b:
            boolean r9 = BuildConfig     // Catch:{ all -> 0x00a9 }
            if (r9 == 0) goto L_0x007c
            int r6 = r8.length     // Catch:{ all -> 0x00a9 }
            com.geocomply.internal.getWorkInfosLiveData.BuildConfig = r6     // Catch:{ all -> 0x00a9 }
            char[] r6 = new char[r6]     // Catch:{ all -> 0x00a9 }
            com.geocomply.internal.getWorkInfosLiveData.values = r4     // Catch:{ all -> 0x00a9 }
        L_0x0056:
            int r9 = com.geocomply.internal.getWorkInfosLiveData.values     // Catch:{ all -> 0x00a9 }
            int r3 = com.geocomply.internal.getWorkInfosLiveData.BuildConfig     // Catch:{ all -> 0x00a9 }
            if (r9 >= r3) goto L_0x0073
            int r9 = com.geocomply.internal.getWorkInfosLiveData.values     // Catch:{ all -> 0x00a9 }
            int r3 = com.geocomply.internal.getWorkInfosLiveData.BuildConfig     // Catch:{ all -> 0x00a9 }
            int r3 = r3 + -1
            int r5 = com.geocomply.internal.getWorkInfosLiveData.values     // Catch:{ all -> 0x00a9 }
            int r3 = r3 - r5
            char r3 = r8[r3]     // Catch:{ all -> 0x00a9 }
            int r3 = r3 - r7
            char r3 = r1[r3]     // Catch:{ all -> 0x00a9 }
            int r3 = r3 - r2
            char r3 = (char) r3     // Catch:{ all -> 0x00a9 }
            r6[r9] = r3     // Catch:{ all -> 0x00a9 }
            int r5 = r5 + 1
            com.geocomply.internal.getWorkInfosLiveData.values = r5     // Catch:{ all -> 0x00a9 }
            goto L_0x0056
        L_0x0073:
            java.lang.String r7 = new java.lang.String     // Catch:{ all -> 0x00a9 }
            r7.<init>(r6)     // Catch:{ all -> 0x00a9 }
            monitor-exit(r0)     // Catch:{ all -> 0x00a9 }
            r10[r4] = r7
            return
        L_0x007c:
            int r8 = r6.length     // Catch:{ all -> 0x00a9 }
            com.geocomply.internal.getWorkInfosLiveData.BuildConfig = r8     // Catch:{ all -> 0x00a9 }
            char[] r8 = new char[r8]     // Catch:{ all -> 0x00a9 }
            com.geocomply.internal.getWorkInfosLiveData.values = r4     // Catch:{ all -> 0x00a9 }
        L_0x0083:
            int r9 = com.geocomply.internal.getWorkInfosLiveData.values     // Catch:{ all -> 0x00a9 }
            int r3 = com.geocomply.internal.getWorkInfosLiveData.BuildConfig     // Catch:{ all -> 0x00a9 }
            if (r9 >= r3) goto L_0x00a0
            int r9 = com.geocomply.internal.getWorkInfosLiveData.values     // Catch:{ all -> 0x00a9 }
            int r3 = com.geocomply.internal.getWorkInfosLiveData.BuildConfig     // Catch:{ all -> 0x00a9 }
            int r3 = r3 + -1
            int r5 = com.geocomply.internal.getWorkInfosLiveData.values     // Catch:{ all -> 0x00a9 }
            int r3 = r3 - r5
            r3 = r6[r3]     // Catch:{ all -> 0x00a9 }
            int r3 = r3 - r7
            char r3 = r1[r3]     // Catch:{ all -> 0x00a9 }
            int r3 = r3 - r2
            char r3 = (char) r3     // Catch:{ all -> 0x00a9 }
            r8[r9] = r3     // Catch:{ all -> 0x00a9 }
            int r5 = r5 + 1
            com.geocomply.internal.getWorkInfosLiveData.values = r5     // Catch:{ all -> 0x00a9 }
            goto L_0x0083
        L_0x00a0:
            java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x00a9 }
            r6.<init>(r8)     // Catch:{ all -> 0x00a9 }
            monitor-exit(r0)     // Catch:{ all -> 0x00a9 }
            r10[r4] = r6
            return
        L_0x00a9:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.ReasonCode.BuildConfig(int[], int, java.lang.String, java.lang.String, java.lang.Object[]):void");
    }

    public static ReasonCode fromCode(String str) {
        boolean z10;
        boolean z11;
        char c10;
        char c11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        char c12;
        boolean z16 = false;
        if (str == null) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            int i10 = CustomFields + 81;
            ClientDeviceConfigListenerNotFoundException = i10 % 128;
            int i11 = i10 % 2;
            return null;
        }
        ReasonCode reasonCode = LOGIN;
        if (reasonCode.getCode().equals(str)) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (!z11) {
            int i12 = CustomFields + 9;
            ClientDeviceConfigListenerNotFoundException = i12 % 128;
            if (i12 % 2 == 0) {
                return reasonCode;
            }
            throw null;
        }
        ReasonCode reasonCode2 = PRE_WAGER;
        if (reasonCode2.getCode().equals(str)) {
            return reasonCode2;
        }
        ReasonCode reasonCode3 = INTERVAL;
        if (reasonCode3.getCode().equals(str)) {
            return reasonCode3;
        }
        ReasonCode reasonCode4 = IP_CHANGE;
        if (reasonCode4.getCode().equals(str)) {
            return reasonCode4;
        }
        ReasonCode reasonCode5 = USER_DRIVEN_RETRY;
        if (reasonCode5.getCode().equals(str)) {
            return reasonCode5;
        }
        ReasonCode reasonCode6 = POST_INTERVAL_FOREGROUND;
        if (reasonCode6.getCode().equals(str)) {
            return reasonCode6;
        }
        ReasonCode reasonCode7 = GAME_LAUNCH_SWITCH;
        if (reasonCode7.getCode().equals(str)) {
            return reasonCode7;
        }
        ReasonCode reasonCode8 = REGISTRATION;
        if (reasonCode8.getCode().equals(str)) {
            return reasonCode8;
        }
        ReasonCode reasonCode9 = ACCOUNT_CHANGES_NAME_ADD;
        if (reasonCode9.getCode().equals(str)) {
            int i13 = ClientDeviceConfigListenerNotFoundException + 117;
            CustomFields = i13 % 128;
            if (i13 % 2 != 0) {
                return reasonCode9;
            }
            throw null;
        }
        ReasonCode reasonCode10 = ACCOUNT_CHANGES_NAME_CHANGE;
        if (reasonCode10.getCode().equals(str)) {
            return reasonCode10;
        }
        ReasonCode reasonCode11 = ACCOUNT_CHANGES_NAME_REMOVE;
        if (reasonCode11.getCode().equals(str)) {
            int i14 = CustomFields + 7;
            ClientDeviceConfigListenerNotFoundException = i14 % 128;
            int i15 = i14 % 2;
            return reasonCode11;
        }
        ReasonCode reasonCode12 = ACCOUNT_CHANGES_PHONE_ADD;
        if (reasonCode12.getCode().equals(str)) {
            int i16 = CustomFields + 25;
            ClientDeviceConfigListenerNotFoundException = i16 % 128;
            if (i16 % 2 == 0) {
                return reasonCode12;
            }
            throw null;
        }
        ReasonCode reasonCode13 = ACCOUNT_CHANGES_PHONE_CHANGE;
        if (reasonCode13.getCode().equals(str)) {
            return reasonCode13;
        }
        ReasonCode reasonCode14 = ACCOUNT_CHANGES_PHONE_REMOVE;
        if (reasonCode14.getCode().equals(str)) {
            c10 = 23;
        } else {
            c10 = 'O';
        }
        if (c10 != 23) {
            ReasonCode reasonCode15 = ACCOUNT_CHANGES_EMAIL_ADD;
            if (reasonCode15.getCode().equals(str)) {
                return reasonCode15;
            }
            ReasonCode reasonCode16 = ACCOUNT_CHANGES_EMAIL_CHANGE;
            if (reasonCode16.getCode().equals(str)) {
                return reasonCode16;
            }
            ReasonCode reasonCode17 = ACCOUNT_CHANGES_EMAIL_REMOVE;
            if (reasonCode17.getCode().equals(str)) {
                return reasonCode17;
            }
            ReasonCode reasonCode18 = ACCOUNT_CHANGES_PASSWORD;
            if (reasonCode18.getCode().equals(str)) {
                return reasonCode18;
            }
            ReasonCode reasonCode19 = ACCOUNT_CHANGES_SECURITY_ADD;
            if (reasonCode19.getCode().equals(str)) {
                return reasonCode19;
            }
            ReasonCode reasonCode20 = ACCOUNT_CHANGES_SECURITY_REMOVE;
            if (reasonCode20.getCode().equals(str)) {
                return reasonCode20;
            }
            ReasonCode reasonCode21 = ACCOUNT_CHANGES_PHYSICAL_ADDRESS_ADD;
            if (reasonCode21.getCode().equals(str)) {
                return reasonCode21;
            }
            reasonCode14 = ACCOUNT_CHANGES_PHYSICAL_ADDRESS_CHANGE;
            if (reasonCode14.getCode().equals(str)) {
                c11 = 3;
            } else {
                c11 = 5;
            }
            if (c11 != 3) {
                ReasonCode reasonCode22 = ACCOUNT_CHANGES_PHYSICAL_ADDRESS_REMOVE;
                if (reasonCode22.getCode().equals(str)) {
                    return reasonCode22;
                }
                ReasonCode reasonCode23 = ACCOUNT_CHANGES_CONTACTS_ADD;
                if (reasonCode23.getCode().equals(str)) {
                    return reasonCode23;
                }
                ReasonCode reasonCode24 = ACCOUNT_CHANGES_CONTACTS_CHANGE;
                if (reasonCode24.getCode().equals(str)) {
                    return reasonCode24;
                }
                ReasonCode reasonCode25 = ACCOUNT_CHANGES_CONTACTS_REMOVE;
                if (reasonCode25.getCode().equals(str)) {
                    z12 = false;
                } else {
                    z12 = true;
                }
                if (!z12) {
                    return reasonCode25;
                }
                ReasonCode reasonCode26 = PAYMENT_INFORMATION_ADD_FUNDING_METHOD;
                if (reasonCode26.getCode().equals(str)) {
                    int i17 = ClientDeviceConfigListenerNotFoundException + 7;
                    CustomFields = i17 % 128;
                    if (i17 % 2 != 0) {
                        return reasonCode26;
                    }
                    int i18 = 56 / 0;
                    return reasonCode26;
                }
                ReasonCode reasonCode27 = PAYMENT_INFORMATION_CHANGE_FUNDING_METHOD;
                if (reasonCode27.getCode().equals(str)) {
                    return reasonCode27;
                }
                reasonCode14 = PAYMENT_INFORMATION_REMOVE_FUNDING_METHOD;
                if (reasonCode14.getCode().equals(str)) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (!z13) {
                    ReasonCode reasonCode28 = PAYMENT_INFORMATION_ADD_WITHDRAWAL_METHOD;
                    if (reasonCode28.getCode().equals(str)) {
                        return reasonCode28;
                    }
                    ReasonCode reasonCode29 = PAYMENT_INFORMATION_CHANGE_WITHDRAWAL_METHOD;
                    if (reasonCode29.getCode().equals(str)) {
                        return reasonCode29;
                    }
                    ReasonCode reasonCode30 = PAYMENT_INFORMATION_REMOVE_WITHDRAWAL_METHOD;
                    if (reasonCode30.getCode().equals(str)) {
                        return reasonCode30;
                    }
                    ReasonCode reasonCode31 = TRANSACTION_DEPOSIT;
                    if (reasonCode31.getCode().equals(str)) {
                        z14 = false;
                    } else {
                        z14 = true;
                    }
                    if (!z14) {
                        int i19 = ClientDeviceConfigListenerNotFoundException + 23;
                        CustomFields = i19 % 128;
                        if (i19 % 2 != 0) {
                            return reasonCode31;
                        }
                        throw null;
                    }
                    ReasonCode reasonCode32 = TRANSACTION_WITHDRAWAL;
                    if (reasonCode32.getCode().equals(str)) {
                        int i20 = CustomFields + 83;
                        ClientDeviceConfigListenerNotFoundException = i20 % 128;
                        if (i20 % 2 == 0) {
                            return reasonCode32;
                        }
                        int i21 = 73 / 0;
                        return reasonCode32;
                    }
                    ReasonCode reasonCode33 = TRANSACTION_PURCHASE_WAGER;
                    if (reasonCode33.getCode().equals(str)) {
                        return reasonCode33;
                    }
                    ReasonCode reasonCode34 = TRANSACTION_TRANSFER_SELL;
                    if (reasonCode34.getCode().equals(str)) {
                        return reasonCode34;
                    }
                    ReasonCode reasonCode35 = TRANSACTION_TRANSFER_SAME_USER;
                    if (reasonCode35.getCode().equals(str)) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    if (z15) {
                        return reasonCode35;
                    }
                    ReasonCode reasonCode36 = TRANSACTION_TRANSFER_DIFFERENT_USER;
                    if (reasonCode36.getCode().equals(str)) {
                        return reasonCode36;
                    }
                    ReasonCode reasonCode37 = TRANSACTION_NAVIGATION_BALANCE;
                    if (reasonCode37.getCode().equals(str)) {
                        return reasonCode37;
                    }
                    ReasonCode reasonCode38 = TRANSACTION_NAVIGATION_TRANSACTION_HISTORY;
                    if (reasonCode38.getCode().equals(str)) {
                        c12 = '=';
                    } else {
                        c12 = ',';
                    }
                    if (c12 != ',') {
                        return reasonCode38;
                    }
                    ReasonCode reasonCode39 = TRANSACTION_NAVIGATION_TRANSACTION_DETAILS;
                    if (reasonCode39.getCode().equals(str)) {
                        int i22 = ClientDeviceConfigListenerNotFoundException + 115;
                        CustomFields = i22 % 128;
                        if (i22 % 2 != 0) {
                            return reasonCode39;
                        }
                        throw null;
                    }
                    ReasonCode reasonCode40 = TRANSACTION_NAVIGATION_PROFILE;
                    if (reasonCode40.getCode().equals(str)) {
                        return reasonCode40;
                    }
                    ReasonCode reasonCode41 = TRANSACTION_NAVIGATION_HELP_CENTER;
                    if (reasonCode41.getCode().equals(str)) {
                        return reasonCode41;
                    }
                    ReasonCode reasonCode42 = TRANSACTION_NAVIGATION_TERMS_OF_USE;
                    if (reasonCode42.getCode().equals(str)) {
                        return reasonCode42;
                    }
                    ReasonCode reasonCode43 = TRANSACTION_NAVIGATION_CONTACTS;
                    if (!reasonCode43.getCode().equals(str)) {
                        return new ReasonCode(str, "REASON_CODE_NOT_SUPPORTED");
                    }
                    int i23 = CustomFields + 109;
                    ClientDeviceConfigListenerNotFoundException = i23 % 128;
                    if (i23 % 2 == 0) {
                        z16 = true;
                    }
                    if (z16) {
                        return reasonCode43;
                    }
                    throw null;
                }
            }
        }
        return reasonCode14;
    }

    public String getCode() {
        int i10 = CustomFields + 41;
        ClientDeviceConfigListenerNotFoundException = i10 % 128;
        if (!(i10 % 2 != 0)) {
            return this.CancelReason;
        }
        throw null;
    }

    public String getReason() {
        int i10 = ClientDeviceConfigListenerNotFoundException + 119;
        int i11 = i10 % 128;
        CustomFields = i11;
        boolean z10 = false;
        if (i10 % 2 != 0) {
            String str = this.getCode;
            int i12 = i11 + 101;
            ClientDeviceConfigListenerNotFoundException = i12 % 128;
            if (i12 % 2 == 0) {
                z10 = true;
            }
            if (z10) {
                return str;
            }
            throw null;
        }
        throw null;
    }
}
