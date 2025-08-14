package com.plaid.internal.core.protos.link.workflow.nodes.panes;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.plaid.internal.x1;
import com.plaid.internal.x2;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Common$OutOfProcessIOSPopupOptions extends GeneratedMessageLite<Common$OutOfProcessIOSPopupOptions, a> implements MessageLiteOrBuilder {
    /* access modifiers changed from: private */
    public static final Common$OutOfProcessIOSPopupOptions DEFAULT_INSTANCE;
    public static final int OUT_OF_PROCESS_IOS_POPUP_FIELD_NUMBER = 1;
    private static volatile Parser<Common$OutOfProcessIOSPopupOptions> PARSER;
    private OutOfProcessIOSPopup outOfProcessIosPopup_;

    public static final class OutOfProcessIOSPopup extends GeneratedMessageLite<OutOfProcessIOSPopup, a> implements MessageLiteOrBuilder {
        /* access modifiers changed from: private */
        public static final OutOfProcessIOSPopup DEFAULT_INSTANCE;
        public static final int LEGACY_POPUP_BEHAVIOR_FIELD_NUMBER = 1;
        public static final int LOGIN_URI_FIELD_NUMBER = 2;
        private static volatile Parser<OutOfProcessIOSPopup> PARSER = null;
        public static final int POPUP_BEHAVIOR_FIELD_NUMBER = 3;
        private int legacyPopupBehavior_;
        private String loginUri_ = "";
        private int popupBehavior_;

        public static final class a extends GeneratedMessageLite.Builder<OutOfProcessIOSPopup, a> implements MessageLiteOrBuilder {
            public a() {
                super(OutOfProcessIOSPopup.DEFAULT_INSTANCE);
            }
        }

        static {
            OutOfProcessIOSPopup outOfProcessIOSPopup = new OutOfProcessIOSPopup();
            DEFAULT_INSTANCE = outOfProcessIOSPopup;
            GeneratedMessageLite.registerDefaultInstance(OutOfProcessIOSPopup.class, outOfProcessIOSPopup);
        }

        private OutOfProcessIOSPopup() {
        }

        /* access modifiers changed from: private */
        public void clearLegacyPopupBehavior() {
            this.legacyPopupBehavior_ = 0;
        }

        /* access modifiers changed from: private */
        public void clearLoginUri() {
            this.loginUri_ = getDefaultInstance().getLoginUri();
        }

        /* access modifiers changed from: private */
        public void clearPopupBehavior() {
            this.popupBehavior_ = 0;
        }

        public static OutOfProcessIOSPopup getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        public static OutOfProcessIOSPopup parseDelimitedFrom(InputStream inputStream) {
            return (OutOfProcessIOSPopup) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static OutOfProcessIOSPopup parseFrom(ByteBuffer byteBuffer) {
            return (OutOfProcessIOSPopup) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<OutOfProcessIOSPopup> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* access modifiers changed from: private */
        public void setLegacyPopupBehavior(b bVar) {
            this.legacyPopupBehavior_ = bVar.getNumber();
        }

        /* access modifiers changed from: private */
        public void setLegacyPopupBehaviorValue(int i10) {
            this.legacyPopupBehavior_ = i10;
        }

        /* access modifiers changed from: private */
        public void setLoginUri(String str) {
            str.getClass();
            this.loginUri_ = str;
        }

        /* access modifiers changed from: private */
        public void setLoginUriBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.loginUri_ = byteString.toStringUtf8();
        }

        /* access modifiers changed from: private */
        public void setPopupBehavior(x2 x2Var) {
            this.popupBehavior_ = x2Var.getNumber();
        }

        /* access modifiers changed from: private */
        public void setPopupBehaviorValue(int i10) {
            this.popupBehavior_ = i10;
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (x1.f23595a[methodToInvoke.ordinal()]) {
                case 1:
                    return new OutOfProcessIOSPopup();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002Ȉ\u0003\f", new Object[]{"legacyPopupBehavior_", "loginUri_", "popupBehavior_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<OutOfProcessIOSPopup> parser = PARSER;
                    if (parser == null) {
                        synchronized (OutOfProcessIOSPopup.class) {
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

        public b getLegacyPopupBehavior() {
            b forNumber = b.forNumber(this.legacyPopupBehavior_);
            if (forNumber == null) {
                return b.UNRECOGNIZED;
            }
            return forNumber;
        }

        public int getLegacyPopupBehaviorValue() {
            return this.legacyPopupBehavior_;
        }

        public String getLoginUri() {
            return this.loginUri_;
        }

        public ByteString getLoginUriBytes() {
            return ByteString.copyFromUtf8(this.loginUri_);
        }

        public x2 getPopupBehavior() {
            x2 forNumber = x2.forNumber(this.popupBehavior_);
            if (forNumber == null) {
                return x2.UNRECOGNIZED;
            }
            return forNumber;
        }

        public int getPopupBehaviorValue() {
            return this.popupBehavior_;
        }

        public static a newBuilder(OutOfProcessIOSPopup outOfProcessIOSPopup) {
            return (a) DEFAULT_INSTANCE.createBuilder(outOfProcessIOSPopup);
        }

        public static OutOfProcessIOSPopup parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (OutOfProcessIOSPopup) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static OutOfProcessIOSPopup parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (OutOfProcessIOSPopup) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static OutOfProcessIOSPopup parseFrom(ByteString byteString) {
            return (OutOfProcessIOSPopup) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static OutOfProcessIOSPopup parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (OutOfProcessIOSPopup) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static OutOfProcessIOSPopup parseFrom(byte[] bArr) {
            return (OutOfProcessIOSPopup) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static OutOfProcessIOSPopup parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (OutOfProcessIOSPopup) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static OutOfProcessIOSPopup parseFrom(InputStream inputStream) {
            return (OutOfProcessIOSPopup) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static OutOfProcessIOSPopup parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (OutOfProcessIOSPopup) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static OutOfProcessIOSPopup parseFrom(CodedInputStream codedInputStream) {
            return (OutOfProcessIOSPopup) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static OutOfProcessIOSPopup parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (OutOfProcessIOSPopup) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class a extends GeneratedMessageLite.Builder<Common$OutOfProcessIOSPopupOptions, a> implements MessageLiteOrBuilder {
        public a() {
            super(Common$OutOfProcessIOSPopupOptions.DEFAULT_INSTANCE);
        }
    }

    public enum b implements Internal.EnumLite {
        OUT_OF_PROCESS_IOS_POPUP_BEHAVIOR_UNKNOWN(0),
        OUT_OF_PROCESS_IOS_POPUP_BEHAVIOR_DEFAULT_BROWSER(1),
        OUT_OF_PROCESS_IOS_POPUP_BEHAVIOR_AUTH_SESSION(2),
        UNRECOGNIZED(-1);
        
        public static final int OUT_OF_PROCESS_IOS_POPUP_BEHAVIOR_AUTH_SESSION_VALUE = 2;
        public static final int OUT_OF_PROCESS_IOS_POPUP_BEHAVIOR_DEFAULT_BROWSER_VALUE = 1;
        public static final int OUT_OF_PROCESS_IOS_POPUP_BEHAVIOR_UNKNOWN_VALUE = 0;

        /* renamed from: b  reason: collision with root package name */
        public static final Internal.EnumLiteMap<b> f21810b = null;

        /* renamed from: a  reason: collision with root package name */
        public final int f21812a;

        public class a implements Internal.EnumLiteMap<b> {
            public Internal.EnumLite findValueByNumber(int i10) {
                return b.forNumber(i10);
            }
        }

        /* renamed from: com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$OutOfProcessIOSPopupOptions$b$b  reason: collision with other inner class name */
        public static final class C0316b implements Internal.EnumVerifier {

            /* renamed from: a  reason: collision with root package name */
            public static final Internal.EnumVerifier f21813a = null;

            static {
                f21813a = new C0316b();
            }

            public boolean isInRange(int i10) {
                return b.forNumber(i10) != null;
            }
        }

        /* access modifiers changed from: public */
        static {
            f21810b = new a();
        }

        /* access modifiers changed from: public */
        b(int i10) {
            this.f21812a = i10;
        }

        public static b forNumber(int i10) {
            if (i10 == 0) {
                return OUT_OF_PROCESS_IOS_POPUP_BEHAVIOR_UNKNOWN;
            }
            if (i10 == 1) {
                return OUT_OF_PROCESS_IOS_POPUP_BEHAVIOR_DEFAULT_BROWSER;
            }
            if (i10 != 2) {
                return null;
            }
            return OUT_OF_PROCESS_IOS_POPUP_BEHAVIOR_AUTH_SESSION;
        }

        public static Internal.EnumLiteMap<b> internalGetValueMap() {
            return f21810b;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return C0316b.f21813a;
        }

        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.f21812a;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static b valueOf(int i10) {
            return forNumber(i10);
        }
    }

    static {
        Common$OutOfProcessIOSPopupOptions common$OutOfProcessIOSPopupOptions = new Common$OutOfProcessIOSPopupOptions();
        DEFAULT_INSTANCE = common$OutOfProcessIOSPopupOptions;
        GeneratedMessageLite.registerDefaultInstance(Common$OutOfProcessIOSPopupOptions.class, common$OutOfProcessIOSPopupOptions);
    }

    private Common$OutOfProcessIOSPopupOptions() {
    }

    /* access modifiers changed from: private */
    public void clearOutOfProcessIosPopup() {
        this.outOfProcessIosPopup_ = null;
    }

    public static Common$OutOfProcessIOSPopupOptions getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void mergeOutOfProcessIosPopup(OutOfProcessIOSPopup outOfProcessIOSPopup) {
        outOfProcessIOSPopup.getClass();
        OutOfProcessIOSPopup outOfProcessIOSPopup2 = this.outOfProcessIosPopup_;
        if (outOfProcessIOSPopup2 == null || outOfProcessIOSPopup2 == OutOfProcessIOSPopup.getDefaultInstance()) {
            this.outOfProcessIosPopup_ = outOfProcessIOSPopup;
        } else {
            this.outOfProcessIosPopup_ = (OutOfProcessIOSPopup) ((OutOfProcessIOSPopup.a) OutOfProcessIOSPopup.newBuilder(this.outOfProcessIosPopup_).mergeFrom(outOfProcessIOSPopup)).buildPartial();
        }
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static Common$OutOfProcessIOSPopupOptions parseDelimitedFrom(InputStream inputStream) {
        return (Common$OutOfProcessIOSPopupOptions) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Common$OutOfProcessIOSPopupOptions parseFrom(ByteBuffer byteBuffer) {
        return (Common$OutOfProcessIOSPopupOptions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<Common$OutOfProcessIOSPopupOptions> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setOutOfProcessIosPopup(OutOfProcessIOSPopup outOfProcessIOSPopup) {
        outOfProcessIOSPopup.getClass();
        this.outOfProcessIosPopup_ = outOfProcessIOSPopup;
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (x1.f23595a[methodToInvoke.ordinal()]) {
            case 1:
                return new Common$OutOfProcessIOSPopupOptions();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\t", new Object[]{"outOfProcessIosPopup_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Common$OutOfProcessIOSPopupOptions> parser = PARSER;
                if (parser == null) {
                    synchronized (Common$OutOfProcessIOSPopupOptions.class) {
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

    public OutOfProcessIOSPopup getOutOfProcessIosPopup() {
        OutOfProcessIOSPopup outOfProcessIOSPopup = this.outOfProcessIosPopup_;
        return outOfProcessIOSPopup == null ? OutOfProcessIOSPopup.getDefaultInstance() : outOfProcessIOSPopup;
    }

    public boolean hasOutOfProcessIosPopup() {
        return this.outOfProcessIosPopup_ != null;
    }

    public static a newBuilder(Common$OutOfProcessIOSPopupOptions common$OutOfProcessIOSPopupOptions) {
        return (a) DEFAULT_INSTANCE.createBuilder(common$OutOfProcessIOSPopupOptions);
    }

    public static Common$OutOfProcessIOSPopupOptions parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$OutOfProcessIOSPopupOptions) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Common$OutOfProcessIOSPopupOptions parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$OutOfProcessIOSPopupOptions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Common$OutOfProcessIOSPopupOptions parseFrom(ByteString byteString) {
        return (Common$OutOfProcessIOSPopupOptions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Common$OutOfProcessIOSPopupOptions parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$OutOfProcessIOSPopupOptions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Common$OutOfProcessIOSPopupOptions parseFrom(byte[] bArr) {
        return (Common$OutOfProcessIOSPopupOptions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Common$OutOfProcessIOSPopupOptions parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$OutOfProcessIOSPopupOptions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Common$OutOfProcessIOSPopupOptions parseFrom(InputStream inputStream) {
        return (Common$OutOfProcessIOSPopupOptions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Common$OutOfProcessIOSPopupOptions parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$OutOfProcessIOSPopupOptions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Common$OutOfProcessIOSPopupOptions parseFrom(CodedInputStream codedInputStream) {
        return (Common$OutOfProcessIOSPopupOptions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Common$OutOfProcessIOSPopupOptions parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$OutOfProcessIOSPopupOptions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
