package com.plaid.internal.core.protos.link.workflow.primitives;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.plaid.internal.l1;
import com.plaid.internal.n1;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class CardTokenizationData$CardCollectInputData extends GeneratedMessageLite<CardTokenizationData$CardCollectInputData, a> implements MessageLiteOrBuilder {
    public static final int CARD_ID_FIELD_NUMBER = 1;
    public static final int CLIENT_ID_FIELD_NUMBER = 5;
    /* access modifiers changed from: private */
    public static final CardTokenizationData$CardCollectInputData DEFAULT_INSTANCE;
    public static final int LINK_TOKEN_FIELD_NUMBER = 6;
    private static volatile Parser<CardTokenizationData$CardCollectInputData> PARSER = null;
    public static final int VAULT_ENVIRONMENT_FIELD_NUMBER = 7;
    public static final int VAULT_ID_FIELD_NUMBER = 3;
    public static final int VAULT_INBOUND_PATH_FIELD_NUMBER = 4;
    public static final int VAULT_TYPE_FIELD_NUMBER = 2;
    private String cardId_ = "";
    private String clientId_ = "";
    private String linkToken_ = "";
    private String vaultEnvironment_ = "";
    private String vaultId_ = "";
    private String vaultInboundPath_ = "";
    private int vaultType_;

    public static final class a extends GeneratedMessageLite.Builder<CardTokenizationData$CardCollectInputData, a> implements MessageLiteOrBuilder {
        public a() {
            super(CardTokenizationData$CardCollectInputData.DEFAULT_INSTANCE);
        }
    }

    static {
        CardTokenizationData$CardCollectInputData cardTokenizationData$CardCollectInputData = new CardTokenizationData$CardCollectInputData();
        DEFAULT_INSTANCE = cardTokenizationData$CardCollectInputData;
        GeneratedMessageLite.registerDefaultInstance(CardTokenizationData$CardCollectInputData.class, cardTokenizationData$CardCollectInputData);
    }

    private CardTokenizationData$CardCollectInputData() {
    }

    /* access modifiers changed from: private */
    public void clearCardId() {
        this.cardId_ = getDefaultInstance().getCardId();
    }

    /* access modifiers changed from: private */
    public void clearClientId() {
        this.clientId_ = getDefaultInstance().getClientId();
    }

    /* access modifiers changed from: private */
    public void clearLinkToken() {
        this.linkToken_ = getDefaultInstance().getLinkToken();
    }

    /* access modifiers changed from: private */
    public void clearVaultEnvironment() {
        this.vaultEnvironment_ = getDefaultInstance().getVaultEnvironment();
    }

    /* access modifiers changed from: private */
    public void clearVaultId() {
        this.vaultId_ = getDefaultInstance().getVaultId();
    }

    /* access modifiers changed from: private */
    public void clearVaultInboundPath() {
        this.vaultInboundPath_ = getDefaultInstance().getVaultInboundPath();
    }

    /* access modifiers changed from: private */
    public void clearVaultType() {
        this.vaultType_ = 0;
    }

    public static CardTokenizationData$CardCollectInputData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static CardTokenizationData$CardCollectInputData parseDelimitedFrom(InputStream inputStream) {
        return (CardTokenizationData$CardCollectInputData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static CardTokenizationData$CardCollectInputData parseFrom(ByteBuffer byteBuffer) {
        return (CardTokenizationData$CardCollectInputData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<CardTokenizationData$CardCollectInputData> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setCardId(String str) {
        str.getClass();
        this.cardId_ = str;
    }

    /* access modifiers changed from: private */
    public void setCardIdBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.cardId_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setClientId(String str) {
        str.getClass();
        this.clientId_ = str;
    }

    /* access modifiers changed from: private */
    public void setClientIdBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.clientId_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setLinkToken(String str) {
        str.getClass();
        this.linkToken_ = str;
    }

    /* access modifiers changed from: private */
    public void setLinkTokenBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.linkToken_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setVaultEnvironment(String str) {
        str.getClass();
        this.vaultEnvironment_ = str;
    }

    /* access modifiers changed from: private */
    public void setVaultEnvironmentBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.vaultEnvironment_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setVaultId(String str) {
        str.getClass();
        this.vaultId_ = str;
    }

    /* access modifiers changed from: private */
    public void setVaultIdBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.vaultId_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setVaultInboundPath(String str) {
        str.getClass();
        this.vaultInboundPath_ = str;
    }

    /* access modifiers changed from: private */
    public void setVaultInboundPathBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.vaultInboundPath_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setVaultType(n1 n1Var) {
        this.vaultType_ = n1Var.getNumber();
    }

    /* access modifiers changed from: private */
    public void setVaultTypeValue(int i10) {
        this.vaultType_ = i10;
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (l1.f22657a[methodToInvoke.ordinal()]) {
            case 1:
                return new CardTokenizationData$CardCollectInputData();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007Ȉ", new Object[]{"cardId_", "vaultType_", "vaultId_", "vaultInboundPath_", "clientId_", "linkToken_", "vaultEnvironment_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<CardTokenizationData$CardCollectInputData> parser = PARSER;
                if (parser == null) {
                    synchronized (CardTokenizationData$CardCollectInputData.class) {
                        parser = PARSER;
                        if (parser == null) {
                            parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                            PARSER = parser;
                        }
                    }
                }
                return parser;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public String getCardId() {
        return this.cardId_;
    }

    public ByteString getCardIdBytes() {
        return ByteString.copyFromUtf8(this.cardId_);
    }

    public String getClientId() {
        return this.clientId_;
    }

    public ByteString getClientIdBytes() {
        return ByteString.copyFromUtf8(this.clientId_);
    }

    public String getLinkToken() {
        return this.linkToken_;
    }

    public ByteString getLinkTokenBytes() {
        return ByteString.copyFromUtf8(this.linkToken_);
    }

    public String getVaultEnvironment() {
        return this.vaultEnvironment_;
    }

    public ByteString getVaultEnvironmentBytes() {
        return ByteString.copyFromUtf8(this.vaultEnvironment_);
    }

    public String getVaultId() {
        return this.vaultId_;
    }

    public ByteString getVaultIdBytes() {
        return ByteString.copyFromUtf8(this.vaultId_);
    }

    public String getVaultInboundPath() {
        return this.vaultInboundPath_;
    }

    public ByteString getVaultInboundPathBytes() {
        return ByteString.copyFromUtf8(this.vaultInboundPath_);
    }

    public n1 getVaultType() {
        n1 forNumber = n1.forNumber(this.vaultType_);
        if (forNumber == null) {
            return n1.UNRECOGNIZED;
        }
        return forNumber;
    }

    public int getVaultTypeValue() {
        return this.vaultType_;
    }

    public static a newBuilder(CardTokenizationData$CardCollectInputData cardTokenizationData$CardCollectInputData) {
        return (a) DEFAULT_INSTANCE.createBuilder(cardTokenizationData$CardCollectInputData);
    }

    public static CardTokenizationData$CardCollectInputData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (CardTokenizationData$CardCollectInputData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static CardTokenizationData$CardCollectInputData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (CardTokenizationData$CardCollectInputData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static CardTokenizationData$CardCollectInputData parseFrom(ByteString byteString) {
        return (CardTokenizationData$CardCollectInputData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static CardTokenizationData$CardCollectInputData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (CardTokenizationData$CardCollectInputData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static CardTokenizationData$CardCollectInputData parseFrom(byte[] bArr) {
        return (CardTokenizationData$CardCollectInputData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static CardTokenizationData$CardCollectInputData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (CardTokenizationData$CardCollectInputData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static CardTokenizationData$CardCollectInputData parseFrom(InputStream inputStream) {
        return (CardTokenizationData$CardCollectInputData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static CardTokenizationData$CardCollectInputData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (CardTokenizationData$CardCollectInputData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static CardTokenizationData$CardCollectInputData parseFrom(CodedInputStream codedInputStream) {
        return (CardTokenizationData$CardCollectInputData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static CardTokenizationData$CardCollectInputData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (CardTokenizationData$CardCollectInputData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
