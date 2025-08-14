package com.plaid.internal.core.protos.link.workflow.nodes.panes;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MapEntryLite;
import com.google.protobuf.MapFieldLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.WireFormat;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$PaneHeader;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$RenderedInstitution;
import com.plaid.internal.r1;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public final class ChallengePaneOuterClass$ChallengePane extends GeneratedMessageLite<ChallengePaneOuterClass$ChallengePane, a> implements MessageLiteOrBuilder {
    /* access modifiers changed from: private */
    public static final ChallengePaneOuterClass$ChallengePane DEFAULT_INSTANCE;
    private static volatile Parser<ChallengePaneOuterClass$ChallengePane> PARSER;

    public static final class Actions extends GeneratedMessageLite<Actions, b> implements MessageLiteOrBuilder {
        /* access modifiers changed from: private */
        public static final Actions DEFAULT_INSTANCE;
        public static final int EXIT_FIELD_NUMBER = 2;
        private static volatile Parser<Actions> PARSER = null;
        public static final int SUBMIT_FIELD_NUMBER = 1;
        private int actionCase_ = 0;
        private Object action_;

        public static final class ExitAction extends GeneratedMessageLite<ExitAction, a> implements MessageLiteOrBuilder {
            /* access modifiers changed from: private */
            public static final ExitAction DEFAULT_INSTANCE;
            private static volatile Parser<ExitAction> PARSER;

            public static final class a extends GeneratedMessageLite.Builder<ExitAction, a> implements MessageLiteOrBuilder {
                public a() {
                    super(ExitAction.DEFAULT_INSTANCE);
                }
            }

            static {
                ExitAction exitAction = new ExitAction();
                DEFAULT_INSTANCE = exitAction;
                GeneratedMessageLite.registerDefaultInstance(ExitAction.class, exitAction);
            }

            private ExitAction() {
            }

            public static ExitAction getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static a newBuilder() {
                return (a) DEFAULT_INSTANCE.createBuilder();
            }

            public static ExitAction parseDelimitedFrom(InputStream inputStream) {
                return (ExitAction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static ExitAction parseFrom(ByteBuffer byteBuffer) {
                return (ExitAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<ExitAction> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (r1.f23210a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new ExitAction();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0000", (Object[]) null);
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<ExitAction> parser = PARSER;
                        if (parser == null) {
                            synchronized (ExitAction.class) {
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

            public static a newBuilder(ExitAction exitAction) {
                return (a) DEFAULT_INSTANCE.createBuilder(exitAction);
            }

            public static ExitAction parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (ExitAction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static ExitAction parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
                return (ExitAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static ExitAction parseFrom(ByteString byteString) {
                return (ExitAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static ExitAction parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
                return (ExitAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static ExitAction parseFrom(byte[] bArr) {
                return (ExitAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static ExitAction parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
                return (ExitAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static ExitAction parseFrom(InputStream inputStream) {
                return (ExitAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static ExitAction parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (ExitAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static ExitAction parseFrom(CodedInputStream codedInputStream) {
                return (ExitAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static ExitAction parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (ExitAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class SubmitAction extends GeneratedMessageLite<SubmitAction, a> implements MessageLiteOrBuilder {
            public static final int CHALLENGE_RESPONSE_FIELD_NUMBER = 1;
            /* access modifiers changed from: private */
            public static final SubmitAction DEFAULT_INSTANCE;
            private static volatile Parser<SubmitAction> PARSER;
            private String challengeResponse_ = "";

            public static final class a extends GeneratedMessageLite.Builder<SubmitAction, a> implements MessageLiteOrBuilder {
                public a() {
                    super(SubmitAction.DEFAULT_INSTANCE);
                }

                public a a(String str) {
                    copyOnWrite();
                    ((SubmitAction) this.instance).setChallengeResponse(str);
                    return this;
                }
            }

            static {
                SubmitAction submitAction = new SubmitAction();
                DEFAULT_INSTANCE = submitAction;
                GeneratedMessageLite.registerDefaultInstance(SubmitAction.class, submitAction);
            }

            private SubmitAction() {
            }

            /* access modifiers changed from: private */
            public void clearChallengeResponse() {
                this.challengeResponse_ = getDefaultInstance().getChallengeResponse();
            }

            public static SubmitAction getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static a newBuilder() {
                return (a) DEFAULT_INSTANCE.createBuilder();
            }

            public static SubmitAction parseDelimitedFrom(InputStream inputStream) {
                return (SubmitAction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static SubmitAction parseFrom(ByteBuffer byteBuffer) {
                return (SubmitAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<SubmitAction> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* access modifiers changed from: private */
            public void setChallengeResponse(String str) {
                str.getClass();
                this.challengeResponse_ = str;
            }

            /* access modifiers changed from: private */
            public void setChallengeResponseBytes(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.challengeResponse_ = byteString.toStringUtf8();
            }

            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (r1.f23210a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new SubmitAction();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"challengeResponse_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<SubmitAction> parser = PARSER;
                        if (parser == null) {
                            synchronized (SubmitAction.class) {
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

            public String getChallengeResponse() {
                return this.challengeResponse_;
            }

            public ByteString getChallengeResponseBytes() {
                return ByteString.copyFromUtf8(this.challengeResponse_);
            }

            public static a newBuilder(SubmitAction submitAction) {
                return (a) DEFAULT_INSTANCE.createBuilder(submitAction);
            }

            public static SubmitAction parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (SubmitAction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static SubmitAction parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
                return (SubmitAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static SubmitAction parseFrom(ByteString byteString) {
                return (SubmitAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static SubmitAction parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
                return (SubmitAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static SubmitAction parseFrom(byte[] bArr) {
                return (SubmitAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static SubmitAction parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
                return (SubmitAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static SubmitAction parseFrom(InputStream inputStream) {
                return (SubmitAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static SubmitAction parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (SubmitAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static SubmitAction parseFrom(CodedInputStream codedInputStream) {
                return (SubmitAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static SubmitAction parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (SubmitAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public enum a {
            SUBMIT(1),
            EXIT(2),
            ACTION_NOT_SET(0);
            

            /* renamed from: a  reason: collision with root package name */
            public final int f21777a;

            /* access modifiers changed from: public */
            a(int i10) {
                this.f21777a = i10;
            }

            public static a forNumber(int i10) {
                if (i10 == 0) {
                    return ACTION_NOT_SET;
                }
                if (i10 == 1) {
                    return SUBMIT;
                }
                if (i10 != 2) {
                    return null;
                }
                return EXIT;
            }

            public int getNumber() {
                return this.f21777a;
            }

            @Deprecated
            public static a valueOf(int i10) {
                return forNumber(i10);
            }
        }

        static {
            Actions actions = new Actions();
            DEFAULT_INSTANCE = actions;
            GeneratedMessageLite.registerDefaultInstance(Actions.class, actions);
        }

        private Actions() {
        }

        /* access modifiers changed from: private */
        public void clearAction() {
            this.actionCase_ = 0;
            this.action_ = null;
        }

        /* access modifiers changed from: private */
        public void clearExit() {
            if (this.actionCase_ == 2) {
                this.actionCase_ = 0;
                this.action_ = null;
            }
        }

        /* access modifiers changed from: private */
        public void clearSubmit() {
            if (this.actionCase_ == 1) {
                this.actionCase_ = 0;
                this.action_ = null;
            }
        }

        public static Actions getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* access modifiers changed from: private */
        public void mergeExit(ExitAction exitAction) {
            exitAction.getClass();
            if (this.actionCase_ != 2 || this.action_ == ExitAction.getDefaultInstance()) {
                this.action_ = exitAction;
            } else {
                this.action_ = ((ExitAction.a) ExitAction.newBuilder((ExitAction) this.action_).mergeFrom(exitAction)).buildPartial();
            }
            this.actionCase_ = 2;
        }

        /* access modifiers changed from: private */
        public void mergeSubmit(SubmitAction submitAction) {
            submitAction.getClass();
            if (this.actionCase_ != 1 || this.action_ == SubmitAction.getDefaultInstance()) {
                this.action_ = submitAction;
            } else {
                this.action_ = ((SubmitAction.a) SubmitAction.newBuilder((SubmitAction) this.action_).mergeFrom(submitAction)).buildPartial();
            }
            this.actionCase_ = 1;
        }

        public static b newBuilder() {
            return (b) DEFAULT_INSTANCE.createBuilder();
        }

        public static Actions parseDelimitedFrom(InputStream inputStream) {
            return (Actions) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Actions parseFrom(ByteBuffer byteBuffer) {
            return (Actions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<Actions> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* access modifiers changed from: private */
        public void setExit(ExitAction exitAction) {
            exitAction.getClass();
            this.action_ = exitAction;
            this.actionCase_ = 2;
        }

        /* access modifiers changed from: private */
        public void setSubmit(SubmitAction submitAction) {
            submitAction.getClass();
            this.action_ = submitAction;
            this.actionCase_ = 1;
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (r1.f23210a[methodToInvoke.ordinal()]) {
                case 1:
                    return new Actions();
                case 2:
                    return new b();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000", new Object[]{"action_", "actionCase_", SubmitAction.class, ExitAction.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Actions> parser = PARSER;
                    if (parser == null) {
                        synchronized (Actions.class) {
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

        public a getActionCase() {
            return a.forNumber(this.actionCase_);
        }

        public ExitAction getExit() {
            if (this.actionCase_ == 2) {
                return (ExitAction) this.action_;
            }
            return ExitAction.getDefaultInstance();
        }

        public SubmitAction getSubmit() {
            if (this.actionCase_ == 1) {
                return (SubmitAction) this.action_;
            }
            return SubmitAction.getDefaultInstance();
        }

        public boolean hasExit() {
            return this.actionCase_ == 2;
        }

        public boolean hasSubmit() {
            return this.actionCase_ == 1;
        }

        public static final class b extends GeneratedMessageLite.Builder<Actions, b> implements MessageLiteOrBuilder {
            public b() {
                super(Actions.DEFAULT_INSTANCE);
            }

            public b a(SubmitAction.a aVar) {
                copyOnWrite();
                ((Actions) this.instance).setSubmit((SubmitAction) aVar.build());
                return this;
            }

            public b a(ExitAction exitAction) {
                copyOnWrite();
                ((Actions) this.instance).setExit(exitAction);
                return this;
            }
        }

        public static b newBuilder(Actions actions) {
            return (b) DEFAULT_INSTANCE.createBuilder(actions);
        }

        public static Actions parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Actions) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Actions parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (Actions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static Actions parseFrom(ByteString byteString) {
            return (Actions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static Actions parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (Actions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static Actions parseFrom(byte[] bArr) {
            return (Actions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Actions parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (Actions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static Actions parseFrom(InputStream inputStream) {
            return (Actions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Actions parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Actions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Actions parseFrom(CodedInputStream codedInputStream) {
            return (Actions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static Actions parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Actions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class Rendering extends GeneratedMessageLite<Rendering, a> implements MessageLiteOrBuilder {
        /* access modifiers changed from: private */
        public static final Rendering DEFAULT_INSTANCE;
        public static final int EVENTS_FIELD_NUMBER = 5;
        public static final int HEADER_FIELD_NUMBER = 2;
        public static final int INSTITUTION_FIELD_NUMBER = 1;
        public static final int JAVA_SCRIPT_FIELD_NUMBER = 4;
        public static final int PANE_HEADER_FIELD_NUMBER = 6;
        private static volatile Parser<Rendering> PARSER = null;
        public static final int PREVIEW_FIELD_NUMBER = 7;
        public static final int RECAPTCHA_FIELD_NUMBER = 3;
        private int challengeCase_ = 0;
        private Object challenge_;
        private Events events_;
        private Common$LocalizedString header_;
        private Common$RenderedInstitution institution_;
        private Common$PaneHeader paneHeader_;

        public static final class Events extends GeneratedMessageLite<Events, a> implements MessageLiteOrBuilder {
            /* access modifiers changed from: private */
            public static final Events DEFAULT_INSTANCE;
            public static final int ON_APPEAR_FIELD_NUMBER = 1;
            private static volatile Parser<Events> PARSER;
            private Internal.ProtobufList<Common$SDKEvent> onAppear_ = GeneratedMessageLite.emptyProtobufList();

            public static final class a extends GeneratedMessageLite.Builder<Events, a> implements MessageLiteOrBuilder {
                public a() {
                    super(Events.DEFAULT_INSTANCE);
                }
            }

            static {
                Events events = new Events();
                DEFAULT_INSTANCE = events;
                GeneratedMessageLite.registerDefaultInstance(Events.class, events);
            }

            private Events() {
            }

            /* access modifiers changed from: private */
            public void addAllOnAppear(Iterable<? extends Common$SDKEvent> iterable) {
                ensureOnAppearIsMutable();
                AbstractMessageLite.addAll(iterable, this.onAppear_);
            }

            /* access modifiers changed from: private */
            public void addOnAppear(Common$SDKEvent common$SDKEvent) {
                common$SDKEvent.getClass();
                ensureOnAppearIsMutable();
                this.onAppear_.add(common$SDKEvent);
            }

            /* access modifiers changed from: private */
            public void clearOnAppear() {
                this.onAppear_ = GeneratedMessageLite.emptyProtobufList();
            }

            private void ensureOnAppearIsMutable() {
                Internal.ProtobufList<Common$SDKEvent> protobufList = this.onAppear_;
                if (!protobufList.isModifiable()) {
                    this.onAppear_ = GeneratedMessageLite.mutableCopy(protobufList);
                }
            }

            public static Events getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static a newBuilder() {
                return (a) DEFAULT_INSTANCE.createBuilder();
            }

            public static Events parseDelimitedFrom(InputStream inputStream) {
                return (Events) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static Events parseFrom(ByteBuffer byteBuffer) {
                return (Events) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<Events> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* access modifiers changed from: private */
            public void removeOnAppear(int i10) {
                ensureOnAppearIsMutable();
                this.onAppear_.remove(i10);
            }

            /* access modifiers changed from: private */
            public void setOnAppear(int i10, Common$SDKEvent common$SDKEvent) {
                common$SDKEvent.getClass();
                ensureOnAppearIsMutable();
                this.onAppear_.set(i10, common$SDKEvent);
            }

            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (r1.f23210a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new Events();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"onAppear_", Common$SDKEvent.class});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<Events> parser = PARSER;
                        if (parser == null) {
                            synchronized (Events.class) {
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

            public Common$SDKEvent getOnAppear(int i10) {
                return this.onAppear_.get(i10);
            }

            public int getOnAppearCount() {
                return this.onAppear_.size();
            }

            public List<Common$SDKEvent> getOnAppearList() {
                return this.onAppear_;
            }

            public c getOnAppearOrBuilder(int i10) {
                return this.onAppear_.get(i10);
            }

            public List<? extends c> getOnAppearOrBuilderList() {
                return this.onAppear_;
            }

            public static a newBuilder(Events events) {
                return (a) DEFAULT_INSTANCE.createBuilder(events);
            }

            public static Events parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (Events) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static Events parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
                return (Events) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static Events parseFrom(ByteString byteString) {
                return (Events) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            /* access modifiers changed from: private */
            public void addOnAppear(int i10, Common$SDKEvent common$SDKEvent) {
                common$SDKEvent.getClass();
                ensureOnAppearIsMutable();
                this.onAppear_.add(i10, common$SDKEvent);
            }

            public static Events parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
                return (Events) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static Events parseFrom(byte[] bArr) {
                return (Events) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static Events parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
                return (Events) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static Events parseFrom(InputStream inputStream) {
                return (Events) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static Events parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (Events) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static Events parseFrom(CodedInputStream codedInputStream) {
                return (Events) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static Events parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (Events) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class JavaScriptChallenge extends GeneratedMessageLite<JavaScriptChallenge, a> implements MessageLiteOrBuilder {
            public static final int CHALLENGE_HASH_FIELD_NUMBER = 1;
            public static final int CHALLENGE_SRI_FIELD_NUMBER = 2;
            public static final int CHALLENGE_TYPE_FIELD_NUMBER = 5;
            /* access modifiers changed from: private */
            public static final JavaScriptChallenge DEFAULT_INSTANCE;
            public static final int INITIALIZATION_OPTIONS_JSON_FIELD_NUMBER = 3;
            public static final int LOCALIZED_STRINGS_FIELD_NUMBER = 4;
            private static volatile Parser<JavaScriptChallenge> PARSER;
            private String challengeHash_ = "";
            private String challengeSri_ = "";
            private String challengeType_ = "";
            private String initializationOptionsJson_ = "";
            private MapFieldLite<String, Common$LocalizedString> localizedStrings_ = MapFieldLite.emptyMapField();

            public static final class a extends GeneratedMessageLite.Builder<JavaScriptChallenge, a> implements MessageLiteOrBuilder {
                public a() {
                    super(JavaScriptChallenge.DEFAULT_INSTANCE);
                }
            }

            public static final class b {

                /* renamed from: a  reason: collision with root package name */
                public static final MapEntryLite<String, Common$LocalizedString> f21778a = MapEntryLite.newDefaultInstance(WireFormat.FieldType.STRING, "", WireFormat.FieldType.MESSAGE, Common$LocalizedString.getDefaultInstance());
            }

            static {
                JavaScriptChallenge javaScriptChallenge = new JavaScriptChallenge();
                DEFAULT_INSTANCE = javaScriptChallenge;
                GeneratedMessageLite.registerDefaultInstance(JavaScriptChallenge.class, javaScriptChallenge);
            }

            private JavaScriptChallenge() {
            }

            /* access modifiers changed from: private */
            public void clearChallengeHash() {
                this.challengeHash_ = getDefaultInstance().getChallengeHash();
            }

            /* access modifiers changed from: private */
            public void clearChallengeSri() {
                this.challengeSri_ = getDefaultInstance().getChallengeSri();
            }

            /* access modifiers changed from: private */
            public void clearChallengeType() {
                this.challengeType_ = getDefaultInstance().getChallengeType();
            }

            /* access modifiers changed from: private */
            public void clearInitializationOptionsJson() {
                this.initializationOptionsJson_ = getDefaultInstance().getInitializationOptionsJson();
            }

            public static JavaScriptChallenge getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            /* access modifiers changed from: private */
            public Map<String, Common$LocalizedString> getMutableLocalizedStringsMap() {
                return internalGetMutableLocalizedStrings();
            }

            private MapFieldLite<String, Common$LocalizedString> internalGetLocalizedStrings() {
                return this.localizedStrings_;
            }

            private MapFieldLite<String, Common$LocalizedString> internalGetMutableLocalizedStrings() {
                if (!this.localizedStrings_.isMutable()) {
                    this.localizedStrings_ = this.localizedStrings_.mutableCopy();
                }
                return this.localizedStrings_;
            }

            public static a newBuilder() {
                return (a) DEFAULT_INSTANCE.createBuilder();
            }

            public static JavaScriptChallenge parseDelimitedFrom(InputStream inputStream) {
                return (JavaScriptChallenge) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static JavaScriptChallenge parseFrom(ByteBuffer byteBuffer) {
                return (JavaScriptChallenge) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<JavaScriptChallenge> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* access modifiers changed from: private */
            public void setChallengeHash(String str) {
                str.getClass();
                this.challengeHash_ = str;
            }

            /* access modifiers changed from: private */
            public void setChallengeHashBytes(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.challengeHash_ = byteString.toStringUtf8();
            }

            /* access modifiers changed from: private */
            public void setChallengeSri(String str) {
                str.getClass();
                this.challengeSri_ = str;
            }

            /* access modifiers changed from: private */
            public void setChallengeSriBytes(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.challengeSri_ = byteString.toStringUtf8();
            }

            /* access modifiers changed from: private */
            public void setChallengeType(String str) {
                str.getClass();
                this.challengeType_ = str;
            }

            /* access modifiers changed from: private */
            public void setChallengeTypeBytes(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.challengeType_ = byteString.toStringUtf8();
            }

            /* access modifiers changed from: private */
            public void setInitializationOptionsJson(String str) {
                str.getClass();
                this.initializationOptionsJson_ = str;
            }

            /* access modifiers changed from: private */
            public void setInitializationOptionsJsonBytes(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.initializationOptionsJson_ = byteString.toStringUtf8();
            }

            public boolean containsLocalizedStrings(String str) {
                str.getClass();
                return internalGetLocalizedStrings().containsKey(str);
            }

            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (r1.f23210a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new JavaScriptChallenge();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0001\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u00042\u0005Ȉ", new Object[]{"challengeHash_", "challengeSri_", "initializationOptionsJson_", "localizedStrings_", b.f21778a, "challengeType_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<JavaScriptChallenge> parser = PARSER;
                        if (parser == null) {
                            synchronized (JavaScriptChallenge.class) {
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

            public String getChallengeHash() {
                return this.challengeHash_;
            }

            public ByteString getChallengeHashBytes() {
                return ByteString.copyFromUtf8(this.challengeHash_);
            }

            public String getChallengeSri() {
                return this.challengeSri_;
            }

            public ByteString getChallengeSriBytes() {
                return ByteString.copyFromUtf8(this.challengeSri_);
            }

            public String getChallengeType() {
                return this.challengeType_;
            }

            public ByteString getChallengeTypeBytes() {
                return ByteString.copyFromUtf8(this.challengeType_);
            }

            public String getInitializationOptionsJson() {
                return this.initializationOptionsJson_;
            }

            public ByteString getInitializationOptionsJsonBytes() {
                return ByteString.copyFromUtf8(this.initializationOptionsJson_);
            }

            @Deprecated
            public Map<String, Common$LocalizedString> getLocalizedStrings() {
                return getLocalizedStringsMap();
            }

            public int getLocalizedStringsCount() {
                return internalGetLocalizedStrings().size();
            }

            public Map<String, Common$LocalizedString> getLocalizedStringsMap() {
                return Collections.unmodifiableMap(internalGetLocalizedStrings());
            }

            public Common$LocalizedString getLocalizedStringsOrDefault(String str, Common$LocalizedString common$LocalizedString) {
                str.getClass();
                MapFieldLite<String, Common$LocalizedString> internalGetLocalizedStrings = internalGetLocalizedStrings();
                if (internalGetLocalizedStrings.containsKey(str)) {
                    return internalGetLocalizedStrings.get(str);
                }
                return common$LocalizedString;
            }

            public Common$LocalizedString getLocalizedStringsOrThrow(String str) {
                str.getClass();
                MapFieldLite<String, Common$LocalizedString> internalGetLocalizedStrings = internalGetLocalizedStrings();
                if (internalGetLocalizedStrings.containsKey(str)) {
                    return internalGetLocalizedStrings.get(str);
                }
                throw new IllegalArgumentException();
            }

            public static a newBuilder(JavaScriptChallenge javaScriptChallenge) {
                return (a) DEFAULT_INSTANCE.createBuilder(javaScriptChallenge);
            }

            public static JavaScriptChallenge parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (JavaScriptChallenge) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static JavaScriptChallenge parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
                return (JavaScriptChallenge) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static JavaScriptChallenge parseFrom(ByteString byteString) {
                return (JavaScriptChallenge) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static JavaScriptChallenge parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
                return (JavaScriptChallenge) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static JavaScriptChallenge parseFrom(byte[] bArr) {
                return (JavaScriptChallenge) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static JavaScriptChallenge parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
                return (JavaScriptChallenge) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static JavaScriptChallenge parseFrom(InputStream inputStream) {
                return (JavaScriptChallenge) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static JavaScriptChallenge parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (JavaScriptChallenge) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static JavaScriptChallenge parseFrom(CodedInputStream codedInputStream) {
                return (JavaScriptChallenge) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static JavaScriptChallenge parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (JavaScriptChallenge) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class PreviewChallenge extends GeneratedMessageLite<PreviewChallenge, a> implements MessageLiteOrBuilder {
            /* access modifiers changed from: private */
            public static final PreviewChallenge DEFAULT_INSTANCE;
            private static volatile Parser<PreviewChallenge> PARSER;

            public static final class a extends GeneratedMessageLite.Builder<PreviewChallenge, a> implements MessageLiteOrBuilder {
                public a() {
                    super(PreviewChallenge.DEFAULT_INSTANCE);
                }
            }

            static {
                PreviewChallenge previewChallenge = new PreviewChallenge();
                DEFAULT_INSTANCE = previewChallenge;
                GeneratedMessageLite.registerDefaultInstance(PreviewChallenge.class, previewChallenge);
            }

            private PreviewChallenge() {
            }

            public static PreviewChallenge getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static a newBuilder() {
                return (a) DEFAULT_INSTANCE.createBuilder();
            }

            public static PreviewChallenge parseDelimitedFrom(InputStream inputStream) {
                return (PreviewChallenge) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static PreviewChallenge parseFrom(ByteBuffer byteBuffer) {
                return (PreviewChallenge) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<PreviewChallenge> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (r1.f23210a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new PreviewChallenge();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0000", (Object[]) null);
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<PreviewChallenge> parser = PARSER;
                        if (parser == null) {
                            synchronized (PreviewChallenge.class) {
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

            public static a newBuilder(PreviewChallenge previewChallenge) {
                return (a) DEFAULT_INSTANCE.createBuilder(previewChallenge);
            }

            public static PreviewChallenge parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (PreviewChallenge) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static PreviewChallenge parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
                return (PreviewChallenge) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static PreviewChallenge parseFrom(ByteString byteString) {
                return (PreviewChallenge) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static PreviewChallenge parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
                return (PreviewChallenge) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static PreviewChallenge parseFrom(byte[] bArr) {
                return (PreviewChallenge) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static PreviewChallenge parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
                return (PreviewChallenge) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static PreviewChallenge parseFrom(InputStream inputStream) {
                return (PreviewChallenge) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static PreviewChallenge parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (PreviewChallenge) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static PreviewChallenge parseFrom(CodedInputStream codedInputStream) {
                return (PreviewChallenge) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static PreviewChallenge parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (PreviewChallenge) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class RecaptchaChallenge extends GeneratedMessageLite<RecaptchaChallenge, a> implements MessageLiteOrBuilder {
            /* access modifiers changed from: private */
            public static final RecaptchaChallenge DEFAULT_INSTANCE;
            public static final int LANGUAGE_FIELD_NUMBER = 2;
            private static volatile Parser<RecaptchaChallenge> PARSER = null;
            public static final int SITEKEY_FIELD_NUMBER = 1;
            private String language_ = "";
            private String sitekey_ = "";

            public static final class a extends GeneratedMessageLite.Builder<RecaptchaChallenge, a> implements MessageLiteOrBuilder {
                public a() {
                    super(RecaptchaChallenge.DEFAULT_INSTANCE);
                }
            }

            static {
                RecaptchaChallenge recaptchaChallenge = new RecaptchaChallenge();
                DEFAULT_INSTANCE = recaptchaChallenge;
                GeneratedMessageLite.registerDefaultInstance(RecaptchaChallenge.class, recaptchaChallenge);
            }

            private RecaptchaChallenge() {
            }

            /* access modifiers changed from: private */
            public void clearLanguage() {
                this.language_ = getDefaultInstance().getLanguage();
            }

            /* access modifiers changed from: private */
            public void clearSitekey() {
                this.sitekey_ = getDefaultInstance().getSitekey();
            }

            public static RecaptchaChallenge getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static a newBuilder() {
                return (a) DEFAULT_INSTANCE.createBuilder();
            }

            public static RecaptchaChallenge parseDelimitedFrom(InputStream inputStream) {
                return (RecaptchaChallenge) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static RecaptchaChallenge parseFrom(ByteBuffer byteBuffer) {
                return (RecaptchaChallenge) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<RecaptchaChallenge> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* access modifiers changed from: private */
            public void setLanguage(String str) {
                str.getClass();
                this.language_ = str;
            }

            /* access modifiers changed from: private */
            public void setLanguageBytes(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.language_ = byteString.toStringUtf8();
            }

            /* access modifiers changed from: private */
            public void setSitekey(String str) {
                str.getClass();
                this.sitekey_ = str;
            }

            /* access modifiers changed from: private */
            public void setSitekeyBytes(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.sitekey_ = byteString.toStringUtf8();
            }

            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (r1.f23210a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new RecaptchaChallenge();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"sitekey_", "language_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<RecaptchaChallenge> parser = PARSER;
                        if (parser == null) {
                            synchronized (RecaptchaChallenge.class) {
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

            public String getLanguage() {
                return this.language_;
            }

            public ByteString getLanguageBytes() {
                return ByteString.copyFromUtf8(this.language_);
            }

            public String getSitekey() {
                return this.sitekey_;
            }

            public ByteString getSitekeyBytes() {
                return ByteString.copyFromUtf8(this.sitekey_);
            }

            public static a newBuilder(RecaptchaChallenge recaptchaChallenge) {
                return (a) DEFAULT_INSTANCE.createBuilder(recaptchaChallenge);
            }

            public static RecaptchaChallenge parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (RecaptchaChallenge) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static RecaptchaChallenge parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
                return (RecaptchaChallenge) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static RecaptchaChallenge parseFrom(ByteString byteString) {
                return (RecaptchaChallenge) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static RecaptchaChallenge parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
                return (RecaptchaChallenge) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static RecaptchaChallenge parseFrom(byte[] bArr) {
                return (RecaptchaChallenge) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static RecaptchaChallenge parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
                return (RecaptchaChallenge) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static RecaptchaChallenge parseFrom(InputStream inputStream) {
                return (RecaptchaChallenge) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static RecaptchaChallenge parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (RecaptchaChallenge) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static RecaptchaChallenge parseFrom(CodedInputStream codedInputStream) {
                return (RecaptchaChallenge) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static RecaptchaChallenge parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (RecaptchaChallenge) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class a extends GeneratedMessageLite.Builder<Rendering, a> implements MessageLiteOrBuilder {
            public a() {
                super(Rendering.DEFAULT_INSTANCE);
            }
        }

        public enum b {
            RECAPTCHA(3),
            JAVA_SCRIPT(4),
            PREVIEW(7),
            CHALLENGE_NOT_SET(0);
            

            /* renamed from: a  reason: collision with root package name */
            public final int f21780a;

            /* access modifiers changed from: public */
            b(int i10) {
                this.f21780a = i10;
            }

            public static b forNumber(int i10) {
                if (i10 == 0) {
                    return CHALLENGE_NOT_SET;
                }
                if (i10 == 7) {
                    return PREVIEW;
                }
                if (i10 == 3) {
                    return RECAPTCHA;
                }
                if (i10 != 4) {
                    return null;
                }
                return JAVA_SCRIPT;
            }

            public int getNumber() {
                return this.f21780a;
            }

            @Deprecated
            public static b valueOf(int i10) {
                return forNumber(i10);
            }
        }

        static {
            Rendering rendering = new Rendering();
            DEFAULT_INSTANCE = rendering;
            GeneratedMessageLite.registerDefaultInstance(Rendering.class, rendering);
        }

        private Rendering() {
        }

        /* access modifiers changed from: private */
        public void clearChallenge() {
            this.challengeCase_ = 0;
            this.challenge_ = null;
        }

        /* access modifiers changed from: private */
        public void clearEvents() {
            this.events_ = null;
        }

        /* access modifiers changed from: private */
        public void clearHeader() {
            this.header_ = null;
        }

        /* access modifiers changed from: private */
        public void clearInstitution() {
            this.institution_ = null;
        }

        /* access modifiers changed from: private */
        public void clearJavaScript() {
            if (this.challengeCase_ == 4) {
                this.challengeCase_ = 0;
                this.challenge_ = null;
            }
        }

        /* access modifiers changed from: private */
        public void clearPaneHeader() {
            this.paneHeader_ = null;
        }

        /* access modifiers changed from: private */
        public void clearPreview() {
            if (this.challengeCase_ == 7) {
                this.challengeCase_ = 0;
                this.challenge_ = null;
            }
        }

        /* access modifiers changed from: private */
        public void clearRecaptcha() {
            if (this.challengeCase_ == 3) {
                this.challengeCase_ = 0;
                this.challenge_ = null;
            }
        }

        public static Rendering getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* access modifiers changed from: private */
        public void mergeEvents(Events events) {
            events.getClass();
            Events events2 = this.events_;
            if (events2 == null || events2 == Events.getDefaultInstance()) {
                this.events_ = events;
            } else {
                this.events_ = (Events) ((Events.a) Events.newBuilder(this.events_).mergeFrom(events)).buildPartial();
            }
        }

        /* access modifiers changed from: private */
        public void mergeHeader(Common$LocalizedString common$LocalizedString) {
            common$LocalizedString.getClass();
            Common$LocalizedString common$LocalizedString2 = this.header_;
            if (common$LocalizedString2 == null || common$LocalizedString2 == Common$LocalizedString.getDefaultInstance()) {
                this.header_ = common$LocalizedString;
            } else {
                this.header_ = (Common$LocalizedString) ((Common$LocalizedString.a) Common$LocalizedString.newBuilder(this.header_).mergeFrom(common$LocalizedString)).buildPartial();
            }
        }

        /* access modifiers changed from: private */
        public void mergeInstitution(Common$RenderedInstitution common$RenderedInstitution) {
            common$RenderedInstitution.getClass();
            Common$RenderedInstitution common$RenderedInstitution2 = this.institution_;
            if (common$RenderedInstitution2 == null || common$RenderedInstitution2 == Common$RenderedInstitution.getDefaultInstance()) {
                this.institution_ = common$RenderedInstitution;
            } else {
                this.institution_ = (Common$RenderedInstitution) ((Common$RenderedInstitution.a) Common$RenderedInstitution.newBuilder(this.institution_).mergeFrom(common$RenderedInstitution)).buildPartial();
            }
        }

        /* access modifiers changed from: private */
        public void mergeJavaScript(JavaScriptChallenge javaScriptChallenge) {
            javaScriptChallenge.getClass();
            if (this.challengeCase_ != 4 || this.challenge_ == JavaScriptChallenge.getDefaultInstance()) {
                this.challenge_ = javaScriptChallenge;
            } else {
                this.challenge_ = ((JavaScriptChallenge.a) JavaScriptChallenge.newBuilder((JavaScriptChallenge) this.challenge_).mergeFrom(javaScriptChallenge)).buildPartial();
            }
            this.challengeCase_ = 4;
        }

        /* access modifiers changed from: private */
        public void mergePaneHeader(Common$PaneHeader common$PaneHeader) {
            common$PaneHeader.getClass();
            Common$PaneHeader common$PaneHeader2 = this.paneHeader_;
            if (common$PaneHeader2 == null || common$PaneHeader2 == Common$PaneHeader.getDefaultInstance()) {
                this.paneHeader_ = common$PaneHeader;
            } else {
                this.paneHeader_ = (Common$PaneHeader) ((Common$PaneHeader.a) Common$PaneHeader.newBuilder(this.paneHeader_).mergeFrom(common$PaneHeader)).buildPartial();
            }
        }

        /* access modifiers changed from: private */
        public void mergePreview(PreviewChallenge previewChallenge) {
            previewChallenge.getClass();
            if (this.challengeCase_ != 7 || this.challenge_ == PreviewChallenge.getDefaultInstance()) {
                this.challenge_ = previewChallenge;
            } else {
                this.challenge_ = ((PreviewChallenge.a) PreviewChallenge.newBuilder((PreviewChallenge) this.challenge_).mergeFrom(previewChallenge)).buildPartial();
            }
            this.challengeCase_ = 7;
        }

        /* access modifiers changed from: private */
        public void mergeRecaptcha(RecaptchaChallenge recaptchaChallenge) {
            recaptchaChallenge.getClass();
            if (this.challengeCase_ != 3 || this.challenge_ == RecaptchaChallenge.getDefaultInstance()) {
                this.challenge_ = recaptchaChallenge;
            } else {
                this.challenge_ = ((RecaptchaChallenge.a) RecaptchaChallenge.newBuilder((RecaptchaChallenge) this.challenge_).mergeFrom(recaptchaChallenge)).buildPartial();
            }
            this.challengeCase_ = 3;
        }

        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        public static Rendering parseDelimitedFrom(InputStream inputStream) {
            return (Rendering) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Rendering parseFrom(ByteBuffer byteBuffer) {
            return (Rendering) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<Rendering> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* access modifiers changed from: private */
        public void setEvents(Events events) {
            events.getClass();
            this.events_ = events;
        }

        /* access modifiers changed from: private */
        public void setHeader(Common$LocalizedString common$LocalizedString) {
            common$LocalizedString.getClass();
            this.header_ = common$LocalizedString;
        }

        /* access modifiers changed from: private */
        public void setInstitution(Common$RenderedInstitution common$RenderedInstitution) {
            common$RenderedInstitution.getClass();
            this.institution_ = common$RenderedInstitution;
        }

        /* access modifiers changed from: private */
        public void setJavaScript(JavaScriptChallenge javaScriptChallenge) {
            javaScriptChallenge.getClass();
            this.challenge_ = javaScriptChallenge;
            this.challengeCase_ = 4;
        }

        /* access modifiers changed from: private */
        public void setPaneHeader(Common$PaneHeader common$PaneHeader) {
            common$PaneHeader.getClass();
            this.paneHeader_ = common$PaneHeader;
        }

        /* access modifiers changed from: private */
        public void setPreview(PreviewChallenge previewChallenge) {
            previewChallenge.getClass();
            this.challenge_ = previewChallenge;
            this.challengeCase_ = 7;
        }

        /* access modifiers changed from: private */
        public void setRecaptcha(RecaptchaChallenge recaptchaChallenge) {
            recaptchaChallenge.getClass();
            this.challenge_ = recaptchaChallenge;
            this.challengeCase_ = 3;
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (r1.f23210a[methodToInvoke.ordinal()]) {
                case 1:
                    return new Rendering();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0001\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001\t\u0002\t\u0003<\u0000\u0004<\u0000\u0005\t\u0006\t\u0007<\u0000", new Object[]{"challenge_", "challengeCase_", "institution_", "header_", RecaptchaChallenge.class, JavaScriptChallenge.class, "events_", "paneHeader_", PreviewChallenge.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Rendering> parser = PARSER;
                    if (parser == null) {
                        synchronized (Rendering.class) {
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

        public b getChallengeCase() {
            return b.forNumber(this.challengeCase_);
        }

        public Events getEvents() {
            Events events = this.events_;
            return events == null ? Events.getDefaultInstance() : events;
        }

        public Common$LocalizedString getHeader() {
            Common$LocalizedString common$LocalizedString = this.header_;
            return common$LocalizedString == null ? Common$LocalizedString.getDefaultInstance() : common$LocalizedString;
        }

        public Common$RenderedInstitution getInstitution() {
            Common$RenderedInstitution common$RenderedInstitution = this.institution_;
            return common$RenderedInstitution == null ? Common$RenderedInstitution.getDefaultInstance() : common$RenderedInstitution;
        }

        public JavaScriptChallenge getJavaScript() {
            if (this.challengeCase_ == 4) {
                return (JavaScriptChallenge) this.challenge_;
            }
            return JavaScriptChallenge.getDefaultInstance();
        }

        public Common$PaneHeader getPaneHeader() {
            Common$PaneHeader common$PaneHeader = this.paneHeader_;
            return common$PaneHeader == null ? Common$PaneHeader.getDefaultInstance() : common$PaneHeader;
        }

        public PreviewChallenge getPreview() {
            if (this.challengeCase_ == 7) {
                return (PreviewChallenge) this.challenge_;
            }
            return PreviewChallenge.getDefaultInstance();
        }

        public RecaptchaChallenge getRecaptcha() {
            if (this.challengeCase_ == 3) {
                return (RecaptchaChallenge) this.challenge_;
            }
            return RecaptchaChallenge.getDefaultInstance();
        }

        public boolean hasEvents() {
            return this.events_ != null;
        }

        public boolean hasHeader() {
            return this.header_ != null;
        }

        public boolean hasInstitution() {
            return this.institution_ != null;
        }

        public boolean hasJavaScript() {
            return this.challengeCase_ == 4;
        }

        public boolean hasPaneHeader() {
            return this.paneHeader_ != null;
        }

        public boolean hasPreview() {
            return this.challengeCase_ == 7;
        }

        public boolean hasRecaptcha() {
            return this.challengeCase_ == 3;
        }

        public static a newBuilder(Rendering rendering) {
            return (a) DEFAULT_INSTANCE.createBuilder(rendering);
        }

        public static Rendering parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Rendering) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Rendering parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (Rendering) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static Rendering parseFrom(ByteString byteString) {
            return (Rendering) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static Rendering parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (Rendering) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static Rendering parseFrom(byte[] bArr) {
            return (Rendering) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Rendering parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (Rendering) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static Rendering parseFrom(InputStream inputStream) {
            return (Rendering) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Rendering parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Rendering) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Rendering parseFrom(CodedInputStream codedInputStream) {
            return (Rendering) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static Rendering parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Rendering) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class a extends GeneratedMessageLite.Builder<ChallengePaneOuterClass$ChallengePane, a> implements MessageLiteOrBuilder {
        public a() {
            super(ChallengePaneOuterClass$ChallengePane.DEFAULT_INSTANCE);
        }
    }

    static {
        ChallengePaneOuterClass$ChallengePane challengePaneOuterClass$ChallengePane = new ChallengePaneOuterClass$ChallengePane();
        DEFAULT_INSTANCE = challengePaneOuterClass$ChallengePane;
        GeneratedMessageLite.registerDefaultInstance(ChallengePaneOuterClass$ChallengePane.class, challengePaneOuterClass$ChallengePane);
    }

    private ChallengePaneOuterClass$ChallengePane() {
    }

    public static ChallengePaneOuterClass$ChallengePane getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static ChallengePaneOuterClass$ChallengePane parseDelimitedFrom(InputStream inputStream) {
        return (ChallengePaneOuterClass$ChallengePane) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ChallengePaneOuterClass$ChallengePane parseFrom(ByteBuffer byteBuffer) {
        return (ChallengePaneOuterClass$ChallengePane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<ChallengePaneOuterClass$ChallengePane> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (r1.f23210a[methodToInvoke.ordinal()]) {
            case 1:
                return new ChallengePaneOuterClass$ChallengePane();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0000", (Object[]) null);
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<ChallengePaneOuterClass$ChallengePane> parser = PARSER;
                if (parser == null) {
                    synchronized (ChallengePaneOuterClass$ChallengePane.class) {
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

    public static a newBuilder(ChallengePaneOuterClass$ChallengePane challengePaneOuterClass$ChallengePane) {
        return (a) DEFAULT_INSTANCE.createBuilder(challengePaneOuterClass$ChallengePane);
    }

    public static ChallengePaneOuterClass$ChallengePane parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (ChallengePaneOuterClass$ChallengePane) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ChallengePaneOuterClass$ChallengePane parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (ChallengePaneOuterClass$ChallengePane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static ChallengePaneOuterClass$ChallengePane parseFrom(ByteString byteString) {
        return (ChallengePaneOuterClass$ChallengePane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static ChallengePaneOuterClass$ChallengePane parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (ChallengePaneOuterClass$ChallengePane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static ChallengePaneOuterClass$ChallengePane parseFrom(byte[] bArr) {
        return (ChallengePaneOuterClass$ChallengePane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static ChallengePaneOuterClass$ChallengePane parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (ChallengePaneOuterClass$ChallengePane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static ChallengePaneOuterClass$ChallengePane parseFrom(InputStream inputStream) {
        return (ChallengePaneOuterClass$ChallengePane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ChallengePaneOuterClass$ChallengePane parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (ChallengePaneOuterClass$ChallengePane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ChallengePaneOuterClass$ChallengePane parseFrom(CodedInputStream codedInputStream) {
        return (ChallengePaneOuterClass$ChallengePane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static ChallengePaneOuterClass$ChallengePane parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (ChallengePaneOuterClass$ChallengePane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
