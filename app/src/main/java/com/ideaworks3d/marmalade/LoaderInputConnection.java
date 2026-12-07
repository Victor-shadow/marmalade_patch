package com.ideaworks3d.marmalade;

import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/LoaderInputConnection.smali */
final class LoaderInputConnection extends BaseInputConnection {
    private final TextTarget textTarget;

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/LoaderInputConnection$TextTarget.smali */
    interface TextTarget {
        boolean onTextInput(String str);
    }

    LoaderInputConnection(View view, TextTarget textTarget) {
        super(view, false);
        this.textTarget = textTarget;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean sendKeyEvent(KeyEvent keyEvent) {
        String characters = keyEvent.getCharacters();
        if (keyEvent.getAction() == 2 && keyEvent.getKeyCode() == 0 && characters != null && !characters.isEmpty()) {
            return this.textTarget.onTextInput(characters);
        }
        return super.sendKeyEvent(keyEvent);
    }
}
