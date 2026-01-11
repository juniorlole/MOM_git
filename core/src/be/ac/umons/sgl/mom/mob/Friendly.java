package be.ac.umons.sgl.mom.mob;

import be.ac.umons.sgl.mom.Dialog.Dialog;

public class Friendly extends Mobile {

    private Dialog dialog;

    public Friendly(String name, Dialog dialog) {
        super(name);
        this.dialog = dialog;
        this.setImmortalMode(true);
    }

    public Dialog getDialog() {
        return dialog;
    }

    public void setDialog(Dialog dialog) {
        this.dialog = dialog;
    }
}
