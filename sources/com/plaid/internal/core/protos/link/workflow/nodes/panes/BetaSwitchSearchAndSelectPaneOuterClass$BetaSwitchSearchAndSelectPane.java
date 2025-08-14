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
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$AttributedLocalizedString;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$ButtonContent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent;
import com.plaid.internal.g2;
import com.plaid.internal.m2;
import com.plaid.internal.s;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public final class BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane extends GeneratedMessageLite<BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane, a> implements MessageLiteOrBuilder {
    /* access modifiers changed from: private */
    public static final BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane DEFAULT_INSTANCE;
    private static volatile Parser<BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane> PARSER;

    public static final class Actions extends GeneratedMessageLite<Actions, b> implements MessageLiteOrBuilder {
        /* access modifiers changed from: private */
        public static final Actions DEFAULT_INSTANCE;
        public static final int EXIT_FIELD_NUMBER = 3;
        private static volatile Parser<Actions> PARSER = null;
        public static final int SUBMIT_FIELD_NUMBER = 1;
        public static final int TAP_END_OF_RESULTS_FIELD_NUMBER = 4;
        public static final int TAP_NO_RESULTS_FIELD_NUMBER = 2;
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
                switch (s.f23236a[methodToInvoke.ordinal()]) {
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
            /* access modifiers changed from: private */
            public static final SubmitAction DEFAULT_INSTANCE;
            private static volatile Parser<SubmitAction> PARSER = null;
            public static final int SEARCH_REQUEST_ID_FIELD_NUMBER = 2;
            public static final int SELECTED_ID_FIELD_NUMBER = 1;
            private String searchRequestId_ = "";
            private String selectedId_ = "";

            public static final class a extends GeneratedMessageLite.Builder<SubmitAction, a> implements MessageLiteOrBuilder {
                public a() {
                    super(SubmitAction.DEFAULT_INSTANCE);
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
            public void clearSearchRequestId() {
                this.searchRequestId_ = getDefaultInstance().getSearchRequestId();
            }

            /* access modifiers changed from: private */
            public void clearSelectedId() {
                this.selectedId_ = getDefaultInstance().getSelectedId();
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
            public void setSearchRequestId(String str) {
                str.getClass();
                this.searchRequestId_ = str;
            }

            /* access modifiers changed from: private */
            public void setSearchRequestIdBytes(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.searchRequestId_ = byteString.toStringUtf8();
            }

            /* access modifiers changed from: private */
            public void setSelectedId(String str) {
                str.getClass();
                this.selectedId_ = str;
            }

            /* access modifiers changed from: private */
            public void setSelectedIdBytes(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.selectedId_ = byteString.toStringUtf8();
            }

            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (s.f23236a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new SubmitAction();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"selectedId_", "searchRequestId_"});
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

            public String getSearchRequestId() {
                return this.searchRequestId_;
            }

            public ByteString getSearchRequestIdBytes() {
                return ByteString.copyFromUtf8(this.searchRequestId_);
            }

            public String getSelectedId() {
                return this.selectedId_;
            }

            public ByteString getSelectedIdBytes() {
                return ByteString.copyFromUtf8(this.selectedId_);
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

        public static final class TapEndOfResultsAction extends GeneratedMessageLite<TapEndOfResultsAction, a> implements MessageLiteOrBuilder {
            /* access modifiers changed from: private */
            public static final TapEndOfResultsAction DEFAULT_INSTANCE;
            private static volatile Parser<TapEndOfResultsAction> PARSER;

            public static final class a extends GeneratedMessageLite.Builder<TapEndOfResultsAction, a> implements MessageLiteOrBuilder {
                public a() {
                    super(TapEndOfResultsAction.DEFAULT_INSTANCE);
                }
            }

            static {
                TapEndOfResultsAction tapEndOfResultsAction = new TapEndOfResultsAction();
                DEFAULT_INSTANCE = tapEndOfResultsAction;
                GeneratedMessageLite.registerDefaultInstance(TapEndOfResultsAction.class, tapEndOfResultsAction);
            }

            private TapEndOfResultsAction() {
            }

            public static TapEndOfResultsAction getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static a newBuilder() {
                return (a) DEFAULT_INSTANCE.createBuilder();
            }

            public static TapEndOfResultsAction parseDelimitedFrom(InputStream inputStream) {
                return (TapEndOfResultsAction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static TapEndOfResultsAction parseFrom(ByteBuffer byteBuffer) {
                return (TapEndOfResultsAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<TapEndOfResultsAction> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (s.f23236a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new TapEndOfResultsAction();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0000", (Object[]) null);
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<TapEndOfResultsAction> parser = PARSER;
                        if (parser == null) {
                            synchronized (TapEndOfResultsAction.class) {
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

            public static a newBuilder(TapEndOfResultsAction tapEndOfResultsAction) {
                return (a) DEFAULT_INSTANCE.createBuilder(tapEndOfResultsAction);
            }

            public static TapEndOfResultsAction parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (TapEndOfResultsAction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static TapEndOfResultsAction parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
                return (TapEndOfResultsAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static TapEndOfResultsAction parseFrom(ByteString byteString) {
                return (TapEndOfResultsAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static TapEndOfResultsAction parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
                return (TapEndOfResultsAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static TapEndOfResultsAction parseFrom(byte[] bArr) {
                return (TapEndOfResultsAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static TapEndOfResultsAction parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
                return (TapEndOfResultsAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static TapEndOfResultsAction parseFrom(InputStream inputStream) {
                return (TapEndOfResultsAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static TapEndOfResultsAction parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (TapEndOfResultsAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static TapEndOfResultsAction parseFrom(CodedInputStream codedInputStream) {
                return (TapEndOfResultsAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static TapEndOfResultsAction parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (TapEndOfResultsAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class TapNoResultsAction extends GeneratedMessageLite<TapNoResultsAction, a> implements MessageLiteOrBuilder {
            /* access modifiers changed from: private */
            public static final TapNoResultsAction DEFAULT_INSTANCE;
            private static volatile Parser<TapNoResultsAction> PARSER;

            public static final class a extends GeneratedMessageLite.Builder<TapNoResultsAction, a> implements MessageLiteOrBuilder {
                public a() {
                    super(TapNoResultsAction.DEFAULT_INSTANCE);
                }
            }

            static {
                TapNoResultsAction tapNoResultsAction = new TapNoResultsAction();
                DEFAULT_INSTANCE = tapNoResultsAction;
                GeneratedMessageLite.registerDefaultInstance(TapNoResultsAction.class, tapNoResultsAction);
            }

            private TapNoResultsAction() {
            }

            public static TapNoResultsAction getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static a newBuilder() {
                return (a) DEFAULT_INSTANCE.createBuilder();
            }

            public static TapNoResultsAction parseDelimitedFrom(InputStream inputStream) {
                return (TapNoResultsAction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static TapNoResultsAction parseFrom(ByteBuffer byteBuffer) {
                return (TapNoResultsAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<TapNoResultsAction> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (s.f23236a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new TapNoResultsAction();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0000", (Object[]) null);
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<TapNoResultsAction> parser = PARSER;
                        if (parser == null) {
                            synchronized (TapNoResultsAction.class) {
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

            public static a newBuilder(TapNoResultsAction tapNoResultsAction) {
                return (a) DEFAULT_INSTANCE.createBuilder(tapNoResultsAction);
            }

            public static TapNoResultsAction parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (TapNoResultsAction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static TapNoResultsAction parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
                return (TapNoResultsAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static TapNoResultsAction parseFrom(ByteString byteString) {
                return (TapNoResultsAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static TapNoResultsAction parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
                return (TapNoResultsAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static TapNoResultsAction parseFrom(byte[] bArr) {
                return (TapNoResultsAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static TapNoResultsAction parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
                return (TapNoResultsAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static TapNoResultsAction parseFrom(InputStream inputStream) {
                return (TapNoResultsAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static TapNoResultsAction parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (TapNoResultsAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static TapNoResultsAction parseFrom(CodedInputStream codedInputStream) {
                return (TapNoResultsAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static TapNoResultsAction parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (TapNoResultsAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public enum a {
            SUBMIT(1),
            TAP_NO_RESULTS(2),
            EXIT(3),
            TAP_END_OF_RESULTS(4),
            ACTION_NOT_SET(0);
            

            /* renamed from: a  reason: collision with root package name */
            public final int f21732a;

            /* access modifiers changed from: public */
            a(int i10) {
                this.f21732a = i10;
            }

            public static a forNumber(int i10) {
                if (i10 == 0) {
                    return ACTION_NOT_SET;
                }
                if (i10 == 1) {
                    return SUBMIT;
                }
                if (i10 == 2) {
                    return TAP_NO_RESULTS;
                }
                if (i10 == 3) {
                    return EXIT;
                }
                if (i10 != 4) {
                    return null;
                }
                return TAP_END_OF_RESULTS;
            }

            public int getNumber() {
                return this.f21732a;
            }

            @Deprecated
            public static a valueOf(int i10) {
                return forNumber(i10);
            }
        }

        public static final class b extends GeneratedMessageLite.Builder<Actions, b> implements MessageLiteOrBuilder {
            public b() {
                super(Actions.DEFAULT_INSTANCE);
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
            if (this.actionCase_ == 3) {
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

        /* access modifiers changed from: private */
        public void clearTapEndOfResults() {
            if (this.actionCase_ == 4) {
                this.actionCase_ = 0;
                this.action_ = null;
            }
        }

        /* access modifiers changed from: private */
        public void clearTapNoResults() {
            if (this.actionCase_ == 2) {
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
            if (this.actionCase_ != 3 || this.action_ == ExitAction.getDefaultInstance()) {
                this.action_ = exitAction;
            } else {
                this.action_ = ((ExitAction.a) ExitAction.newBuilder((ExitAction) this.action_).mergeFrom(exitAction)).buildPartial();
            }
            this.actionCase_ = 3;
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

        /* access modifiers changed from: private */
        public void mergeTapEndOfResults(TapEndOfResultsAction tapEndOfResultsAction) {
            tapEndOfResultsAction.getClass();
            if (this.actionCase_ != 4 || this.action_ == TapEndOfResultsAction.getDefaultInstance()) {
                this.action_ = tapEndOfResultsAction;
            } else {
                this.action_ = ((TapEndOfResultsAction.a) TapEndOfResultsAction.newBuilder((TapEndOfResultsAction) this.action_).mergeFrom(tapEndOfResultsAction)).buildPartial();
            }
            this.actionCase_ = 4;
        }

        /* access modifiers changed from: private */
        public void mergeTapNoResults(TapNoResultsAction tapNoResultsAction) {
            tapNoResultsAction.getClass();
            if (this.actionCase_ != 2 || this.action_ == TapNoResultsAction.getDefaultInstance()) {
                this.action_ = tapNoResultsAction;
            } else {
                this.action_ = ((TapNoResultsAction.a) TapNoResultsAction.newBuilder((TapNoResultsAction) this.action_).mergeFrom(tapNoResultsAction)).buildPartial();
            }
            this.actionCase_ = 2;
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
            this.actionCase_ = 3;
        }

        /* access modifiers changed from: private */
        public void setSubmit(SubmitAction submitAction) {
            submitAction.getClass();
            this.action_ = submitAction;
            this.actionCase_ = 1;
        }

        /* access modifiers changed from: private */
        public void setTapEndOfResults(TapEndOfResultsAction tapEndOfResultsAction) {
            tapEndOfResultsAction.getClass();
            this.action_ = tapEndOfResultsAction;
            this.actionCase_ = 4;
        }

        /* access modifiers changed from: private */
        public void setTapNoResults(TapNoResultsAction tapNoResultsAction) {
            tapNoResultsAction.getClass();
            this.action_ = tapNoResultsAction;
            this.actionCase_ = 2;
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (s.f23236a[methodToInvoke.ordinal()]) {
                case 1:
                    return new Actions();
                case 2:
                    return new b();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0001\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000", new Object[]{"action_", "actionCase_", SubmitAction.class, TapNoResultsAction.class, ExitAction.class, TapEndOfResultsAction.class});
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
            if (this.actionCase_ == 3) {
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

        public TapEndOfResultsAction getTapEndOfResults() {
            if (this.actionCase_ == 4) {
                return (TapEndOfResultsAction) this.action_;
            }
            return TapEndOfResultsAction.getDefaultInstance();
        }

        public TapNoResultsAction getTapNoResults() {
            if (this.actionCase_ == 2) {
                return (TapNoResultsAction) this.action_;
            }
            return TapNoResultsAction.getDefaultInstance();
        }

        public boolean hasExit() {
            return this.actionCase_ == 3;
        }

        public boolean hasSubmit() {
            return this.actionCase_ == 1;
        }

        public boolean hasTapEndOfResults() {
            return this.actionCase_ == 4;
        }

        public boolean hasTapNoResults() {
            return this.actionCase_ == 2;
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
        public static final int EMPLOYER_TAB_INITIAL_ITEMS_FIELD_NUMBER = 28;
        public static final int END_OF_RESULTS_BUTTON_FIELD_NUMBER = 14;
        public static final int END_OF_RESULTS_BUTTON_TEXT_FIELD_NUMBER = 15;
        public static final int EVENTS_FIELD_NUMBER = 12;
        public static final int GRID_INITIAL_ITEMS_FIELD_NUMBER = 24;
        public static final int GRID_OPTION_FIELD_NUMBER = 25;
        public static final int HORIZONTAL_INITIAL_ITEMS_FIELD_NUMBER = 17;
        public static final int HORIZONTAL_ITEM_HEADER_FIELD_NUMBER = 19;
        public static final int INITIAL_ITEMS_FIELD_NUMBER = 1;
        public static final int INITIAL_ITEM_HEADER_FIELD_NUMBER = 18;
        public static final int NO_RESULTS_HEADER_BUTTON_TEXT_FIELD_NUMBER = 23;
        public static final int NO_RESULTS_HEADER_TEXT_FIELD_NUMBER = 22;
        public static final int ON_SUBMIT_OVERRIDE_ITEMS_FIELD_NUMBER = 13;
        private static volatile Parser<Rendering> PARSER = null;
        public static final int PAYROLL_TAB_INITIAL_ITEMS_FIELD_NUMBER = 27;
        public static final int PLACEHOLDER_FIELD_NUMBER = 16;
        public static final int POPULAR_TAB_INITIAL_ITEMS_FIELD_NUMBER = 26;
        public static final int SEARCH_API_FIELD_NUMBER = 2;
        public static final int SEARCH_BEHAVIOR_FIELD_NUMBER = 21;
        public static final int SEARCH_NO_RESULTS_BUTTON_FIELD_NUMBER = 5;
        public static final int SEARCH_NO_RESULTS_FIELD_NUMBER = 4;
        public static final int SHOW_NO_RESULTS_HEADER_FIELD_NUMBER = 20;
        public static final int TITLE_FIELD_NUMBER = 3;
        private Internal.ProtobufList<Common$ListItem> employerTabInitialItems_ = GeneratedMessageLite.emptyProtobufList();
        private Common$AttributedLocalizedString endOfResultsButtonText_;
        private Common$ButtonContent endOfResultsButton_;
        private Events events_;
        private Internal.ProtobufList<Common$ListItem> gridInitialItems_ = GeneratedMessageLite.emptyProtobufList();
        private String gridOption_ = "";
        private Internal.ProtobufList<Common$ListItem> horizontalInitialItems_ = GeneratedMessageLite.emptyProtobufList();
        private Common$LocalizedString horizontalItemHeader_;
        private Common$LocalizedString initialItemHeader_;
        private Internal.ProtobufList<Common$ListItem> initialItems_ = GeneratedMessageLite.emptyProtobufList();
        private Common$LocalizedString noResultsHeaderButtonText_;
        private Common$LocalizedString noResultsHeaderText_;
        private Internal.ProtobufList<String> onSubmitOverrideItems_ = GeneratedMessageLite.emptyProtobufList();
        private Internal.ProtobufList<Common$ListItem> payrollTabInitialItems_ = GeneratedMessageLite.emptyProtobufList();
        private Common$LocalizedString placeholder_;
        private Internal.ProtobufList<Common$ListItem> popularTabInitialItems_ = GeneratedMessageLite.emptyProtobufList();
        private SearchAPI searchApi_;
        private int searchBehavior_;
        private Common$ButtonContent searchNoResultsButton_;
        private Common$LocalizedString searchNoResults_;
        private boolean showNoResultsHeader_;
        private Common$LocalizedString title_;

        public static final class Events extends GeneratedMessageLite<Events, a> implements MessageLiteOrBuilder {
            /* access modifiers changed from: private */
            public static final Events DEFAULT_INSTANCE;
            public static final int ON_APPEAR_FIELD_NUMBER = 1;
            public static final int ON_SEARCH_FIELD_NUMBER = 2;
            public static final int ON_SUBMIT_FIELD_NUMBER = 3;
            public static final int ON_SUBMIT_OVERRIDE_FIELD_NUMBER = 5;
            public static final int ON_TAP_END_OF_RESULTS_FIELD_NUMBER = 6;
            public static final int ON_TAP_NO_RESULTS_FIELD_NUMBER = 4;
            private static volatile Parser<Events> PARSER;
            private Internal.ProtobufList<Common$SDKEvent> onAppear_ = GeneratedMessageLite.emptyProtobufList();
            private Common$SDKEvent onSearch_;
            private Common$SDKEvent onSubmitOverride_;
            private Common$SDKEvent onSubmit_;
            private Common$SDKEvent onTapEndOfResults_;
            private Common$SDKEvent onTapNoResults_;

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

            /* access modifiers changed from: private */
            public void clearOnSearch() {
                this.onSearch_ = null;
            }

            /* access modifiers changed from: private */
            public void clearOnSubmit() {
                this.onSubmit_ = null;
            }

            /* access modifiers changed from: private */
            public void clearOnSubmitOverride() {
                this.onSubmitOverride_ = null;
            }

            /* access modifiers changed from: private */
            public void clearOnTapEndOfResults() {
                this.onTapEndOfResults_ = null;
            }

            /* access modifiers changed from: private */
            public void clearOnTapNoResults() {
                this.onTapNoResults_ = null;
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

            /* access modifiers changed from: private */
            public void mergeOnSearch(Common$SDKEvent common$SDKEvent) {
                common$SDKEvent.getClass();
                Common$SDKEvent common$SDKEvent2 = this.onSearch_;
                if (common$SDKEvent2 == null || common$SDKEvent2 == Common$SDKEvent.getDefaultInstance()) {
                    this.onSearch_ = common$SDKEvent;
                } else {
                    this.onSearch_ = (Common$SDKEvent) ((Common$SDKEvent.a) Common$SDKEvent.newBuilder(this.onSearch_).mergeFrom(common$SDKEvent)).buildPartial();
                }
            }

            /* access modifiers changed from: private */
            public void mergeOnSubmit(Common$SDKEvent common$SDKEvent) {
                common$SDKEvent.getClass();
                Common$SDKEvent common$SDKEvent2 = this.onSubmit_;
                if (common$SDKEvent2 == null || common$SDKEvent2 == Common$SDKEvent.getDefaultInstance()) {
                    this.onSubmit_ = common$SDKEvent;
                } else {
                    this.onSubmit_ = (Common$SDKEvent) ((Common$SDKEvent.a) Common$SDKEvent.newBuilder(this.onSubmit_).mergeFrom(common$SDKEvent)).buildPartial();
                }
            }

            /* access modifiers changed from: private */
            public void mergeOnSubmitOverride(Common$SDKEvent common$SDKEvent) {
                common$SDKEvent.getClass();
                Common$SDKEvent common$SDKEvent2 = this.onSubmitOverride_;
                if (common$SDKEvent2 == null || common$SDKEvent2 == Common$SDKEvent.getDefaultInstance()) {
                    this.onSubmitOverride_ = common$SDKEvent;
                } else {
                    this.onSubmitOverride_ = (Common$SDKEvent) ((Common$SDKEvent.a) Common$SDKEvent.newBuilder(this.onSubmitOverride_).mergeFrom(common$SDKEvent)).buildPartial();
                }
            }

            /* access modifiers changed from: private */
            public void mergeOnTapEndOfResults(Common$SDKEvent common$SDKEvent) {
                common$SDKEvent.getClass();
                Common$SDKEvent common$SDKEvent2 = this.onTapEndOfResults_;
                if (common$SDKEvent2 == null || common$SDKEvent2 == Common$SDKEvent.getDefaultInstance()) {
                    this.onTapEndOfResults_ = common$SDKEvent;
                } else {
                    this.onTapEndOfResults_ = (Common$SDKEvent) ((Common$SDKEvent.a) Common$SDKEvent.newBuilder(this.onTapEndOfResults_).mergeFrom(common$SDKEvent)).buildPartial();
                }
            }

            /* access modifiers changed from: private */
            public void mergeOnTapNoResults(Common$SDKEvent common$SDKEvent) {
                common$SDKEvent.getClass();
                Common$SDKEvent common$SDKEvent2 = this.onTapNoResults_;
                if (common$SDKEvent2 == null || common$SDKEvent2 == Common$SDKEvent.getDefaultInstance()) {
                    this.onTapNoResults_ = common$SDKEvent;
                } else {
                    this.onTapNoResults_ = (Common$SDKEvent) ((Common$SDKEvent.a) Common$SDKEvent.newBuilder(this.onTapNoResults_).mergeFrom(common$SDKEvent)).buildPartial();
                }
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

            /* access modifiers changed from: private */
            public void setOnSearch(Common$SDKEvent common$SDKEvent) {
                common$SDKEvent.getClass();
                this.onSearch_ = common$SDKEvent;
            }

            /* access modifiers changed from: private */
            public void setOnSubmit(Common$SDKEvent common$SDKEvent) {
                common$SDKEvent.getClass();
                this.onSubmit_ = common$SDKEvent;
            }

            /* access modifiers changed from: private */
            public void setOnSubmitOverride(Common$SDKEvent common$SDKEvent) {
                common$SDKEvent.getClass();
                this.onSubmitOverride_ = common$SDKEvent;
            }

            /* access modifiers changed from: private */
            public void setOnTapEndOfResults(Common$SDKEvent common$SDKEvent) {
                common$SDKEvent.getClass();
                this.onTapEndOfResults_ = common$SDKEvent;
            }

            /* access modifiers changed from: private */
            public void setOnTapNoResults(Common$SDKEvent common$SDKEvent) {
                common$SDKEvent.getClass();
                this.onTapNoResults_ = common$SDKEvent;
            }

            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (s.f23236a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new Events();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0001\u0000\u0001\u001b\u0002\t\u0003\t\u0004\t\u0005\t\u0006\t", new Object[]{"onAppear_", Common$SDKEvent.class, "onSearch_", "onSubmit_", "onTapNoResults_", "onSubmitOverride_", "onTapEndOfResults_"});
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

            public Common$SDKEvent getOnSearch() {
                Common$SDKEvent common$SDKEvent = this.onSearch_;
                return common$SDKEvent == null ? Common$SDKEvent.getDefaultInstance() : common$SDKEvent;
            }

            public Common$SDKEvent getOnSubmit() {
                Common$SDKEvent common$SDKEvent = this.onSubmit_;
                return common$SDKEvent == null ? Common$SDKEvent.getDefaultInstance() : common$SDKEvent;
            }

            public Common$SDKEvent getOnSubmitOverride() {
                Common$SDKEvent common$SDKEvent = this.onSubmitOverride_;
                return common$SDKEvent == null ? Common$SDKEvent.getDefaultInstance() : common$SDKEvent;
            }

            public Common$SDKEvent getOnTapEndOfResults() {
                Common$SDKEvent common$SDKEvent = this.onTapEndOfResults_;
                return common$SDKEvent == null ? Common$SDKEvent.getDefaultInstance() : common$SDKEvent;
            }

            public Common$SDKEvent getOnTapNoResults() {
                Common$SDKEvent common$SDKEvent = this.onTapNoResults_;
                return common$SDKEvent == null ? Common$SDKEvent.getDefaultInstance() : common$SDKEvent;
            }

            public boolean hasOnSearch() {
                return this.onSearch_ != null;
            }

            public boolean hasOnSubmit() {
                return this.onSubmit_ != null;
            }

            public boolean hasOnSubmitOverride() {
                return this.onSubmitOverride_ != null;
            }

            public boolean hasOnTapEndOfResults() {
                return this.onTapEndOfResults_ != null;
            }

            public boolean hasOnTapNoResults() {
                return this.onTapNoResults_ != null;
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

        public static final class SearchAPI extends GeneratedMessageLite<SearchAPI, a> implements MessageLiteOrBuilder {
            /* access modifiers changed from: private */
            public static final SearchAPI DEFAULT_INSTANCE;
            public static final int EXTRA_HEADERS_FIELD_NUMBER = 4;
            private static volatile Parser<SearchAPI> PARSER = null;
            public static final int POST_BODY_FIELD_NUMBER = 2;
            public static final int POST_BODY_QUERY_REPLACEMENT_TOKEN_FIELD_NUMBER = 3;
            public static final int RESPONSE_RESULTS_JSON_KEY_FIELD_NUMBER = 5;
            public static final int RESPONSE_RESULT_ITEM_KEY_PATH_MAPPING_FIELD_NUMBER = 6;
            public static final int URL_PATH_FIELD_NUMBER = 1;
            private MapFieldLite<String, String> extraHeaders_ = MapFieldLite.emptyMapField();
            private String postBodyQueryReplacementToken_ = "";
            private String postBody_ = "";
            private MapFieldLite<String, String> responseResultItemKeyPathMapping_ = MapFieldLite.emptyMapField();
            private String responseResultsJsonKey_ = "";
            private String urlPath_ = "";

            public static final class a extends GeneratedMessageLite.Builder<SearchAPI, a> implements MessageLiteOrBuilder {
                public a() {
                    super(SearchAPI.DEFAULT_INSTANCE);
                }
            }

            public static final class b {

                /* renamed from: a  reason: collision with root package name */
                public static final MapEntryLite<String, String> f21733a;

                static {
                    WireFormat.FieldType fieldType = WireFormat.FieldType.STRING;
                    f21733a = MapEntryLite.newDefaultInstance(fieldType, "", fieldType, "");
                }
            }

            public static final class c {

                /* renamed from: a  reason: collision with root package name */
                public static final MapEntryLite<String, String> f21734a;

                static {
                    WireFormat.FieldType fieldType = WireFormat.FieldType.STRING;
                    f21734a = MapEntryLite.newDefaultInstance(fieldType, "", fieldType, "");
                }
            }

            static {
                SearchAPI searchAPI = new SearchAPI();
                DEFAULT_INSTANCE = searchAPI;
                GeneratedMessageLite.registerDefaultInstance(SearchAPI.class, searchAPI);
            }

            private SearchAPI() {
            }

            /* access modifiers changed from: private */
            public void clearPostBody() {
                this.postBody_ = getDefaultInstance().getPostBody();
            }

            /* access modifiers changed from: private */
            public void clearPostBodyQueryReplacementToken() {
                this.postBodyQueryReplacementToken_ = getDefaultInstance().getPostBodyQueryReplacementToken();
            }

            /* access modifiers changed from: private */
            public void clearResponseResultsJsonKey() {
                this.responseResultsJsonKey_ = getDefaultInstance().getResponseResultsJsonKey();
            }

            /* access modifiers changed from: private */
            public void clearUrlPath() {
                this.urlPath_ = getDefaultInstance().getUrlPath();
            }

            public static SearchAPI getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            /* access modifiers changed from: private */
            public Map<String, String> getMutableExtraHeadersMap() {
                return internalGetMutableExtraHeaders();
            }

            /* access modifiers changed from: private */
            public Map<String, String> getMutableResponseResultItemKeyPathMappingMap() {
                return internalGetMutableResponseResultItemKeyPathMapping();
            }

            private MapFieldLite<String, String> internalGetExtraHeaders() {
                return this.extraHeaders_;
            }

            private MapFieldLite<String, String> internalGetMutableExtraHeaders() {
                if (!this.extraHeaders_.isMutable()) {
                    this.extraHeaders_ = this.extraHeaders_.mutableCopy();
                }
                return this.extraHeaders_;
            }

            private MapFieldLite<String, String> internalGetMutableResponseResultItemKeyPathMapping() {
                if (!this.responseResultItemKeyPathMapping_.isMutable()) {
                    this.responseResultItemKeyPathMapping_ = this.responseResultItemKeyPathMapping_.mutableCopy();
                }
                return this.responseResultItemKeyPathMapping_;
            }

            private MapFieldLite<String, String> internalGetResponseResultItemKeyPathMapping() {
                return this.responseResultItemKeyPathMapping_;
            }

            public static a newBuilder() {
                return (a) DEFAULT_INSTANCE.createBuilder();
            }

            public static SearchAPI parseDelimitedFrom(InputStream inputStream) {
                return (SearchAPI) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static SearchAPI parseFrom(ByteBuffer byteBuffer) {
                return (SearchAPI) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<SearchAPI> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* access modifiers changed from: private */
            public void setPostBody(String str) {
                str.getClass();
                this.postBody_ = str;
            }

            /* access modifiers changed from: private */
            public void setPostBodyBytes(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.postBody_ = byteString.toStringUtf8();
            }

            /* access modifiers changed from: private */
            public void setPostBodyQueryReplacementToken(String str) {
                str.getClass();
                this.postBodyQueryReplacementToken_ = str;
            }

            /* access modifiers changed from: private */
            public void setPostBodyQueryReplacementTokenBytes(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.postBodyQueryReplacementToken_ = byteString.toStringUtf8();
            }

            /* access modifiers changed from: private */
            public void setResponseResultsJsonKey(String str) {
                str.getClass();
                this.responseResultsJsonKey_ = str;
            }

            /* access modifiers changed from: private */
            public void setResponseResultsJsonKeyBytes(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.responseResultsJsonKey_ = byteString.toStringUtf8();
            }

            /* access modifiers changed from: private */
            public void setUrlPath(String str) {
                str.getClass();
                this.urlPath_ = str;
            }

            /* access modifiers changed from: private */
            public void setUrlPathBytes(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.urlPath_ = byteString.toStringUtf8();
            }

            public boolean containsExtraHeaders(String str) {
                str.getClass();
                return internalGetExtraHeaders().containsKey(str);
            }

            public boolean containsResponseResultItemKeyPathMapping(String str) {
                str.getClass();
                return internalGetResponseResultItemKeyPathMapping().containsKey(str);
            }

            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (s.f23236a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new SearchAPI();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0002\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u00042\u0005Ȉ\u00062", new Object[]{"urlPath_", "postBody_", "postBodyQueryReplacementToken_", "extraHeaders_", b.f21733a, "responseResultsJsonKey_", "responseResultItemKeyPathMapping_", c.f21734a});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<SearchAPI> parser = PARSER;
                        if (parser == null) {
                            synchronized (SearchAPI.class) {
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

            @Deprecated
            public Map<String, String> getExtraHeaders() {
                return getExtraHeadersMap();
            }

            public int getExtraHeadersCount() {
                return internalGetExtraHeaders().size();
            }

            public Map<String, String> getExtraHeadersMap() {
                return Collections.unmodifiableMap(internalGetExtraHeaders());
            }

            public String getExtraHeadersOrDefault(String str, String str2) {
                str.getClass();
                MapFieldLite<String, String> internalGetExtraHeaders = internalGetExtraHeaders();
                if (internalGetExtraHeaders.containsKey(str)) {
                    return internalGetExtraHeaders.get(str);
                }
                return str2;
            }

            public String getExtraHeadersOrThrow(String str) {
                str.getClass();
                MapFieldLite<String, String> internalGetExtraHeaders = internalGetExtraHeaders();
                if (internalGetExtraHeaders.containsKey(str)) {
                    return internalGetExtraHeaders.get(str);
                }
                throw new IllegalArgumentException();
            }

            public String getPostBody() {
                return this.postBody_;
            }

            public ByteString getPostBodyBytes() {
                return ByteString.copyFromUtf8(this.postBody_);
            }

            public String getPostBodyQueryReplacementToken() {
                return this.postBodyQueryReplacementToken_;
            }

            public ByteString getPostBodyQueryReplacementTokenBytes() {
                return ByteString.copyFromUtf8(this.postBodyQueryReplacementToken_);
            }

            @Deprecated
            public Map<String, String> getResponseResultItemKeyPathMapping() {
                return getResponseResultItemKeyPathMappingMap();
            }

            public int getResponseResultItemKeyPathMappingCount() {
                return internalGetResponseResultItemKeyPathMapping().size();
            }

            public Map<String, String> getResponseResultItemKeyPathMappingMap() {
                return Collections.unmodifiableMap(internalGetResponseResultItemKeyPathMapping());
            }

            public String getResponseResultItemKeyPathMappingOrDefault(String str, String str2) {
                str.getClass();
                MapFieldLite<String, String> internalGetResponseResultItemKeyPathMapping = internalGetResponseResultItemKeyPathMapping();
                if (internalGetResponseResultItemKeyPathMapping.containsKey(str)) {
                    return internalGetResponseResultItemKeyPathMapping.get(str);
                }
                return str2;
            }

            public String getResponseResultItemKeyPathMappingOrThrow(String str) {
                str.getClass();
                MapFieldLite<String, String> internalGetResponseResultItemKeyPathMapping = internalGetResponseResultItemKeyPathMapping();
                if (internalGetResponseResultItemKeyPathMapping.containsKey(str)) {
                    return internalGetResponseResultItemKeyPathMapping.get(str);
                }
                throw new IllegalArgumentException();
            }

            public String getResponseResultsJsonKey() {
                return this.responseResultsJsonKey_;
            }

            public ByteString getResponseResultsJsonKeyBytes() {
                return ByteString.copyFromUtf8(this.responseResultsJsonKey_);
            }

            public String getUrlPath() {
                return this.urlPath_;
            }

            public ByteString getUrlPathBytes() {
                return ByteString.copyFromUtf8(this.urlPath_);
            }

            public static a newBuilder(SearchAPI searchAPI) {
                return (a) DEFAULT_INSTANCE.createBuilder(searchAPI);
            }

            public static SearchAPI parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (SearchAPI) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static SearchAPI parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
                return (SearchAPI) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static SearchAPI parseFrom(ByteString byteString) {
                return (SearchAPI) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static SearchAPI parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
                return (SearchAPI) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static SearchAPI parseFrom(byte[] bArr) {
                return (SearchAPI) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static SearchAPI parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
                return (SearchAPI) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static SearchAPI parseFrom(InputStream inputStream) {
                return (SearchAPI) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static SearchAPI parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (SearchAPI) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static SearchAPI parseFrom(CodedInputStream codedInputStream) {
                return (SearchAPI) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static SearchAPI parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (SearchAPI) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class a extends GeneratedMessageLite.Builder<Rendering, a> implements MessageLiteOrBuilder {
            public a() {
                super(Rendering.DEFAULT_INSTANCE);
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
        public void addAllEmployerTabInitialItems(Iterable<? extends Common$ListItem> iterable) {
            ensureEmployerTabInitialItemsIsMutable();
            AbstractMessageLite.addAll(iterable, this.employerTabInitialItems_);
        }

        /* access modifiers changed from: private */
        public void addAllGridInitialItems(Iterable<? extends Common$ListItem> iterable) {
            ensureGridInitialItemsIsMutable();
            AbstractMessageLite.addAll(iterable, this.gridInitialItems_);
        }

        /* access modifiers changed from: private */
        public void addAllHorizontalInitialItems(Iterable<? extends Common$ListItem> iterable) {
            ensureHorizontalInitialItemsIsMutable();
            AbstractMessageLite.addAll(iterable, this.horizontalInitialItems_);
        }

        /* access modifiers changed from: private */
        public void addAllInitialItems(Iterable<? extends Common$ListItem> iterable) {
            ensureInitialItemsIsMutable();
            AbstractMessageLite.addAll(iterable, this.initialItems_);
        }

        /* access modifiers changed from: private */
        public void addAllOnSubmitOverrideItems(Iterable<String> iterable) {
            ensureOnSubmitOverrideItemsIsMutable();
            AbstractMessageLite.addAll(iterable, this.onSubmitOverrideItems_);
        }

        /* access modifiers changed from: private */
        public void addAllPayrollTabInitialItems(Iterable<? extends Common$ListItem> iterable) {
            ensurePayrollTabInitialItemsIsMutable();
            AbstractMessageLite.addAll(iterable, this.payrollTabInitialItems_);
        }

        /* access modifiers changed from: private */
        public void addAllPopularTabInitialItems(Iterable<? extends Common$ListItem> iterable) {
            ensurePopularTabInitialItemsIsMutable();
            AbstractMessageLite.addAll(iterable, this.popularTabInitialItems_);
        }

        /* access modifiers changed from: private */
        public void addEmployerTabInitialItems(Common$ListItem common$ListItem) {
            common$ListItem.getClass();
            ensureEmployerTabInitialItemsIsMutable();
            this.employerTabInitialItems_.add(common$ListItem);
        }

        /* access modifiers changed from: private */
        public void addGridInitialItems(Common$ListItem common$ListItem) {
            common$ListItem.getClass();
            ensureGridInitialItemsIsMutable();
            this.gridInitialItems_.add(common$ListItem);
        }

        /* access modifiers changed from: private */
        public void addHorizontalInitialItems(Common$ListItem common$ListItem) {
            common$ListItem.getClass();
            ensureHorizontalInitialItemsIsMutable();
            this.horizontalInitialItems_.add(common$ListItem);
        }

        /* access modifiers changed from: private */
        public void addInitialItems(Common$ListItem common$ListItem) {
            common$ListItem.getClass();
            ensureInitialItemsIsMutable();
            this.initialItems_.add(common$ListItem);
        }

        /* access modifiers changed from: private */
        public void addOnSubmitOverrideItems(String str) {
            str.getClass();
            ensureOnSubmitOverrideItemsIsMutable();
            this.onSubmitOverrideItems_.add(str);
        }

        /* access modifiers changed from: private */
        public void addOnSubmitOverrideItemsBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            ensureOnSubmitOverrideItemsIsMutable();
            this.onSubmitOverrideItems_.add(byteString.toStringUtf8());
        }

        /* access modifiers changed from: private */
        public void addPayrollTabInitialItems(Common$ListItem common$ListItem) {
            common$ListItem.getClass();
            ensurePayrollTabInitialItemsIsMutable();
            this.payrollTabInitialItems_.add(common$ListItem);
        }

        /* access modifiers changed from: private */
        public void addPopularTabInitialItems(Common$ListItem common$ListItem) {
            common$ListItem.getClass();
            ensurePopularTabInitialItemsIsMutable();
            this.popularTabInitialItems_.add(common$ListItem);
        }

        /* access modifiers changed from: private */
        public void clearEmployerTabInitialItems() {
            this.employerTabInitialItems_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* access modifiers changed from: private */
        public void clearEndOfResultsButton() {
            this.endOfResultsButton_ = null;
        }

        /* access modifiers changed from: private */
        public void clearEndOfResultsButtonText() {
            this.endOfResultsButtonText_ = null;
        }

        /* access modifiers changed from: private */
        public void clearEvents() {
            this.events_ = null;
        }

        /* access modifiers changed from: private */
        public void clearGridInitialItems() {
            this.gridInitialItems_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* access modifiers changed from: private */
        public void clearGridOption() {
            this.gridOption_ = getDefaultInstance().getGridOption();
        }

        /* access modifiers changed from: private */
        public void clearHorizontalInitialItems() {
            this.horizontalInitialItems_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* access modifiers changed from: private */
        public void clearHorizontalItemHeader() {
            this.horizontalItemHeader_ = null;
        }

        /* access modifiers changed from: private */
        public void clearInitialItemHeader() {
            this.initialItemHeader_ = null;
        }

        /* access modifiers changed from: private */
        public void clearInitialItems() {
            this.initialItems_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* access modifiers changed from: private */
        public void clearNoResultsHeaderButtonText() {
            this.noResultsHeaderButtonText_ = null;
        }

        /* access modifiers changed from: private */
        public void clearNoResultsHeaderText() {
            this.noResultsHeaderText_ = null;
        }

        /* access modifiers changed from: private */
        public void clearOnSubmitOverrideItems() {
            this.onSubmitOverrideItems_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* access modifiers changed from: private */
        public void clearPayrollTabInitialItems() {
            this.payrollTabInitialItems_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* access modifiers changed from: private */
        public void clearPlaceholder() {
            this.placeholder_ = null;
        }

        /* access modifiers changed from: private */
        public void clearPopularTabInitialItems() {
            this.popularTabInitialItems_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* access modifiers changed from: private */
        public void clearSearchApi() {
            this.searchApi_ = null;
        }

        /* access modifiers changed from: private */
        public void clearSearchBehavior() {
            this.searchBehavior_ = 0;
        }

        /* access modifiers changed from: private */
        public void clearSearchNoResults() {
            this.searchNoResults_ = null;
        }

        /* access modifiers changed from: private */
        public void clearSearchNoResultsButton() {
            this.searchNoResultsButton_ = null;
        }

        /* access modifiers changed from: private */
        public void clearShowNoResultsHeader() {
            this.showNoResultsHeader_ = false;
        }

        /* access modifiers changed from: private */
        public void clearTitle() {
            this.title_ = null;
        }

        private void ensureEmployerTabInitialItemsIsMutable() {
            Internal.ProtobufList<Common$ListItem> protobufList = this.employerTabInitialItems_;
            if (!protobufList.isModifiable()) {
                this.employerTabInitialItems_ = GeneratedMessageLite.mutableCopy(protobufList);
            }
        }

        private void ensureGridInitialItemsIsMutable() {
            Internal.ProtobufList<Common$ListItem> protobufList = this.gridInitialItems_;
            if (!protobufList.isModifiable()) {
                this.gridInitialItems_ = GeneratedMessageLite.mutableCopy(protobufList);
            }
        }

        private void ensureHorizontalInitialItemsIsMutable() {
            Internal.ProtobufList<Common$ListItem> protobufList = this.horizontalInitialItems_;
            if (!protobufList.isModifiable()) {
                this.horizontalInitialItems_ = GeneratedMessageLite.mutableCopy(protobufList);
            }
        }

        private void ensureInitialItemsIsMutable() {
            Internal.ProtobufList<Common$ListItem> protobufList = this.initialItems_;
            if (!protobufList.isModifiable()) {
                this.initialItems_ = GeneratedMessageLite.mutableCopy(protobufList);
            }
        }

        private void ensureOnSubmitOverrideItemsIsMutable() {
            Internal.ProtobufList<String> protobufList = this.onSubmitOverrideItems_;
            if (!protobufList.isModifiable()) {
                this.onSubmitOverrideItems_ = GeneratedMessageLite.mutableCopy(protobufList);
            }
        }

        private void ensurePayrollTabInitialItemsIsMutable() {
            Internal.ProtobufList<Common$ListItem> protobufList = this.payrollTabInitialItems_;
            if (!protobufList.isModifiable()) {
                this.payrollTabInitialItems_ = GeneratedMessageLite.mutableCopy(protobufList);
            }
        }

        private void ensurePopularTabInitialItemsIsMutable() {
            Internal.ProtobufList<Common$ListItem> protobufList = this.popularTabInitialItems_;
            if (!protobufList.isModifiable()) {
                this.popularTabInitialItems_ = GeneratedMessageLite.mutableCopy(protobufList);
            }
        }

        public static Rendering getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* access modifiers changed from: private */
        public void mergeEndOfResultsButton(Common$ButtonContent common$ButtonContent) {
            common$ButtonContent.getClass();
            Common$ButtonContent common$ButtonContent2 = this.endOfResultsButton_;
            if (common$ButtonContent2 == null || common$ButtonContent2 == Common$ButtonContent.getDefaultInstance()) {
                this.endOfResultsButton_ = common$ButtonContent;
            } else {
                this.endOfResultsButton_ = (Common$ButtonContent) ((Common$ButtonContent.a) Common$ButtonContent.newBuilder(this.endOfResultsButton_).mergeFrom(common$ButtonContent)).buildPartial();
            }
        }

        /* access modifiers changed from: private */
        public void mergeEndOfResultsButtonText(Common$AttributedLocalizedString common$AttributedLocalizedString) {
            common$AttributedLocalizedString.getClass();
            Common$AttributedLocalizedString common$AttributedLocalizedString2 = this.endOfResultsButtonText_;
            if (common$AttributedLocalizedString2 == null || common$AttributedLocalizedString2 == Common$AttributedLocalizedString.getDefaultInstance()) {
                this.endOfResultsButtonText_ = common$AttributedLocalizedString;
            } else {
                this.endOfResultsButtonText_ = (Common$AttributedLocalizedString) ((Common$AttributedLocalizedString.b) Common$AttributedLocalizedString.newBuilder(this.endOfResultsButtonText_).mergeFrom(common$AttributedLocalizedString)).buildPartial();
            }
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
        public void mergeHorizontalItemHeader(Common$LocalizedString common$LocalizedString) {
            common$LocalizedString.getClass();
            Common$LocalizedString common$LocalizedString2 = this.horizontalItemHeader_;
            if (common$LocalizedString2 == null || common$LocalizedString2 == Common$LocalizedString.getDefaultInstance()) {
                this.horizontalItemHeader_ = common$LocalizedString;
            } else {
                this.horizontalItemHeader_ = (Common$LocalizedString) ((Common$LocalizedString.a) Common$LocalizedString.newBuilder(this.horizontalItemHeader_).mergeFrom(common$LocalizedString)).buildPartial();
            }
        }

        /* access modifiers changed from: private */
        public void mergeInitialItemHeader(Common$LocalizedString common$LocalizedString) {
            common$LocalizedString.getClass();
            Common$LocalizedString common$LocalizedString2 = this.initialItemHeader_;
            if (common$LocalizedString2 == null || common$LocalizedString2 == Common$LocalizedString.getDefaultInstance()) {
                this.initialItemHeader_ = common$LocalizedString;
            } else {
                this.initialItemHeader_ = (Common$LocalizedString) ((Common$LocalizedString.a) Common$LocalizedString.newBuilder(this.initialItemHeader_).mergeFrom(common$LocalizedString)).buildPartial();
            }
        }

        /* access modifiers changed from: private */
        public void mergeNoResultsHeaderButtonText(Common$LocalizedString common$LocalizedString) {
            common$LocalizedString.getClass();
            Common$LocalizedString common$LocalizedString2 = this.noResultsHeaderButtonText_;
            if (common$LocalizedString2 == null || common$LocalizedString2 == Common$LocalizedString.getDefaultInstance()) {
                this.noResultsHeaderButtonText_ = common$LocalizedString;
            } else {
                this.noResultsHeaderButtonText_ = (Common$LocalizedString) ((Common$LocalizedString.a) Common$LocalizedString.newBuilder(this.noResultsHeaderButtonText_).mergeFrom(common$LocalizedString)).buildPartial();
            }
        }

        /* access modifiers changed from: private */
        public void mergeNoResultsHeaderText(Common$LocalizedString common$LocalizedString) {
            common$LocalizedString.getClass();
            Common$LocalizedString common$LocalizedString2 = this.noResultsHeaderText_;
            if (common$LocalizedString2 == null || common$LocalizedString2 == Common$LocalizedString.getDefaultInstance()) {
                this.noResultsHeaderText_ = common$LocalizedString;
            } else {
                this.noResultsHeaderText_ = (Common$LocalizedString) ((Common$LocalizedString.a) Common$LocalizedString.newBuilder(this.noResultsHeaderText_).mergeFrom(common$LocalizedString)).buildPartial();
            }
        }

        /* access modifiers changed from: private */
        public void mergePlaceholder(Common$LocalizedString common$LocalizedString) {
            common$LocalizedString.getClass();
            Common$LocalizedString common$LocalizedString2 = this.placeholder_;
            if (common$LocalizedString2 == null || common$LocalizedString2 == Common$LocalizedString.getDefaultInstance()) {
                this.placeholder_ = common$LocalizedString;
            } else {
                this.placeholder_ = (Common$LocalizedString) ((Common$LocalizedString.a) Common$LocalizedString.newBuilder(this.placeholder_).mergeFrom(common$LocalizedString)).buildPartial();
            }
        }

        /* access modifiers changed from: private */
        public void mergeSearchApi(SearchAPI searchAPI) {
            searchAPI.getClass();
            SearchAPI searchAPI2 = this.searchApi_;
            if (searchAPI2 == null || searchAPI2 == SearchAPI.getDefaultInstance()) {
                this.searchApi_ = searchAPI;
            } else {
                this.searchApi_ = (SearchAPI) ((SearchAPI.a) SearchAPI.newBuilder(this.searchApi_).mergeFrom(searchAPI)).buildPartial();
            }
        }

        /* access modifiers changed from: private */
        public void mergeSearchNoResults(Common$LocalizedString common$LocalizedString) {
            common$LocalizedString.getClass();
            Common$LocalizedString common$LocalizedString2 = this.searchNoResults_;
            if (common$LocalizedString2 == null || common$LocalizedString2 == Common$LocalizedString.getDefaultInstance()) {
                this.searchNoResults_ = common$LocalizedString;
            } else {
                this.searchNoResults_ = (Common$LocalizedString) ((Common$LocalizedString.a) Common$LocalizedString.newBuilder(this.searchNoResults_).mergeFrom(common$LocalizedString)).buildPartial();
            }
        }

        /* access modifiers changed from: private */
        public void mergeSearchNoResultsButton(Common$ButtonContent common$ButtonContent) {
            common$ButtonContent.getClass();
            Common$ButtonContent common$ButtonContent2 = this.searchNoResultsButton_;
            if (common$ButtonContent2 == null || common$ButtonContent2 == Common$ButtonContent.getDefaultInstance()) {
                this.searchNoResultsButton_ = common$ButtonContent;
            } else {
                this.searchNoResultsButton_ = (Common$ButtonContent) ((Common$ButtonContent.a) Common$ButtonContent.newBuilder(this.searchNoResultsButton_).mergeFrom(common$ButtonContent)).buildPartial();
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
        public void removeEmployerTabInitialItems(int i10) {
            ensureEmployerTabInitialItemsIsMutable();
            this.employerTabInitialItems_.remove(i10);
        }

        /* access modifiers changed from: private */
        public void removeGridInitialItems(int i10) {
            ensureGridInitialItemsIsMutable();
            this.gridInitialItems_.remove(i10);
        }

        /* access modifiers changed from: private */
        public void removeHorizontalInitialItems(int i10) {
            ensureHorizontalInitialItemsIsMutable();
            this.horizontalInitialItems_.remove(i10);
        }

        /* access modifiers changed from: private */
        public void removeInitialItems(int i10) {
            ensureInitialItemsIsMutable();
            this.initialItems_.remove(i10);
        }

        /* access modifiers changed from: private */
        public void removePayrollTabInitialItems(int i10) {
            ensurePayrollTabInitialItemsIsMutable();
            this.payrollTabInitialItems_.remove(i10);
        }

        /* access modifiers changed from: private */
        public void removePopularTabInitialItems(int i10) {
            ensurePopularTabInitialItemsIsMutable();
            this.popularTabInitialItems_.remove(i10);
        }

        /* access modifiers changed from: private */
        public void setEmployerTabInitialItems(int i10, Common$ListItem common$ListItem) {
            common$ListItem.getClass();
            ensureEmployerTabInitialItemsIsMutable();
            this.employerTabInitialItems_.set(i10, common$ListItem);
        }

        /* access modifiers changed from: private */
        public void setEndOfResultsButton(Common$ButtonContent common$ButtonContent) {
            common$ButtonContent.getClass();
            this.endOfResultsButton_ = common$ButtonContent;
        }

        /* access modifiers changed from: private */
        public void setEndOfResultsButtonText(Common$AttributedLocalizedString common$AttributedLocalizedString) {
            common$AttributedLocalizedString.getClass();
            this.endOfResultsButtonText_ = common$AttributedLocalizedString;
        }

        /* access modifiers changed from: private */
        public void setEvents(Events events) {
            events.getClass();
            this.events_ = events;
        }

        /* access modifiers changed from: private */
        public void setGridInitialItems(int i10, Common$ListItem common$ListItem) {
            common$ListItem.getClass();
            ensureGridInitialItemsIsMutable();
            this.gridInitialItems_.set(i10, common$ListItem);
        }

        /* access modifiers changed from: private */
        public void setGridOption(String str) {
            str.getClass();
            this.gridOption_ = str;
        }

        /* access modifiers changed from: private */
        public void setGridOptionBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.gridOption_ = byteString.toStringUtf8();
        }

        /* access modifiers changed from: private */
        public void setHorizontalInitialItems(int i10, Common$ListItem common$ListItem) {
            common$ListItem.getClass();
            ensureHorizontalInitialItemsIsMutable();
            this.horizontalInitialItems_.set(i10, common$ListItem);
        }

        /* access modifiers changed from: private */
        public void setHorizontalItemHeader(Common$LocalizedString common$LocalizedString) {
            common$LocalizedString.getClass();
            this.horizontalItemHeader_ = common$LocalizedString;
        }

        /* access modifiers changed from: private */
        public void setInitialItemHeader(Common$LocalizedString common$LocalizedString) {
            common$LocalizedString.getClass();
            this.initialItemHeader_ = common$LocalizedString;
        }

        /* access modifiers changed from: private */
        public void setInitialItems(int i10, Common$ListItem common$ListItem) {
            common$ListItem.getClass();
            ensureInitialItemsIsMutable();
            this.initialItems_.set(i10, common$ListItem);
        }

        /* access modifiers changed from: private */
        public void setNoResultsHeaderButtonText(Common$LocalizedString common$LocalizedString) {
            common$LocalizedString.getClass();
            this.noResultsHeaderButtonText_ = common$LocalizedString;
        }

        /* access modifiers changed from: private */
        public void setNoResultsHeaderText(Common$LocalizedString common$LocalizedString) {
            common$LocalizedString.getClass();
            this.noResultsHeaderText_ = common$LocalizedString;
        }

        /* access modifiers changed from: private */
        public void setOnSubmitOverrideItems(int i10, String str) {
            str.getClass();
            ensureOnSubmitOverrideItemsIsMutable();
            this.onSubmitOverrideItems_.set(i10, str);
        }

        /* access modifiers changed from: private */
        public void setPayrollTabInitialItems(int i10, Common$ListItem common$ListItem) {
            common$ListItem.getClass();
            ensurePayrollTabInitialItemsIsMutable();
            this.payrollTabInitialItems_.set(i10, common$ListItem);
        }

        /* access modifiers changed from: private */
        public void setPlaceholder(Common$LocalizedString common$LocalizedString) {
            common$LocalizedString.getClass();
            this.placeholder_ = common$LocalizedString;
        }

        /* access modifiers changed from: private */
        public void setPopularTabInitialItems(int i10, Common$ListItem common$ListItem) {
            common$ListItem.getClass();
            ensurePopularTabInitialItemsIsMutable();
            this.popularTabInitialItems_.set(i10, common$ListItem);
        }

        /* access modifiers changed from: private */
        public void setSearchApi(SearchAPI searchAPI) {
            searchAPI.getClass();
            this.searchApi_ = searchAPI;
        }

        /* access modifiers changed from: private */
        public void setSearchBehavior(m2 m2Var) {
            this.searchBehavior_ = m2Var.getNumber();
        }

        /* access modifiers changed from: private */
        public void setSearchBehaviorValue(int i10) {
            this.searchBehavior_ = i10;
        }

        /* access modifiers changed from: private */
        public void setSearchNoResults(Common$LocalizedString common$LocalizedString) {
            common$LocalizedString.getClass();
            this.searchNoResults_ = common$LocalizedString;
        }

        /* access modifiers changed from: private */
        public void setSearchNoResultsButton(Common$ButtonContent common$ButtonContent) {
            common$ButtonContent.getClass();
            this.searchNoResultsButton_ = common$ButtonContent;
        }

        /* access modifiers changed from: private */
        public void setShowNoResultsHeader(boolean z10) {
            this.showNoResultsHeader_ = z10;
        }

        /* access modifiers changed from: private */
        public void setTitle(Common$LocalizedString common$LocalizedString) {
            common$LocalizedString.getClass();
            this.title_ = common$LocalizedString;
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Class<Common$ListItem> cls = Common$ListItem.class;
            switch (s.f23236a[methodToInvoke.ordinal()]) {
                case 1:
                    return new Rendering();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0016\u0000\u0000\u0001\u001c\u0016\u0000\u0007\u0000\u0001\u001b\u0002\t\u0003\t\u0004\t\u0005\t\f\t\rȚ\u000e\t\u000f\t\u0010\t\u0011\u001b\u0012\t\u0013\t\u0014\u0007\u0015\f\u0016\t\u0017\t\u0018\u001b\u0019Ȉ\u001a\u001b\u001b\u001b\u001c\u001b", new Object[]{"initialItems_", cls, "searchApi_", "title_", "searchNoResults_", "searchNoResultsButton_", "events_", "onSubmitOverrideItems_", "endOfResultsButton_", "endOfResultsButtonText_", "placeholder_", "horizontalInitialItems_", cls, "initialItemHeader_", "horizontalItemHeader_", "showNoResultsHeader_", "searchBehavior_", "noResultsHeaderText_", "noResultsHeaderButtonText_", "gridInitialItems_", cls, "gridOption_", "popularTabInitialItems_", cls, "payrollTabInitialItems_", cls, "employerTabInitialItems_", cls});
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

        public Common$ListItem getEmployerTabInitialItems(int i10) {
            return this.employerTabInitialItems_.get(i10);
        }

        public int getEmployerTabInitialItemsCount() {
            return this.employerTabInitialItems_.size();
        }

        public List<Common$ListItem> getEmployerTabInitialItemsList() {
            return this.employerTabInitialItems_;
        }

        public g2 getEmployerTabInitialItemsOrBuilder(int i10) {
            return this.employerTabInitialItems_.get(i10);
        }

        public List<? extends g2> getEmployerTabInitialItemsOrBuilderList() {
            return this.employerTabInitialItems_;
        }

        public Common$ButtonContent getEndOfResultsButton() {
            Common$ButtonContent common$ButtonContent = this.endOfResultsButton_;
            return common$ButtonContent == null ? Common$ButtonContent.getDefaultInstance() : common$ButtonContent;
        }

        public Common$AttributedLocalizedString getEndOfResultsButtonText() {
            Common$AttributedLocalizedString common$AttributedLocalizedString = this.endOfResultsButtonText_;
            return common$AttributedLocalizedString == null ? Common$AttributedLocalizedString.getDefaultInstance() : common$AttributedLocalizedString;
        }

        public Events getEvents() {
            Events events = this.events_;
            return events == null ? Events.getDefaultInstance() : events;
        }

        public Common$ListItem getGridInitialItems(int i10) {
            return this.gridInitialItems_.get(i10);
        }

        public int getGridInitialItemsCount() {
            return this.gridInitialItems_.size();
        }

        public List<Common$ListItem> getGridInitialItemsList() {
            return this.gridInitialItems_;
        }

        public g2 getGridInitialItemsOrBuilder(int i10) {
            return this.gridInitialItems_.get(i10);
        }

        public List<? extends g2> getGridInitialItemsOrBuilderList() {
            return this.gridInitialItems_;
        }

        public String getGridOption() {
            return this.gridOption_;
        }

        public ByteString getGridOptionBytes() {
            return ByteString.copyFromUtf8(this.gridOption_);
        }

        public Common$ListItem getHorizontalInitialItems(int i10) {
            return this.horizontalInitialItems_.get(i10);
        }

        public int getHorizontalInitialItemsCount() {
            return this.horizontalInitialItems_.size();
        }

        public List<Common$ListItem> getHorizontalInitialItemsList() {
            return this.horizontalInitialItems_;
        }

        public g2 getHorizontalInitialItemsOrBuilder(int i10) {
            return this.horizontalInitialItems_.get(i10);
        }

        public List<? extends g2> getHorizontalInitialItemsOrBuilderList() {
            return this.horizontalInitialItems_;
        }

        public Common$LocalizedString getHorizontalItemHeader() {
            Common$LocalizedString common$LocalizedString = this.horizontalItemHeader_;
            return common$LocalizedString == null ? Common$LocalizedString.getDefaultInstance() : common$LocalizedString;
        }

        public Common$LocalizedString getInitialItemHeader() {
            Common$LocalizedString common$LocalizedString = this.initialItemHeader_;
            return common$LocalizedString == null ? Common$LocalizedString.getDefaultInstance() : common$LocalizedString;
        }

        public Common$ListItem getInitialItems(int i10) {
            return this.initialItems_.get(i10);
        }

        public int getInitialItemsCount() {
            return this.initialItems_.size();
        }

        public List<Common$ListItem> getInitialItemsList() {
            return this.initialItems_;
        }

        public g2 getInitialItemsOrBuilder(int i10) {
            return this.initialItems_.get(i10);
        }

        public List<? extends g2> getInitialItemsOrBuilderList() {
            return this.initialItems_;
        }

        public Common$LocalizedString getNoResultsHeaderButtonText() {
            Common$LocalizedString common$LocalizedString = this.noResultsHeaderButtonText_;
            return common$LocalizedString == null ? Common$LocalizedString.getDefaultInstance() : common$LocalizedString;
        }

        public Common$LocalizedString getNoResultsHeaderText() {
            Common$LocalizedString common$LocalizedString = this.noResultsHeaderText_;
            return common$LocalizedString == null ? Common$LocalizedString.getDefaultInstance() : common$LocalizedString;
        }

        public String getOnSubmitOverrideItems(int i10) {
            return this.onSubmitOverrideItems_.get(i10);
        }

        public ByteString getOnSubmitOverrideItemsBytes(int i10) {
            return ByteString.copyFromUtf8(this.onSubmitOverrideItems_.get(i10));
        }

        public int getOnSubmitOverrideItemsCount() {
            return this.onSubmitOverrideItems_.size();
        }

        public List<String> getOnSubmitOverrideItemsList() {
            return this.onSubmitOverrideItems_;
        }

        public Common$ListItem getPayrollTabInitialItems(int i10) {
            return this.payrollTabInitialItems_.get(i10);
        }

        public int getPayrollTabInitialItemsCount() {
            return this.payrollTabInitialItems_.size();
        }

        public List<Common$ListItem> getPayrollTabInitialItemsList() {
            return this.payrollTabInitialItems_;
        }

        public g2 getPayrollTabInitialItemsOrBuilder(int i10) {
            return this.payrollTabInitialItems_.get(i10);
        }

        public List<? extends g2> getPayrollTabInitialItemsOrBuilderList() {
            return this.payrollTabInitialItems_;
        }

        public Common$LocalizedString getPlaceholder() {
            Common$LocalizedString common$LocalizedString = this.placeholder_;
            return common$LocalizedString == null ? Common$LocalizedString.getDefaultInstance() : common$LocalizedString;
        }

        public Common$ListItem getPopularTabInitialItems(int i10) {
            return this.popularTabInitialItems_.get(i10);
        }

        public int getPopularTabInitialItemsCount() {
            return this.popularTabInitialItems_.size();
        }

        public List<Common$ListItem> getPopularTabInitialItemsList() {
            return this.popularTabInitialItems_;
        }

        public g2 getPopularTabInitialItemsOrBuilder(int i10) {
            return this.popularTabInitialItems_.get(i10);
        }

        public List<? extends g2> getPopularTabInitialItemsOrBuilderList() {
            return this.popularTabInitialItems_;
        }

        public SearchAPI getSearchApi() {
            SearchAPI searchAPI = this.searchApi_;
            return searchAPI == null ? SearchAPI.getDefaultInstance() : searchAPI;
        }

        public m2 getSearchBehavior() {
            m2 forNumber = m2.forNumber(this.searchBehavior_);
            if (forNumber == null) {
                return m2.UNRECOGNIZED;
            }
            return forNumber;
        }

        public int getSearchBehaviorValue() {
            return this.searchBehavior_;
        }

        public Common$LocalizedString getSearchNoResults() {
            Common$LocalizedString common$LocalizedString = this.searchNoResults_;
            return common$LocalizedString == null ? Common$LocalizedString.getDefaultInstance() : common$LocalizedString;
        }

        public Common$ButtonContent getSearchNoResultsButton() {
            Common$ButtonContent common$ButtonContent = this.searchNoResultsButton_;
            return common$ButtonContent == null ? Common$ButtonContent.getDefaultInstance() : common$ButtonContent;
        }

        public boolean getShowNoResultsHeader() {
            return this.showNoResultsHeader_;
        }

        public Common$LocalizedString getTitle() {
            Common$LocalizedString common$LocalizedString = this.title_;
            return common$LocalizedString == null ? Common$LocalizedString.getDefaultInstance() : common$LocalizedString;
        }

        public boolean hasEndOfResultsButton() {
            return this.endOfResultsButton_ != null;
        }

        public boolean hasEndOfResultsButtonText() {
            return this.endOfResultsButtonText_ != null;
        }

        public boolean hasEvents() {
            return this.events_ != null;
        }

        public boolean hasHorizontalItemHeader() {
            return this.horizontalItemHeader_ != null;
        }

        public boolean hasInitialItemHeader() {
            return this.initialItemHeader_ != null;
        }

        public boolean hasNoResultsHeaderButtonText() {
            return this.noResultsHeaderButtonText_ != null;
        }

        public boolean hasNoResultsHeaderText() {
            return this.noResultsHeaderText_ != null;
        }

        public boolean hasPlaceholder() {
            return this.placeholder_ != null;
        }

        public boolean hasSearchApi() {
            return this.searchApi_ != null;
        }

        public boolean hasSearchNoResults() {
            return this.searchNoResults_ != null;
        }

        public boolean hasSearchNoResultsButton() {
            return this.searchNoResultsButton_ != null;
        }

        public boolean hasTitle() {
            return this.title_ != null;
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

        /* access modifiers changed from: private */
        public void addEmployerTabInitialItems(int i10, Common$ListItem common$ListItem) {
            common$ListItem.getClass();
            ensureEmployerTabInitialItemsIsMutable();
            this.employerTabInitialItems_.add(i10, common$ListItem);
        }

        /* access modifiers changed from: private */
        public void addGridInitialItems(int i10, Common$ListItem common$ListItem) {
            common$ListItem.getClass();
            ensureGridInitialItemsIsMutable();
            this.gridInitialItems_.add(i10, common$ListItem);
        }

        /* access modifiers changed from: private */
        public void addHorizontalInitialItems(int i10, Common$ListItem common$ListItem) {
            common$ListItem.getClass();
            ensureHorizontalInitialItemsIsMutable();
            this.horizontalInitialItems_.add(i10, common$ListItem);
        }

        /* access modifiers changed from: private */
        public void addInitialItems(int i10, Common$ListItem common$ListItem) {
            common$ListItem.getClass();
            ensureInitialItemsIsMutable();
            this.initialItems_.add(i10, common$ListItem);
        }

        /* access modifiers changed from: private */
        public void addPayrollTabInitialItems(int i10, Common$ListItem common$ListItem) {
            common$ListItem.getClass();
            ensurePayrollTabInitialItemsIsMutable();
            this.payrollTabInitialItems_.add(i10, common$ListItem);
        }

        /* access modifiers changed from: private */
        public void addPopularTabInitialItems(int i10, Common$ListItem common$ListItem) {
            common$ListItem.getClass();
            ensurePopularTabInitialItemsIsMutable();
            this.popularTabInitialItems_.add(i10, common$ListItem);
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

    public static final class a extends GeneratedMessageLite.Builder<BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane, a> implements MessageLiteOrBuilder {
        public a() {
            super(BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane.DEFAULT_INSTANCE);
        }
    }

    static {
        BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane betaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane = new BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane();
        DEFAULT_INSTANCE = betaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane;
        GeneratedMessageLite.registerDefaultInstance(BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane.class, betaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane);
    }

    private BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane() {
    }

    public static BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane parseDelimitedFrom(InputStream inputStream) {
        return (BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane parseFrom(ByteBuffer byteBuffer) {
        return (BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (s.f23236a[methodToInvoke.ordinal()]) {
            case 1:
                return new BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0000", (Object[]) null);
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane> parser = PARSER;
                if (parser == null) {
                    synchronized (BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane.class) {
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

    public static a newBuilder(BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane betaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane) {
        return (a) DEFAULT_INSTANCE.createBuilder(betaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane);
    }

    public static BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane parseFrom(ByteString byteString) {
        return (BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane parseFrom(byte[] bArr) {
        return (BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane parseFrom(InputStream inputStream) {
        return (BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane parseFrom(CodedInputStream codedInputStream) {
        return (BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
