package org.bouncycastle.pqc.crypto.sphincsplus;

import java.security.SecureRandom;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.pqc.crypto.MessageSigner;
import org.bouncycastle.util.Arrays;

public class SPHINCSPlusSigner implements MessageSigner {
    private SPHINCSPlusPrivateKeyParameters privKey;
    private SPHINCSPlusPublicKeyParameters pubKey;
    private SecureRandom random;

    public byte[] generateSignature(byte[] bArr) {
        SPHINCSPlusEngine engine = this.privKey.getParameters().getEngine();
        int i10 = engine.N;
        byte[] bArr2 = new byte[i10];
        SecureRandom secureRandom = this.random;
        int i11 = 0;
        if (secureRandom != null) {
            secureRandom.nextBytes(bArr2);
        } else {
            System.arraycopy(this.privKey.f45211pk.seed, 0, bArr2, 0, i10);
        }
        Fors fors = new Fors(engine);
        byte[] PRF_msg = engine.PRF_msg(this.privKey.f45212sk.prf, bArr2, bArr);
        PK pk2 = this.privKey.f45211pk;
        IndexedDigest H_msg = engine.H_msg(PRF_msg, pk2.seed, pk2.root, bArr);
        byte[] bArr3 = H_msg.digest;
        long j10 = H_msg.idx_tree;
        int i12 = H_msg.idx_leaf;
        ADRS adrs = new ADRS();
        adrs.setType(3);
        adrs.setTreeAddress(j10);
        adrs.setKeyPairAddress(i12);
        SPHINCSPlusPrivateKeyParameters sPHINCSPlusPrivateKeyParameters = this.privKey;
        SIG_FORS[] sign = fors.sign(bArr3, sPHINCSPlusPrivateKeyParameters.f45212sk.seed, sPHINCSPlusPrivateKeyParameters.f45211pk.seed, adrs);
        byte[] pkFromSig = fors.pkFromSig(sign, bArr3, this.privKey.f45211pk.seed, adrs);
        new ADRS().setType(2);
        byte[] sign2 = new HT(engine, this.privKey.getSeed(), this.privKey.getPublicSeed()).sign(pkFromSig, j10, i12);
        int length = sign.length + 2;
        byte[][] bArr4 = new byte[length][];
        bArr4[0] = PRF_msg;
        while (i11 != sign.length) {
            int i13 = i11 + 1;
            SIG_FORS sig_fors = sign[i11];
            bArr4[i13] = Arrays.concatenate(sig_fors.f45210sk, Arrays.concatenate(sig_fors.authPath));
            i11 = i13;
        }
        bArr4[length - 1] = sign2;
        return Arrays.concatenate(bArr4);
    }

    public void init(boolean z10, CipherParameters cipherParameters) {
        if (!z10) {
            this.pubKey = (SPHINCSPlusPublicKeyParameters) cipherParameters;
        } else if (cipherParameters instanceof ParametersWithRandom) {
            ParametersWithRandom parametersWithRandom = (ParametersWithRandom) cipherParameters;
            this.privKey = (SPHINCSPlusPrivateKeyParameters) parametersWithRandom.getParameters();
            this.random = parametersWithRandom.getRandom();
        } else {
            this.privKey = (SPHINCSPlusPrivateKeyParameters) cipherParameters;
        }
    }

    public boolean verifySignature(byte[] bArr, byte[] bArr2) {
        SPHINCSPlusEngine engine = this.pubKey.getParameters().getEngine();
        ADRS adrs = new ADRS();
        SIG sig = new SIG(engine.N, engine.K, engine.A, engine.D, engine.H_PRIME, engine.WOTS_LEN, bArr2);
        byte[] r10 = sig.getR();
        SIG_FORS[] sig_fors = sig.getSIG_FORS();
        SIG_XMSS[] sig_ht = sig.getSIG_HT();
        IndexedDigest H_msg = engine.H_msg(r10, this.pubKey.getSeed(), this.pubKey.getRoot(), bArr);
        byte[] bArr3 = H_msg.digest;
        long j10 = H_msg.idx_tree;
        int i10 = H_msg.idx_leaf;
        adrs.setLayerAddress(0);
        adrs.setTreeAddress(j10);
        adrs.setType(3);
        adrs.setKeyPairAddress(i10);
        byte[] pkFromSig = new Fors(engine).pkFromSig(sig_fors, bArr3, this.pubKey.getSeed(), adrs);
        adrs.setType(2);
        return new HT(engine, (byte[]) null, this.pubKey.getSeed()).verify(pkFromSig, sig_ht, this.pubKey.getSeed(), j10, i10, this.pubKey.getRoot());
    }
}
