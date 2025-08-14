package com.google.android.play.core.internal;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Pair;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.security.DigestException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import net.sf.scuba.smartcards.ISOFileInfo;

public final class zzi {
    public static X509Certificate[][] zza(String str) throws zzf, SecurityException, IOException {
        ByteBuffer byteBuffer;
        int limit;
        int position;
        RandomAccessFile randomAccessFile = new RandomAccessFile(str, "r");
        try {
            Pair zzc = zzj.zzc(randomAccessFile);
            if (zzc != null) {
                ByteBuffer byteBuffer2 = (ByteBuffer) zzc.first;
                long longValue = ((Long) zzc.second).longValue();
                long j10 = -20 + longValue;
                if (j10 >= 0) {
                    randomAccessFile.seek(j10);
                    if (randomAccessFile.readInt() == 1347094023) {
                        throw new zzf("ZIP64 APK not supported");
                    }
                }
                long zza = zzj.zza(byteBuffer2);
                if (zza >= longValue) {
                    StringBuilder sb2 = new StringBuilder(122);
                    sb2.append("ZIP Central Directory offset out of range: ");
                    sb2.append(zza);
                    sb2.append(". ZIP End of Central Directory offset: ");
                    sb2.append(longValue);
                    throw new zzf(sb2.toString());
                } else if (zzj.zzb(byteBuffer2) + zza != longValue) {
                    throw new zzf("ZIP Central Directory is not immediately followed by End of Central Directory");
                } else if (zza >= 32) {
                    ByteBuffer allocate = ByteBuffer.allocate(24);
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    allocate.order(byteOrder);
                    randomAccessFile.seek(zza - ((long) allocate.capacity()));
                    randomAccessFile.readFully(allocate.array(), allocate.arrayOffset(), allocate.capacity());
                    if (allocate.getLong(8) == 2334950737559900225L && allocate.getLong(16) == 3617552046287187010L) {
                        int i10 = 0;
                        long j11 = allocate.getLong(0);
                        if (j11 < ((long) allocate.capacity()) || j11 > 2147483639) {
                            StringBuilder sb3 = new StringBuilder(57);
                            sb3.append("APK Signing Block size out of range: ");
                            sb3.append(j11);
                            throw new zzf(sb3.toString());
                        }
                        int i11 = (int) (8 + j11);
                        long j12 = zza - ((long) i11);
                        if (j12 >= 0) {
                            ByteBuffer allocate2 = ByteBuffer.allocate(i11);
                            allocate2.order(byteOrder);
                            randomAccessFile.seek(j12);
                            randomAccessFile.readFully(allocate2.array(), allocate2.arrayOffset(), allocate2.capacity());
                            long j13 = allocate2.getLong(0);
                            if (j13 == j11) {
                                Pair create = Pair.create(allocate2, Long.valueOf(j12));
                                byteBuffer = (ByteBuffer) create.first;
                                long longValue2 = ((Long) create.second).longValue();
                                if (byteBuffer.order() == byteOrder) {
                                    int capacity = byteBuffer.capacity() - 24;
                                    if (capacity >= 8) {
                                        int capacity2 = byteBuffer.capacity();
                                        if (capacity <= byteBuffer.capacity()) {
                                            limit = byteBuffer.limit();
                                            position = byteBuffer.position();
                                            byteBuffer.position(0);
                                            byteBuffer.limit(capacity);
                                            byteBuffer.position(8);
                                            ByteBuffer slice = byteBuffer.slice();
                                            slice.order(byteBuffer.order());
                                            byteBuffer.position(0);
                                            byteBuffer.limit(limit);
                                            byteBuffer.position(position);
                                            while (slice.hasRemaining()) {
                                                i10++;
                                                if (slice.remaining() >= 8) {
                                                    long j14 = slice.getLong();
                                                    if (j14 < 4 || j14 > 2147483647L) {
                                                        StringBuilder sb4 = new StringBuilder(76);
                                                        sb4.append("APK Signing Block entry #");
                                                        sb4.append(i10);
                                                        sb4.append(" size out of range: ");
                                                        sb4.append(j14);
                                                        throw new zzf(sb4.toString());
                                                    }
                                                    int i12 = (int) j14;
                                                    int position2 = slice.position() + i12;
                                                    if (i12 > slice.remaining()) {
                                                        int remaining = slice.remaining();
                                                        StringBuilder sb5 = new StringBuilder(91);
                                                        sb5.append("APK Signing Block entry #");
                                                        sb5.append(i10);
                                                        sb5.append(" size out of range: ");
                                                        sb5.append(i12);
                                                        sb5.append(", available: ");
                                                        sb5.append(remaining);
                                                        throw new zzf(sb5.toString());
                                                    } else if (slice.getInt() == 1896449818) {
                                                        X509Certificate[][] zzl = zzl(randomAccessFile.getChannel(), new zze(zze(slice, i12 - 4), longValue2, zza, longValue, byteBuffer2, (zza) null));
                                                        randomAccessFile.close();
                                                        try {
                                                            randomAccessFile.close();
                                                        } catch (IOException unused) {
                                                        }
                                                        return zzl;
                                                    } else {
                                                        slice.position(position2);
                                                    }
                                                } else {
                                                    StringBuilder sb6 = new StringBuilder(70);
                                                    sb6.append("Insufficient data to read size of APK Signing Block entry #");
                                                    sb6.append(i10);
                                                    throw new zzf(sb6.toString());
                                                }
                                            }
                                            throw new zzf("No APK Signature Scheme v2 block in APK Signing Block");
                                        }
                                        StringBuilder sb7 = new StringBuilder(41);
                                        sb7.append("end > capacity: ");
                                        sb7.append(capacity);
                                        sb7.append(" > ");
                                        sb7.append(capacity2);
                                        throw new IllegalArgumentException(sb7.toString());
                                    }
                                    StringBuilder sb8 = new StringBuilder(38);
                                    sb8.append("end < start: ");
                                    sb8.append(capacity);
                                    sb8.append(" < ");
                                    sb8.append(8);
                                    throw new IllegalArgumentException(sb8.toString());
                                }
                                throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
                            }
                            StringBuilder sb9 = new StringBuilder(103);
                            sb9.append("APK Signing Block sizes in header and footer do not match: ");
                            sb9.append(j13);
                            sb9.append(" vs ");
                            sb9.append(j11);
                            throw new zzf(sb9.toString());
                        }
                        StringBuilder sb10 = new StringBuilder(59);
                        sb10.append("APK Signing Block offset out of range: ");
                        sb10.append(j12);
                        throw new zzf(sb10.toString());
                    }
                    throw new zzf("No APK Signing Block before ZIP Central Directory");
                } else {
                    StringBuilder sb11 = new StringBuilder(87);
                    sb11.append("APK too small for APK Signing Block. ZIP Central Directory offset: ");
                    sb11.append(zza);
                    throw new zzf(sb11.toString());
                }
            } else {
                long length = randomAccessFile.length();
                StringBuilder sb12 = new StringBuilder(102);
                sb12.append("Not an APK file: ZIP End of Central Directory record not found in file with ");
                sb12.append(length);
                sb12.append(" bytes");
                throw new zzf(sb12.toString());
            }
        } catch (Throwable th2) {
            try {
                randomAccessFile.close();
            } catch (IOException unused2) {
            }
            throw th2;
        }
    }

    private static int zzb(int i10) {
        if (i10 == 1) {
            return 32;
        }
        if (i10 == 2) {
            return 64;
        }
        StringBuilder sb2 = new StringBuilder(44);
        sb2.append("Unknown content digest algorthm: ");
        sb2.append(i10);
        throw new IllegalArgumentException(sb2.toString());
    }

    private static int zzc(int i10) {
        if (i10 == 513) {
            return 1;
        }
        if (i10 == 514) {
            return 2;
        }
        if (i10 == 769) {
            return 1;
        }
        switch (i10) {
            case 257:
            case SDK_ASSET_HEADER_FINAL_ENROLLMENT_SUCCESS_VALUE:
                return 1;
            case SDK_ASSET_HEADER_BOLT_VALUE:
            case 260:
                return 2;
            default:
                String valueOf = String.valueOf(Long.toHexString((long) i10));
                throw new IllegalArgumentException(valueOf.length() != 0 ? "Unknown signature algorithm: 0x".concat(valueOf) : new String("Unknown signature algorithm: 0x"));
        }
    }

    private static String zzd(int i10) {
        if (i10 == 1) {
            return "SHA-256";
        }
        if (i10 == 2) {
            return "SHA-512";
        }
        StringBuilder sb2 = new StringBuilder(44);
        sb2.append("Unknown content digest algorthm: ");
        sb2.append(i10);
        throw new IllegalArgumentException(sb2.toString());
    }

    private static ByteBuffer zze(ByteBuffer byteBuffer, int i10) throws BufferUnderflowException {
        int limit = byteBuffer.limit();
        int position = byteBuffer.position();
        int i11 = i10 + position;
        if (i11 < position || i11 > limit) {
            throw new BufferUnderflowException();
        }
        byteBuffer.limit(i11);
        try {
            ByteBuffer slice = byteBuffer.slice();
            slice.order(byteBuffer.order());
            byteBuffer.position(i11);
            return slice;
        } finally {
            byteBuffer.limit(limit);
        }
    }

    private static ByteBuffer zzf(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer.remaining() >= 4) {
            int i10 = byteBuffer.getInt();
            if (i10 < 0) {
                throw new IllegalArgumentException("Negative length");
            } else if (i10 <= byteBuffer.remaining()) {
                return zze(byteBuffer, i10);
            } else {
                int remaining = byteBuffer.remaining();
                StringBuilder sb2 = new StringBuilder(101);
                sb2.append("Length-prefixed field longer than remaining buffer. Field length: ");
                sb2.append(i10);
                sb2.append(", remaining: ");
                sb2.append(remaining);
                throw new IOException(sb2.toString());
            }
        } else {
            int remaining2 = byteBuffer.remaining();
            StringBuilder sb3 = new StringBuilder(93);
            sb3.append("Remaining buffer too short to contain length of length-prefixed field. Remaining: ");
            sb3.append(remaining2);
            throw new IOException(sb3.toString());
        }
    }

    private static void zzg(int i10, byte[] bArr, int i11) {
        bArr[1] = (byte) (i10 & 255);
        bArr[2] = (byte) ((i10 >>> 8) & 255);
        bArr[3] = (byte) ((i10 >>> 16) & 255);
        bArr[4] = (byte) (i10 >> 24);
    }

    private static void zzh(Map map, FileChannel fileChannel, long j10, long j11, long j12, ByteBuffer byteBuffer) throws SecurityException {
        if (!map.isEmpty()) {
            zzd zzd = new zzd(fileChannel, 0, j10);
            zzd zzd2 = new zzd(fileChannel, j11, j12 - j11);
            ByteBuffer duplicate = byteBuffer.duplicate();
            duplicate.order(ByteOrder.LITTLE_ENDIAN);
            long j13 = j10;
            zzj.zzd(duplicate, j10);
            zzb zzb = new zzb(duplicate);
            int size = map.size();
            int[] iArr = new int[size];
            int i10 = 0;
            int i11 = 0;
            for (Integer intValue : map.keySet()) {
                iArr[i11] = intValue.intValue();
                i11++;
            }
            try {
                byte[][] zzk = zzk(iArr, new zzc[]{zzd, zzd2, zzb});
                while (i10 < size) {
                    int i12 = iArr[i10];
                    Map map2 = map;
                    if (MessageDigest.isEqual((byte[]) map.get(Integer.valueOf(i12)), zzk[i10])) {
                        i10++;
                    } else {
                        throw new SecurityException(zzd(i12).concat(" digest of contents did not verify"));
                    }
                }
            } catch (DigestException e10) {
                throw new SecurityException("Failed to compute digest(s) of contents", e10);
            }
        } else {
            throw new SecurityException("No digests provided");
        }
    }

    private static byte[] zzi(ByteBuffer byteBuffer) throws IOException {
        int i10 = byteBuffer.getInt();
        if (i10 < 0) {
            throw new IOException("Negative length");
        } else if (i10 <= byteBuffer.remaining()) {
            byte[] bArr = new byte[i10];
            byteBuffer.get(bArr);
            return bArr;
        } else {
            int remaining = byteBuffer.remaining();
            StringBuilder sb2 = new StringBuilder(90);
            sb2.append("Underflow while reading length-prefixed value. Length: ");
            sb2.append(i10);
            sb2.append(", available: ");
            sb2.append(remaining);
            throw new IOException(sb2.toString());
        }
    }

    private static X509Certificate[] zzj(ByteBuffer byteBuffer, Map map, CertificateFactory certificateFactory) throws SecurityException, IOException {
        String str;
        Pair pair;
        String str2;
        String str3;
        ByteBuffer zzf = zzf(byteBuffer);
        ByteBuffer zzf2 = zzf(byteBuffer);
        byte[] zzi = zzi(byteBuffer);
        ArrayList arrayList = new ArrayList();
        byte[] bArr = null;
        byte[] bArr2 = null;
        int i10 = -1;
        int i11 = 0;
        while (zzf2.hasRemaining()) {
            i11++;
            try {
                ByteBuffer zzf3 = zzf(zzf2);
                if (zzf3.remaining() >= 8) {
                    int i12 = zzf3.getInt();
                    arrayList.add(Integer.valueOf(i12));
                    if (!(i12 == 513 || i12 == 514 || i12 == 769)) {
                        switch (i12) {
                            case 257:
                            case SDK_ASSET_HEADER_BOLT_VALUE:
                            case SDK_ASSET_HEADER_FINAL_ENROLLMENT_SUCCESS_VALUE:
                            case 260:
                                break;
                            default:
                                continue;
                        }
                    }
                    if (i10 != -1) {
                        int zzc = zzc(i12);
                        int zzc2 = zzc(i10);
                        if (zzc != 1) {
                            if (zzc2 != 1) {
                            }
                        }
                    }
                    bArr2 = zzi(zzf3);
                    i10 = i12;
                } else {
                    throw new SecurityException("Signature record too short");
                }
            } catch (IOException | BufferUnderflowException e10) {
                StringBuilder sb2 = new StringBuilder(45);
                sb2.append("Failed to parse signature record #");
                sb2.append(i11);
                throw new SecurityException(sb2.toString(), e10);
            }
        }
        if (i10 != -1) {
            if (i10 == 513 || i10 == 514) {
                str = "EC";
            } else if (i10 != 769) {
                switch (i10) {
                    case 257:
                    case SDK_ASSET_HEADER_BOLT_VALUE:
                    case SDK_ASSET_HEADER_FINAL_ENROLLMENT_SUCCESS_VALUE:
                    case 260:
                        str = "RSA";
                        break;
                    default:
                        String valueOf = String.valueOf(Long.toHexString((long) i10));
                        if (valueOf.length() != 0) {
                            str3 = "Unknown signature algorithm: 0x".concat(valueOf);
                        } else {
                            str3 = new String("Unknown signature algorithm: 0x");
                        }
                        throw new IllegalArgumentException(str3);
                }
            } else {
                str = "DSA";
            }
            if (i10 == 513) {
                pair = Pair.create("SHA256withECDSA", (Object) null);
            } else if (i10 == 514) {
                pair = Pair.create("SHA512withECDSA", (Object) null);
            } else if (i10 != 769) {
                switch (i10) {
                    case 257:
                        pair = Pair.create("SHA256withRSA/PSS", new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
                        break;
                    case SDK_ASSET_HEADER_BOLT_VALUE:
                        pair = Pair.create("SHA512withRSA/PSS", new PSSParameterSpec("SHA-512", "MGF1", MGF1ParameterSpec.SHA512, 64, 1));
                        break;
                    case SDK_ASSET_HEADER_FINAL_ENROLLMENT_SUCCESS_VALUE:
                        pair = Pair.create("SHA256withRSA", (Object) null);
                        break;
                    case 260:
                        pair = Pair.create("SHA512withRSA", (Object) null);
                        break;
                    default:
                        String valueOf2 = String.valueOf(Long.toHexString((long) i10));
                        if (valueOf2.length() != 0) {
                            str2 = "Unknown signature algorithm: 0x".concat(valueOf2);
                        } else {
                            str2 = new String("Unknown signature algorithm: 0x");
                        }
                        throw new IllegalArgumentException(str2);
                }
            } else {
                pair = Pair.create("SHA256withDSA", (Object) null);
            }
            String str4 = (String) pair.first;
            AlgorithmParameterSpec algorithmParameterSpec = (AlgorithmParameterSpec) pair.second;
            try {
                PublicKey generatePublic = KeyFactory.getInstance(str).generatePublic(new X509EncodedKeySpec(zzi));
                Signature instance = Signature.getInstance(str4);
                instance.initVerify(generatePublic);
                if (algorithmParameterSpec != null) {
                    instance.setParameter(algorithmParameterSpec);
                }
                instance.update(zzf);
                if (instance.verify(bArr2)) {
                    zzf.clear();
                    ByteBuffer zzf4 = zzf(zzf);
                    ArrayList arrayList2 = new ArrayList();
                    int i13 = 0;
                    while (zzf4.hasRemaining()) {
                        i13++;
                        try {
                            ByteBuffer zzf5 = zzf(zzf4);
                            if (zzf5.remaining() >= 8) {
                                int i14 = zzf5.getInt();
                                arrayList2.add(Integer.valueOf(i14));
                                if (i14 == i10) {
                                    bArr = zzi(zzf5);
                                }
                            } else {
                                throw new IOException("Record too short");
                            }
                        } catch (IOException | BufferUnderflowException e11) {
                            StringBuilder sb3 = new StringBuilder(42);
                            sb3.append("Failed to parse digest record #");
                            sb3.append(i13);
                            throw new IOException(sb3.toString(), e11);
                        }
                    }
                    if (arrayList.equals(arrayList2)) {
                        int zzc3 = zzc(i10);
                        byte[] bArr3 = (byte[]) map.put(Integer.valueOf(zzc3), bArr);
                        if (bArr3 == null || MessageDigest.isEqual(bArr3, bArr)) {
                            ByteBuffer zzf6 = zzf(zzf);
                            ArrayList arrayList3 = new ArrayList();
                            int i15 = 0;
                            while (zzf6.hasRemaining()) {
                                i15++;
                                byte[] zzi2 = zzi(zzf6);
                                try {
                                    arrayList3.add(new zzg((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(zzi2)), zzi2));
                                } catch (CertificateException e12) {
                                    StringBuilder sb4 = new StringBuilder(41);
                                    sb4.append("Failed to decode certificate #");
                                    sb4.append(i15);
                                    throw new SecurityException(sb4.toString(), e12);
                                }
                            }
                            if (arrayList3.isEmpty()) {
                                throw new SecurityException("No certificates listed");
                            } else if (Arrays.equals(zzi, ((X509Certificate) arrayList3.get(0)).getPublicKey().getEncoded())) {
                                return (X509Certificate[]) arrayList3.toArray(new X509Certificate[arrayList3.size()]);
                            } else {
                                throw new SecurityException("Public key mismatch between certificate and signature record");
                            }
                        } else {
                            throw new SecurityException(zzd(zzc3).concat(" contents digest does not match the digest specified by a preceding signer"));
                        }
                    } else {
                        throw new SecurityException("Signature algorithms don't match between digests and signatures records");
                    }
                } else {
                    throw new SecurityException(String.valueOf(str4).concat(" signature did not verify"));
                }
            } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | SignatureException | InvalidKeySpecException e13) {
                StringBuilder sb5 = new StringBuilder(String.valueOf(str4).length() + 27);
                sb5.append("Failed to verify ");
                sb5.append(str4);
                sb5.append(" signature");
                throw new SecurityException(sb5.toString(), e13);
            }
        } else if (i11 == 0) {
            throw new SecurityException("No signatures found");
        } else {
            throw new SecurityException("No supported signatures found");
        }
    }

    private static byte[][] zzk(int[] iArr, zzc[] zzcArr) throws DigestException {
        long j10;
        int i10;
        int length;
        int[] iArr2 = iArr;
        long j11 = 0;
        int i11 = 0;
        long j12 = 0;
        int i12 = 0;
        while (true) {
            j10 = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
            if (i12 >= 3) {
                break;
            }
            j12 += (zzcArr[i12].zza() + 1048575) / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
            i12++;
        }
        if (j12 < 2097151) {
            int i13 = (int) j12;
            byte[][] bArr = new byte[iArr2.length][];
            int i14 = 0;
            while (true) {
                length = iArr2.length;
                if (i14 >= length) {
                    break;
                }
                byte[] bArr2 = new byte[((zzb(iArr2[i14]) * i13) + 5)];
                bArr2[0] = 90;
                zzg(i13, bArr2, 1);
                bArr[i14] = bArr2;
                i14++;
            }
            byte[] bArr3 = new byte[5];
            bArr3[0] = ISOFileInfo.A5;
            MessageDigest[] messageDigestArr = new MessageDigest[length];
            int i15 = 0;
            while (i15 < iArr2.length) {
                String zzd = zzd(iArr2[i15]);
                try {
                    messageDigestArr[i15] = MessageDigest.getInstance(zzd);
                    i15++;
                } catch (NoSuchAlgorithmException e10) {
                    throw new RuntimeException(zzd.concat(" digest not supported"), e10);
                }
            }
            int i16 = 0;
            int i17 = 0;
            for (i10 = 3; i16 < i10; i10 = 3) {
                zzc zzc = zzcArr[i16];
                long j13 = j11;
                long zza = zzc.zza();
                while (zza > j11) {
                    int min = (int) Math.min(zza, j10);
                    zzg(min, bArr3, 1);
                    for (int i18 = 0; i18 < length; i18++) {
                        messageDigestArr[i18].update(bArr3);
                    }
                    long j14 = j13;
                    try {
                        zzc.zzb(messageDigestArr, j14, min);
                        byte[] bArr4 = bArr3;
                        int i19 = 0;
                        while (i19 < iArr2.length) {
                            int i20 = iArr2[i19];
                            zzc zzc2 = zzc;
                            byte[] bArr5 = bArr[i19];
                            int zzb = zzb(i20);
                            int i21 = length;
                            MessageDigest messageDigest = messageDigestArr[i19];
                            MessageDigest[] messageDigestArr2 = messageDigestArr;
                            int digest = messageDigest.digest(bArr5, (i17 * zzb) + 5, zzb);
                            if (digest == zzb) {
                                i19++;
                                zzc = zzc2;
                                length = i21;
                                messageDigestArr = messageDigestArr2;
                            } else {
                                String algorithm = messageDigest.getAlgorithm();
                                StringBuilder sb2 = new StringBuilder(String.valueOf(algorithm).length() + 46);
                                sb2.append("Unexpected output size of ");
                                sb2.append(algorithm);
                                sb2.append(" digest: ");
                                sb2.append(digest);
                                throw new RuntimeException(sb2.toString());
                            }
                        }
                        MessageDigest[] messageDigestArr3 = messageDigestArr;
                        zzc zzc3 = zzc;
                        int i22 = length;
                        long j15 = (long) min;
                        long j16 = j14 + j15;
                        zza -= j15;
                        i17++;
                        bArr3 = bArr4;
                        j11 = 0;
                        j13 = j16;
                        messageDigestArr = messageDigestArr3;
                        j10 = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
                    } catch (IOException e11) {
                        StringBuilder sb3 = new StringBuilder(59);
                        sb3.append("Failed to digest chunk #");
                        sb3.append(i17);
                        sb3.append(" of section #");
                        sb3.append(i11);
                        throw new DigestException(sb3.toString(), e11);
                    }
                }
                byte[] bArr6 = bArr3;
                MessageDigest[] messageDigestArr4 = messageDigestArr;
                int i23 = length;
                i11++;
                i16++;
                j11 = 0;
                j10 = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
            }
            byte[][] bArr7 = new byte[iArr2.length][];
            int i24 = 0;
            while (i24 < iArr2.length) {
                int i25 = iArr2[i24];
                byte[] bArr8 = bArr[i24];
                String zzd2 = zzd(i25);
                try {
                    bArr7[i24] = MessageDigest.getInstance(zzd2).digest(bArr8);
                    i24++;
                } catch (NoSuchAlgorithmException e12) {
                    throw new RuntimeException(zzd2.concat(" digest not supported"), e12);
                }
            }
            return bArr7;
        }
        StringBuilder sb4 = new StringBuilder(37);
        sb4.append("Too many chunks: ");
        sb4.append(j12);
        throw new DigestException(sb4.toString());
    }

    private static X509Certificate[][] zzl(FileChannel fileChannel, zze zze) throws SecurityException {
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        try {
            CertificateFactory instance = CertificateFactory.getInstance("X.509");
            try {
                ByteBuffer zzf = zzf(zze.zza);
                int i10 = 0;
                while (zzf.hasRemaining()) {
                    i10++;
                    try {
                        arrayList.add(zzj(zzf(zzf), hashMap, instance));
                    } catch (IOException | SecurityException | BufferUnderflowException e10) {
                        StringBuilder sb2 = new StringBuilder(48);
                        sb2.append("Failed to parse/verify signer #");
                        sb2.append(i10);
                        sb2.append(" block");
                        throw new SecurityException(sb2.toString(), e10);
                    }
                }
                if (i10 <= 0) {
                    throw new SecurityException("No signers found");
                } else if (!hashMap.isEmpty()) {
                    zzh(hashMap, fileChannel, zze.zzb, zze.zzc, zze.zzd, zze.zze);
                    return (X509Certificate[][]) arrayList.toArray(new X509Certificate[arrayList.size()][]);
                } else {
                    throw new SecurityException("No content digests found");
                }
            } catch (IOException e11) {
                throw new SecurityException("Failed to read list of signers", e11);
            }
        } catch (CertificateException e12) {
            throw new RuntimeException("Failed to obtain X.509 CertificateFactory", e12);
        }
    }
}
