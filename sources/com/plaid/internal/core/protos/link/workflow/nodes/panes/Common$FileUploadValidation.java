package com.plaid.internal.core.protos.link.workflow.nodes.panes;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString;
import com.plaid.internal.x1;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class Common$FileUploadValidation extends GeneratedMessageLite<Common$FileUploadValidation, a> implements MessageLiteOrBuilder {
    /* access modifiers changed from: private */
    public static final Common$FileUploadValidation DEFAULT_INSTANCE;
    private static volatile Parser<Common$FileUploadValidation> PARSER = null;
    public static final int RULES_FIELD_NUMBER = 1;
    private Internal.ProtobufList<Rule> rules_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Rule extends GeneratedMessageLite<Rule, a> implements b {
        /* access modifiers changed from: private */
        public static final Rule DEFAULT_INSTANCE;
        public static final int ERROR_DETAIL_FIELD_NUMBER = 1;
        private static volatile Parser<Rule> PARSER = null;
        public static final int SIZE_FIELD_NUMBER = 2;
        public static final int UNIQUE_NAME_FIELD_NUMBER = 3;
        private Common$LocalizedString errorDetail_;
        private int validationCase_ = 0;
        private Object validation_;

        public static final class Size extends GeneratedMessageLite<Size, a> implements MessageLiteOrBuilder {
            /* access modifiers changed from: private */
            public static final Size DEFAULT_INSTANCE;
            public static final int MAX_KB_FIELD_NUMBER = 1;
            private static volatile Parser<Size> PARSER;
            private int maxKb_;

            public static final class a extends GeneratedMessageLite.Builder<Size, a> implements MessageLiteOrBuilder {
                public a() {
                    super(Size.DEFAULT_INSTANCE);
                }
            }

            static {
                Size size = new Size();
                DEFAULT_INSTANCE = size;
                GeneratedMessageLite.registerDefaultInstance(Size.class, size);
            }

            private Size() {
            }

            /* access modifiers changed from: private */
            public void clearMaxKb() {
                this.maxKb_ = 0;
            }

            public static Size getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static a newBuilder() {
                return (a) DEFAULT_INSTANCE.createBuilder();
            }

            public static Size parseDelimitedFrom(InputStream inputStream) {
                return (Size) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static Size parseFrom(ByteBuffer byteBuffer) {
                return (Size) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<Size> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* access modifiers changed from: private */
            public void setMaxKb(int i10) {
                this.maxKb_ = i10;
            }

            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (x1.f23595a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new Size();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"maxKb_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<Size> parser = PARSER;
                        if (parser == null) {
                            synchronized (Size.class) {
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

            public int getMaxKb() {
                return this.maxKb_;
            }

            public static a newBuilder(Size size) {
                return (a) DEFAULT_INSTANCE.createBuilder(size);
            }

            public static Size parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (Size) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static Size parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
                return (Size) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static Size parseFrom(ByteString byteString) {
                return (Size) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static Size parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
                return (Size) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static Size parseFrom(byte[] bArr) {
                return (Size) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static Size parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
                return (Size) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static Size parseFrom(InputStream inputStream) {
                return (Size) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static Size parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (Size) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static Size parseFrom(CodedInputStream codedInputStream) {
                return (Size) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static Size parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (Size) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class UniqueName extends GeneratedMessageLite<UniqueName, a> implements MessageLiteOrBuilder {
            /* access modifiers changed from: private */
            public static final UniqueName DEFAULT_INSTANCE;
            private static volatile Parser<UniqueName> PARSER;

            public static final class a extends GeneratedMessageLite.Builder<UniqueName, a> implements MessageLiteOrBuilder {
                public a() {
                    super(UniqueName.DEFAULT_INSTANCE);
                }
            }

            static {
                UniqueName uniqueName = new UniqueName();
                DEFAULT_INSTANCE = uniqueName;
                GeneratedMessageLite.registerDefaultInstance(UniqueName.class, uniqueName);
            }

            private UniqueName() {
            }

            public static UniqueName getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static a newBuilder() {
                return (a) DEFAULT_INSTANCE.createBuilder();
            }

            public static UniqueName parseDelimitedFrom(InputStream inputStream) {
                return (UniqueName) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static UniqueName parseFrom(ByteBuffer byteBuffer) {
                return (UniqueName) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<UniqueName> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (x1.f23595a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new UniqueName();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0000", (Object[]) null);
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<UniqueName> parser = PARSER;
                        if (parser == null) {
                            synchronized (UniqueName.class) {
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

            public static a newBuilder(UniqueName uniqueName) {
                return (a) DEFAULT_INSTANCE.createBuilder(uniqueName);
            }

            public static UniqueName parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (UniqueName) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static UniqueName parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
                return (UniqueName) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static UniqueName parseFrom(ByteString byteString) {
                return (UniqueName) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static UniqueName parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
                return (UniqueName) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static UniqueName parseFrom(byte[] bArr) {
                return (UniqueName) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static UniqueName parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
                return (UniqueName) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static UniqueName parseFrom(InputStream inputStream) {
                return (UniqueName) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static UniqueName parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (UniqueName) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static UniqueName parseFrom(CodedInputStream codedInputStream) {
                return (UniqueName) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static UniqueName parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (UniqueName) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class a extends GeneratedMessageLite.Builder<Rule, a> implements b {
            public a() {
                super(Rule.DEFAULT_INSTANCE);
            }
        }

        public enum b {
            SIZE(2),
            UNIQUE_NAME(3),
            VALIDATION_NOT_SET(0);
            

            /* renamed from: a  reason: collision with root package name */
            public final int f21803a;

            /* access modifiers changed from: public */
            b(int i10) {
                this.f21803a = i10;
            }

            public static b forNumber(int i10) {
                if (i10 == 0) {
                    return VALIDATION_NOT_SET;
                }
                if (i10 == 2) {
                    return SIZE;
                }
                if (i10 != 3) {
                    return null;
                }
                return UNIQUE_NAME;
            }

            public int getNumber() {
                return this.f21803a;
            }

            @Deprecated
            public static b valueOf(int i10) {
                return forNumber(i10);
            }
        }

        static {
            Rule rule = new Rule();
            DEFAULT_INSTANCE = rule;
            GeneratedMessageLite.registerDefaultInstance(Rule.class, rule);
        }

        private Rule() {
        }

        /* access modifiers changed from: private */
        public void clearErrorDetail() {
            this.errorDetail_ = null;
        }

        /* access modifiers changed from: private */
        public void clearSize() {
            if (this.validationCase_ == 2) {
                this.validationCase_ = 0;
                this.validation_ = null;
            }
        }

        /* access modifiers changed from: private */
        public void clearUniqueName() {
            if (this.validationCase_ == 3) {
                this.validationCase_ = 0;
                this.validation_ = null;
            }
        }

        /* access modifiers changed from: private */
        public void clearValidation() {
            this.validationCase_ = 0;
            this.validation_ = null;
        }

        public static Rule getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* access modifiers changed from: private */
        public void mergeErrorDetail(Common$LocalizedString common$LocalizedString) {
            common$LocalizedString.getClass();
            Common$LocalizedString common$LocalizedString2 = this.errorDetail_;
            if (common$LocalizedString2 == null || common$LocalizedString2 == Common$LocalizedString.getDefaultInstance()) {
                this.errorDetail_ = common$LocalizedString;
            } else {
                this.errorDetail_ = (Common$LocalizedString) ((Common$LocalizedString.a) Common$LocalizedString.newBuilder(this.errorDetail_).mergeFrom(common$LocalizedString)).buildPartial();
            }
        }

        /* access modifiers changed from: private */
        public void mergeSize(Size size) {
            size.getClass();
            if (this.validationCase_ != 2 || this.validation_ == Size.getDefaultInstance()) {
                this.validation_ = size;
            } else {
                this.validation_ = ((Size.a) Size.newBuilder((Size) this.validation_).mergeFrom(size)).buildPartial();
            }
            this.validationCase_ = 2;
        }

        /* access modifiers changed from: private */
        public void mergeUniqueName(UniqueName uniqueName) {
            uniqueName.getClass();
            if (this.validationCase_ != 3 || this.validation_ == UniqueName.getDefaultInstance()) {
                this.validation_ = uniqueName;
            } else {
                this.validation_ = ((UniqueName.a) UniqueName.newBuilder((UniqueName) this.validation_).mergeFrom(uniqueName)).buildPartial();
            }
            this.validationCase_ = 3;
        }

        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        public static Rule parseDelimitedFrom(InputStream inputStream) {
            return (Rule) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Rule parseFrom(ByteBuffer byteBuffer) {
            return (Rule) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<Rule> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* access modifiers changed from: private */
        public void setErrorDetail(Common$LocalizedString common$LocalizedString) {
            common$LocalizedString.getClass();
            this.errorDetail_ = common$LocalizedString;
        }

        /* access modifiers changed from: private */
        public void setSize(Size size) {
            size.getClass();
            this.validation_ = size;
            this.validationCase_ = 2;
        }

        /* access modifiers changed from: private */
        public void setUniqueName(UniqueName uniqueName) {
            uniqueName.getClass();
            this.validation_ = uniqueName;
            this.validationCase_ = 3;
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (x1.f23595a[methodToInvoke.ordinal()]) {
                case 1:
                    return new Rule();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\t\u0002<\u0000\u0003<\u0000", new Object[]{"validation_", "validationCase_", "errorDetail_", Size.class, UniqueName.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Rule> parser = PARSER;
                    if (parser == null) {
                        synchronized (Rule.class) {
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

        public Common$LocalizedString getErrorDetail() {
            Common$LocalizedString common$LocalizedString = this.errorDetail_;
            return common$LocalizedString == null ? Common$LocalizedString.getDefaultInstance() : common$LocalizedString;
        }

        public Size getSize() {
            if (this.validationCase_ == 2) {
                return (Size) this.validation_;
            }
            return Size.getDefaultInstance();
        }

        public UniqueName getUniqueName() {
            if (this.validationCase_ == 3) {
                return (UniqueName) this.validation_;
            }
            return UniqueName.getDefaultInstance();
        }

        public b getValidationCase() {
            return b.forNumber(this.validationCase_);
        }

        public boolean hasErrorDetail() {
            return this.errorDetail_ != null;
        }

        public boolean hasSize() {
            return this.validationCase_ == 2;
        }

        public boolean hasUniqueName() {
            return this.validationCase_ == 3;
        }

        public static a newBuilder(Rule rule) {
            return (a) DEFAULT_INSTANCE.createBuilder(rule);
        }

        public static Rule parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Rule) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Rule parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (Rule) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static Rule parseFrom(ByteString byteString) {
            return (Rule) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static Rule parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (Rule) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static Rule parseFrom(byte[] bArr) {
            return (Rule) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Rule parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (Rule) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static Rule parseFrom(InputStream inputStream) {
            return (Rule) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Rule parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Rule) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Rule parseFrom(CodedInputStream codedInputStream) {
            return (Rule) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static Rule parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Rule) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class a extends GeneratedMessageLite.Builder<Common$FileUploadValidation, a> implements MessageLiteOrBuilder {
        public a() {
            super(Common$FileUploadValidation.DEFAULT_INSTANCE);
        }
    }

    public interface b extends MessageLiteOrBuilder {
    }

    static {
        Common$FileUploadValidation common$FileUploadValidation = new Common$FileUploadValidation();
        DEFAULT_INSTANCE = common$FileUploadValidation;
        GeneratedMessageLite.registerDefaultInstance(Common$FileUploadValidation.class, common$FileUploadValidation);
    }

    private Common$FileUploadValidation() {
    }

    /* access modifiers changed from: private */
    public void addAllRules(Iterable<? extends Rule> iterable) {
        ensureRulesIsMutable();
        AbstractMessageLite.addAll(iterable, this.rules_);
    }

    /* access modifiers changed from: private */
    public void addRules(Rule rule) {
        rule.getClass();
        ensureRulesIsMutable();
        this.rules_.add(rule);
    }

    /* access modifiers changed from: private */
    public void clearRules() {
        this.rules_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureRulesIsMutable() {
        Internal.ProtobufList<Rule> protobufList = this.rules_;
        if (!protobufList.isModifiable()) {
            this.rules_ = GeneratedMessageLite.mutableCopy(protobufList);
        }
    }

    public static Common$FileUploadValidation getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static Common$FileUploadValidation parseDelimitedFrom(InputStream inputStream) {
        return (Common$FileUploadValidation) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Common$FileUploadValidation parseFrom(ByteBuffer byteBuffer) {
        return (Common$FileUploadValidation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<Common$FileUploadValidation> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void removeRules(int i10) {
        ensureRulesIsMutable();
        this.rules_.remove(i10);
    }

    /* access modifiers changed from: private */
    public void setRules(int i10, Rule rule) {
        rule.getClass();
        ensureRulesIsMutable();
        this.rules_.set(i10, rule);
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (x1.f23595a[methodToInvoke.ordinal()]) {
            case 1:
                return new Common$FileUploadValidation();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"rules_", Rule.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Common$FileUploadValidation> parser = PARSER;
                if (parser == null) {
                    synchronized (Common$FileUploadValidation.class) {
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

    public Rule getRules(int i10) {
        return this.rules_.get(i10);
    }

    public int getRulesCount() {
        return this.rules_.size();
    }

    public List<Rule> getRulesList() {
        return this.rules_;
    }

    public b getRulesOrBuilder(int i10) {
        return this.rules_.get(i10);
    }

    public List<? extends b> getRulesOrBuilderList() {
        return this.rules_;
    }

    public static a newBuilder(Common$FileUploadValidation common$FileUploadValidation) {
        return (a) DEFAULT_INSTANCE.createBuilder(common$FileUploadValidation);
    }

    public static Common$FileUploadValidation parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$FileUploadValidation) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Common$FileUploadValidation parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$FileUploadValidation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Common$FileUploadValidation parseFrom(ByteString byteString) {
        return (Common$FileUploadValidation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* access modifiers changed from: private */
    public void addRules(int i10, Rule rule) {
        rule.getClass();
        ensureRulesIsMutable();
        this.rules_.add(i10, rule);
    }

    public static Common$FileUploadValidation parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$FileUploadValidation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Common$FileUploadValidation parseFrom(byte[] bArr) {
        return (Common$FileUploadValidation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Common$FileUploadValidation parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$FileUploadValidation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Common$FileUploadValidation parseFrom(InputStream inputStream) {
        return (Common$FileUploadValidation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Common$FileUploadValidation parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$FileUploadValidation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Common$FileUploadValidation parseFrom(CodedInputStream codedInputStream) {
        return (Common$FileUploadValidation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Common$FileUploadValidation parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$FileUploadValidation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
