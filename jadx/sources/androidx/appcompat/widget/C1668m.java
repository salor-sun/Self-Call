package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;

/* JADX INFO: renamed from: androidx.appcompat.widget.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
class C1668m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EditText f21303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p255s1.a f21304b;

    C1668m(EditText editText) {
        this.f21303a = editText;
        this.f21304b = new p255s1.a(editText, false);
    }

    KeyListener a(KeyListener keyListener) {
        return b(keyListener) ? this.f21304b.a(keyListener) : keyListener;
    }

    boolean b(KeyListener keyListener) {
        return !(keyListener instanceof NumberKeyListener);
    }

    void c(AttributeSet attributeSet, int i10) {
        TypedArray typedArrayObtainStyledAttributes = this.f21303a.getContext().obtainStyledAttributes(attributeSet, p099h.j.f36433g0, i10, 0);
        try {
            boolean z10 = typedArrayObtainStyledAttributes.hasValue(p099h.j.f36503u0) ? typedArrayObtainStyledAttributes.getBoolean(p099h.j.f36503u0, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            e(z10);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    InputConnection d(InputConnection inputConnection, EditorInfo editorInfo) {
        return this.f21304b.b(inputConnection, editorInfo);
    }

    void e(boolean z10) {
        this.f21304b.c(z10);
    }
}
