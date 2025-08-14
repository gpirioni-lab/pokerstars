package com.google.android.exoplayer2.extractor.mp4;

import android.support.v4.media.session.PlaybackStateCompat;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

@Deprecated
final class Sniffer {
    public static final int BRAND_HEIC = 1751476579;
    public static final int BRAND_QUICKTIME = 1903435808;
    private static final int[] COMPATIBLE_BRANDS = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, Atom.TYPE_avc1, Atom.TYPE_hvc1, Atom.TYPE_hev1, Atom.TYPE_av01, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, BRAND_QUICKTIME, 1297305174, 1684175153, 1769172332, 1885955686};
    private static final int SEARCH_LENGTH = 4096;

    private Sniffer() {
    }

    private static boolean isCompatibleBrand(int i10, boolean z10) {
        if ((i10 >>> 8) == 3368816) {
            return true;
        }
        if (i10 == 1751476579 && z10) {
            return true;
        }
        for (int i11 : COMPATIBLE_BRANDS) {
            if (i11 == i10) {
                return true;
            }
        }
        return false;
    }

    public static boolean sniffFragmented(ExtractorInput extractorInput) throws IOException {
        return sniffInternal(extractorInput, true, false);
    }

    private static boolean sniffInternal(ExtractorInput extractorInput, boolean z10, boolean z11) throws IOException {
        boolean z12;
        ExtractorInput extractorInput2 = extractorInput;
        long length = extractorInput.getLength();
        long j10 = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        long j11 = -1;
        int i10 = (length > -1 ? 1 : (length == -1 ? 0 : -1));
        if (i10 != 0 && length <= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            j10 = length;
        }
        int i11 = (int) j10;
        ParsableByteArray parsableByteArray = new ParsableByteArray(64);
        boolean z13 = false;
        int i12 = 0;
        boolean z14 = false;
        while (true) {
            if (i12 >= i11) {
                break;
            }
            parsableByteArray.reset(8);
            if (!extractorInput2.peekFully(parsableByteArray.getData(), z13 ? 1 : 0, 8, true)) {
                break;
            }
            long readUnsignedInt = parsableByteArray.readUnsignedInt();
            int readInt = parsableByteArray.readInt();
            int i13 = 16;
            if (readUnsignedInt == 1) {
                extractorInput2.peekFully(parsableByteArray.getData(), 8, 8);
                parsableByteArray.setLimit(16);
                readUnsignedInt = parsableByteArray.readLong();
            } else {
                if (readUnsignedInt == 0) {
                    long length2 = extractorInput.getLength();
                    if (length2 != j11) {
                        readUnsignedInt = (length2 - extractorInput.getPeekPosition()) + ((long) 8);
                    }
                }
                i13 = 8;
            }
            long j12 = (long) i13;
            if (readUnsignedInt < j12) {
                return z13;
            }
            i12 += i13;
            if (readInt == 1836019574) {
                i11 += (int) readUnsignedInt;
                if (i10 != 0 && ((long) i11) > length) {
                    i11 = (int) length;
                }
                j11 = -1;
            } else if (readInt == 1836019558 || readInt == 1836475768) {
                z12 = true;
            } else {
                long j13 = length;
                int i14 = i12;
                if ((((long) i12) + readUnsignedInt) - j12 >= ((long) i11)) {
                    break;
                }
                int i15 = (int) (readUnsignedInt - j12);
                i12 = i14 + i15;
                if (readInt != 1718909296) {
                    boolean z15 = z11;
                    if (i15 != 0) {
                        extractorInput2.advancePeekPosition(i15);
                    }
                } else if (i15 < 8) {
                    return false;
                } else {
                    parsableByteArray.reset(i15);
                    extractorInput2.peekFully(parsableByteArray.getData(), 0, i15);
                    int i16 = i15 / 4;
                    int i17 = 0;
                    while (true) {
                        if (i17 >= i16) {
                            boolean z16 = z11;
                            break;
                        }
                        if (i17 == 1) {
                            parsableByteArray.skipBytes(4);
                            boolean z17 = z11;
                        } else if (isCompatibleBrand(parsableByteArray.readInt(), z11)) {
                            z14 = true;
                            break;
                        }
                        i17++;
                    }
                    if (!z14) {
                        return false;
                    }
                }
                length = j13;
                j11 = -1;
                z13 = false;
            }
        }
        z12 = false;
        if (!z14 || z10 != z12) {
            return false;
        }
        return true;
    }

    public static boolean sniffUnfragmented(ExtractorInput extractorInput) throws IOException {
        return sniffInternal(extractorInput, false, false);
    }

    public static boolean sniffUnfragmented(ExtractorInput extractorInput, boolean z10) throws IOException {
        return sniffInternal(extractorInput, false, z10);
    }
}
