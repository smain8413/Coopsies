package com.github.smain8413.cmsm.ui;

import com.github.smain8413.cmsm.utils.object_oriented.IndexableLinkedHashMap;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

import java.util.Map;

public class CycleButton<T> extends ButtonWidget {
    IndexableLinkedHashMap<Text, T> options = new IndexableLinkedHashMap<>();
    int selectionIndex = 0;

    public CycleButton(int x, int y, int width, int height, Text message, PressAction onPress, TooltipSupplier tooltipSupplier) {
        super(x, y, width, height, message, onPress, tooltipSupplier);
    }

    public CycleButton(int x, int y, int width, int height, Text message) {
        super(x, y, width, height, message, (buttonWidget) -> {
            if (buttonWidget instanceof CycleButton)((CycleButton<T>) buttonWidget).cycle(true);
        });
    }

    public void addOption (Text display, T option) {
        options.put(display, option);
    }

    public void cycle(boolean right) {
        selectionIndex += right ? 1 : -1;
        if (selectionIndex >= options.size()) {
            selectionIndex = 0;
        }
        this.setMessage(getEntryAtIndex(selectionIndex).getKey());
    }

    public Map.Entry<Text, T> getEntryAtIndex(int index) {
        return options.getEntryIndexed(index);
    }

}
