package com.plaid.internal.core.protos.link.workflow.nodes.panes;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$FlexibleComponent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalAction;
import com.plaid.internal.x1;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Common$Touchable extends GeneratedMessageLite<Common$Touchable, a> implements MessageLiteOrBuilder {
    public static final int ACTION_OVERRIDE_FIELD_NUMBER = 2;
    public static final int COMPONENT_FIELD_NUMBER = 1;
    /* access modifiers changed from: private */
    public static final Common$Touchable DEFAULT_INSTANCE;
    private static volatile Parser<Common$Touchable> PARSER;
    private Common$LocalAction actionOverride_;
    private Common$FlexibleComponent component_;

    public static final class a extends GeneratedMessageLite.Builder<Common$Touchable, a> implements MessageLiteOrBuilder {
        public a() {
            super(Common$Touchable.DEFAULT_INSTANCE);
        }
    }

    static {
        Common$Touchable common$Touchable = new Common$Touchable();
        DEFAULT_INSTANCE = common$Touchable;
        GeneratedMessageLite.registerDefaultInstance(Common$Touchable.class, common$Touchable);
    }

    private Common$Touchable() {
    }

    /* access modifiers changed from: private */
    public void clearActionOverride() {
        this.actionOverride_ = null;
    }

    /* access modifiers changed from: private */
    public void clearComponent() {
        this.component_ = null;
    }

    public static Common$Touchable getDefaultInstance() {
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
    public void mergeComponent(Common$FlexibleComponent common$FlexibleComponent) {
        common$FlexibleComponent.getClass();
        Common$FlexibleComponent common$FlexibleComponent2 = this.component_;
        if (common$FlexibleComponent2 == null || common$FlexibleComponent2 == Common$FlexibleComponent.getDefaultInstance()) {
            this.component_ = common$FlexibleComponent;
        } else {
            this.component_ = (Common$FlexibleComponent) ((Common$FlexibleComponent.a) Common$FlexibleComponent.newBuilder(this.component_).mergeFrom(common$FlexibleComponent)).buildPartial();
        }
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static Common$Touchable parseDelimitedFrom(InputStream inputStream) {
        return (Common$Touchable) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Common$Touchable parseFrom(ByteBuffer byteBuffer) {
        return (Common$Touchable) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<Common$Touchable> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setActionOverride(Common$LocalAction common$LocalAction) {
        common$LocalAction.getClass();
        this.actionOverride_ = common$LocalAction;
    }

    /* access modifiers changed from: private */
    public void setComponent(Common$FlexibleComponent common$FlexibleComponent) {
        common$FlexibleComponent.getClass();
        this.component_ = common$FlexibleComponent;
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (x1.f23595a[methodToInvoke.ordinal()]) {
            case 1:
                return new Common$Touchable();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\t", new Object[]{"component_", "actionOverride_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Common$Touchable> parser = PARSER;
                if (parser == null) {
                    synchronized (Common$Touchable.class) {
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

    public Common$FlexibleComponent getComponent() {
        Common$FlexibleComponent common$FlexibleComponent = this.component_;
        return common$FlexibleComponent == null ? Common$FlexibleComponent.getDefaultInstance() : common$FlexibleComponent;
    }

    public boolean hasActionOverride() {
        return this.actionOverride_ != null;
    }

    public boolean hasComponent() {
        return this.component_ != null;
    }

    public static a newBuilder(Common$Touchable common$Touchable) {
        return (a) DEFAULT_INSTANCE.createBuilder(common$Touchable);
    }

    public static Common$Touchable parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$Touchable) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Common$Touchable parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$Touchable) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Common$Touchable parseFrom(ByteString byteString) {
        return (Common$Touchable) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Common$Touchable parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$Touchable) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Common$Touchable parseFrom(byte[] bArr) {
        return (Common$Touchable) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Common$Touchable parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$Touchable) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Common$Touchable parseFrom(InputStream inputStream) {
        return (Common$Touchable) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Common$Touchable parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$Touchable) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Common$Touchable parseFrom(CodedInputStream codedInputStream) {
        return (Common$Touchable) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Common$Touchable parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$Touchable) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
