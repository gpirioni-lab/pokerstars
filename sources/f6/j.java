package f6;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.a;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import r5.h;
import u5.v;
import v5.b;

public class j implements r5.j<InputStream, c> {

    /* renamed from: a  reason: collision with root package name */
    private final List<ImageHeaderParser> f11353a;

    /* renamed from: b  reason: collision with root package name */
    private final r5.j<ByteBuffer, c> f11354b;

    /* renamed from: c  reason: collision with root package name */
    private final b f11355c;

    public j(List<ImageHeaderParser> list, r5.j<ByteBuffer, c> jVar, b bVar) {
        this.f11353a = list;
        this.f11354b = jVar;
        this.f11355c = bVar;
    }

    private static byte[] e(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int read = inputStream.read(bArr);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                }
            }
        } catch (IOException e10) {
            if (!Log.isLoggable("StreamGifDecoder", 5)) {
                return null;
            }
            Log.w("StreamGifDecoder", "Error reading data from stream", e10);
            return null;
        }
    }

    /* renamed from: c */
    public v<c> a(@NonNull InputStream inputStream, int i10, int i11, @NonNull h hVar) throws IOException {
        byte[] e10 = e(inputStream);
        if (e10 == null) {
            return null;
        }
        return this.f11354b.a(ByteBuffer.wrap(e10), i10, i11, hVar);
    }

    /* renamed from: d */
    public boolean b(@NonNull InputStream inputStream, @NonNull h hVar) throws IOException {
        if (((Boolean) hVar.c(i.f11352b)).booleanValue() || a.b(this.f11353a, inputStream, this.f11355c) != ImageHeaderParser.ImageType.GIF) {
            return false;
        }
        return true;
    }
}
