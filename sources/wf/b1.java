package wf;

public enum b1 {
    Valid,
    Empty,
    Min,
    Max,
    Invalid;

    public final boolean isValid() {
        return this == Valid;
    }
}
