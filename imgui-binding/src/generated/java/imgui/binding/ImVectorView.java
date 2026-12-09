package imgui.binding;

import java.util.AbstractList;
import java.util.RandomAccess;
import java.util.function.IntFunction;
import java.util.function.IntSupplier;

public final class ImVectorView<T> extends AbstractList<T> implements RandomAccess {
    private final IntSupplier size;
    private final IntFunction<T> element;

    public ImVectorView(final IntSupplier size, final IntFunction<T> element) {
        this.size = size;
        this.element = element;
    }

    @Override
    public int size() {
        return this.size.getAsInt();
    }

    @Override
    public T get(final int index) {
        return this.element.apply(index);
    }
}
