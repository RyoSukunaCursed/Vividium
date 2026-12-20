package org.embeddedt.embeddium.api.eventbus;

import net.minecraftforge.eventbus.api.event.MutableEvent;
import net.minecraftforge.eventbus.api.event.characteristic.Cancellable;

/**
 * The base class which all Vividium/Embeddium-posted events are derived from.
 */
public abstract class EmbeddiumEvent extends MutableEvent implements Cancellable {
    private boolean canceled;

    /**
     * Subclasses must override and return true if they want the event to be canceled.
     */
    public boolean isCancelable() {
        return false;
    }

    public boolean isCanceled() {
        return this.canceled;
    }

    public void setCanceled(boolean cancel) {
        if (this.isCancelable()) {
            this.canceled = cancel;
        }
    }
}
