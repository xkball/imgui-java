package imgui.flag;


public final class ImDrawTextFlags {
    private ImDrawTextFlags() {
    }

    /**
     * Definition: {@code 0}
     */
    public static final int None = 0;

    /**
     * Must be == 1/true for legacy with 'bool cpu_fine_clip' arg to RenderText()
     *
     * <p>Definition: {@code 1 << 0}
     */
    public static final int CpuFineClip = 1;

    /**
     * Definition: {@code 1 << 1}
     */
    public static final int WrapKeepBlanks = 2;

    /**
     * Definition: {@code 1 << 2}
     */
    public static final int StopOnNewLine = 4;
}
