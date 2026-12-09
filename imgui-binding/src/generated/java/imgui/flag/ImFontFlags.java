package imgui.flag;


public final class ImFontFlags {
    private ImFontFlags() {
    }

    /**
     * Definition: {@code 0}
     */
    public static final int None = 0;

    /**
     * Disable throwing an error/assert when calling AddFontXXX() with missing file/data. Calling code is expected to check AddFontXXX() return value.
     *
     * <p>Definition: {@code 1 << 1}
     */
    public static final int NoLoadError = 2;

    /**
     * [Internal] Disable loading new glyphs.
     *
     * <p>Definition: {@code 1 << 2}
     */
    public static final int NoLoadGlyphs = 4;

    /**
     * [Internal] Disable loading new baked sizes, disable garbage collecting current ones. e.g. if you want to lock a font to a single size. Important: if you use this to preload given sizes, consider the possibility of multiple font density used on Retina display.
     *
     * <p>Definition: {@code 1 << 3}
     */
    public static final int LockBakedSizes = 8;
}
