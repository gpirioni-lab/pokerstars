package com.plaid.internal.core.protos.link.workflow.nodes.panes;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$AttributedLocalizedString;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$ButtonContent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$RenderedAssetAppearance;
import com.plaid.internal.x1;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class Common$Modal extends GeneratedMessageLite<Common$Modal, a> implements MessageLiteOrBuilder {
    public static final int ATTRIBUTED_CONTENT_FIELD_NUMBER = 6;
    public static final int BUTTON_FIELD_NUMBER = 3;
    public static final int CONTENT_FIELD_NUMBER = 2;
    /* access modifiers changed from: private */
    public static final Common$Modal DEFAULT_INSTANCE;
    public static final int FLEXIBLE_COMPONENTS_FIELD_NUMBER = 7;
    public static final int IMAGE_FIELD_NUMBER = 5;
    private static volatile Parser<Common$Modal> PARSER = null;
    public static final int SECONDARY_BUTTON_FIELD_NUMBER = 4;
    public static final int TITLE_FIELD_NUMBER = 1;
    private Common$AttributedLocalizedString attributedContent_;
    private Common$ButtonContent button_;
    private Common$LocalizedString content_;
    private Internal.ProtobufList<Common$FlexibleComponent> flexibleComponents_ = GeneratedMessageLite.emptyProtobufList();
    private Common$RenderedAssetAppearance image_;
    private Common$ButtonContent secondaryButton_;
    private Common$LocalizedString title_;

    public static final class a extends GeneratedMessageLite.Builder<Common$Modal, a> implements MessageLiteOrBuilder {
        public a() {
            super(Common$Modal.DEFAULT_INSTANCE);
        }
    }

    static {
        Common$Modal common$Modal = new Common$Modal();
        DEFAULT_INSTANCE = common$Modal;
        GeneratedMessageLite.registerDefaultInstance(Common$Modal.class, common$Modal);
    }

    private Common$Modal() {
    }

    /* access modifiers changed from: private */
    public void addAllFlexibleComponents(Iterable<? extends Common$FlexibleComponent> iterable) {
        ensureFlexibleComponentsIsMutable();
        AbstractMessageLite.addAll(iterable, this.flexibleComponents_);
    }

    /* access modifiers changed from: private */
    public void addFlexibleComponents(Common$FlexibleComponent common$FlexibleComponent) {
        common$FlexibleComponent.getClass();
        ensureFlexibleComponentsIsMutable();
        this.flexibleComponents_.add(common$FlexibleComponent);
    }

    /* access modifiers changed from: private */
    public void clearAttributedContent() {
        this.attributedContent_ = null;
    }

    /* access modifiers changed from: private */
    public void clearButton() {
        this.button_ = null;
    }

    /* access modifiers changed from: private */
    public void clearContent() {
        this.content_ = null;
    }

    /* access modifiers changed from: private */
    public void clearFlexibleComponents() {
        this.flexibleComponents_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* access modifiers changed from: private */
    public void clearImage() {
        this.image_ = null;
    }

    /* access modifiers changed from: private */
    public void clearSecondaryButton() {
        this.secondaryButton_ = null;
    }

    /* access modifiers changed from: private */
    public void clearTitle() {
        this.title_ = null;
    }

    private void ensureFlexibleComponentsIsMutable() {
        Internal.ProtobufList<Common$FlexibleComponent> protobufList = this.flexibleComponents_;
        if (!protobufList.isModifiable()) {
            this.flexibleComponents_ = GeneratedMessageLite.mutableCopy(protobufList);
        }
    }

    public static Common$Modal getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void mergeAttributedContent(Common$AttributedLocalizedString common$AttributedLocalizedString) {
        common$AttributedLocalizedString.getClass();
        Common$AttributedLocalizedString common$AttributedLocalizedString2 = this.attributedContent_;
        if (common$AttributedLocalizedString2 == null || common$AttributedLocalizedString2 == Common$AttributedLocalizedString.getDefaultInstance()) {
            this.attributedContent_ = common$AttributedLocalizedString;
        } else {
            this.attributedContent_ = (Common$AttributedLocalizedString) ((Common$AttributedLocalizedString.b) Common$AttributedLocalizedString.newBuilder(this.attributedContent_).mergeFrom(common$AttributedLocalizedString)).buildPartial();
        }
    }

    /* access modifiers changed from: private */
    public void mergeButton(Common$ButtonContent common$ButtonContent) {
        common$ButtonContent.getClass();
        Common$ButtonContent common$ButtonContent2 = this.button_;
        if (common$ButtonContent2 == null || common$ButtonContent2 == Common$ButtonContent.getDefaultInstance()) {
            this.button_ = common$ButtonContent;
        } else {
            this.button_ = (Common$ButtonContent) ((Common$ButtonContent.a) Common$ButtonContent.newBuilder(this.button_).mergeFrom(common$ButtonContent)).buildPartial();
        }
    }

    /* access modifiers changed from: private */
    public void mergeContent(Common$LocalizedString common$LocalizedString) {
        common$LocalizedString.getClass();
        Common$LocalizedString common$LocalizedString2 = this.content_;
        if (common$LocalizedString2 == null || common$LocalizedString2 == Common$LocalizedString.getDefaultInstance()) {
            this.content_ = common$LocalizedString;
        } else {
            this.content_ = (Common$LocalizedString) ((Common$LocalizedString.a) Common$LocalizedString.newBuilder(this.content_).mergeFrom(common$LocalizedString)).buildPartial();
        }
    }

    /* access modifiers changed from: private */
    public void mergeImage(Common$RenderedAssetAppearance common$RenderedAssetAppearance) {
        common$RenderedAssetAppearance.getClass();
        Common$RenderedAssetAppearance common$RenderedAssetAppearance2 = this.image_;
        if (common$RenderedAssetAppearance2 == null || common$RenderedAssetAppearance2 == Common$RenderedAssetAppearance.getDefaultInstance()) {
            this.image_ = common$RenderedAssetAppearance;
        } else {
            this.image_ = (Common$RenderedAssetAppearance) ((Common$RenderedAssetAppearance.a) Common$RenderedAssetAppearance.newBuilder(this.image_).mergeFrom(common$RenderedAssetAppearance)).buildPartial();
        }
    }

    /* access modifiers changed from: private */
    public void mergeSecondaryButton(Common$ButtonContent common$ButtonContent) {
        common$ButtonContent.getClass();
        Common$ButtonContent common$ButtonContent2 = this.secondaryButton_;
        if (common$ButtonContent2 == null || common$ButtonContent2 == Common$ButtonContent.getDefaultInstance()) {
            this.secondaryButton_ = common$ButtonContent;
        } else {
            this.secondaryButton_ = (Common$ButtonContent) ((Common$ButtonContent.a) Common$ButtonContent.newBuilder(this.secondaryButton_).mergeFrom(common$ButtonContent)).buildPartial();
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

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static Common$Modal parseDelimitedFrom(InputStream inputStream) {
        return (Common$Modal) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Common$Modal parseFrom(ByteBuffer byteBuffer) {
        return (Common$Modal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<Common$Modal> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void removeFlexibleComponents(int i10) {
        ensureFlexibleComponentsIsMutable();
        this.flexibleComponents_.remove(i10);
    }

    /* access modifiers changed from: private */
    public void setAttributedContent(Common$AttributedLocalizedString common$AttributedLocalizedString) {
        common$AttributedLocalizedString.getClass();
        this.attributedContent_ = common$AttributedLocalizedString;
    }

    /* access modifiers changed from: private */
    public void setButton(Common$ButtonContent common$ButtonContent) {
        common$ButtonContent.getClass();
        this.button_ = common$ButtonContent;
    }

    /* access modifiers changed from: private */
    public void setContent(Common$LocalizedString common$LocalizedString) {
        common$LocalizedString.getClass();
        this.content_ = common$LocalizedString;
    }

    /* access modifiers changed from: private */
    public void setFlexibleComponents(int i10, Common$FlexibleComponent common$FlexibleComponent) {
        common$FlexibleComponent.getClass();
        ensureFlexibleComponentsIsMutable();
        this.flexibleComponents_.set(i10, common$FlexibleComponent);
    }

    /* access modifiers changed from: private */
    public void setImage(Common$RenderedAssetAppearance common$RenderedAssetAppearance) {
        common$RenderedAssetAppearance.getClass();
        this.image_ = common$RenderedAssetAppearance;
    }

    /* access modifiers changed from: private */
    public void setSecondaryButton(Common$ButtonContent common$ButtonContent) {
        common$ButtonContent.getClass();
        this.secondaryButton_ = common$ButtonContent;
    }

    /* access modifiers changed from: private */
    public void setTitle(Common$LocalizedString common$LocalizedString) {
        common$LocalizedString.getClass();
        this.title_ = common$LocalizedString;
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (x1.f23595a[methodToInvoke.ordinal()]) {
            case 1:
                return new Common$Modal();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0001\u0000\u0001\t\u0002\t\u0003\t\u0004\t\u0005\t\u0006\t\u0007\u001b", new Object[]{"title_", "content_", "button_", "secondaryButton_", "image_", "attributedContent_", "flexibleComponents_", Common$FlexibleComponent.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Common$Modal> parser = PARSER;
                if (parser == null) {
                    synchronized (Common$Modal.class) {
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

    public Common$AttributedLocalizedString getAttributedContent() {
        Common$AttributedLocalizedString common$AttributedLocalizedString = this.attributedContent_;
        return common$AttributedLocalizedString == null ? Common$AttributedLocalizedString.getDefaultInstance() : common$AttributedLocalizedString;
    }

    public Common$ButtonContent getButton() {
        Common$ButtonContent common$ButtonContent = this.button_;
        return common$ButtonContent == null ? Common$ButtonContent.getDefaultInstance() : common$ButtonContent;
    }

    public Common$LocalizedString getContent() {
        Common$LocalizedString common$LocalizedString = this.content_;
        return common$LocalizedString == null ? Common$LocalizedString.getDefaultInstance() : common$LocalizedString;
    }

    public Common$FlexibleComponent getFlexibleComponents(int i10) {
        return this.flexibleComponents_.get(i10);
    }

    public int getFlexibleComponentsCount() {
        return this.flexibleComponents_.size();
    }

    public List<Common$FlexibleComponent> getFlexibleComponentsList() {
        return this.flexibleComponents_;
    }

    public a getFlexibleComponentsOrBuilder(int i10) {
        return this.flexibleComponents_.get(i10);
    }

    public List<? extends a> getFlexibleComponentsOrBuilderList() {
        return this.flexibleComponents_;
    }

    public Common$RenderedAssetAppearance getImage() {
        Common$RenderedAssetAppearance common$RenderedAssetAppearance = this.image_;
        return common$RenderedAssetAppearance == null ? Common$RenderedAssetAppearance.getDefaultInstance() : common$RenderedAssetAppearance;
    }

    public Common$ButtonContent getSecondaryButton() {
        Common$ButtonContent common$ButtonContent = this.secondaryButton_;
        return common$ButtonContent == null ? Common$ButtonContent.getDefaultInstance() : common$ButtonContent;
    }

    public Common$LocalizedString getTitle() {
        Common$LocalizedString common$LocalizedString = this.title_;
        return common$LocalizedString == null ? Common$LocalizedString.getDefaultInstance() : common$LocalizedString;
    }

    public boolean hasAttributedContent() {
        return this.attributedContent_ != null;
    }

    public boolean hasButton() {
        return this.button_ != null;
    }

    public boolean hasContent() {
        return this.content_ != null;
    }

    public boolean hasImage() {
        return this.image_ != null;
    }

    public boolean hasSecondaryButton() {
        return this.secondaryButton_ != null;
    }

    public boolean hasTitle() {
        return this.title_ != null;
    }

    public static a newBuilder(Common$Modal common$Modal) {
        return (a) DEFAULT_INSTANCE.createBuilder(common$Modal);
    }

    public static Common$Modal parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$Modal) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Common$Modal parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$Modal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Common$Modal parseFrom(ByteString byteString) {
        return (Common$Modal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* access modifiers changed from: private */
    public void addFlexibleComponents(int i10, Common$FlexibleComponent common$FlexibleComponent) {
        common$FlexibleComponent.getClass();
        ensureFlexibleComponentsIsMutable();
        this.flexibleComponents_.add(i10, common$FlexibleComponent);
    }

    public static Common$Modal parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$Modal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Common$Modal parseFrom(byte[] bArr) {
        return (Common$Modal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Common$Modal parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$Modal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Common$Modal parseFrom(InputStream inputStream) {
        return (Common$Modal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Common$Modal parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$Modal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Common$Modal parseFrom(CodedInputStream codedInputStream) {
        return (Common$Modal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Common$Modal parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$Modal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
