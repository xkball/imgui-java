package imgui.binding;

public abstract class ImGuiOwnedStruct extends ImGuiStructDestroyable {
    private final boolean owned;

    protected ImGuiOwnedStruct() {
        this.owned = true;
    }

    protected ImGuiOwnedStruct(final long ptr) {
        super(ptr);
        this.owned = false;
    }

    protected final void requireOwned() {
        if (!this.owned || this.ptr == 0) {
            throw new IllegalStateException("Expected a live, owned " + getClass().getSimpleName());
        }
    }

    @Override
    public final void destroy() {
        requireOwned();
        delete();
        this.ptr = 0;
    }

    protected abstract void delete();
}
