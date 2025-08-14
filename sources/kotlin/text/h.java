package kotlin.text;

import org.jetbrains.annotations.NotNull;

final class h {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final h f43391a = new h();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final Regex f43392b;

    static {
        String str = "[eE][+-]?" + "(\\p{Digit}+)";
        f43392b = new Regex("[\\x00-\\x20]*[+-]?(NaN|Infinity|((" + ('(' + "(\\p{Digit}+)" + "(\\.)?(" + "(\\p{Digit}+)" + "?)(" + str + ")?)|(\\.(" + "(\\p{Digit}+)" + ")(" + str + ")?)|((" + ("(0[xX]" + "(\\p{XDigit}+)" + "(\\.)?)|(0[xX]" + "(\\p{XDigit}+)" + "?(\\.)" + "(\\p{XDigit}+)" + ')') + ")[pP][+-]?" + "(\\p{Digit}+)" + ')') + ")[fFdD]?))[\\x00-\\x20]*");
    }

    private h() {
    }
}
