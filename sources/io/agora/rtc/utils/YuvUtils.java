package io.agora.rtc.utils;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.ImageFormat;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.media.Image;
import android.util.Log;
import io.agora.rtc.gl.JavaI420Buffer;
import io.agora.rtc.gl.VideoFrame;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.Buffer;
import java.nio.ByteBuffer;

@TargetApi(21)
public class YuvUtils {
    public static final int I420 = 35;
    public static final int NV21 = 17;
    private static final String TAG = "YuvUtils";

    static class Plane {
        private ByteBuffer buffer;
        private int pixelStride;
        private int rowStride;

        public Plane(ByteBuffer byteBuffer, int i10, int i11) {
            this.buffer = byteBuffer;
            this.rowStride = i10;
            this.pixelStride = i11;
        }

        public ByteBuffer getBuffer() {
            return this.buffer;
        }

        public int getPixelStride() {
            return this.pixelStride;
        }

        public int getRowStride() {
            return this.rowStride;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x007e  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0081  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x009a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static byte[] getImageData(android.media.Image r20, int r21) {
        /*
            r0 = r21
            r1 = 17
            r2 = 35
            if (r0 == r2) goto L_0x0013
            if (r0 != r1) goto L_0x000b
            goto L_0x0013
        L_0x000b:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "only support COLOR_FormatI420 and COLOR_FormatNV21"
            r0.<init>(r1)
            throw r0
        L_0x0013:
            boolean r3 = supportedImageFormat(r20)
            if (r3 == 0) goto L_0x00e1
            android.graphics.Rect r3 = r20.getCropRect()
            int r4 = r20.getFormat()
            int r5 = r3.width()
            int r6 = r3.height()
            android.media.Image$Plane[] r7 = r20.getPlanes()
            int r8 = r5 * r6
            int r4 = android.graphics.ImageFormat.getBitsPerPixel(r4)
            int r4 = r4 * r8
            int r4 = r4 / 8
            byte[] r4 = new byte[r4]
            r9 = 0
            r10 = r7[r9]
            int r10 = r10.getRowStride()
            byte[] r10 = new byte[r10]
            r11 = 1
            r12 = 0
            r13 = 0
            r14 = 1
        L_0x0046:
            int r15 = r7.length
            if (r12 >= r15) goto L_0x00e0
            r15 = 2
            if (r12 == 0) goto L_0x0068
            if (r12 == r11) goto L_0x005e
            if (r12 == r15) goto L_0x0051
            goto L_0x006a
        L_0x0051:
            if (r0 != r2) goto L_0x005a
            double r13 = (double) r8
            r15 = 4608308318706860032(0x3ff4000000000000, double:1.25)
            double r13 = r13 * r15
            int r13 = (int) r13
            goto L_0x0069
        L_0x005a:
            if (r0 != r1) goto L_0x006a
            r13 = r8
            goto L_0x0066
        L_0x005e:
            if (r0 != r2) goto L_0x0062
            r13 = r8
            goto L_0x0069
        L_0x0062:
            if (r0 != r1) goto L_0x006a
            int r13 = r8 + 1
        L_0x0066:
            r14 = 2
            goto L_0x006a
        L_0x0068:
            r13 = 0
        L_0x0069:
            r14 = 1
        L_0x006a:
            r15 = r7[r12]
            java.nio.ByteBuffer r15 = r15.getBuffer()
            r16 = r7[r12]
            int r16 = r16.getRowStride()
            r17 = r7[r12]
            int r1 = r17.getPixelStride()
            if (r12 != 0) goto L_0x0081
            r17 = 0
            goto L_0x0083
        L_0x0081:
            r17 = 1
        L_0x0083:
            int r2 = r5 >> r17
            int r9 = r6 >> r17
            int r11 = r3.top
            int r11 = r11 >> r17
            int r11 = r11 * r16
            int r0 = r3.left
            int r0 = r0 >> r17
            int r0 = r0 * r1
            int r11 = r11 + r0
            r15.position(r11)
            r0 = 0
        L_0x0098:
            if (r0 >= r9) goto L_0x00d2
            r11 = 1
            if (r1 != r11) goto L_0x00a7
            if (r14 != r11) goto L_0x00a7
            r15.get(r4, r13, r2)
            int r13 = r13 + r2
            r18 = r3
            r3 = r2
            goto L_0x00bf
        L_0x00a7:
            int r17 = r2 + -1
            int r17 = r17 * r1
            r18 = r3
            int r3 = r17 + 1
            r11 = 0
            r15.get(r10, r11, r3)
        L_0x00b3:
            if (r11 >= r2) goto L_0x00bf
            int r19 = r11 * r1
            byte r19 = r10[r19]
            r4[r13] = r19
            int r13 = r13 + r14
            int r11 = r11 + 1
            goto L_0x00b3
        L_0x00bf:
            int r11 = r9 + -1
            if (r0 >= r11) goto L_0x00cd
            int r11 = r15.position()
            int r11 = r11 + r16
            int r11 = r11 - r3
            r15.position(r11)
        L_0x00cd:
            int r0 = r0 + 1
            r3 = r18
            goto L_0x0098
        L_0x00d2:
            r18 = r3
            int r12 = r12 + 1
            r0 = r21
            r1 = 17
            r2 = 35
            r9 = 0
            r11 = 1
            goto L_0x0046
        L_0x00e0:
            return r4
        L_0x00e1:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "can't convert Image to byte array, format "
            r1.append(r2)
            int r2 = r20.getFormat()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.utils.YuvUtils.getImageData(android.media.Image, int):byte[]");
    }

    public static boolean supportedImageFormat(Image image) {
        int format = image.getFormat();
        return format == 17 || format == 35 || format == 842094169;
    }

    public static void write420ImageToFile(Image image, String str) {
        if (image != null) {
            try {
                YuvImage yuvImage = new YuvImage(yuv420toNV21(image), 17, image.getWidth(), image.getHeight(), (int[]) null);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                yuvImage.compressToJpeg(new Rect(0, 0, image.getWidth(), image.getHeight()), 100, byteArrayOutputStream);
                File file = new File(str);
                file.createNewFile();
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                fileOutputStream.write(byteArrayOutputStream.toByteArray());
                fileOutputStream.flush();
                fileOutputStream.close();
            } catch (IOException e10) {
                Log.e(TAG, e10.toString());
            }
        }
    }

    public static boolean writeNV21ToFile(byte[] bArr, int i10, int i11, String str) {
        YuvImage yuvImage = new YuvImage(bArr, 17, i10, i11, (int[]) null);
        Rect rect = new Rect(0, 0, i10, i11);
        try {
            File file = new File(str);
            file.createNewFile();
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            yuvImage.compressToJpeg(rect, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            return true;
        } catch (IOException e10) {
            Log.e(TAG, e10.toString());
            return false;
        }
    }

    public static void writeRawData(byte[] bArr, String str) {
        if (bArr != null && bArr.length != 0) {
            try {
                File file = new File(str);
                file.createNewFile();
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                bufferedOutputStream.write(bArr);
                bufferedOutputStream.flush();
                bufferedOutputStream.close();
            } catch (IOException e10) {
                Log.e(TAG, e10.toString());
            }
        }
    }

    public static void writeRgbaToFile(Buffer buffer, int i10, int i11, String str) {
        try {
            File file = new File(str);
            file.createNewFile();
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            Bitmap createBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
            createBitmap.copyPixelsFromBuffer(buffer);
            createBitmap.compress(Bitmap.CompressFormat.JPEG, 50, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (IOException e10) {
            Log.e(TAG, e10.toString());
        }
    }

    public static byte[] yuv420toNV21(Image image) {
        int i10;
        Rect cropRect = image.getCropRect();
        int format = image.getFormat();
        int width = cropRect.width();
        int height = cropRect.height();
        Image.Plane[] planes = image.getPlanes();
        int i11 = width * height;
        byte[] bArr = new byte[((ImageFormat.getBitsPerPixel(format) * i11) / 8)];
        byte[] bArr2 = new byte[planes[0].getRowStride()];
        int i12 = 1;
        int i13 = 0;
        int i14 = 0;
        int i15 = 1;
        while (i13 < planes.length) {
            if (i13 != 0) {
                if (i13 == i12) {
                    i14 = i11 + 1;
                } else if (i13 == 2) {
                    i14 = i11;
                }
                i15 = 2;
            } else {
                i14 = 0;
                i15 = 1;
            }
            ByteBuffer buffer = planes[i13].getBuffer();
            int rowStride = planes[i13].getRowStride();
            int pixelStride = planes[i13].getPixelStride();
            int i16 = i13 == 0 ? 0 : 1;
            int i17 = width >> i16;
            int i18 = height >> i16;
            int i19 = width;
            int i20 = height;
            buffer.position(((cropRect.top >> i16) * rowStride) + ((cropRect.left >> i16) * pixelStride));
            for (int i21 = 0; i21 < i18; i21++) {
                if (pixelStride == 1 && i15 == 1) {
                    buffer.get(bArr, i14, i17);
                    i14 += i17;
                    i10 = i17;
                } else {
                    i10 = ((i17 - 1) * pixelStride) + 1;
                    buffer.get(bArr2, 0, i10);
                    for (int i22 = 0; i22 < i17; i22++) {
                        bArr[i14] = bArr2[i22 * pixelStride];
                        i14 += i15;
                    }
                }
                if (i21 < i18 - 1) {
                    buffer.position((buffer.position() + rowStride) - i10);
                }
            }
            i13++;
            width = i19;
            height = i20;
            i12 = 1;
        }
        return bArr;
    }

    public static byte[] yuv420toNV21(byte[] bArr, int i10, int i11) {
        return yuv420toNV21((VideoFrame.I420Buffer) JavaI420Buffer.createYUV(bArr, i10, i11), i10, i11);
    }

    public static byte[] yuv420toNV21(VideoFrame.I420Buffer i420Buffer, int i10, int i11) {
        int i12;
        int i13 = i10;
        int i14 = i11;
        Rect rect = new Rect(0, 0, i13, i14);
        int i15 = 3;
        int i16 = 1;
        int i17 = 2;
        Plane[] planeArr = {new Plane(i420Buffer.getDataY(), i420Buffer.getStrideY(), 1), new Plane(i420Buffer.getDataU(), i420Buffer.getStrideU(), 1), new Plane(i420Buffer.getDataV(), i420Buffer.getStrideV(), 1)};
        int i18 = i13 * i14;
        byte[] bArr = new byte[((ImageFormat.getBitsPerPixel(35) * i18) / 8)];
        byte[] bArr2 = new byte[planeArr[0].getRowStride()];
        int i19 = 0;
        int i20 = 0;
        int i21 = 1;
        while (i19 < i15) {
            if (i19 != 0) {
                if (i19 == i16) {
                    i20 = i18 + 1;
                } else if (i19 == i17) {
                    i20 = i18;
                }
                i21 = 2;
            } else {
                i20 = 0;
                i21 = 1;
            }
            ByteBuffer buffer = planeArr[i19].getBuffer();
            int rowStride = planeArr[i19].getRowStride();
            int pixelStride = planeArr[i19].getPixelStride();
            int i22 = i19 == 0 ? 0 : 1;
            int i23 = i13 >> i22;
            int i24 = i14 >> i22;
            buffer.position(((rect.top >> i22) * rowStride) + ((rect.left >> i22) * pixelStride));
            int i25 = 0;
            while (i25 < i24) {
                if (pixelStride == 1 && i21 == 1) {
                    buffer.get(bArr, i20, i23);
                    i20 += i23;
                    i12 = i23;
                } else {
                    i12 = ((i23 - 1) * pixelStride) + 1;
                    buffer.get(bArr2, 0, i12);
                    for (int i26 = 0; i26 < i23; i26++) {
                        bArr[i20] = bArr2[i26 * pixelStride];
                        i20 += i21;
                    }
                }
                if (i25 < i24 - 1) {
                    buffer.position((buffer.position() + rowStride) - i12);
                }
                i25++;
                int i27 = i11;
            }
            i19++;
            i13 = i10;
            i14 = i11;
            i15 = 3;
            i17 = 2;
            i16 = 1;
        }
        return bArr;
    }
}
