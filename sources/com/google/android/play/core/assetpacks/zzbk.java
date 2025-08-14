package com.google.android.play.core.assetpacks;

import com.google.android.play.core.internal.zzcm;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.SequenceInputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

final class zzbk extends zzcm {
    private final File zza;
    private final File zzb;
    private final NavigableMap zzc = new TreeMap();

    zzbk(File file, File file2) throws IOException {
        this.zza = file;
        this.zzb = file2;
        List<File> zza2 = zzep.zza(file, file2);
        if (!zza2.isEmpty()) {
            long j10 = 0;
            for (File file3 : zza2) {
                this.zzc.put(Long.valueOf(j10), file3);
                j10 += file3.length();
            }
            return;
        }
        throw new zzck(String.format("Virtualized slice archive empty for %s, %s", new Object[]{file, file2}));
    }

    private final InputStream zzd(long j10, Long l10) throws IOException {
        FileInputStream fileInputStream = new FileInputStream((File) this.zzc.get(l10));
        if (fileInputStream.skip(j10 - l10.longValue()) == j10 - l10.longValue()) {
            return fileInputStream;
        }
        throw new zzck(String.format("Virtualized slice archive corrupt, could not skip in file with key %s", new Object[]{l10}));
    }

    public final void close() {
    }

    public final long zza() {
        Map.Entry lastEntry = this.zzc.lastEntry();
        return ((Long) lastEntry.getKey()).longValue() + ((File) lastEntry.getValue()).length();
    }

    /* access modifiers changed from: protected */
    public final InputStream zzb(long j10, long j11) throws IOException {
        if (j10 < 0 || j11 < 0) {
            throw new zzck(String.format("Invalid input parameters %s, %s", new Object[]{Long.valueOf(j10), Long.valueOf(j11)}));
        }
        long j12 = j10 + j11;
        if (j12 <= zza()) {
            Long l10 = (Long) this.zzc.floorKey(Long.valueOf(j10));
            Long l11 = (Long) this.zzc.floorKey(Long.valueOf(j12));
            if (l10.equals(l11)) {
                return new zzbj(zzd(j10, l10), j11);
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(zzd(j10, l10));
            Collection values = this.zzc.subMap(l10, false, l11, false).values();
            if (!values.isEmpty()) {
                arrayList.add(new zzdr(Collections.enumeration(values)));
            }
            arrayList.add(new zzbj(new FileInputStream((File) this.zzc.get(l11)), j11 - (l11.longValue() - j10)));
            return new SequenceInputStream(Collections.enumeration(arrayList));
        }
        throw new zzck(String.format("Trying to access archive out of bounds. Archive ends at: %s. Tried accessing: %s", new Object[]{Long.valueOf(zza()), Long.valueOf(j12)}));
    }
}
