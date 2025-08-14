package com.plaid.internal.core.protos.link.workflow.nodes.panes;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.plaid.internal.sa;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class Pane$Transition extends GeneratedMessageLite<Pane$Transition, a> implements MessageLiteOrBuilder {
    public static final int DEFAULT_FIELD_NUMBER = 1;
    /* access modifiers changed from: private */
    public static final Pane$Transition DEFAULT_INSTANCE;
    public static final int NONE_FIELD_NUMBER = 4;
    private static volatile Parser<Pane$Transition> PARSER = null;
    public static final int RISING_TIDE_FIELD_NUMBER = 2;
    public static final int SPINNER_FIELD_NUMBER = 3;
    private int styleCase_ = 0;
    private Object style_;

    public static final class Default extends GeneratedMessageLite<Default, a> implements MessageLiteOrBuilder {
        /* access modifiers changed from: private */
        public static final Default DEFAULT_INSTANCE;
        private static volatile Parser<Default> PARSER;

        public static final class a extends GeneratedMessageLite.Builder<Default, a> implements MessageLiteOrBuilder {
            public a() {
                super(Default.DEFAULT_INSTANCE);
            }
        }

        static {
            Default defaultR = new Default();
            DEFAULT_INSTANCE = defaultR;
            GeneratedMessageLite.registerDefaultInstance(Default.class, defaultR);
        }

        private Default() {
        }

        public static Default getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        public static Default parseDelimitedFrom(InputStream inputStream) {
            return (Default) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Default parseFrom(ByteBuffer byteBuffer) {
            return (Default) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<Default> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (sa.f23268a[methodToInvoke.ordinal()]) {
                case 1:
                    return new Default();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0000", (Object[]) null);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Default> parser = PARSER;
                    if (parser == null) {
                        synchronized (Default.class) {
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

        public static a newBuilder(Default defaultR) {
            return (a) DEFAULT_INSTANCE.createBuilder(defaultR);
        }

        public static Default parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Default) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Default parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (Default) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static Default parseFrom(ByteString byteString) {
            return (Default) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static Default parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (Default) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static Default parseFrom(byte[] bArr) {
            return (Default) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Default parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (Default) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static Default parseFrom(InputStream inputStream) {
            return (Default) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Default parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Default) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Default parseFrom(CodedInputStream codedInputStream) {
            return (Default) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static Default parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Default) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class None extends GeneratedMessageLite<None, a> implements MessageLiteOrBuilder {
        /* access modifiers changed from: private */
        public static final None DEFAULT_INSTANCE;
        private static volatile Parser<None> PARSER;

        public static final class a extends GeneratedMessageLite.Builder<None, a> implements MessageLiteOrBuilder {
            public a() {
                super(None.DEFAULT_INSTANCE);
            }
        }

        static {
            None none = new None();
            DEFAULT_INSTANCE = none;
            GeneratedMessageLite.registerDefaultInstance(None.class, none);
        }

        private None() {
        }

        public static None getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        public static None parseDelimitedFrom(InputStream inputStream) {
            return (None) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static None parseFrom(ByteBuffer byteBuffer) {
            return (None) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<None> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (sa.f23268a[methodToInvoke.ordinal()]) {
                case 1:
                    return new None();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0000", (Object[]) null);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<None> parser = PARSER;
                    if (parser == null) {
                        synchronized (None.class) {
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

        public static a newBuilder(None none) {
            return (a) DEFAULT_INSTANCE.createBuilder(none);
        }

        public static None parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (None) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static None parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (None) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static None parseFrom(ByteString byteString) {
            return (None) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static None parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (None) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static None parseFrom(byte[] bArr) {
            return (None) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static None parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (None) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static None parseFrom(InputStream inputStream) {
            return (None) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static None parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (None) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static None parseFrom(CodedInputStream codedInputStream) {
            return (None) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static None parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (None) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class RisingTide extends GeneratedMessageLite<RisingTide, a> implements MessageLiteOrBuilder {
        /* access modifiers changed from: private */
        public static final RisingTide DEFAULT_INSTANCE;
        public static final int HIDE_FAIRY_BITS_FIELD_NUMBER = 2;
        public static final int HIDE_PANE_HEADER_FIELD_NUMBER = 3;
        public static final int MESSAGES_FIELD_NUMBER = 1;
        private static volatile Parser<RisingTide> PARSER;
        private boolean hideFairyBits_;
        private boolean hidePaneHeader_;
        private Internal.ProtobufList<Common$LocalizedString> messages_ = GeneratedMessageLite.emptyProtobufList();

        public static final class a extends GeneratedMessageLite.Builder<RisingTide, a> implements MessageLiteOrBuilder {
            public a() {
                super(RisingTide.DEFAULT_INSTANCE);
            }
        }

        static {
            RisingTide risingTide = new RisingTide();
            DEFAULT_INSTANCE = risingTide;
            GeneratedMessageLite.registerDefaultInstance(RisingTide.class, risingTide);
        }

        private RisingTide() {
        }

        /* access modifiers changed from: private */
        public void addAllMessages(Iterable<? extends Common$LocalizedString> iterable) {
            ensureMessagesIsMutable();
            AbstractMessageLite.addAll(iterable, this.messages_);
        }

        /* access modifiers changed from: private */
        public void addMessages(Common$LocalizedString common$LocalizedString) {
            common$LocalizedString.getClass();
            ensureMessagesIsMutable();
            this.messages_.add(common$LocalizedString);
        }

        /* access modifiers changed from: private */
        public void clearHideFairyBits() {
            this.hideFairyBits_ = false;
        }

        /* access modifiers changed from: private */
        public void clearHidePaneHeader() {
            this.hidePaneHeader_ = false;
        }

        /* access modifiers changed from: private */
        public void clearMessages() {
            this.messages_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void ensureMessagesIsMutable() {
            Internal.ProtobufList<Common$LocalizedString> protobufList = this.messages_;
            if (!protobufList.isModifiable()) {
                this.messages_ = GeneratedMessageLite.mutableCopy(protobufList);
            }
        }

        public static RisingTide getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        public static RisingTide parseDelimitedFrom(InputStream inputStream) {
            return (RisingTide) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static RisingTide parseFrom(ByteBuffer byteBuffer) {
            return (RisingTide) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<RisingTide> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* access modifiers changed from: private */
        public void removeMessages(int i10) {
            ensureMessagesIsMutable();
            this.messages_.remove(i10);
        }

        /* access modifiers changed from: private */
        public void setHideFairyBits(boolean z10) {
            this.hideFairyBits_ = z10;
        }

        /* access modifiers changed from: private */
        public void setHidePaneHeader(boolean z10) {
            this.hidePaneHeader_ = z10;
        }

        /* access modifiers changed from: private */
        public void setMessages(int i10, Common$LocalizedString common$LocalizedString) {
            common$LocalizedString.getClass();
            ensureMessagesIsMutable();
            this.messages_.set(i10, common$LocalizedString);
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (sa.f23268a[methodToInvoke.ordinal()]) {
                case 1:
                    return new RisingTide();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002\u0007\u0003\u0007", new Object[]{"messages_", Common$LocalizedString.class, "hideFairyBits_", "hidePaneHeader_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<RisingTide> parser = PARSER;
                    if (parser == null) {
                        synchronized (RisingTide.class) {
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

        public boolean getHideFairyBits() {
            return this.hideFairyBits_;
        }

        public boolean getHidePaneHeader() {
            return this.hidePaneHeader_;
        }

        public Common$LocalizedString getMessages(int i10) {
            return this.messages_.get(i10);
        }

        public int getMessagesCount() {
            return this.messages_.size();
        }

        public List<Common$LocalizedString> getMessagesList() {
            return this.messages_;
        }

        public b getMessagesOrBuilder(int i10) {
            return this.messages_.get(i10);
        }

        public List<? extends b> getMessagesOrBuilderList() {
            return this.messages_;
        }

        public static a newBuilder(RisingTide risingTide) {
            return (a) DEFAULT_INSTANCE.createBuilder(risingTide);
        }

        public static RisingTide parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (RisingTide) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static RisingTide parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (RisingTide) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static RisingTide parseFrom(ByteString byteString) {
            return (RisingTide) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* access modifiers changed from: private */
        public void addMessages(int i10, Common$LocalizedString common$LocalizedString) {
            common$LocalizedString.getClass();
            ensureMessagesIsMutable();
            this.messages_.add(i10, common$LocalizedString);
        }

        public static RisingTide parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (RisingTide) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static RisingTide parseFrom(byte[] bArr) {
            return (RisingTide) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static RisingTide parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (RisingTide) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static RisingTide parseFrom(InputStream inputStream) {
            return (RisingTide) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static RisingTide parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (RisingTide) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static RisingTide parseFrom(CodedInputStream codedInputStream) {
            return (RisingTide) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static RisingTide parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (RisingTide) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class Spinner extends GeneratedMessageLite<Spinner, a> implements MessageLiteOrBuilder {
        /* access modifiers changed from: private */
        public static final Spinner DEFAULT_INSTANCE;
        public static final int HIDE_FAIRY_BITS_FIELD_NUMBER = 1;
        private static volatile Parser<Spinner> PARSER;
        private boolean hideFairyBits_;

        public static final class a extends GeneratedMessageLite.Builder<Spinner, a> implements MessageLiteOrBuilder {
            public a() {
                super(Spinner.DEFAULT_INSTANCE);
            }
        }

        static {
            Spinner spinner = new Spinner();
            DEFAULT_INSTANCE = spinner;
            GeneratedMessageLite.registerDefaultInstance(Spinner.class, spinner);
        }

        private Spinner() {
        }

        /* access modifiers changed from: private */
        public void clearHideFairyBits() {
            this.hideFairyBits_ = false;
        }

        public static Spinner getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        public static Spinner parseDelimitedFrom(InputStream inputStream) {
            return (Spinner) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Spinner parseFrom(ByteBuffer byteBuffer) {
            return (Spinner) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<Spinner> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* access modifiers changed from: private */
        public void setHideFairyBits(boolean z10) {
            this.hideFairyBits_ = z10;
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (sa.f23268a[methodToInvoke.ordinal()]) {
                case 1:
                    return new Spinner();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0007", new Object[]{"hideFairyBits_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Spinner> parser = PARSER;
                    if (parser == null) {
                        synchronized (Spinner.class) {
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

        public boolean getHideFairyBits() {
            return this.hideFairyBits_;
        }

        public static a newBuilder(Spinner spinner) {
            return (a) DEFAULT_INSTANCE.createBuilder(spinner);
        }

        public static Spinner parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Spinner) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Spinner parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (Spinner) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static Spinner parseFrom(ByteString byteString) {
            return (Spinner) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static Spinner parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (Spinner) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static Spinner parseFrom(byte[] bArr) {
            return (Spinner) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Spinner parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (Spinner) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static Spinner parseFrom(InputStream inputStream) {
            return (Spinner) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Spinner parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Spinner) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Spinner parseFrom(CodedInputStream codedInputStream) {
            return (Spinner) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static Spinner parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Spinner) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class a extends GeneratedMessageLite.Builder<Pane$Transition, a> implements MessageLiteOrBuilder {
        public a() {
            super(Pane$Transition.DEFAULT_INSTANCE);
        }
    }

    public enum b {
        DEFAULT(1),
        RISING_TIDE(2),
        SPINNER(3),
        NONE(4),
        STYLE_NOT_SET(0);
        

        /* renamed from: a  reason: collision with root package name */
        public final int f21907a;

        /* access modifiers changed from: public */
        b(int i10) {
            this.f21907a = i10;
        }

        public static b forNumber(int i10) {
            if (i10 == 0) {
                return STYLE_NOT_SET;
            }
            if (i10 == 1) {
                return DEFAULT;
            }
            if (i10 == 2) {
                return RISING_TIDE;
            }
            if (i10 == 3) {
                return SPINNER;
            }
            if (i10 != 4) {
                return null;
            }
            return NONE;
        }

        public int getNumber() {
            return this.f21907a;
        }

        @Deprecated
        public static b valueOf(int i10) {
            return forNumber(i10);
        }
    }

    static {
        Pane$Transition pane$Transition = new Pane$Transition();
        DEFAULT_INSTANCE = pane$Transition;
        GeneratedMessageLite.registerDefaultInstance(Pane$Transition.class, pane$Transition);
    }

    private Pane$Transition() {
    }

    /* access modifiers changed from: private */
    public void clearDefault() {
        if (this.styleCase_ == 1) {
            this.styleCase_ = 0;
            this.style_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearNone() {
        if (this.styleCase_ == 4) {
            this.styleCase_ = 0;
            this.style_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearRisingTide() {
        if (this.styleCase_ == 2) {
            this.styleCase_ = 0;
            this.style_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearSpinner() {
        if (this.styleCase_ == 3) {
            this.styleCase_ = 0;
            this.style_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearStyle() {
        this.styleCase_ = 0;
        this.style_ = null;
    }

    public static Pane$Transition getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void mergeDefault(Default defaultR) {
        defaultR.getClass();
        if (this.styleCase_ != 1 || this.style_ == Default.getDefaultInstance()) {
            this.style_ = defaultR;
        } else {
            this.style_ = ((Default.a) Default.newBuilder((Default) this.style_).mergeFrom(defaultR)).buildPartial();
        }
        this.styleCase_ = 1;
    }

    /* access modifiers changed from: private */
    public void mergeNone(None none) {
        none.getClass();
        if (this.styleCase_ != 4 || this.style_ == None.getDefaultInstance()) {
            this.style_ = none;
        } else {
            this.style_ = ((None.a) None.newBuilder((None) this.style_).mergeFrom(none)).buildPartial();
        }
        this.styleCase_ = 4;
    }

    /* access modifiers changed from: private */
    public void mergeRisingTide(RisingTide risingTide) {
        risingTide.getClass();
        if (this.styleCase_ != 2 || this.style_ == RisingTide.getDefaultInstance()) {
            this.style_ = risingTide;
        } else {
            this.style_ = ((RisingTide.a) RisingTide.newBuilder((RisingTide) this.style_).mergeFrom(risingTide)).buildPartial();
        }
        this.styleCase_ = 2;
    }

    /* access modifiers changed from: private */
    public void mergeSpinner(Spinner spinner) {
        spinner.getClass();
        if (this.styleCase_ != 3 || this.style_ == Spinner.getDefaultInstance()) {
            this.style_ = spinner;
        } else {
            this.style_ = ((Spinner.a) Spinner.newBuilder((Spinner) this.style_).mergeFrom(spinner)).buildPartial();
        }
        this.styleCase_ = 3;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static Pane$Transition parseDelimitedFrom(InputStream inputStream) {
        return (Pane$Transition) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Pane$Transition parseFrom(ByteBuffer byteBuffer) {
        return (Pane$Transition) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<Pane$Transition> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setDefault(Default defaultR) {
        defaultR.getClass();
        this.style_ = defaultR;
        this.styleCase_ = 1;
    }

    /* access modifiers changed from: private */
    public void setNone(None none) {
        none.getClass();
        this.style_ = none;
        this.styleCase_ = 4;
    }

    /* access modifiers changed from: private */
    public void setRisingTide(RisingTide risingTide) {
        risingTide.getClass();
        this.style_ = risingTide;
        this.styleCase_ = 2;
    }

    /* access modifiers changed from: private */
    public void setSpinner(Spinner spinner) {
        spinner.getClass();
        this.style_ = spinner;
        this.styleCase_ = 3;
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (sa.f23268a[methodToInvoke.ordinal()]) {
            case 1:
                return new Pane$Transition();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0001\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000", new Object[]{"style_", "styleCase_", Default.class, RisingTide.class, Spinner.class, None.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Pane$Transition> parser = PARSER;
                if (parser == null) {
                    synchronized (Pane$Transition.class) {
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

    public Default getDefault() {
        if (this.styleCase_ == 1) {
            return (Default) this.style_;
        }
        return Default.getDefaultInstance();
    }

    public None getNone() {
        if (this.styleCase_ == 4) {
            return (None) this.style_;
        }
        return None.getDefaultInstance();
    }

    public RisingTide getRisingTide() {
        if (this.styleCase_ == 2) {
            return (RisingTide) this.style_;
        }
        return RisingTide.getDefaultInstance();
    }

    public Spinner getSpinner() {
        if (this.styleCase_ == 3) {
            return (Spinner) this.style_;
        }
        return Spinner.getDefaultInstance();
    }

    public b getStyleCase() {
        return b.forNumber(this.styleCase_);
    }

    public boolean hasDefault() {
        return this.styleCase_ == 1;
    }

    public boolean hasNone() {
        return this.styleCase_ == 4;
    }

    public boolean hasRisingTide() {
        return this.styleCase_ == 2;
    }

    public boolean hasSpinner() {
        return this.styleCase_ == 3;
    }

    public static a newBuilder(Pane$Transition pane$Transition) {
        return (a) DEFAULT_INSTANCE.createBuilder(pane$Transition);
    }

    public static Pane$Transition parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Pane$Transition) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Pane$Transition parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (Pane$Transition) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Pane$Transition parseFrom(ByteString byteString) {
        return (Pane$Transition) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Pane$Transition parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (Pane$Transition) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Pane$Transition parseFrom(byte[] bArr) {
        return (Pane$Transition) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Pane$Transition parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (Pane$Transition) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Pane$Transition parseFrom(InputStream inputStream) {
        return (Pane$Transition) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Pane$Transition parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Pane$Transition) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Pane$Transition parseFrom(CodedInputStream codedInputStream) {
        return (Pane$Transition) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Pane$Transition parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Pane$Transition) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
