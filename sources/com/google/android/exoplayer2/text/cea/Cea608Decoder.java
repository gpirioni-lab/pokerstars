package com.google.android.exoplayer2.text.cea;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.text.SubtitleInputBuffer;
import com.google.android.exoplayer2.text.SubtitleOutputBuffer;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.common.base.Ascii;
import com.plaid.internal.f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.sf.scuba.smartcards.ISO7816;

@Deprecated
public final class Cea608Decoder extends CeaDecoder {
    private static final int[] BASIC_CHARACTER_SET = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, f.SDK_ASSET_ILLUSTRATION_ACCOUNT_NUMBER_SEARCH_CIRCLE_VALUE, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, f.SDK_ASSET_ILLUSTRATION_INFOCARD_BANKSTATEMENT_VALUE, 93, f.SDK_ASSET_ILLUSTRATION_MD_ERROR_ATTEMPT_01_VALUE, f.SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_ACCOUNT_NUMBER_SEARCH_VALUE, f.SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_ROUTING_NUMBER_SEARCH_VALUE, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, f.SDK_ASSET_ILLUSTRATION_EXIT_VALUE, f.SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_INSTITUTION_LINK_VALUE, 209, f.SDK_ASSET_ILLUSTRATION_PLAID_LOGO_NAVBAR_VALUE, 9632};
    private static final int CC_FIELD_FLAG = 1;
    private static final byte CC_IMPLICIT_DATA_HEADER = -4;
    private static final int CC_MODE_PAINT_ON = 3;
    private static final int CC_MODE_POP_ON = 2;
    private static final int CC_MODE_ROLL_UP = 1;
    private static final int CC_MODE_UNKNOWN = 0;
    private static final int CC_TYPE_FLAG = 2;
    private static final int CC_VALID_FLAG = 4;
    private static final int[] COLUMN_INDICES = {0, 4, 8, 12, 16, 20, 24, 28};
    private static final byte CTRL_BACKSPACE = 33;
    private static final byte CTRL_CARRIAGE_RETURN = 45;
    private static final byte CTRL_DELETE_TO_END_OF_ROW = 36;
    private static final byte CTRL_END_OF_CAPTION = 47;
    private static final byte CTRL_ERASE_DISPLAYED_MEMORY = 44;
    private static final byte CTRL_ERASE_NON_DISPLAYED_MEMORY = 46;
    private static final byte CTRL_RESUME_CAPTION_LOADING = 32;
    private static final byte CTRL_RESUME_DIRECT_CAPTIONING = 41;
    private static final byte CTRL_RESUME_TEXT_DISPLAY = 43;
    private static final byte CTRL_ROLL_UP_CAPTIONS_2_ROWS = 37;
    private static final byte CTRL_ROLL_UP_CAPTIONS_3_ROWS = 38;
    private static final byte CTRL_ROLL_UP_CAPTIONS_4_ROWS = 39;
    private static final byte CTRL_TEXT_RESTART = 42;
    private static final int DEFAULT_CAPTIONS_ROW_COUNT = 4;
    public static final long MIN_DATA_CHANNEL_TIMEOUT_MS = 16000;
    private static final int NTSC_CC_CHANNEL_1 = 0;
    private static final int NTSC_CC_CHANNEL_2 = 1;
    private static final int NTSC_CC_FIELD_1 = 0;
    private static final int NTSC_CC_FIELD_2 = 1;
    private static final boolean[] ODD_PARITY_BYTE_TABLE = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};
    private static final int[] ROW_INDICES = {11, 1, 3, 12, 14, 5, 7, 9};
    private static final int[] SPECIAL_CHARACTER_SET = {f.SDK_ASSET_ILLUSTRATION_NETWORK_SWITCH_VALUE, f.SDK_ASSET_ILLUSTRATION_PLAID_LOGO_NAVBAR_DARK_APPEARANCE_VALUE, 189, f.SDK_ASSET_ILLUSTRATION_MD_ERROR_ATTEMPT_2_NEW_VALUE, 8482, f.SDK_ASSET_ILLUSTRATION_SUPPORT_VALUE, f.SDK_ASSET_ILLUSTRATION_PAYWITHPLAID_LOGO_VALUE, 9834, 224, 32, f.SDK_ASSET_ILLUSTRATION_FIRST_DEPOSIT_CIRCLE_VALUE, f.SDK_ASSET_ILLUSTRATION_BALANCE_BEAM_01_CIRCLE_VALUE, f.SDK_ASSET_ILLUSTRATION_INFOCARD_PAYSTUB_VALUE, f.SDK_ASSET_ILLUSTRATION_MD_ERROR_ATTEMPT_02_VALUE, f.SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_BALANCE_BEAM_01_VALUE, f.SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_SECOND_DEPOSIT_VALUE};
    private static final int[] SPECIAL_ES_FR_CHARACTER_SET = {f.SDK_ASSET_ILLUSTRATION_WARNING_EXIT_SPOT_2_VALUE, 201, 211, f.SDK_ASSET_ICON_QUESTION_VALUE, f.SDK_ASSET_ICON_SHIELD_CAUTION_VALUE, f.SDK_ASSET_ILLUSTRATION_ROUTING_NUMBER_CONFIRMED_CIRCLE_VALUE, 8216, f.SDK_ASSET_ILLUSTRATION_WARNING_EXIT_SPOT_VALUE, 42, 39, 8212, f.SDK_ASSET_HEADER_CARD_COLLECT_VALUE, 8480, 8226, 8220, 8221, 192, f.SDK_ASSET_ICON_EXTERNAL_VALUE, f.SDK_ASSET_ICON_CANCEL_VALUE, 200, 202, 203, f.SDK_ASSET_ILLUSTRATION_INSTITUTION_LINK_CIRCLE_VALUE, 206, 207, f.SDK_ASSET_ILLUSTRATION_MD_ERROR_ATTEMPT_03_VALUE, f.SDK_ASSET_ICON_OVERRIDE_VALUE, f.SDK_ASSET_ICON_PROGRESS_VALUE, f.SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_ROUTING_NUMBER_CONFIRMED_VALUE, f.SDK_ASSET_ICON_REJECTED_REC_VALUE, f.SDK_ASSET_ILLUSTRATION_CONSENT_HEADER_WEB3_VALUE, f.SDK_ASSET_ILLUSTRATION_ATOMIC_LOGO_VALUE};
    private static final int[] SPECIAL_PT_DE_CHARACTER_SET = {f.SDK_ASSET_ICON_ALERT_WARNING_VALUE, f.SDK_ASSET_ILLUSTRATION_BALANCE_BEAM_02_CIRCLE_VALUE, 205, 204, f.SDK_ASSET_ILLUSTRATION_INSTITUTION_TRANSFER_CIRCLE_VALUE, 210, f.SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_ACCOUNT_NUMBER_CONFIRMED_VALUE, f.SDK_ASSET_ICON_PAUSE_VALUE, f.SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_BALANCE_BEAM_02_VALUE, 123, 125, 92, 94, 95, 124, 126, f.SDK_ASSET_ICON_ARROW_DOWN_VALUE, f.SDK_ASSET_ILLUSTRATION_BUBBLES_QUESTION_VALUE, f.SDK_ASSET_ICON_PIN_VALUE, f.SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_FIRST_DEPOSIT_VALUE, 223, f.SDK_ASSET_INCOME_2_112_VALUE, f.SDK_ASSET_ILLUSTRATION_SIGNIN_HEADER_VALUE, 9474, f.SDK_ASSET_ICON_ARROW_RIGHT_DOWN_VALUE, f.SDK_ASSET_ILLUSTRATION_DEBITCARD_OVERLAY_INSTITUTION_VALUE, 216, f.SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_INSTITUTION_TRANSFER_VALUE, 9484, 9488, 9492, 9496};
    /* access modifiers changed from: private */
    public static final int[] STYLE_COLORS = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};
    private static final int STYLE_ITALICS = 7;
    private static final int STYLE_UNCHANGED = 8;
    private static final String TAG = "Cea608Decoder";
    private int captionMode;
    private int captionRowCount;
    private final ParsableByteArray ccData = new ParsableByteArray();
    private final ArrayList<CueBuilder> cueBuilders = new ArrayList<>();
    @Nullable
    private List<Cue> cues;
    private int currentChannel = 0;
    private CueBuilder currentCueBuilder = new CueBuilder(0, 4);
    private boolean isCaptionValid;
    private boolean isInCaptionService;
    private long lastCueUpdateUs;
    @Nullable
    private List<Cue> lastCues;
    private final int packetLength;
    private byte repeatableControlCc1;
    private byte repeatableControlCc2;
    private boolean repeatableControlSet;
    private final int selectedChannel;
    private final int selectedField;
    private final long validDataChannelTimeoutUs;

    private static final class CueBuilder {
        private static final int BASE_ROW = 15;
        private static final int SCREEN_CHARWIDTH = 32;
        private int captionMode;
        private int captionRowCount;
        private final StringBuilder captionStringBuilder = new StringBuilder();
        private final List<CueStyle> cueStyles = new ArrayList();
        /* access modifiers changed from: private */
        public int indent;
        private final List<SpannableString> rolledUpCaptions = new ArrayList();
        /* access modifiers changed from: private */
        public int row;
        /* access modifiers changed from: private */
        public int tabOffset;

        private static class CueStyle {
            public int start;
            public final int style;
            public final boolean underline;

            public CueStyle(int i10, boolean z10, int i11) {
                this.style = i10;
                this.underline = z10;
                this.start = i11;
            }
        }

        public CueBuilder(int i10, int i11) {
            reset(i10);
            this.captionRowCount = i11;
        }

        private SpannableString buildCurrentLine() {
            int i10;
            boolean z10;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.captionStringBuilder);
            int length = spannableStringBuilder.length();
            int i11 = 0;
            int i12 = -1;
            int i13 = -1;
            int i14 = 0;
            int i15 = -1;
            int i16 = -1;
            boolean z11 = false;
            while (i11 < this.cueStyles.size()) {
                CueStyle cueStyle = this.cueStyles.get(i11);
                boolean z12 = cueStyle.underline;
                int i17 = cueStyle.style;
                if (i17 != 8) {
                    if (i17 == 7) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (i17 != 7) {
                        i16 = Cea608Decoder.STYLE_COLORS[i17];
                    }
                    z11 = z10;
                }
                int i18 = cueStyle.start;
                i11++;
                if (i11 < this.cueStyles.size()) {
                    i10 = this.cueStyles.get(i11).start;
                } else {
                    i10 = length;
                }
                if (i18 != i10) {
                    if (i12 != -1 && !z12) {
                        setUnderlineSpan(spannableStringBuilder, i12, i18);
                        i12 = -1;
                    } else if (i12 == -1 && z12) {
                        i12 = i18;
                    }
                    if (i13 != -1 && !z11) {
                        setItalicSpan(spannableStringBuilder, i13, i18);
                        i13 = -1;
                    } else if (i13 == -1 && z11) {
                        i13 = i18;
                    }
                    if (i16 != i15) {
                        setColorSpan(spannableStringBuilder, i14, i18, i15);
                        i15 = i16;
                        i14 = i18;
                    }
                }
            }
            if (!(i12 == -1 || i12 == length)) {
                setUnderlineSpan(spannableStringBuilder, i12, length);
            }
            if (!(i13 == -1 || i13 == length)) {
                setItalicSpan(spannableStringBuilder, i13, length);
            }
            if (i14 != length) {
                setColorSpan(spannableStringBuilder, i14, length, i15);
            }
            return new SpannableString(spannableStringBuilder);
        }

        private static void setColorSpan(SpannableStringBuilder spannableStringBuilder, int i10, int i11, int i12) {
            if (i12 != -1) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(i12), i10, i11, 33);
            }
        }

        private static void setItalicSpan(SpannableStringBuilder spannableStringBuilder, int i10, int i11) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i10, i11, 33);
        }

        private static void setUnderlineSpan(SpannableStringBuilder spannableStringBuilder, int i10, int i11) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i10, i11, 33);
        }

        public void append(char c10) {
            if (this.captionStringBuilder.length() < 32) {
                this.captionStringBuilder.append(c10);
            }
        }

        public void backspace() {
            int length = this.captionStringBuilder.length();
            if (length > 0) {
                this.captionStringBuilder.delete(length - 1, length);
                int size = this.cueStyles.size() - 1;
                while (size >= 0) {
                    CueStyle cueStyle = this.cueStyles.get(size);
                    int i10 = cueStyle.start;
                    if (i10 == length) {
                        cueStyle.start = i10 - 1;
                        size--;
                    } else {
                        return;
                    }
                }
            }
        }

        @Nullable
        public Cue build(int i10) {
            float f10;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i11 = 0; i11 < this.rolledUpCaptions.size(); i11++) {
                spannableStringBuilder.append(this.rolledUpCaptions.get(i11));
                spannableStringBuilder.append(10);
            }
            spannableStringBuilder.append(buildCurrentLine());
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int i12 = this.indent + this.tabOffset;
            int length = (32 - i12) - spannableStringBuilder.length();
            int i13 = i12 - length;
            if (i10 == Integer.MIN_VALUE) {
                if (this.captionMode == 2 && (Math.abs(i13) < 3 || length < 0)) {
                    i10 = 1;
                } else if (this.captionMode != 2 || i13 <= 0) {
                    i10 = 0;
                } else {
                    i10 = 2;
                }
            }
            if (i10 != 1) {
                if (i10 == 2) {
                    i12 = 32 - length;
                }
                f10 = ((((float) i12) / 32.0f) * 0.8f) + 0.1f;
            } else {
                f10 = 0.5f;
            }
            int i14 = this.row;
            if (i14 > 7) {
                i14 = (i14 - 15) - 2;
            } else if (this.captionMode == 1) {
                i14 -= this.captionRowCount - 1;
            }
            return new Cue.Builder().setText(spannableStringBuilder).setTextAlignment(Layout.Alignment.ALIGN_NORMAL).setLine((float) i14, 1).setPosition(f10).setPositionAnchor(i10).build();
        }

        public boolean isEmpty() {
            if (!this.cueStyles.isEmpty() || !this.rolledUpCaptions.isEmpty() || this.captionStringBuilder.length() != 0) {
                return false;
            }
            return true;
        }

        public void reset(int i10) {
            this.captionMode = i10;
            this.cueStyles.clear();
            this.rolledUpCaptions.clear();
            this.captionStringBuilder.setLength(0);
            this.row = 15;
            this.indent = 0;
            this.tabOffset = 0;
        }

        public void rollUp() {
            this.rolledUpCaptions.add(buildCurrentLine());
            this.captionStringBuilder.setLength(0);
            this.cueStyles.clear();
            int min = Math.min(this.captionRowCount, this.row);
            while (this.rolledUpCaptions.size() >= min) {
                this.rolledUpCaptions.remove(0);
            }
        }

        public void setCaptionMode(int i10) {
            this.captionMode = i10;
        }

        public void setCaptionRowCount(int i10) {
            this.captionRowCount = i10;
        }

        public void setStyle(int i10, boolean z10) {
            this.cueStyles.add(new CueStyle(i10, z10, this.captionStringBuilder.length()));
        }
    }

    public Cea608Decoder(String str, int i10, long j10) {
        long j11;
        int i11;
        if (j10 > 0) {
            j11 = j10 * 1000;
        } else {
            j11 = -9223372036854775807L;
        }
        this.validDataChannelTimeoutUs = j11;
        if (MimeTypes.APPLICATION_MP4CEA608.equals(str)) {
            i11 = 2;
        } else {
            i11 = 3;
        }
        this.packetLength = i11;
        if (i10 == 1) {
            this.selectedChannel = 0;
            this.selectedField = 0;
        } else if (i10 == 2) {
            this.selectedChannel = 1;
            this.selectedField = 0;
        } else if (i10 == 3) {
            this.selectedChannel = 0;
            this.selectedField = 1;
        } else if (i10 != 4) {
            Log.w(TAG, "Invalid channel. Defaulting to CC1.");
            this.selectedChannel = 0;
            this.selectedField = 0;
        } else {
            this.selectedChannel = 1;
            this.selectedField = 1;
        }
        setCaptionMode(0);
        resetCueBuilders();
        this.isInCaptionService = true;
        this.lastCueUpdateUs = C.TIME_UNSET;
    }

    private static char getBasicChar(byte b10) {
        return (char) BASIC_CHARACTER_SET[(b10 & Ascii.DEL) + ISO7816.INS_CREATE_FILE];
    }

    private static int getChannel(byte b10) {
        return (b10 >> 3) & 1;
    }

    private List<Cue> getDisplayCues() {
        int size = this.cueBuilders.size();
        ArrayList arrayList = new ArrayList(size);
        int i10 = 2;
        for (int i11 = 0; i11 < size; i11++) {
            Cue build = this.cueBuilders.get(i11).build(Integer.MIN_VALUE);
            arrayList.add(build);
            if (build != null) {
                i10 = Math.min(i10, build.positionAnchor);
            }
        }
        ArrayList arrayList2 = new ArrayList(size);
        for (int i12 = 0; i12 < size; i12++) {
            Cue cue = (Cue) arrayList.get(i12);
            if (cue != null) {
                if (cue.positionAnchor != i10) {
                    cue = (Cue) Assertions.checkNotNull(this.cueBuilders.get(i12).build(i10));
                }
                arrayList2.add(cue);
            }
        }
        return arrayList2;
    }

    private static char getExtendedEsFrChar(byte b10) {
        return (char) SPECIAL_ES_FR_CHARACTER_SET[b10 & Ascii.US];
    }

    private static char getExtendedPtDeChar(byte b10) {
        return (char) SPECIAL_PT_DE_CHARACTER_SET[b10 & Ascii.US];
    }

    private static char getExtendedWestEuropeanChar(byte b10, byte b11) {
        if ((b10 & 1) == 0) {
            return getExtendedEsFrChar(b11);
        }
        return getExtendedPtDeChar(b11);
    }

    private static char getSpecialNorthAmericanChar(byte b10) {
        return (char) SPECIAL_CHARACTER_SET[b10 & 15];
    }

    private void handleMidrowCtrl(byte b10) {
        boolean z10;
        this.currentCueBuilder.append(' ');
        if ((b10 & 1) == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.currentCueBuilder.setStyle((b10 >> 1) & 7, z10);
    }

    private void handleMiscCode(byte b10) {
        if (b10 == 32) {
            setCaptionMode(2);
        } else if (b10 != 41) {
            switch (b10) {
                case 37:
                    setCaptionMode(1);
                    setCaptionRowCount(2);
                    return;
                case 38:
                    setCaptionMode(1);
                    setCaptionRowCount(3);
                    return;
                case 39:
                    setCaptionMode(1);
                    setCaptionRowCount(4);
                    return;
                default:
                    int i10 = this.captionMode;
                    if (i10 != 0) {
                        if (b10 != 33) {
                            switch (b10) {
                                case 44:
                                    this.cues = Collections.emptyList();
                                    int i11 = this.captionMode;
                                    if (i11 == 1 || i11 == 3) {
                                        resetCueBuilders();
                                        return;
                                    }
                                    return;
                                case 45:
                                    if (i10 == 1 && !this.currentCueBuilder.isEmpty()) {
                                        this.currentCueBuilder.rollUp();
                                        return;
                                    }
                                    return;
                                case 46:
                                    resetCueBuilders();
                                    return;
                                case 47:
                                    this.cues = getDisplayCues();
                                    resetCueBuilders();
                                    return;
                                default:
                                    return;
                            }
                        } else {
                            this.currentCueBuilder.backspace();
                            return;
                        }
                    } else {
                        return;
                    }
            }
        } else {
            setCaptionMode(3);
        }
    }

    private void handlePreambleAddressCode(byte b10, byte b11) {
        boolean z10;
        boolean z11;
        int i10;
        int i11 = ROW_INDICES[b10 & 7];
        boolean z12 = false;
        if ((b11 & 32) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i11++;
        }
        if (i11 != this.currentCueBuilder.row) {
            if (this.captionMode != 1 && !this.currentCueBuilder.isEmpty()) {
                CueBuilder cueBuilder = new CueBuilder(this.captionMode, this.captionRowCount);
                this.currentCueBuilder = cueBuilder;
                this.cueBuilders.add(cueBuilder);
            }
            int unused = this.currentCueBuilder.row = i11;
        }
        if ((b11 & 16) == 16) {
            z11 = true;
        } else {
            z11 = false;
        }
        if ((b11 & 1) == 1) {
            z12 = true;
        }
        int i12 = (b11 >> 1) & 7;
        CueBuilder cueBuilder2 = this.currentCueBuilder;
        if (z11) {
            i10 = 8;
        } else {
            i10 = i12;
        }
        cueBuilder2.setStyle(i10, z12);
        if (z11) {
            int unused2 = this.currentCueBuilder.indent = COLUMN_INDICES[i12];
        }
    }

    private static boolean isCtrlCode(byte b10) {
        return (b10 & ISO7816.INS_CREATE_FILE) == 0;
    }

    private static boolean isExtendedWestEuropeanChar(byte b10, byte b11) {
        return (b10 & 246) == 18 && (b11 & ISO7816.INS_CREATE_FILE) == 32;
    }

    private static boolean isMidrowCtrlCode(byte b10, byte b11) {
        return (b10 & 247) == 17 && (b11 & 240) == 32;
    }

    private static boolean isMiscCode(byte b10, byte b11) {
        return (b10 & 246) == 20 && (b11 & 240) == 32;
    }

    private static boolean isPreambleAddressCode(byte b10, byte b11) {
        return (b10 & 240) == 16 && (b11 & ISO7816.INS_GET_RESPONSE) == 64;
    }

    private static boolean isRepeatable(byte b10) {
        return (b10 & 240) == 16;
    }

    private boolean isRepeatedCommand(boolean z10, byte b10, byte b11) {
        if (!z10 || !isRepeatable(b10)) {
            this.repeatableControlSet = false;
        } else if (this.repeatableControlSet && this.repeatableControlCc1 == b10 && this.repeatableControlCc2 == b11) {
            this.repeatableControlSet = false;
            return true;
        } else {
            this.repeatableControlSet = true;
            this.repeatableControlCc1 = b10;
            this.repeatableControlCc2 = b11;
        }
        return false;
    }

    private static boolean isServiceSwitchCommand(byte b10) {
        return (b10 & 246) == 20;
    }

    private static boolean isSpecialNorthAmericanChar(byte b10, byte b11) {
        return (b10 & 247) == 17 && (b11 & 240) == 48;
    }

    private static boolean isTabCtrlCode(byte b10, byte b11) {
        return (b10 & 247) == 23 && b11 >= 33 && b11 <= 35;
    }

    private static boolean isXdsControlCode(byte b10) {
        return 1 <= b10 && b10 <= 15;
    }

    private void maybeUpdateIsInCaptionService(byte b10, byte b11) {
        if (isXdsControlCode(b10)) {
            this.isInCaptionService = false;
        } else if (isServiceSwitchCommand(b10)) {
            if (!(b11 == 32 || b11 == 47)) {
                switch (b11) {
                    case 37:
                    case 38:
                    case 39:
                        break;
                    default:
                        switch (b11) {
                            case 41:
                                break;
                            case 42:
                            case 43:
                                this.isInCaptionService = false;
                                return;
                            default:
                                return;
                        }
                }
            }
            this.isInCaptionService = true;
        }
    }

    private void resetCueBuilders() {
        this.currentCueBuilder.reset(this.captionMode);
        this.cueBuilders.clear();
        this.cueBuilders.add(this.currentCueBuilder);
    }

    private void setCaptionMode(int i10) {
        int i11 = this.captionMode;
        if (i11 != i10) {
            this.captionMode = i10;
            if (i10 == 3) {
                for (int i12 = 0; i12 < this.cueBuilders.size(); i12++) {
                    this.cueBuilders.get(i12).setCaptionMode(i10);
                }
                return;
            }
            resetCueBuilders();
            if (i11 == 3 || i10 == 1 || i10 == 0) {
                this.cues = Collections.emptyList();
            }
        }
    }

    private void setCaptionRowCount(int i10) {
        this.captionRowCount = i10;
        this.currentCueBuilder.setCaptionRowCount(i10);
    }

    private boolean shouldClearStuckCaptions() {
        if (this.validDataChannelTimeoutUs == C.TIME_UNSET || this.lastCueUpdateUs == C.TIME_UNSET || getPositionUs() - this.lastCueUpdateUs < this.validDataChannelTimeoutUs) {
            return false;
        }
        return true;
    }

    private boolean updateAndVerifyCurrentChannel(byte b10) {
        if (isCtrlCode(b10)) {
            this.currentChannel = getChannel(b10);
        }
        if (this.currentChannel == this.selectedChannel) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public Subtitle createSubtitle() {
        List<Cue> list = this.cues;
        this.lastCues = list;
        return new CeaSubtitle((List) Assertions.checkNotNull(list));
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x006d  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0018 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void decode(com.google.android.exoplayer2.text.SubtitleInputBuffer r10) {
        /*
            r9 = this;
            java.nio.ByteBuffer r10 = r10.data
            java.lang.Object r10 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r10)
            java.nio.ByteBuffer r10 = (java.nio.ByteBuffer) r10
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r9.ccData
            byte[] r1 = r10.array()
            int r10 = r10.limit()
            r0.reset(r1, r10)
            r10 = 0
            r0 = 1
            r1 = 0
        L_0x0018:
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r9.ccData
            int r2 = r2.bytesLeft()
            int r3 = r9.packetLength
            if (r2 < r3) goto L_0x00f5
            r2 = 2
            if (r3 != r2) goto L_0x0027
            r2 = -4
            goto L_0x002d
        L_0x0027:
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r9.ccData
            int r2 = r2.readUnsignedByte()
        L_0x002d:
            com.google.android.exoplayer2.util.ParsableByteArray r3 = r9.ccData
            int r3 = r3.readUnsignedByte()
            com.google.android.exoplayer2.util.ParsableByteArray r4 = r9.ccData
            int r4 = r4.readUnsignedByte()
            r5 = r2 & 2
            if (r5 == 0) goto L_0x003e
            goto L_0x0018
        L_0x003e:
            r5 = r2 & 1
            int r6 = r9.selectedField
            if (r5 == r6) goto L_0x0045
            goto L_0x0018
        L_0x0045:
            r5 = r3 & 127(0x7f, float:1.78E-43)
            byte r5 = (byte) r5
            r6 = r4 & 127(0x7f, float:1.78E-43)
            byte r6 = (byte) r6
            if (r5 != 0) goto L_0x0050
            if (r6 != 0) goto L_0x0050
            goto L_0x0018
        L_0x0050:
            boolean r7 = r9.isCaptionValid
            r2 = r2 & 4
            r8 = 4
            if (r2 != r8) goto L_0x0063
            boolean[] r2 = ODD_PARITY_BYTE_TABLE
            boolean r3 = r2[r3]
            if (r3 == 0) goto L_0x0063
            boolean r2 = r2[r4]
            if (r2 == 0) goto L_0x0063
            r2 = 1
            goto L_0x0064
        L_0x0063:
            r2 = 0
        L_0x0064:
            r9.isCaptionValid = r2
            boolean r2 = r9.isRepeatedCommand(r2, r5, r6)
            if (r2 == 0) goto L_0x006d
            goto L_0x0018
        L_0x006d:
            boolean r2 = r9.isCaptionValid
            if (r2 != 0) goto L_0x0078
            if (r7 == 0) goto L_0x0018
            r9.resetCueBuilders()
        L_0x0076:
            r1 = 1
            goto L_0x0018
        L_0x0078:
            r9.maybeUpdateIsInCaptionService(r5, r6)
            boolean r2 = r9.isInCaptionService
            if (r2 != 0) goto L_0x0080
            goto L_0x0018
        L_0x0080:
            boolean r2 = r9.updateAndVerifyCurrentChannel(r5)
            if (r2 != 0) goto L_0x0087
            goto L_0x0018
        L_0x0087:
            boolean r1 = isCtrlCode(r5)
            if (r1 == 0) goto L_0x00de
            boolean r1 = isSpecialNorthAmericanChar(r5, r6)
            if (r1 == 0) goto L_0x009d
            com.google.android.exoplayer2.text.cea.Cea608Decoder$CueBuilder r1 = r9.currentCueBuilder
            char r2 = getSpecialNorthAmericanChar(r6)
            r1.append(r2)
            goto L_0x0076
        L_0x009d:
            boolean r1 = isExtendedWestEuropeanChar(r5, r6)
            if (r1 == 0) goto L_0x00b2
            com.google.android.exoplayer2.text.cea.Cea608Decoder$CueBuilder r1 = r9.currentCueBuilder
            r1.backspace()
            com.google.android.exoplayer2.text.cea.Cea608Decoder$CueBuilder r1 = r9.currentCueBuilder
            char r2 = getExtendedWestEuropeanChar(r5, r6)
            r1.append(r2)
            goto L_0x0076
        L_0x00b2:
            boolean r1 = isMidrowCtrlCode(r5, r6)
            if (r1 == 0) goto L_0x00bc
            r9.handleMidrowCtrl(r6)
            goto L_0x0076
        L_0x00bc:
            boolean r1 = isPreambleAddressCode(r5, r6)
            if (r1 == 0) goto L_0x00c6
            r9.handlePreambleAddressCode(r5, r6)
            goto L_0x0076
        L_0x00c6:
            boolean r1 = isTabCtrlCode(r5, r6)
            if (r1 == 0) goto L_0x00d4
            com.google.android.exoplayer2.text.cea.Cea608Decoder$CueBuilder r1 = r9.currentCueBuilder
            int r6 = r6 + -32
            int unused = r1.tabOffset = r6
            goto L_0x0076
        L_0x00d4:
            boolean r1 = isMiscCode(r5, r6)
            if (r1 == 0) goto L_0x0076
            r9.handleMiscCode(r6)
            goto L_0x0076
        L_0x00de:
            com.google.android.exoplayer2.text.cea.Cea608Decoder$CueBuilder r1 = r9.currentCueBuilder
            char r2 = getBasicChar(r5)
            r1.append(r2)
            r1 = r6 & 224(0xe0, float:3.14E-43)
            if (r1 == 0) goto L_0x0076
            com.google.android.exoplayer2.text.cea.Cea608Decoder$CueBuilder r1 = r9.currentCueBuilder
            char r2 = getBasicChar(r6)
            r1.append(r2)
            goto L_0x0076
        L_0x00f5:
            if (r1 == 0) goto L_0x010a
            int r10 = r9.captionMode
            if (r10 == r0) goto L_0x00fe
            r0 = 3
            if (r10 != r0) goto L_0x010a
        L_0x00fe:
            java.util.List r10 = r9.getDisplayCues()
            r9.cues = r10
            long r0 = r9.getPositionUs()
            r9.lastCueUpdateUs = r0
        L_0x010a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.text.cea.Cea608Decoder.decode(com.google.android.exoplayer2.text.SubtitleInputBuffer):void");
    }

    @Nullable
    public /* bridge */ /* synthetic */ SubtitleInputBuffer dequeueInputBuffer() throws SubtitleDecoderException {
        return super.dequeueInputBuffer();
    }

    public void flush() {
        super.flush();
        this.cues = null;
        this.lastCues = null;
        setCaptionMode(0);
        setCaptionRowCount(4);
        resetCueBuilders();
        this.isCaptionValid = false;
        this.repeatableControlSet = false;
        this.repeatableControlCc1 = 0;
        this.repeatableControlCc2 = 0;
        this.currentChannel = 0;
        this.isInCaptionService = true;
        this.lastCueUpdateUs = C.TIME_UNSET;
    }

    public String getName() {
        return TAG;
    }

    /* access modifiers changed from: protected */
    public boolean isNewSubtitleDataAvailable() {
        return this.cues != this.lastCues;
    }

    public /* bridge */ /* synthetic */ void queueInputBuffer(SubtitleInputBuffer subtitleInputBuffer) throws SubtitleDecoderException {
        super.queueInputBuffer(subtitleInputBuffer);
    }

    public void release() {
    }

    public /* bridge */ /* synthetic */ void setPositionUs(long j10) {
        super.setPositionUs(j10);
    }

    @Nullable
    public SubtitleOutputBuffer dequeueOutputBuffer() throws SubtitleDecoderException {
        SubtitleOutputBuffer availableOutputBuffer;
        SubtitleOutputBuffer dequeueOutputBuffer = super.dequeueOutputBuffer();
        if (dequeueOutputBuffer != null) {
            return dequeueOutputBuffer;
        }
        if (!shouldClearStuckCaptions() || (availableOutputBuffer = getAvailableOutputBuffer()) == null) {
            return null;
        }
        this.cues = Collections.emptyList();
        this.lastCueUpdateUs = C.TIME_UNSET;
        SubtitleOutputBuffer subtitleOutputBuffer = availableOutputBuffer;
        subtitleOutputBuffer.setContent(getPositionUs(), createSubtitle(), Long.MAX_VALUE);
        return availableOutputBuffer;
    }
}
