package com.plaid.internal.core.protos.link.workflow.nodes.panes;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$OutOfProcessIOSPopupOptions;
import com.plaid.internal.x1;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Common$SDKInternalEvent extends GeneratedMessageLite<Common$SDKInternalEvent, a> implements MessageLiteOrBuilder {
    /* access modifiers changed from: private */
    public static final Common$SDKInternalEvent DEFAULT_INSTANCE;
    public static final int OUT_OF_PROCESS_IOS_POPUP_FIELD_NUMBER = 1;
    private static volatile Parser<Common$SDKInternalEvent> PARSER;
    private int eventTypeCase_ = 0;
    private Object eventType_;

    public static final class a extends GeneratedMessageLite.Builder<Common$SDKInternalEvent, a> implements MessageLiteOrBuilder {
        public a() {
            super(Common$SDKInternalEvent.DEFAULT_INSTANCE);
        }
    }

    public enum b {
        OUT_OF_PROCESS_IOS_POPUP(1),
        EVENTTYPE_NOT_SET(0);
        

        /* renamed from: a  reason: collision with root package name */
        public final int f21819a;

        /* access modifiers changed from: public */
        b(int i10) {
            this.f21819a = i10;
        }

        public static b forNumber(int i10) {
            if (i10 == 0) {
                return EVENTTYPE_NOT_SET;
            }
            if (i10 != 1) {
                return null;
            }
            return OUT_OF_PROCESS_IOS_POPUP;
        }

        public int getNumber() {
            return this.f21819a;
        }

        @Deprecated
        public static b valueOf(int i10) {
            return forNumber(i10);
        }
    }

    static {
        Common$SDKInternalEvent common$SDKInternalEvent = new Common$SDKInternalEvent();
        DEFAULT_INSTANCE = common$SDKInternalEvent;
        GeneratedMessageLite.registerDefaultInstance(Common$SDKInternalEvent.class, common$SDKInternalEvent);
    }

    private Common$SDKInternalEvent() {
    }

    /* access modifiers changed from: private */
    public void clearEventType() {
        this.eventTypeCase_ = 0;
        this.eventType_ = null;
    }

    /* access modifiers changed from: private */
    public void clearOutOfProcessIosPopup() {
        if (this.eventTypeCase_ == 1) {
            this.eventTypeCase_ = 0;
            this.eventType_ = null;
        }
    }

    public static Common$SDKInternalEvent getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void mergeOutOfProcessIosPopup(Common$OutOfProcessIOSPopupOptions.OutOfProcessIOSPopup outOfProcessIOSPopup) {
        outOfProcessIOSPopup.getClass();
        if (this.eventTypeCase_ != 1 || this.eventType_ == Common$OutOfProcessIOSPopupOptions.OutOfProcessIOSPopup.getDefaultInstance()) {
            this.eventType_ = outOfProcessIOSPopup;
        } else {
            this.eventType_ = ((Common$OutOfProcessIOSPopupOptions.OutOfProcessIOSPopup.a) Common$OutOfProcessIOSPopupOptions.OutOfProcessIOSPopup.newBuilder((Common$OutOfProcessIOSPopupOptions.OutOfProcessIOSPopup) this.eventType_).mergeFrom(outOfProcessIOSPopup)).buildPartial();
        }
        this.eventTypeCase_ = 1;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static Common$SDKInternalEvent parseDelimitedFrom(InputStream inputStream) {
        return (Common$SDKInternalEvent) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Common$SDKInternalEvent parseFrom(ByteBuffer byteBuffer) {
        return (Common$SDKInternalEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<Common$SDKInternalEvent> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setOutOfProcessIosPopup(Common$OutOfProcessIOSPopupOptions.OutOfProcessIOSPopup outOfProcessIOSPopup) {
        outOfProcessIOSPopup.getClass();
        this.eventType_ = outOfProcessIOSPopup;
        this.eventTypeCase_ = 1;
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (x1.f23595a[methodToInvoke.ordinal()]) {
            case 1:
                return new Common$SDKInternalEvent();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001<\u0000", new Object[]{"eventType_", "eventTypeCase_", Common$OutOfProcessIOSPopupOptions.OutOfProcessIOSPopup.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Common$SDKInternalEvent> parser = PARSER;
                if (parser == null) {
                    synchronized (Common$SDKInternalEvent.class) {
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

    public b getEventTypeCase() {
        return b.forNumber(this.eventTypeCase_);
    }

    public Common$OutOfProcessIOSPopupOptions.OutOfProcessIOSPopup getOutOfProcessIosPopup() {
        if (this.eventTypeCase_ == 1) {
            return (Common$OutOfProcessIOSPopupOptions.OutOfProcessIOSPopup) this.eventType_;
        }
        return Common$OutOfProcessIOSPopupOptions.OutOfProcessIOSPopup.getDefaultInstance();
    }

    public boolean hasOutOfProcessIosPopup() {
        return this.eventTypeCase_ == 1;
    }

    public static a newBuilder(Common$SDKInternalEvent common$SDKInternalEvent) {
        return (a) DEFAULT_INSTANCE.createBuilder(common$SDKInternalEvent);
    }

    public static Common$SDKInternalEvent parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$SDKInternalEvent) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Common$SDKInternalEvent parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$SDKInternalEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Common$SDKInternalEvent parseFrom(ByteString byteString) {
        return (Common$SDKInternalEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Common$SDKInternalEvent parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$SDKInternalEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Common$SDKInternalEvent parseFrom(byte[] bArr) {
        return (Common$SDKInternalEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Common$SDKInternalEvent parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$SDKInternalEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Common$SDKInternalEvent parseFrom(InputStream inputStream) {
        return (Common$SDKInternalEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Common$SDKInternalEvent parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$SDKInternalEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Common$SDKInternalEvent parseFrom(CodedInputStream codedInputStream) {
        return (Common$SDKInternalEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Common$SDKInternalEvent parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$SDKInternalEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
