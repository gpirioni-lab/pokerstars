package org.cocos2dx.lib;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public final class Cocos2dxBitmap {
    private static final int HORIZONTAL_ALIGN_CENTER = 3;
    private static final int HORIZONTAL_ALIGN_LEFT = 1;
    private static final int HORIZONTAL_ALIGN_RIGHT = 2;
    private static final int VERTICAL_ALIGN_BOTTOM = 2;
    private static final int VERTICAL_ALIGN_CENTER = 3;
    private static final int VERTICAL_ALIGN_TOP = 1;
    private static Context sContext;

    public static boolean createTextBitmapShadowStroke(byte[] bArr, String str, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, boolean z10, float f10, float f11, float f12, float f13, boolean z11, int i18, int i19, int i20, int i21, float f14) {
        byte[] bArr2 = bArr;
        int i22 = i16;
        int i23 = 0;
        if (!(bArr2 == null || bArr2.length == 0)) {
            String str2 = new String(bArr);
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            int i24 = i15 & 15;
            if (i24 == 2) {
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            } else if (i24 == 3) {
                alignment = Layout.Alignment.ALIGN_CENTER;
            }
            Layout.Alignment alignment2 = alignment;
            TextPaint newPaint = newPaint(str, i10);
            if (z11) {
                newPaint.setStyle(Paint.Style.STROKE);
                newPaint.setStrokeWidth(f14);
            }
            StaticLayout staticLayout = new StaticLayout(str2, newPaint, i22 <= 0 ? (int) Math.ceil((double) Layout.getDesiredWidth(str2, newPaint)) : i22, alignment2, 1.0f, 0.0f, false);
            int width = staticLayout.getWidth();
            int lineTop = staticLayout.getLineTop(staticLayout.getLineCount());
            int max = Math.max(width, i22);
            int i25 = i17 > 0 ? i17 : lineTop;
            if (!(max == 0 || i25 == 0)) {
                int i26 = i24 == 3 ? (max - width) / 2 : i24 == 2 ? max - width : 0;
                int i27 = (i15 >> 4) & 15;
                if (i27 == 2) {
                    i23 = i25 - lineTop;
                } else if (i27 == 3) {
                    i23 = (i25 - lineTop) / 2;
                }
                Bitmap createBitmap = Bitmap.createBitmap(max, i25, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.translate((float) i26, (float) i23);
                if (z11) {
                    newPaint.setARGB(i21, i18, i19, i20);
                    staticLayout.draw(canvas);
                }
                newPaint.setStyle(Paint.Style.FILL);
                newPaint.setARGB(i14, i11, i12, i13);
                staticLayout.draw(canvas);
                initNativeObject(createBitmap);
                return true;
            }
        }
        return false;
    }

    public static int getFontSizeAccordingHeight(int i10) {
        TextPaint textPaint = new TextPaint();
        Rect rect = new Rect();
        textPaint.setTypeface(Typeface.DEFAULT);
        boolean z10 = false;
        int i11 = 1;
        while (!z10) {
            textPaint.setTextSize((float) i11);
            textPaint.getTextBounds("SghMNy", 0, 6, rect);
            i11++;
            if (i10 - rect.height() <= 2) {
                z10 = true;
            }
        }
        return i11;
    }

    private static byte[] getPixels(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        byte[] bArr = new byte[(bitmap.getWidth() * bitmap.getHeight() * 4)];
        ByteBuffer wrap = ByteBuffer.wrap(bArr);
        wrap.order(ByteOrder.nativeOrder());
        bitmap.copyPixelsToBuffer(wrap);
        return bArr;
    }

    private static String getStringWithEllipsis(String str, float f10, float f11) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        TextPaint textPaint = new TextPaint();
        textPaint.setTypeface(Typeface.DEFAULT);
        textPaint.setTextSize(f11);
        return TextUtils.ellipsize(str, textPaint, f10, TextUtils.TruncateAt.END).toString();
    }

    private static void initNativeObject(Bitmap bitmap) {
        byte[] pixels = getPixels(bitmap);
        if (pixels != null) {
            nativeInitBitmapDC(bitmap.getWidth(), bitmap.getHeight(), pixels);
        }
    }

    private static native void nativeInitBitmapDC(int i10, int i11, byte[] bArr);

    private static TextPaint newPaint(String str, int i10) {
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize((float) i10);
        textPaint.setAntiAlias(true);
        if (str.endsWith(".ttf")) {
            try {
                textPaint.setTypeface(Cocos2dxTypefaces.get(sContext, str));
            } catch (Exception unused) {
                Log.e("Cocos2dxBitmap", "error to create ttf type face: " + str);
                textPaint.setTypeface(Typeface.create(str, 0));
            }
        } else {
            textPaint.setTypeface(Typeface.create(str, 0));
        }
        return textPaint;
    }

    public static void setContext(Context context) {
        sContext = context;
    }
}
