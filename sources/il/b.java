package il;

import org.jetbrains.annotations.NotNull;

public final class b extends Exception {
    public b(@NotNull IllegalAccessException illegalAccessException) {
        super("Cannot obtain the delegate of a non-accessible property. Use \"isAccessible = true\" to make the property accessible", illegalAccessException);
    }
}
