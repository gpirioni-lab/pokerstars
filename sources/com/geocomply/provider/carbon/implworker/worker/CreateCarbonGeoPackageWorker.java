package com.geocomply.provider.carbon.implworker.worker;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.os.Process;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import com.geocomply.client.getCode;
import com.geocomply.internal.setCarbonUrl;
import com.geocomply.workmanager.OneTimeWorkRequest;
import com.geocomply.workmanager.Worker;
import com.geocomply.workmanager.datatypes.Data;
import com.geocomply.workmanager.datatypes.WorkerParameters;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class CreateCarbonGeoPackageWorker extends Worker {
    private static char CancelReason = 'Ҧ';
    private static int CustomFields = 1;
    private static int fromCode = 0;
    private static char getCode = '';
    private static char getMessage = '轴';
    private static char valueOf = '污';
    private static Document values;
    private final setCarbonUrl BuildConfig = new setCarbonUrl("/data", Arrays.asList(new setCarbonUrl[]{new setCarbonUrl("/data/initial_req", (List<setCarbonUrl>) null), new setCarbonUrl("/data/akey", (List<setCarbonUrl>) null), new setCarbonUrl("/data/token", (List<setCarbonUrl>) null), new setCarbonUrl("/data/session_id", (List<setCarbonUrl>) null), new setCarbonUrl("/data/os", (List<setCarbonUrl>) null), new setCarbonUrl("/data/operator_app", Arrays.asList(new setCarbonUrl[]{new setCarbonUrl("/data/operator_app/permissions", (List<setCarbonUrl>) null)})), new setCarbonUrl("/data/geolocation_timeout", (List<setCarbonUrl>) null), new setCarbonUrl("/data/uname", (List<setCarbonUrl>) null), new setCarbonUrl("/data/reason", (List<setCarbonUrl>) null), new setCarbonUrl("/data/cell_ip", (List<setCarbonUrl>) null), new setCarbonUrl("/data/sdk", (List<setCarbonUrl>) null), new setCarbonUrl("/data/custom_fields", Arrays.asList(new setCarbonUrl[]{new setCarbonUrl("/data/custom_fields/custom_field", (List<setCarbonUrl>) null)})), new setCarbonUrl("/data/device_connection_type", (List<setCarbonUrl>) null), new setCarbonUrl("/data/wifi", (List<setCarbonUrl>) null), new setCarbonUrl("/data/gps", (List<setCarbonUrl>) null), new setCarbonUrl("/data/gsm", (List<setCarbonUrl>) null)}));

    public CreateCarbonGeoPackageWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void CancelReason(java.lang.String r12, int r13, java.lang.Object[] r14) {
        /*
            if (r12 == 0) goto L_0x0006
            char[] r12 = r12.toCharArray()
        L_0x0006:
            char[] r12 = (char[]) r12
            java.lang.Object r0 = com.geocomply.internal.enqueue.values
            monitor-enter(r0)
            int r1 = r12.length     // Catch:{ all -> 0x0075 }
            char[] r1 = new char[r1]     // Catch:{ all -> 0x0075 }
            r2 = 0
            com.geocomply.internal.enqueue.BuildConfig = r2     // Catch:{ all -> 0x0075 }
            r3 = 2
            char[] r3 = new char[r3]     // Catch:{ all -> 0x0075 }
        L_0x0014:
            int r4 = com.geocomply.internal.enqueue.BuildConfig     // Catch:{ all -> 0x0075 }
            int r5 = r12.length     // Catch:{ all -> 0x0075 }
            if (r4 >= r5) goto L_0x006c
            char r5 = r12[r4]     // Catch:{ all -> 0x0075 }
            r3[r2] = r5     // Catch:{ all -> 0x0075 }
            int r4 = r4 + 1
            char r4 = r12[r4]     // Catch:{ all -> 0x0075 }
            r5 = 1
            r3[r5] = r4     // Catch:{ all -> 0x0075 }
            r4 = 58224(0xe370, float:8.1589E-41)
            r6 = 0
        L_0x0028:
            r7 = 16
            if (r6 >= r7) goto L_0x005b
            char r7 = r3[r5]     // Catch:{ all -> 0x0075 }
            char r8 = r3[r2]     // Catch:{ all -> 0x0075 }
            int r9 = r8 + r4
            int r10 = r8 << 4
            char r11 = getCode     // Catch:{ all -> 0x0075 }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r10 = r8 >>> 5
            char r11 = getMessage     // Catch:{ all -> 0x0075 }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r7 = r7 - r9
            char r7 = (char) r7     // Catch:{ all -> 0x0075 }
            r3[r5] = r7     // Catch:{ all -> 0x0075 }
            int r9 = r7 + r4
            int r10 = r7 << 4
            char r11 = CancelReason     // Catch:{ all -> 0x0075 }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r7 = r7 >>> 5
            char r10 = valueOf     // Catch:{ all -> 0x0075 }
            int r7 = r7 + r10
            r7 = r7 ^ r9
            int r8 = r8 - r7
            char r7 = (char) r8     // Catch:{ all -> 0x0075 }
            r3[r2] = r7     // Catch:{ all -> 0x0075 }
            r7 = 40503(0x9e37, float:5.6757E-41)
            int r4 = r4 - r7
            int r6 = r6 + 1
            goto L_0x0028
        L_0x005b:
            int r4 = com.geocomply.internal.enqueue.BuildConfig     // Catch:{ all -> 0x0075 }
            char r6 = r3[r2]     // Catch:{ all -> 0x0075 }
            r1[r4] = r6     // Catch:{ all -> 0x0075 }
            int r6 = r4 + 1
            char r5 = r3[r5]     // Catch:{ all -> 0x0075 }
            r1[r6] = r5     // Catch:{ all -> 0x0075 }
            int r4 = r4 + 2
            com.geocomply.internal.enqueue.BuildConfig = r4     // Catch:{ all -> 0x0075 }
            goto L_0x0014
        L_0x006c:
            java.lang.String r12 = new java.lang.String     // Catch:{ all -> 0x0075 }
            r12.<init>(r1, r2, r13)     // Catch:{ all -> 0x0075 }
            monitor-exit(r0)     // Catch:{ all -> 0x0075 }
            r14[r2] = r12
            return
        L_0x0075:
            r12 = move-exception
            monitor-exit(r0)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.provider.carbon.implworker.worker.CreateCarbonGeoPackageWorker.CancelReason(java.lang.String, int, java.lang.Object[]):void");
    }

    public static OneTimeWorkRequest getCode$d4bb801(@NonNull Document document, @NonNull Object obj, long j10) {
        Throwable cause;
        values = document;
        Data.Builder builder = new Data.Builder();
        Object[] objArr = new Object[1];
        CancelReason("閹媟潥", (ViewConfiguration.getEdgeSlop() >> 16) + 4, objArr);
        try {
            builder.putString(((String) objArr[0]).intern(), (String) ((Class) getCode.CancelReason((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 34, TextUtils.lastIndexOf("", '0') + 1009, (char) Gravity.getAbsoluteGravity(0, 0))).getMethod("put", (Class[]) null).invoke(obj, (Object[]) null));
            Object[] objArr2 = new Object[1];
            CancelReason("ၖ焮릟狕ᓆ趮", KeyEvent.normalizeMetaState(0) + 5, objArr2);
            try {
                builder.putString(((String) objArr2[0]).intern(), (String) ((Class) getCode.CancelReason(View.MeasureSpec.getSize(0) + 35, 1008 - (ViewConfiguration.getJumpTapTimeout() >> 16), (char) Color.blue(0))).getMethod("ClientDeviceConfigListenerNotFoundException", (Class[]) null).invoke(obj, (Object[]) null));
                Object[] objArr3 = new Object[1];
                CancelReason("䗝ꍳꢙ顨쮗畓⧾皏ݨ", 11 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), objArr3);
                try {
                    builder.putString(((String) objArr3[0]).intern(), (String) ((Class) getCode.CancelReason(ImageFormat.getBitsPerPixel(0) + 36, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 1007, (char) Gravity.getAbsoluteGravity(0, 0))).getMethod("BuildConfig", (Class[]) null).invoke(obj, (Object[]) null));
                    OneTimeWorkRequest oneTimeWorkRequest = (OneTimeWorkRequest) ((OneTimeWorkRequest.Builder) ((OneTimeWorkRequest.Builder) new OneTimeWorkRequest.Builder(CreateCarbonGeoPackageWorker.class).addTag("CreateCarbonGeoPackageWorker")).setInputData(builder.build())).setInitialDelay(j10, TimeUnit.MILLISECONDS).build();
                    int i10 = fromCode + 23;
                    CustomFields = i10 % 128;
                    int i11 = i10 % 2;
                    return oneTimeWorkRequest;
                } catch (Throwable th2) {
                    if (cause != null) {
                        throw cause;
                    }
                    throw th2;
                }
            } finally {
                cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
            }
        } finally {
            Throwable cause2 = th.getCause();
            if (cause2 != null) {
                throw cause2;
            }
        }
    }

    private static Document valueOf(Data data) throws ParserConfigurationException {
        Data data2 = data;
        int i10 = CustomFields + 35;
        fromCode = i10 % 128;
        int i11 = i10 % 2;
        try {
            Document newDocument = ((DocumentBuilder) ((Class) getCode.CancelReason(41 - TextUtils.indexOf("", '0'), TextUtils.lastIndexOf("", '0') + 11139, (char) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 61397))).getMethod("values", (Class[]) null).invoke((Object) null, (Object[]) null)).newDocument();
            boolean z10 = false;
            Object[] objArr = new Object[1];
            CancelReason("閹媟潥", 4 - View.resolveSizeAndState(0, 0, 0), objArr);
            String string = data2.getString(((String) objArr[0]).intern());
            Object[] objArr2 = new Object[1];
            CancelReason("ၖ焮릟狕ᓆ趮", -16777211 - Color.rgb(0, 0, 0), objArr2);
            String string2 = data2.getString(((String) objArr2[0]).intern());
            Object[] objArr3 = new Object[1];
            CancelReason("䗝ꍳꢙ顨쮗畓⧾皏ݨ", (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) + 10, objArr3);
            String string3 = data2.getString(((String) objArr3[0]).intern());
            Object[] objArr4 = new Object[1];
            CancelReason("㮞㋰蛹仚", 4 - TextUtils.getTrimmedLength(""), objArr4);
            Element createElement = newDocument.createElement(((String) objArr4[0]).intern());
            Object[] objArr5 = new Object[1];
            CancelReason("䗝ꍳꢙ顨쮗畓⧾皏ݨ", 11 - View.combineMeasuredStates(0, 0), objArr5);
            createElement.setAttribute(((String) objArr5[0]).intern(), string3);
            Object[] objArr6 = new Object[1];
            CancelReason("閹媟潥", TextUtils.indexOf("", "", 0, 0) + 4, objArr6);
            Element createElement2 = newDocument.createElement(((String) objArr6[0]).intern());
            createElement2.setTextContent(string);
            createElement.appendChild(createElement2);
            Object[] objArr7 = new Object[1];
            CancelReason("ၖ焮릟狕ᓆ趮", MotionEvent.axisFromString("") + 6, objArr7);
            Element createElement3 = newDocument.createElement(((String) objArr7[0]).intern());
            createElement3.setTextContent(string2);
            createElement.appendChild(createElement3);
            newDocument.appendChild(createElement);
            int i12 = CustomFields + 1;
            fromCode = i12 % 128;
            if (i12 % 2 != 0) {
                z10 = true;
            }
            if (!z10) {
                return newDocument;
            }
            try {
                throw null;
            } catch (Throwable th2) {
                throw th2;
            }
        } catch (Throwable th3) {
            Throwable cause = th3.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th3;
        }
    }

    private Document values(@NonNull Document document) throws ParserConfigurationException, XPathExpressionException {
        char c10;
        Document newDocument;
        Node importNode;
        int i10 = fromCode + 79;
        CustomFields = i10 % 128;
        if (i10 % 2 == 0) {
            c10 = '[';
        } else {
            c10 = '&';
        }
        if (c10 != '[') {
            XPath newXPath = XPathFactory.newInstance().newXPath();
            try {
                newDocument = ((DocumentBuilder) ((Class) getCode.CancelReason(42 - View.getDefaultSize(0, 0), 11139 - (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)), (char) ((Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) + 61396))).getMethod("values", (Class[]) null).invoke((Object) null, (Object[]) null)).newDocument();
                importNode = newDocument.importNode(this.BuildConfig.getCode(document, newXPath), true);
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
        } else {
            XPath newXPath2 = XPathFactory.newInstance().newXPath();
            try {
                newDocument = ((DocumentBuilder) ((Class) getCode.CancelReason(-16777174 - Color.rgb(0, 0, 0), 11138 - Color.red(0), (char) (61397 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))))).getMethod("values", (Class[]) null).invoke((Object) null, (Object[]) null)).newDocument();
                importNode = newDocument.importNode(this.BuildConfig.getCode(document, newXPath2), false);
            } catch (Throwable th3) {
                Throwable cause2 = th3.getCause();
                if (cause2 != null) {
                    throw cause2;
                }
                throw th3;
            }
        }
        newDocument.appendChild(importNode);
        return newDocument;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v0, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00a3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.geocomply.workmanager.Worker.Result doWork() {
        /*
            r13 = this;
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            java.lang.String r1 = "values"
            java.lang.String r2 = ""
            java.lang.String r3 = "CreateGeoPackageWorker doWork"
            r4 = 1
            java.lang.Object[] r5 = new java.lang.Object[r4]     // Catch:{ all -> 0x014d }
            r6 = 0
            r5[r6] = r3     // Catch:{ all -> 0x014d }
            int r3 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x014d }
            int r3 = r3 >> 24
            int r3 = 41 - r3
            int r7 = android.text.TextUtils.getOffsetAfter(r2, r6)     // Catch:{ all -> 0x014d }
            int r7 = 10024 - r7
            int r8 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x014d }
            int r8 = r8 >> 8
            int r8 = r8 + 12278
            char r8 = (char) r8     // Catch:{ all -> 0x014d }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r7, r8)     // Catch:{ all -> 0x014d }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x014d }
            java.lang.Class[] r7 = new java.lang.Class[r4]     // Catch:{ all -> 0x014d }
            r7[r6] = r0     // Catch:{ all -> 0x014d }
            java.lang.reflect.Method r3 = r3.getMethod(r1, r7)     // Catch:{ all -> 0x014d }
            r7 = 0
            r3.invoke(r7, r5)     // Catch:{ all -> 0x014d }
            com.geocomply.workmanager.datatypes.Data r3 = r13.getInputData()
            com.geocomply.workmanager.datatypes.Data$Builder r5 = new com.geocomply.workmanager.datatypes.Data$Builder
            r5.<init>()
            java.lang.String r8 = "carbon_xml_data"
            r5.putString(r8, r2)
            r2 = 2
            org.w3c.dom.Document r9 = values     // Catch:{ Exception -> 0x00f4 }
            if (r9 == 0) goto L_0x0070
            boolean r9 = r9.hasChildNodes()     // Catch:{ Exception -> 0x00f4 }
            if (r9 == 0) goto L_0x0052
            r9 = 1
            goto L_0x0053
        L_0x0052:
            r9 = 0
        L_0x0053:
            if (r9 == r4) goto L_0x0056
            goto L_0x0070
        L_0x0056:
            int r3 = fromCode
            int r3 = r3 + 99
            int r9 = r3 % 128
            CustomFields = r9
            int r3 = r3 % r2
            if (r3 == 0) goto L_0x0068
            org.w3c.dom.Document r3 = values     // Catch:{ Exception -> 0x00f4 }
            org.w3c.dom.Document r3 = r13.values(r3)     // Catch:{ Exception -> 0x00f4 }
            goto L_0x00a1
        L_0x0068:
            org.w3c.dom.Document r3 = values     // Catch:{ Exception -> 0x00f4 }
            r13.values(r3)     // Catch:{ Exception -> 0x00f4 }
            throw r7     // Catch:{ all -> 0x006e }
        L_0x006e:
            r0 = move-exception
            throw r0
        L_0x0070:
            r9 = 79
            if (r3 == 0) goto L_0x0077
            r10 = 61
            goto L_0x0079
        L_0x0077:
            r10 = 79
        L_0x0079:
            if (r10 == r9) goto L_0x0096
            int r9 = CustomFields
            int r9 = r9 + 125
            int r10 = r9 % 128
            fromCode = r10
            int r9 = r9 % r2
            if (r9 == 0) goto L_0x0088
            r9 = 1
            goto L_0x0089
        L_0x0088:
            r9 = 0
        L_0x0089:
            if (r9 == r4) goto L_0x0090
            org.w3c.dom.Document r3 = valueOf(r3)     // Catch:{ Exception -> 0x00f4 }
            goto L_0x00a1
        L_0x0090:
            valueOf(r3)     // Catch:{ Exception -> 0x00f4 }
            throw r7     // Catch:{ all -> 0x0094 }
        L_0x0094:
            r0 = move-exception
            throw r0
        L_0x0096:
            org.w3c.dom.Document r3 = values     // Catch:{ Exception -> 0x00f4 }
            int r9 = CustomFields
            int r9 = r9 + 97
            int r10 = r9 % 128
            fromCode = r10
            int r9 = r9 % r2
        L_0x00a1:
            if (r3 == 0) goto L_0x013b
            int r9 = CustomFields
            int r9 = r9 + 97
            int r10 = r9 % 128
            fromCode = r10
            int r9 = r9 % r2
            java.lang.Object[] r9 = new java.lang.Object[r4]     // Catch:{ all -> 0x00eb }
            r9[r6] = r3     // Catch:{ all -> 0x00eb }
            int r3 = android.graphics.Color.red(r6)     // Catch:{ all -> 0x00eb }
            int r3 = r3 + 42
            int r10 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x00eb }
            int r10 = r10 >> 16
            int r10 = 11138 - r10
            r11 = 61397(0xefd5, float:8.6036E-41)
            int r12 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x00eb }
            int r12 = r12 >> 16
            int r11 = r11 - r12
            char r11 = (char) r11     // Catch:{ all -> 0x00eb }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r10, r11)     // Catch:{ all -> 0x00eb }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x00eb }
            java.lang.String r10 = "valueOf"
            java.lang.Class[] r11 = new java.lang.Class[r4]     // Catch:{ all -> 0x00eb }
            java.lang.Class<org.w3c.dom.Document> r12 = org.w3c.dom.Document.class
            r11[r6] = r12     // Catch:{ all -> 0x00eb }
            java.lang.reflect.Method r3 = r3.getMethod(r10, r11)     // Catch:{ all -> 0x00eb }
            java.lang.Object r3 = r3.invoke(r7, r9)     // Catch:{ all -> 0x00eb }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x00eb }
            boolean r9 = android.text.TextUtils.isEmpty(r3)     // Catch:{ Exception -> 0x00f4 }
            if (r9 != 0) goto L_0x013b
            r5.putString(r8, r3)     // Catch:{ Exception -> 0x00f4 }
            goto L_0x013b
        L_0x00eb:
            r3 = move-exception
            java.lang.Throwable r8 = r3.getCause()     // Catch:{ Exception -> 0x00f4 }
            if (r8 == 0) goto L_0x00f3
            throw r8     // Catch:{ Exception -> 0x00f4 }
        L_0x00f3:
            throw r3     // Catch:{ Exception -> 0x00f4 }
        L_0x00f4:
            r3 = move-exception
            java.lang.String r8 = "Can not close the writer when transform the XML data for engine request. Details: {0}"
            java.lang.Object[] r9 = new java.lang.Object[r4]
            java.lang.String r10 = r3.getMessage()
            r9[r6] = r10
            r10 = 3
            java.lang.Object[] r11 = new java.lang.Object[r10]     // Catch:{ all -> 0x0144 }
            r11[r2] = r9     // Catch:{ all -> 0x0144 }
            r11[r4] = r8     // Catch:{ all -> 0x0144 }
            r11[r6] = r3     // Catch:{ all -> 0x0144 }
            int r3 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x0144 }
            int r3 = r3 >> 16
            int r3 = 41 - r3
            int r8 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x0144 }
            int r8 = r8 >> 16
            int r8 = r8 + 10024
            float r9 = android.util.TypedValue.complexToFloat(r6)     // Catch:{ all -> 0x0144 }
            r12 = 0
            int r9 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
            int r9 = r9 + 12278
            char r9 = (char) r9     // Catch:{ all -> 0x0144 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r8, r9)     // Catch:{ all -> 0x0144 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x0144 }
            java.lang.Class[] r8 = new java.lang.Class[r10]     // Catch:{ all -> 0x0144 }
            java.lang.Class<java.lang.Throwable> r9 = java.lang.Throwable.class
            r8[r6] = r9     // Catch:{ all -> 0x0144 }
            r8[r4] = r0     // Catch:{ all -> 0x0144 }
            java.lang.Class<java.lang.Object[]> r0 = java.lang.Object[].class
            r8[r2] = r0     // Catch:{ all -> 0x0144 }
            java.lang.reflect.Method r0 = r3.getMethod(r1, r8)     // Catch:{ all -> 0x0144 }
            r0.invoke(r7, r11)     // Catch:{ all -> 0x0144 }
        L_0x013b:
            com.geocomply.workmanager.datatypes.Data r0 = r5.build()
            com.geocomply.workmanager.Worker$Result r0 = com.geocomply.workmanager.Worker.Result.success(r0)
            return r0
        L_0x0144:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x014c
            throw r1
        L_0x014c:
            throw r0
        L_0x014d:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0155
            throw r1
        L_0x0155:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.provider.carbon.implworker.worker.CreateCarbonGeoPackageWorker.doWork():com.geocomply.workmanager.Worker$Result");
    }
}
