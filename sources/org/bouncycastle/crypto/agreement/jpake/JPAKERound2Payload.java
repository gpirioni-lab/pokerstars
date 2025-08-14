package org.bouncycastle.crypto.agreement.jpake;

import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import java.math.BigInteger;
import org.bouncycastle.util.Arrays;

public class JPAKERound2Payload {

    /* renamed from: a  reason: collision with root package name */
    private final BigInteger f44746a;
    private final BigInteger[] knowledgeProofForX2s;
    private final String participantId;

    public JPAKERound2Payload(String str, BigInteger bigInteger, BigInteger[] bigIntegerArr) {
        JPAKEUtil.validateNotNull(str, "participantId");
        JPAKEUtil.validateNotNull(bigInteger, CmcdHeadersFactory.OBJECT_TYPE_AUDIO_ONLY);
        JPAKEUtil.validateNotNull(bigIntegerArr, "knowledgeProofForX2s");
        this.participantId = str;
        this.f44746a = bigInteger;
        this.knowledgeProofForX2s = Arrays.copyOf(bigIntegerArr, bigIntegerArr.length);
    }

    public BigInteger getA() {
        return this.f44746a;
    }

    public BigInteger[] getKnowledgeProofForX2s() {
        BigInteger[] bigIntegerArr = this.knowledgeProofForX2s;
        return Arrays.copyOf(bigIntegerArr, bigIntegerArr.length);
    }

    public String getParticipantId() {
        return this.participantId;
    }
}
