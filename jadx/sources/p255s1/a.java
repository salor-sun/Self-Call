package p255s1;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import p073f1.g;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f42776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f42777b = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f42778c = 0;

    /* JADX INFO: renamed from: s1.a$a, reason: collision with other inner class name */
    private static class C0569a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final EditText f42779a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g f42780b;

        C0569a(EditText editText, boolean z10) {
            this.f42779a = editText;
            g gVar = new g(editText, z10);
            this.f42780b = gVar;
            editText.addTextChangedListener(gVar);
            editText.setEditableFactory(p255s1.b.getInstance());
        }

        @Override // s1.a.b
        KeyListener a(KeyListener keyListener) {
            if (keyListener instanceof e) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            return keyListener instanceof NumberKeyListener ? keyListener : new e(keyListener);
        }

        @Override // s1.a.b
        InputConnection b(InputConnection inputConnection, EditorInfo editorInfo) {
            return inputConnection instanceof c ? inputConnection : new c(this.f42779a, inputConnection, editorInfo);
        }

        @Override // s1.a.b
        void c(boolean z10) {
            this.f42780b.c(z10);
        }
    }

    static class b {
        b() {
        }

        abstract KeyListener a(KeyListener keyListener);

        abstract InputConnection b(InputConnection inputConnection, EditorInfo editorInfo);

        abstract void c(boolean z10);
    }

    public a(EditText editText, boolean z10) {
        g.h(editText, "editText cannot be null");
        this.f42776a = new C0569a(editText, z10);
    }

    public KeyListener a(KeyListener keyListener) {
        return this.f42776a.a(keyListener);
    }

    public InputConnection b(InputConnection inputConnection, EditorInfo editorInfo) {
        if (inputConnection == null) {
            return null;
        }
        return this.f42776a.b(inputConnection, editorInfo);
    }

    public void c(boolean z10) {
        this.f42776a.c(z10);
    }
}
