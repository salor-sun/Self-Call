package p255s1;

import android.os.Handler;
import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.emoji2.text.f;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
final class g implements TextWatcher {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final EditText f42797q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f42798r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private f.AbstractC0326f f42799s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f42800t = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f42801u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f42802v = true;

    static class a extends f.AbstractC0326f implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Reference f42803q;

        a(EditText editText) {
            this.f42803q = new WeakReference(editText);
        }

        @Override // androidx.emoji2.text.f.AbstractC0326f
        public void b() {
            Handler handler;
            super.b();
            EditText editText = (EditText) this.f42803q.get();
            if (editText == null || (handler = editText.getHandler()) == null) {
                return;
            }
            handler.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            g.b((EditText) this.f42803q.get(), 1);
        }
    }

    g(EditText editText, boolean z10) {
        this.f42797q = editText;
        this.f42798r = z10;
    }

    static void b(EditText editText, int i10) {
        if (i10 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            f.c().p(editableText);
            d.b(editableText, selectionStart, selectionEnd);
        }
    }

    private boolean d() {
        if (this.f42802v) {
            return (this.f42798r || f.i()) ? false : true;
        }
        return true;
    }

    f.AbstractC0326f a() {
        if (this.f42799s == null) {
            this.f42799s = new a(this.f42797q);
        }
        return this.f42799s;
    }

    public void c(boolean z10) {
        if (this.f42802v != z10) {
            if (this.f42799s != null) {
                f.c().u(this.f42799s);
            }
            this.f42802v = z10;
            if (z10) {
                b(this.f42797q, f.c().e());
            }
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        if (this.f42797q.isInEditMode() || d() || i11 > i12 || !(charSequence instanceof Spannable)) {
            return;
        }
        int iE = f.c().e();
        if (iE != 0) {
            if (iE == 1) {
                f.c().s((Spannable) charSequence, i10, i10 + i12, this.f42800t, this.f42801u);
                return;
            } else if (iE != 3) {
                return;
            }
        }
        f.c().t(a());
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }
}
