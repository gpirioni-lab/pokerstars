package com.plaid.internal.core.protos.link.workflow.nodes.panes;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$TextInputValidation;
import com.plaid.internal.x1;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Common$AutoSubmitConfiguration extends GeneratedMessageLite<Common$AutoSubmitConfiguration, b> implements MessageLiteOrBuilder {
    public static final int AUTO_SUBMIT_BEHAVIOR_FIELD_NUMBER = 1;
    /* access modifiers changed from: private */
    public static final Common$AutoSubmitConfiguration DEFAULT_INSTANCE;
    private static volatile Parser<Common$AutoSubmitConfiguration> PARSER = null;
    public static final int TEXT_VALIDATION_FIELD_NUMBER = 2;
    private int autoSubmitBehavior_;
    private Common$TextInputValidation textValidation_;

    public enum a implements Internal.EnumLite {
        FORM_AUTO_SUBMIT_BEHAVIOR_UNKNOWN(0),
        FORM_AUTO_SUBMIT_BEHAVIOR_ON_PASTE(1),
        UNRECOGNIZED(-1);
        
        public static final int FORM_AUTO_SUBMIT_BEHAVIOR_ON_PASTE_VALUE = 1;
        public static final int FORM_AUTO_SUBMIT_BEHAVIOR_UNKNOWN_VALUE = 0;

        /* renamed from: b  reason: collision with root package name */
        public static final Internal.EnumLiteMap<a> f21782b = null;

        /* renamed from: a  reason: collision with root package name */
        public final int f21784a;

        /* renamed from: com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$AutoSubmitConfiguration$a$a  reason: collision with other inner class name */
        public class C0313a implements Internal.EnumLiteMap<a> {
            public Internal.EnumLite findValueByNumber(int i10) {
                return a.forNumber(i10);
            }
        }

        public static final class b implements Internal.EnumVerifier {

            /* renamed from: a  reason: collision with root package name */
            public static final Internal.EnumVerifier f21785a = null;

            static {
                f21785a = new b();
            }

            public boolean isInRange(int i10) {
                return a.forNumber(i10) != null;
            }
        }

        /* access modifiers changed from: public */
        static {
            f21782b = new C0313a();
        }

        /* access modifiers changed from: public */
        a(int i10) {
            this.f21784a = i10;
        }

        public static a forNumber(int i10) {
            if (i10 == 0) {
                return FORM_AUTO_SUBMIT_BEHAVIOR_UNKNOWN;
            }
            if (i10 != 1) {
                return null;
            }
            return FORM_AUTO_SUBMIT_BEHAVIOR_ON_PASTE;
        }

        public static Internal.EnumLiteMap<a> internalGetValueMap() {
            return f21782b;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return b.f21785a;
        }

        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.f21784a;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static a valueOf(int i10) {
            return forNumber(i10);
        }
    }

    public static final class b extends GeneratedMessageLite.Builder<Common$AutoSubmitConfiguration, b> implements MessageLiteOrBuilder {
        public b() {
            super(Common$AutoSubmitConfiguration.DEFAULT_INSTANCE);
        }
    }

    static {
        Common$AutoSubmitConfiguration common$AutoSubmitConfiguration = new Common$AutoSubmitConfiguration();
        DEFAULT_INSTANCE = common$AutoSubmitConfiguration;
        GeneratedMessageLite.registerDefaultInstance(Common$AutoSubmitConfiguration.class, common$AutoSubmitConfiguration);
    }

    private Common$AutoSubmitConfiguration() {
    }

    /* access modifiers changed from: private */
    public void clearAutoSubmitBehavior() {
        this.autoSubmitBehavior_ = 0;
    }

    /* access modifiers changed from: private */
    public void clearTextValidation() {
        this.textValidation_ = null;
    }

    public static Common$AutoSubmitConfiguration getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void mergeTextValidation(Common$TextInputValidation common$TextInputValidation) {
        common$TextInputValidation.getClass();
        Common$TextInputValidation common$TextInputValidation2 = this.textValidation_;
        if (common$TextInputValidation2 == null || common$TextInputValidation2 == Common$TextInputValidation.getDefaultInstance()) {
            this.textValidation_ = common$TextInputValidation;
        } else {
            this.textValidation_ = (Common$TextInputValidation) ((Common$TextInputValidation.a) Common$TextInputValidation.newBuilder(this.textValidation_).mergeFrom(common$TextInputValidation)).buildPartial();
        }
    }

    public static b newBuilder() {
        return (b) DEFAULT_INSTANCE.createBuilder();
    }

    public static Common$AutoSubmitConfiguration parseDelimitedFrom(InputStream inputStream) {
        return (Common$AutoSubmitConfiguration) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Common$AutoSubmitConfiguration parseFrom(ByteBuffer byteBuffer) {
        return (Common$AutoSubmitConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<Common$AutoSubmitConfiguration> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setAutoSubmitBehavior(a aVar) {
        this.autoSubmitBehavior_ = aVar.getNumber();
    }

    /* access modifiers changed from: private */
    public void setAutoSubmitBehaviorValue(int i10) {
        this.autoSubmitBehavior_ = i10;
    }

    /* access modifiers changed from: private */
    public void setTextValidation(Common$TextInputValidation common$TextInputValidation) {
        common$TextInputValidation.getClass();
        this.textValidation_ = common$TextInputValidation;
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (x1.f23595a[methodToInvoke.ordinal()]) {
            case 1:
                return new Common$AutoSubmitConfiguration();
            case 2:
                return new b();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\t", new Object[]{"autoSubmitBehavior_", "textValidation_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Common$AutoSubmitConfiguration> parser = PARSER;
                if (parser == null) {
                    synchronized (Common$AutoSubmitConfiguration.class) {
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

    public a getAutoSubmitBehavior() {
        a forNumber = a.forNumber(this.autoSubmitBehavior_);
        if (forNumber == null) {
            return a.UNRECOGNIZED;
        }
        return forNumber;
    }

    public int getAutoSubmitBehaviorValue() {
        return this.autoSubmitBehavior_;
    }

    public Common$TextInputValidation getTextValidation() {
        Common$TextInputValidation common$TextInputValidation = this.textValidation_;
        return common$TextInputValidation == null ? Common$TextInputValidation.getDefaultInstance() : common$TextInputValidation;
    }

    public boolean hasTextValidation() {
        return this.textValidation_ != null;
    }

    public static b newBuilder(Common$AutoSubmitConfiguration common$AutoSubmitConfiguration) {
        return (b) DEFAULT_INSTANCE.createBuilder(common$AutoSubmitConfiguration);
    }

    public static Common$AutoSubmitConfiguration parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$AutoSubmitConfiguration) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Common$AutoSubmitConfiguration parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$AutoSubmitConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Common$AutoSubmitConfiguration parseFrom(ByteString byteString) {
        return (Common$AutoSubmitConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Common$AutoSubmitConfiguration parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$AutoSubmitConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Common$AutoSubmitConfiguration parseFrom(byte[] bArr) {
        return (Common$AutoSubmitConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Common$AutoSubmitConfiguration parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$AutoSubmitConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Common$AutoSubmitConfiguration parseFrom(InputStream inputStream) {
        return (Common$AutoSubmitConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Common$AutoSubmitConfiguration parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$AutoSubmitConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Common$AutoSubmitConfiguration parseFrom(CodedInputStream codedInputStream) {
        return (Common$AutoSubmitConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Common$AutoSubmitConfiguration parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$AutoSubmitConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
