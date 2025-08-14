package org.bouncycastle.pqc.crypto.sphincsplus;

import java.util.LinkedList;
import org.bouncycastle.util.Arrays;

class HT {
    SPHINCSPlusEngine engine;
    final byte[] htPubKey;
    private final byte[] pkSeed;
    private final byte[] skSeed;
    WotsPlus wots;

    public HT(SPHINCSPlusEngine sPHINCSPlusEngine, byte[] bArr, byte[] bArr2) {
        this.skSeed = bArr;
        this.pkSeed = bArr2;
        this.engine = sPHINCSPlusEngine;
        this.wots = new WotsPlus(sPHINCSPlusEngine);
        ADRS adrs = new ADRS();
        adrs.setLayerAddress(sPHINCSPlusEngine.D - 1);
        adrs.setTreeAddress(0);
        if (bArr != null) {
            this.htPubKey = xmss_PKgen(bArr, bArr2, adrs);
        } else {
            this.htPubKey = null;
        }
    }

    /* access modifiers changed from: package-private */
    public byte[] sign(byte[] bArr, long j10, int i10) {
        long j11 = j10;
        ADRS adrs = new ADRS();
        adrs.setLayerAddress(0);
        adrs.setTreeAddress(j11);
        ADRS adrs2 = adrs;
        SIG_XMSS xmss_sign = xmss_sign(bArr, this.skSeed, i10, this.pkSeed, adrs2);
        int i11 = this.engine.D;
        SIG_XMSS[] sig_xmssArr = new SIG_XMSS[i11];
        sig_xmssArr[0] = xmss_sign;
        adrs.setLayerAddress(0);
        adrs.setTreeAddress(j11);
        byte[] xmss_pkFromSig = xmss_pkFromSig(i10, xmss_sign, bArr, this.pkSeed, adrs2);
        int i12 = 1;
        while (true) {
            SPHINCSPlusEngine sPHINCSPlusEngine = this.engine;
            if (i12 >= sPHINCSPlusEngine.D) {
                break;
            }
            int i13 = sPHINCSPlusEngine.H_PRIME;
            int i14 = (int) (((long) ((1 << i13) - 1)) & j11);
            j11 >>>= i13;
            adrs.setLayerAddress(i12);
            adrs.setTreeAddress(j11);
            int i15 = i14;
            SIG_XMSS xmss_sign2 = xmss_sign(xmss_pkFromSig, this.skSeed, i14, this.pkSeed, adrs);
            sig_xmssArr[i12] = xmss_sign2;
            if (i12 < this.engine.D - 1) {
                xmss_pkFromSig = xmss_pkFromSig(i15, xmss_sign2, xmss_pkFromSig, this.pkSeed, adrs);
            }
            i12++;
        }
        byte[][] bArr2 = new byte[i11][];
        for (int i16 = 0; i16 != i11; i16++) {
            SIG_XMSS sig_xmss = sig_xmssArr[i16];
            bArr2[i16] = Arrays.concatenate(sig_xmss.sig, Arrays.concatenate(sig_xmss.auth));
        }
        return Arrays.concatenate(bArr2);
    }

    /* access modifiers changed from: package-private */
    public byte[] treehash(byte[] bArr, int i10, int i11, byte[] bArr2, ADRS adrs) {
        ADRS adrs2 = new ADRS(adrs);
        LinkedList linkedList = new LinkedList();
        int i12 = 1 << i11;
        if (i10 % i12 != 0) {
            return null;
        }
        for (int i13 = 0; i13 < i12; i13++) {
            adrs2.setType(0);
            int i14 = i10 + i13;
            adrs2.setKeyPairAddress(i14);
            byte[] pkGen = this.wots.pkGen(bArr, bArr2, adrs2);
            adrs2.setType(2);
            adrs2.setTreeHeight(1);
            adrs2.setTreeIndex(i14);
            while (!linkedList.isEmpty() && ((NodeEntry) linkedList.get(0)).nodeHeight == adrs2.getTreeHeight()) {
                adrs2.setTreeIndex((adrs2.getTreeIndex() - 1) / 2);
                pkGen = this.engine.H(bArr2, adrs2, ((NodeEntry) linkedList.remove(0)).nodeValue, pkGen);
                adrs2.setTreeHeight(adrs2.getTreeHeight() + 1);
            }
            linkedList.add(0, new NodeEntry(pkGen, adrs2.getTreeHeight()));
        }
        return ((NodeEntry) linkedList.get(0)).nodeValue;
    }

    public boolean verify(byte[] bArr, SIG_XMSS[] sig_xmssArr, byte[] bArr2, long j10, int i10, byte[] bArr3) {
        ADRS adrs = new ADRS();
        SIG_XMSS sig_xmss = sig_xmssArr[0];
        adrs.setLayerAddress(0);
        adrs.setTreeAddress(j10);
        byte[] xmss_pkFromSig = xmss_pkFromSig(i10, sig_xmss, bArr, bArr2, adrs);
        int i11 = 1;
        while (true) {
            SPHINCSPlusEngine sPHINCSPlusEngine = this.engine;
            if (i11 >= sPHINCSPlusEngine.D) {
                return Arrays.areEqual(bArr3, xmss_pkFromSig);
            }
            int i12 = sPHINCSPlusEngine.H_PRIME;
            j10 >>>= i12;
            SIG_XMSS sig_xmss2 = sig_xmssArr[i11];
            adrs.setLayerAddress(i11);
            adrs.setTreeAddress(j10);
            xmss_pkFromSig = xmss_pkFromSig((int) (((long) ((1 << i12) - 1)) & j10), sig_xmss2, xmss_pkFromSig, bArr2, adrs);
            i11++;
        }
    }

    /* access modifiers changed from: package-private */
    public byte[] xmss_PKgen(byte[] bArr, byte[] bArr2, ADRS adrs) {
        return treehash(bArr, 0, this.engine.H_PRIME, bArr2, adrs);
    }

    /* access modifiers changed from: package-private */
    public byte[] xmss_pkFromSig(int i10, SIG_XMSS sig_xmss, byte[] bArr, byte[] bArr2, ADRS adrs) {
        ADRS adrs2 = new ADRS(adrs);
        int i11 = 0;
        adrs2.setType(0);
        adrs2.setKeyPairAddress(i10);
        byte[] wOTSSig = sig_xmss.getWOTSSig();
        byte[][] xmssauth = sig_xmss.getXMSSAUTH();
        byte[] pkFromSig = this.wots.pkFromSig(wOTSSig, bArr, bArr2, adrs2);
        adrs2.setType(2);
        adrs2.setTreeIndex(i10);
        while (i11 < this.engine.H_PRIME) {
            int i12 = i11 + 1;
            adrs2.setTreeHeight(i12);
            if ((i10 / (1 << i11)) % 2 == 0) {
                adrs2.setTreeIndex(adrs2.getTreeIndex() / 2);
                pkFromSig = this.engine.H(bArr2, adrs2, pkFromSig, xmssauth[i11]);
            } else {
                adrs2.setTreeIndex((adrs2.getTreeIndex() - 1) / 2);
                pkFromSig = this.engine.H(bArr2, adrs2, xmssauth[i11], pkFromSig);
            }
            i11 = i12;
        }
        return pkFromSig;
    }

    /* access modifiers changed from: package-private */
    public SIG_XMSS xmss_sign(byte[] bArr, byte[] bArr2, int i10, byte[] bArr3, ADRS adrs) {
        byte[][] bArr4 = new byte[this.engine.H_PRIME][];
        for (int i11 = 0; i11 < this.engine.H_PRIME; i11++) {
            int i12 = 1 << i11;
            bArr4[i11] = treehash(bArr2, (1 ^ (i10 / i12)) * i12, i11, bArr3, adrs);
        }
        ADRS adrs2 = new ADRS(adrs);
        adrs2.setType(0);
        adrs2.setKeyPairAddress(i10);
        return new SIG_XMSS(this.wots.sign(bArr, bArr2, bArr3, adrs2), bArr4);
    }
}
