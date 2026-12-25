package com.google.android.material.timepicker;

import android.text.Editable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes2.dex */
class k implements TextView.OnEditorActionListener, View.OnKeyListener {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ChipTextInputComboView f33112q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ChipTextInputComboView f33113r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final h f33114s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f33115t = false;

    k(ChipTextInputComboView chipTextInputComboView, ChipTextInputComboView chipTextInputComboView2, h hVar) {
        this.f33112q = chipTextInputComboView;
        this.f33113r = chipTextInputComboView2;
        this.f33114s = hVar;
    }

    private void b(EditText editText) {
        if (editText.getSelectionStart() == 0 && editText.length() == 2) {
            editText.getText().clear();
        }
    }

    private void c(int i10) {
        this.f33113r.setChecked(i10 == 12);
        this.f33112q.setChecked(i10 == 10);
        this.f33114s.f33100v = i10;
    }

    private boolean d(int i10, KeyEvent keyEvent, EditText editText) {
        Editable text = editText.getText();
        if (text == null) {
            return false;
        }
        if (i10 >= 7 && i10 <= 16 && keyEvent.getAction() == 1 && editText.getSelectionStart() == 2 && text.length() == 2) {
            c(12);
            return true;
        }
        b(editText);
        return false;
    }

    private boolean e(int i10, KeyEvent keyEvent, EditText editText) {
        if (i10 == 67 && keyEvent.getAction() == 0 && TextUtils.isEmpty(editText.getText())) {
            c(10);
            return true;
        }
        b(editText);
        return false;
    }

    public void a() {
        TextInputLayout textInputLayoutE = this.f33112q.e();
        TextInputLayout textInputLayoutE2 = this.f33113r.e();
        EditText editText = textInputLayoutE.getEditText();
        EditText editText2 = textInputLayoutE2.getEditText();
        editText.setImeOptions(268435461);
        editText2.setImeOptions(268435462);
        editText.setOnEditorActionListener(this);
        editText.setOnKeyListener(this);
        editText2.setOnKeyListener(this);
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        boolean z10 = i10 == 5;
        if (z10) {
            c(12);
        }
        return z10;
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i10, KeyEvent keyEvent) {
        if (this.f33115t) {
            return false;
        }
        this.f33115t = true;
        EditText editText = (EditText) view;
        boolean zE = this.f33114s.f33100v == 12 ? e(i10, keyEvent, editText) : d(i10, keyEvent, editText);
        this.f33115t = false;
        return zE;
    }
}
