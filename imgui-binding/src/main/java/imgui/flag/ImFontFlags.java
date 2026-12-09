package imgui.flag;

import imgui.binding.annotation.BindingAstEnum;
import imgui.binding.annotation.BindingSource;

@BindingSource
public final class ImFontFlags {
    private ImFontFlags() {
    }

    @BindingAstEnum(file = "ast-imgui.json", qualType = "ImFontFlags_")
    public Void __;
}
