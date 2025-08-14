package com.bumptech.glide.load;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b6.u;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import v5.b;

public final class a {
    /* JADX INFO: finally extract failed */
    public static int a(@NonNull List<ImageHeaderParser> list, @Nullable InputStream inputStream, @NonNull b bVar) throws IOException {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new u(inputStream, bVar);
        }
        inputStream.mark(5242880);
        int i10 = 0;
        int size = list.size();
        while (i10 < size) {
            try {
                int a10 = list.get(i10).a(inputStream, bVar);
                if (a10 != -1) {
                    inputStream.reset();
                    return a10;
                }
                inputStream.reset();
                i10++;
            } catch (Throwable th2) {
                inputStream.reset();
                throw th2;
            }
        }
        return -1;
    }

    /* JADX INFO: finally extract failed */
    @NonNull
    public static ImageHeaderParser.ImageType b(@NonNull List<ImageHeaderParser> list, @Nullable InputStream inputStream, @NonNull b bVar) throws IOException {
        if (inputStream == null) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new u(inputStream, bVar);
        }
        inputStream.mark(5242880);
        int i10 = 0;
        int size = list.size();
        while (i10 < size) {
            try {
                ImageHeaderParser.ImageType c10 = list.get(i10).c(inputStream);
                if (c10 != ImageHeaderParser.ImageType.UNKNOWN) {
                    inputStream.reset();
                    return c10;
                }
                inputStream.reset();
                i10++;
            } catch (Throwable th2) {
                inputStream.reset();
                throw th2;
            }
        }
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    @NonNull
    public static ImageHeaderParser.ImageType c(@NonNull List<ImageHeaderParser> list, @Nullable ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer == null) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            ImageHeaderParser.ImageType b10 = list.get(i10).b(byteBuffer);
            if (b10 != ImageHeaderParser.ImageType.UNKNOWN) {
                return b10;
            }
        }
        return ImageHeaderParser.ImageType.UNKNOWN;
    }
}
