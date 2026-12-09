package imgui.flag;

import imgui.binding.annotation.BindingAstEnum;
import imgui.binding.annotation.BindingSource;

@BindingSource
public final class ImDrawTextFlags {
    private ImDrawTextFlags() {
    }

    @BindingAstEnum(file = "ast-imgui_internal.json", qualType = "ImDrawTextFlags_")
    public Void __;
}
