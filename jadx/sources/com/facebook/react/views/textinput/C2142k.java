package com.facebook.react.views.textinput;

import android.text.Editable;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.C2121q0;
import com.facebook.react.uimanager.events.EventDispatcher;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: com.facebook.react.views.textinput.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2142k extends InputConnectionWrapper {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f30900e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2141j f30901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EventDispatcher f30902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f30903c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f30904d;

    /* JADX INFO: renamed from: com.facebook.react.views.textinput.k$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2142k(InputConnection inputConnection, ReactContext reactContext, C2141j c2141j, EventDispatcher eventDispatcher) {
        super(inputConnection, false);
        p026bb.n.g(inputConnection, "target");
        p026bb.n.g(reactContext, "reactContext");
        p026bb.n.g(c2141j, "editText");
        p026bb.n.g(eventDispatcher, "eventDispatcher");
        this.f30901a = c2141j;
        this.f30902b = eventDispatcher;
    }

    private final void a(String str) {
        if (p026bb.n.c(str, "\n")) {
            str = "Enter";
        }
        this.f30902b.d(new o(C2121q0.f(this.f30901a), this.f30901a.getId(), str));
    }

    private final void b(String str) {
        if (this.f30903c) {
            this.f30904d = str;
        } else {
            a(str);
        }
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean beginBatchEdit() {
        this.f30903c = true;
        return super.beginBatchEdit();
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean commitText(CharSequence charSequence, int i10) {
        p026bb.n.g(charSequence, "text");
        String string = charSequence.toString();
        if (string.length() <= 2) {
            if (string.length() == 0) {
                string = "Backspace";
            }
            b(string);
        }
        return super.commitText(charSequence, i10);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int i10, int i11) {
        a("Backspace");
        return super.deleteSurroundingText(i10, i11);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean endBatchEdit() {
        this.f30903c = false;
        String str = this.f30904d;
        if (str != null) {
            a(str);
            this.f30904d = null;
        }
        return super.endBatchEdit();
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean sendKeyEvent(KeyEvent keyEvent) {
        p026bb.n.g(keyEvent, "event");
        if (keyEvent.getAction() == 0) {
            int unicodeChar = keyEvent.getUnicodeChar();
            boolean z10 = false;
            if (48 <= unicodeChar && unicodeChar < 58) {
                z10 = true;
            }
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 66) {
                a("Enter");
            } else if (keyCode == 67) {
                a("Backspace");
            } else if (z10) {
                a(String.valueOf(keyEvent.getNumber()));
            }
        }
        return super.sendKeyEvent(keyEvent);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean setComposingText(CharSequence charSequence, int i10) {
        String strValueOf;
        p026bb.n.g(charSequence, "text");
        int selectionStart = this.f30901a.getSelectionStart();
        int selectionEnd = this.f30901a.getSelectionEnd();
        boolean composingText = super.setComposingText(charSequence, i10);
        int selectionStart2 = this.f30901a.getSelectionStart();
        boolean z10 = selectionStart == selectionEnd;
        boolean z11 = selectionStart2 == selectionStart;
        if (selectionStart2 < selectionStart || selectionStart2 <= 0 || (!z10 && z11)) {
            strValueOf = "Backspace";
        } else {
            Editable text = this.f30901a.getText();
            strValueOf = String.valueOf(text != null ? Character.valueOf(text.charAt(selectionStart2 - 1)) : null);
        }
        b(strValueOf);
        return composingText;
    }
}
