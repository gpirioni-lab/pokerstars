package com.google.android.play.core.assetpacks;

import android.os.ParcelFileDescriptor;
import com.google.android.play.core.internal.zzco;
import com.google.android.play.core.tasks.Tasks;
import java.io.InputStream;
import java.util.concurrent.ExecutionException;

final class zzbu {
    private final zzco zza;

    zzbu(zzco zzco) {
        this.zza = zzco;
    }

    /* access modifiers changed from: package-private */
    public final InputStream zza(int i10, String str, String str2, int i11) {
        try {
            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) Tasks.await(((zzy) this.zza.zza()).zza(i10, str, str2, i11));
            if (parcelFileDescriptor != null && parcelFileDescriptor.getFileDescriptor() != null) {
                return new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor);
            }
            throw new zzck(String.format("Corrupted ParcelFileDescriptor, session %s packName %s sliceId %s, chunkNumber %s", new Object[]{Integer.valueOf(i10), str, str2, Integer.valueOf(i11)}), i10);
        } catch (ExecutionException e10) {
            throw new zzck(String.format("Error opening chunk file, session %s packName %s sliceId %s, chunkNumber %s", new Object[]{Integer.valueOf(i10), str, str2, Integer.valueOf(i11)}), e10, i10);
        } catch (InterruptedException e11) {
            throw new zzck("Extractor was interrupted while waiting for chunk file.", e11, i10);
        }
    }
}
