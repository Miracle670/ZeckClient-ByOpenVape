package gg.zeck.ui.click.component.value;

import gg.zeck.ui.click.component.GuiClickListener;
import gg.zeck.ui.click.component.value.ColorChannelSliderComponent;
import gg.zeck.ui.click.component.value.ColorPaletteSliderComponent;

public class ColorPaletteRefreshClickListener
implements GuiClickListener {
    final ColorChannelSliderComponent channelSlider;
    final ColorPaletteSliderComponent paletteSlider;

    @Override
    public void onPrimaryClick() {
        this.paletteSlider.resetToMiddleColor();
    }

    public ColorPaletteRefreshClickListener(ColorChannelSliderComponent channelSlider, ColorPaletteSliderComponent paletteSlider) {
        this.channelSlider = channelSlider;
        this.paletteSlider = paletteSlider;
    }
}
