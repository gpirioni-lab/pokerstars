package com.google.android.exoplayer2.source.rtsp;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.Util;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Deprecated
final class RtspSessionTiming {
    public static final RtspSessionTiming DEFAULT = new RtspSessionTiming(0, C.TIME_UNSET);
    private static final long LIVE_START_TIME = 0;
    private static final Pattern NPT_RANGE_PATTERN = Pattern.compile("npt[:=]([.\\d]+|now)\\s?-\\s?([.\\d]+)?");
    private static final String START_TIMING_NTP_FORMAT = "npt=%.3f-";
    public final long startTimeMs;
    public final long stopTimeMs;

    private RtspSessionTiming(long j10, long j11) {
        this.startTimeMs = j10;
        this.stopTimeMs = j11;
    }

    public static String getOffsetStartTimeTiming(long j10) {
        return Util.formatInvariant(START_TIMING_NTP_FORMAT, Double.valueOf(((double) j10) / 1000.0d));
    }

    public static RtspSessionTiming parseTiming(String str) throws ParserException {
        boolean z10;
        long j10;
        long j11;
        Matcher matcher = NPT_RANGE_PATTERN.matcher(str);
        RtspMessageUtil.checkManifestExpression(matcher.matches(), str);
        boolean z11 = true;
        String group = matcher.group(1);
        if (group != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        RtspMessageUtil.checkManifestExpression(z10, str);
        if (((String) Util.castNonNull(group)).equals("now")) {
            j10 = 0;
        } else {
            j10 = (long) (Float.parseFloat(group) * 1000.0f);
        }
        String group2 = matcher.group(2);
        if (group2 != null) {
            try {
                j11 = (long) (Float.parseFloat(group2) * 1000.0f);
                if (j11 < j10) {
                    z11 = false;
                }
                RtspMessageUtil.checkManifestExpression(z11, str);
            } catch (NumberFormatException e10) {
                throw ParserException.createForMalformedManifest(group2, e10);
            }
        } else {
            j11 = C.TIME_UNSET;
        }
        return new RtspSessionTiming(j10, j11);
    }

    public long getDurationMs() {
        return this.stopTimeMs - this.startTimeMs;
    }

    public boolean isLive() {
        return this.stopTimeMs == C.TIME_UNSET;
    }
}
