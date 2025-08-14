package com.plaid.internal.core.protos.link.workflow.nodes.panes;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.plaid.internal.a2;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalAction;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$RenderedAssetAppearance;
import com.plaid.internal.x1;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Common$ButtonContent extends GeneratedMessageLite<Common$ButtonContent, a> implements MessageLiteOrBuilder {
    public static final int ACTION_OVERRIDE_FIELD_NUMBER = 6;
    public static final int CLIENT_CUSTOMIZATIONS_FIELD_NUMBER = 10;
    /* access modifiers changed from: private */
    public static final Common$ButtonContent DEFAULT_INSTANCE;
    public static final int ICON_FIELD_NUMBER = 5;
    private static volatile Parser<Common$ButtonContent> PARSER = null;
    public static final int SECONDARY_TEXT_FIELD_NUMBER = 4;
    public static final int SUBTITLE_FIELD_NUMBER = 2;
    public static final int TITLE_ALIGNMENT_IS_LEADING_FIELD_NUMBER = 3;
    public static final int TITLE_FIELD_NUMBER = 1;
    public static final int TRAILING_ICON_FIELD_NUMBER = 9;
    public static final int WEIGHT_FIELD_NUMBER = 8;
    private Common$LocalAction actionOverride_;
    private ClientCustomizations clientCustomizations_;
    private Common$RenderedAssetAppearance icon_;
    private Common$LocalizedString secondaryText_;
    private Common$LocalizedString subtitle_;
    private boolean titleAlignmentIsLeading_;
    private Common$LocalizedString title_;
    private Common$RenderedAssetAppearance trailingIcon_;
    private int weight_;

    public static final class ClientCustomizations extends GeneratedMessageLite<ClientCustomizations, a> implements MessageLiteOrBuilder {
        public static final int BORDER_RADIUS_FIELD_NUMBER = 2;
        public static final int COLOR_FIELD_NUMBER = 1;
        /* access modifiers changed from: private */
        public static final ClientCustomizations DEFAULT_INSTANCE;
        private static volatile Parser<ClientCustomizations> PARSER;
        private BorderRadius borderRadius_;
        private String color_ = "";

        public static final class BorderRadius extends GeneratedMessageLite<BorderRadius, a> implements MessageLiteOrBuilder {
            /* access modifiers changed from: private */
            public static final BorderRadius DEFAULT_INSTANCE;
            private static volatile Parser<BorderRadius> PARSER = null;
            public static final int SIZE_FIELD_NUMBER = 1;
            private int size_;

            public static final class a extends GeneratedMessageLite.Builder<BorderRadius, a> implements MessageLiteOrBuilder {
                public a() {
                    super(BorderRadius.DEFAULT_INSTANCE);
                }
            }

            static {
                BorderRadius borderRadius = new BorderRadius();
                DEFAULT_INSTANCE = borderRadius;
                GeneratedMessageLite.registerDefaultInstance(BorderRadius.class, borderRadius);
            }

            private BorderRadius() {
            }

            /* access modifiers changed from: private */
            public void clearSize() {
                this.size_ = 0;
            }

            public static BorderRadius getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static a newBuilder() {
                return (a) DEFAULT_INSTANCE.createBuilder();
            }

            public static BorderRadius parseDelimitedFrom(InputStream inputStream) {
                return (BorderRadius) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static BorderRadius parseFrom(ByteBuffer byteBuffer) {
                return (BorderRadius) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<BorderRadius> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* access modifiers changed from: private */
            public void setSize(int i10) {
                this.size_ = i10;
            }

            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (x1.f23595a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new BorderRadius();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"size_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<BorderRadius> parser = PARSER;
                        if (parser == null) {
                            synchronized (BorderRadius.class) {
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

            public int getSize() {
                return this.size_;
            }

            public static a newBuilder(BorderRadius borderRadius) {
                return (a) DEFAULT_INSTANCE.createBuilder(borderRadius);
            }

            public static BorderRadius parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (BorderRadius) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static BorderRadius parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
                return (BorderRadius) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static BorderRadius parseFrom(ByteString byteString) {
                return (BorderRadius) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static BorderRadius parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
                return (BorderRadius) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static BorderRadius parseFrom(byte[] bArr) {
                return (BorderRadius) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static BorderRadius parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
                return (BorderRadius) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static BorderRadius parseFrom(InputStream inputStream) {
                return (BorderRadius) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static BorderRadius parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (BorderRadius) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static BorderRadius parseFrom(CodedInputStream codedInputStream) {
                return (BorderRadius) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static BorderRadius parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (BorderRadius) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class a extends GeneratedMessageLite.Builder<ClientCustomizations, a> implements MessageLiteOrBuilder {
            public a() {
                super(ClientCustomizations.DEFAULT_INSTANCE);
            }
        }

        static {
            ClientCustomizations clientCustomizations = new ClientCustomizations();
            DEFAULT_INSTANCE = clientCustomizations;
            GeneratedMessageLite.registerDefaultInstance(ClientCustomizations.class, clientCustomizations);
        }

        private ClientCustomizations() {
        }

        /* access modifiers changed from: private */
        public void clearBorderRadius() {
            this.borderRadius_ = null;
        }

        /* access modifiers changed from: private */
        public void clearColor() {
            this.color_ = getDefaultInstance().getColor();
        }

        public static ClientCustomizations getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* access modifiers changed from: private */
        public void mergeBorderRadius(BorderRadius borderRadius) {
            borderRadius.getClass();
            BorderRadius borderRadius2 = this.borderRadius_;
            if (borderRadius2 == null || borderRadius2 == BorderRadius.getDefaultInstance()) {
                this.borderRadius_ = borderRadius;
            } else {
                this.borderRadius_ = (BorderRadius) ((BorderRadius.a) BorderRadius.newBuilder(this.borderRadius_).mergeFrom(borderRadius)).buildPartial();
            }
        }

        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        public static ClientCustomizations parseDelimitedFrom(InputStream inputStream) {
            return (ClientCustomizations) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ClientCustomizations parseFrom(ByteBuffer byteBuffer) {
            return (ClientCustomizations) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<ClientCustomizations> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* access modifiers changed from: private */
        public void setBorderRadius(BorderRadius borderRadius) {
            borderRadius.getClass();
            this.borderRadius_ = borderRadius;
        }

        /* access modifiers changed from: private */
        public void setColor(String str) {
            str.getClass();
            this.color_ = str;
        }

        /* access modifiers changed from: private */
        public void setColorBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.color_ = byteString.toStringUtf8();
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (x1.f23595a[methodToInvoke.ordinal()]) {
                case 1:
                    return new ClientCustomizations();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\t", new Object[]{"color_", "borderRadius_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ClientCustomizations> parser = PARSER;
                    if (parser == null) {
                        synchronized (ClientCustomizations.class) {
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

        public BorderRadius getBorderRadius() {
            BorderRadius borderRadius = this.borderRadius_;
            return borderRadius == null ? BorderRadius.getDefaultInstance() : borderRadius;
        }

        public String getColor() {
            return this.color_;
        }

        public ByteString getColorBytes() {
            return ByteString.copyFromUtf8(this.color_);
        }

        public boolean hasBorderRadius() {
            return this.borderRadius_ != null;
        }

        public static a newBuilder(ClientCustomizations clientCustomizations) {
            return (a) DEFAULT_INSTANCE.createBuilder(clientCustomizations);
        }

        public static ClientCustomizations parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (ClientCustomizations) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ClientCustomizations parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (ClientCustomizations) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ClientCustomizations parseFrom(ByteString byteString) {
            return (ClientCustomizations) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ClientCustomizations parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (ClientCustomizations) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ClientCustomizations parseFrom(byte[] bArr) {
            return (ClientCustomizations) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ClientCustomizations parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (ClientCustomizations) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ClientCustomizations parseFrom(InputStream inputStream) {
            return (ClientCustomizations) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ClientCustomizations parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (ClientCustomizations) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ClientCustomizations parseFrom(CodedInputStream codedInputStream) {
            return (ClientCustomizations) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ClientCustomizations parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (ClientCustomizations) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class a extends GeneratedMessageLite.Builder<Common$ButtonContent, a> implements MessageLiteOrBuilder {
        public a() {
            super(Common$ButtonContent.DEFAULT_INSTANCE);
        }

        public a a(Common$LocalizedString common$LocalizedString) {
            copyOnWrite();
            ((Common$ButtonContent) this.instance).setTitle(common$LocalizedString);
            return this;
        }
    }

    static {
        Common$ButtonContent common$ButtonContent = new Common$ButtonContent();
        DEFAULT_INSTANCE = common$ButtonContent;
        GeneratedMessageLite.registerDefaultInstance(Common$ButtonContent.class, common$ButtonContent);
    }

    private Common$ButtonContent() {
    }

    /* access modifiers changed from: private */
    public void clearActionOverride() {
        this.actionOverride_ = null;
    }

    /* access modifiers changed from: private */
    public void clearClientCustomizations() {
        this.clientCustomizations_ = null;
    }

    /* access modifiers changed from: private */
    public void clearIcon() {
        this.icon_ = null;
    }

    /* access modifiers changed from: private */
    public void clearSecondaryText() {
        this.secondaryText_ = null;
    }

    /* access modifiers changed from: private */
    public void clearSubtitle() {
        this.subtitle_ = null;
    }

    /* access modifiers changed from: private */
    public void clearTitle() {
        this.title_ = null;
    }

    /* access modifiers changed from: private */
    public void clearTitleAlignmentIsLeading() {
        this.titleAlignmentIsLeading_ = false;
    }

    /* access modifiers changed from: private */
    public void clearTrailingIcon() {
        this.trailingIcon_ = null;
    }

    /* access modifiers changed from: private */
    public void clearWeight() {
        this.weight_ = 0;
    }

    public static Common$ButtonContent getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void mergeActionOverride(Common$LocalAction common$LocalAction) {
        common$LocalAction.getClass();
        Common$LocalAction common$LocalAction2 = this.actionOverride_;
        if (common$LocalAction2 == null || common$LocalAction2 == Common$LocalAction.getDefaultInstance()) {
            this.actionOverride_ = common$LocalAction;
        } else {
            this.actionOverride_ = (Common$LocalAction) ((Common$LocalAction.b) Common$LocalAction.newBuilder(this.actionOverride_).mergeFrom(common$LocalAction)).buildPartial();
        }
    }

    /* access modifiers changed from: private */
    public void mergeClientCustomizations(ClientCustomizations clientCustomizations) {
        clientCustomizations.getClass();
        ClientCustomizations clientCustomizations2 = this.clientCustomizations_;
        if (clientCustomizations2 == null || clientCustomizations2 == ClientCustomizations.getDefaultInstance()) {
            this.clientCustomizations_ = clientCustomizations;
        } else {
            this.clientCustomizations_ = (ClientCustomizations) ((ClientCustomizations.a) ClientCustomizations.newBuilder(this.clientCustomizations_).mergeFrom(clientCustomizations)).buildPartial();
        }
    }

    /* access modifiers changed from: private */
    public void mergeIcon(Common$RenderedAssetAppearance common$RenderedAssetAppearance) {
        common$RenderedAssetAppearance.getClass();
        Common$RenderedAssetAppearance common$RenderedAssetAppearance2 = this.icon_;
        if (common$RenderedAssetAppearance2 == null || common$RenderedAssetAppearance2 == Common$RenderedAssetAppearance.getDefaultInstance()) {
            this.icon_ = common$RenderedAssetAppearance;
        } else {
            this.icon_ = (Common$RenderedAssetAppearance) ((Common$RenderedAssetAppearance.a) Common$RenderedAssetAppearance.newBuilder(this.icon_).mergeFrom(common$RenderedAssetAppearance)).buildPartial();
        }
    }

    /* access modifiers changed from: private */
    public void mergeSecondaryText(Common$LocalizedString common$LocalizedString) {
        common$LocalizedString.getClass();
        Common$LocalizedString common$LocalizedString2 = this.secondaryText_;
        if (common$LocalizedString2 == null || common$LocalizedString2 == Common$LocalizedString.getDefaultInstance()) {
            this.secondaryText_ = common$LocalizedString;
        } else {
            this.secondaryText_ = (Common$LocalizedString) ((Common$LocalizedString.a) Common$LocalizedString.newBuilder(this.secondaryText_).mergeFrom(common$LocalizedString)).buildPartial();
        }
    }

    /* access modifiers changed from: private */
    public void mergeSubtitle(Common$LocalizedString common$LocalizedString) {
        common$LocalizedString.getClass();
        Common$LocalizedString common$LocalizedString2 = this.subtitle_;
        if (common$LocalizedString2 == null || common$LocalizedString2 == Common$LocalizedString.getDefaultInstance()) {
            this.subtitle_ = common$LocalizedString;
        } else {
            this.subtitle_ = (Common$LocalizedString) ((Common$LocalizedString.a) Common$LocalizedString.newBuilder(this.subtitle_).mergeFrom(common$LocalizedString)).buildPartial();
        }
    }

    /* access modifiers changed from: private */
    public void mergeTitle(Common$LocalizedString common$LocalizedString) {
        common$LocalizedString.getClass();
        Common$LocalizedString common$LocalizedString2 = this.title_;
        if (common$LocalizedString2 == null || common$LocalizedString2 == Common$LocalizedString.getDefaultInstance()) {
            this.title_ = common$LocalizedString;
        } else {
            this.title_ = (Common$LocalizedString) ((Common$LocalizedString.a) Common$LocalizedString.newBuilder(this.title_).mergeFrom(common$LocalizedString)).buildPartial();
        }
    }

    /* access modifiers changed from: private */
    public void mergeTrailingIcon(Common$RenderedAssetAppearance common$RenderedAssetAppearance) {
        common$RenderedAssetAppearance.getClass();
        Common$RenderedAssetAppearance common$RenderedAssetAppearance2 = this.trailingIcon_;
        if (common$RenderedAssetAppearance2 == null || common$RenderedAssetAppearance2 == Common$RenderedAssetAppearance.getDefaultInstance()) {
            this.trailingIcon_ = common$RenderedAssetAppearance;
        } else {
            this.trailingIcon_ = (Common$RenderedAssetAppearance) ((Common$RenderedAssetAppearance.a) Common$RenderedAssetAppearance.newBuilder(this.trailingIcon_).mergeFrom(common$RenderedAssetAppearance)).buildPartial();
        }
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static Common$ButtonContent parseDelimitedFrom(InputStream inputStream) {
        return (Common$ButtonContent) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Common$ButtonContent parseFrom(ByteBuffer byteBuffer) {
        return (Common$ButtonContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<Common$ButtonContent> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setActionOverride(Common$LocalAction common$LocalAction) {
        common$LocalAction.getClass();
        this.actionOverride_ = common$LocalAction;
    }

    /* access modifiers changed from: private */
    public void setClientCustomizations(ClientCustomizations clientCustomizations) {
        clientCustomizations.getClass();
        this.clientCustomizations_ = clientCustomizations;
    }

    /* access modifiers changed from: private */
    public void setIcon(Common$RenderedAssetAppearance common$RenderedAssetAppearance) {
        common$RenderedAssetAppearance.getClass();
        this.icon_ = common$RenderedAssetAppearance;
    }

    /* access modifiers changed from: private */
    public void setSecondaryText(Common$LocalizedString common$LocalizedString) {
        common$LocalizedString.getClass();
        this.secondaryText_ = common$LocalizedString;
    }

    /* access modifiers changed from: private */
    public void setSubtitle(Common$LocalizedString common$LocalizedString) {
        common$LocalizedString.getClass();
        this.subtitle_ = common$LocalizedString;
    }

    /* access modifiers changed from: private */
    public void setTitle(Common$LocalizedString common$LocalizedString) {
        common$LocalizedString.getClass();
        this.title_ = common$LocalizedString;
    }

    /* access modifiers changed from: private */
    public void setTitleAlignmentIsLeading(boolean z10) {
        this.titleAlignmentIsLeading_ = z10;
    }

    /* access modifiers changed from: private */
    public void setTrailingIcon(Common$RenderedAssetAppearance common$RenderedAssetAppearance) {
        common$RenderedAssetAppearance.getClass();
        this.trailingIcon_ = common$RenderedAssetAppearance;
    }

    /* access modifiers changed from: private */
    public void setWeight(a2 a2Var) {
        this.weight_ = a2Var.getNumber();
    }

    /* access modifiers changed from: private */
    public void setWeightValue(int i10) {
        this.weight_ = i10;
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (x1.f23595a[methodToInvoke.ordinal()]) {
            case 1:
                return new Common$ButtonContent();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\t\u0000\u0000\u0001\n\t\u0000\u0000\u0000\u0001\t\u0002\t\u0003\u0007\u0004\t\u0005\t\u0006\t\b\f\t\t\n\t", new Object[]{"title_", "subtitle_", "titleAlignmentIsLeading_", "secondaryText_", "icon_", "actionOverride_", "weight_", "trailingIcon_", "clientCustomizations_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Common$ButtonContent> parser = PARSER;
                if (parser == null) {
                    synchronized (Common$ButtonContent.class) {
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

    public Common$LocalAction getActionOverride() {
        Common$LocalAction common$LocalAction = this.actionOverride_;
        return common$LocalAction == null ? Common$LocalAction.getDefaultInstance() : common$LocalAction;
    }

    public ClientCustomizations getClientCustomizations() {
        ClientCustomizations clientCustomizations = this.clientCustomizations_;
        return clientCustomizations == null ? ClientCustomizations.getDefaultInstance() : clientCustomizations;
    }

    public Common$RenderedAssetAppearance getIcon() {
        Common$RenderedAssetAppearance common$RenderedAssetAppearance = this.icon_;
        return common$RenderedAssetAppearance == null ? Common$RenderedAssetAppearance.getDefaultInstance() : common$RenderedAssetAppearance;
    }

    public Common$LocalizedString getSecondaryText() {
        Common$LocalizedString common$LocalizedString = this.secondaryText_;
        return common$LocalizedString == null ? Common$LocalizedString.getDefaultInstance() : common$LocalizedString;
    }

    public Common$LocalizedString getSubtitle() {
        Common$LocalizedString common$LocalizedString = this.subtitle_;
        return common$LocalizedString == null ? Common$LocalizedString.getDefaultInstance() : common$LocalizedString;
    }

    public Common$LocalizedString getTitle() {
        Common$LocalizedString common$LocalizedString = this.title_;
        return common$LocalizedString == null ? Common$LocalizedString.getDefaultInstance() : common$LocalizedString;
    }

    public boolean getTitleAlignmentIsLeading() {
        return this.titleAlignmentIsLeading_;
    }

    public Common$RenderedAssetAppearance getTrailingIcon() {
        Common$RenderedAssetAppearance common$RenderedAssetAppearance = this.trailingIcon_;
        return common$RenderedAssetAppearance == null ? Common$RenderedAssetAppearance.getDefaultInstance() : common$RenderedAssetAppearance;
    }

    public a2 getWeight() {
        a2 forNumber = a2.forNumber(this.weight_);
        if (forNumber == null) {
            return a2.UNRECOGNIZED;
        }
        return forNumber;
    }

    public int getWeightValue() {
        return this.weight_;
    }

    public boolean hasActionOverride() {
        return this.actionOverride_ != null;
    }

    public boolean hasClientCustomizations() {
        return this.clientCustomizations_ != null;
    }

    public boolean hasIcon() {
        return this.icon_ != null;
    }

    public boolean hasSecondaryText() {
        return this.secondaryText_ != null;
    }

    public boolean hasSubtitle() {
        return this.subtitle_ != null;
    }

    public boolean hasTitle() {
        return this.title_ != null;
    }

    public boolean hasTrailingIcon() {
        return this.trailingIcon_ != null;
    }

    public static a newBuilder(Common$ButtonContent common$ButtonContent) {
        return (a) DEFAULT_INSTANCE.createBuilder(common$ButtonContent);
    }

    public static Common$ButtonContent parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$ButtonContent) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Common$ButtonContent parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$ButtonContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Common$ButtonContent parseFrom(ByteString byteString) {
        return (Common$ButtonContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Common$ButtonContent parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$ButtonContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Common$ButtonContent parseFrom(byte[] bArr) {
        return (Common$ButtonContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Common$ButtonContent parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$ButtonContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Common$ButtonContent parseFrom(InputStream inputStream) {
        return (Common$ButtonContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Common$ButtonContent parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$ButtonContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Common$ButtonContent parseFrom(CodedInputStream codedInputStream) {
        return (Common$ButtonContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Common$ButtonContent parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$ButtonContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
