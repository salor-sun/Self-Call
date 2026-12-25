package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.Configuration;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.AbstractC1735a0;
import androidx.core.view.C1734a;
import com.google.android.material.chip.Chip;
import com.google.android.material.internal.p;
import com.google.android.material.textfield.TextInputLayout;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
class ChipTextInputComboView extends FrameLayout implements Checkable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Chip f32995q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final TextInputLayout f32996r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final EditText f32997s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private TextWatcher f32998t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private TextView f32999u;

    private class b extends com.google.android.material.internal.l {
        private b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (TextUtils.isEmpty(editable)) {
                ChipTextInputComboView.this.f32995q.setText(ChipTextInputComboView.this.d("00"));
                return;
            }
            String strD = ChipTextInputComboView.this.d(editable);
            Chip chip = ChipTextInputComboView.this.f32995q;
            if (TextUtils.isEmpty(strD)) {
                strD = ChipTextInputComboView.this.d("00");
            }
            chip.setText(strD);
        }
    }

    public ChipTextInputComboView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String d(CharSequence charSequence) {
        return h.a(getResources(), charSequence);
    }

    private void h() {
        this.f32997s.setImeHintLocales(getContext().getResources().getConfiguration().getLocales());
    }

    public void c(InputFilter inputFilter) {
        InputFilter[] filters = this.f32997s.getFilters();
        InputFilter[] inputFilterArr = (InputFilter[]) Arrays.copyOf(filters, filters.length + 1);
        inputFilterArr[filters.length] = inputFilter;
        this.f32997s.setFilters(inputFilterArr);
    }

    public TextInputLayout e() {
        return this.f32996r;
    }

    public void f(C1734a c1734a) {
        AbstractC1735a0.m0(this.f32995q, c1734a);
    }

    public void g(CharSequence charSequence) {
        String strD = d(charSequence);
        this.f32995q.setText(strD);
        if (TextUtils.isEmpty(strD)) {
            return;
        }
        this.f32997s.removeTextChangedListener(this.f32998t);
        this.f32997s.setText(strD);
        this.f32997s.addTextChangedListener(this.f32998t);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f32995q.isChecked();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        h();
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        this.f32995q.setChecked(z10);
        this.f32997s.setVisibility(z10 ? 0 : 4);
        this.f32995q.setVisibility(z10 ? 8 : 0);
        if (isChecked()) {
            p.k(this.f32997s, false);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f32995q.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setTag(int i10, Object obj) {
        this.f32995q.setTag(i10, obj);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        this.f32995q.toggle();
    }

    public ChipTextInputComboView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Chip chip = (Chip) layoutInflaterFrom.inflate(B7.g.f1505h, (ViewGroup) this, false);
        this.f32995q = chip;
        chip.setAccessibilityClassName("android.view.View");
        TextInputLayout textInputLayout = (TextInputLayout) layoutInflaterFrom.inflate(B7.g.f1506i, (ViewGroup) this, false);
        this.f32996r = textInputLayout;
        EditText editText = textInputLayout.getEditText();
        this.f32997s = editText;
        editText.setVisibility(4);
        b bVar = new b();
        this.f32998t = bVar;
        editText.addTextChangedListener(bVar);
        h();
        addView(chip);
        addView(textInputLayout);
        this.f32999u = (TextView) findViewById(B7.e.f1486r);
        editText.setId(AbstractC1735a0.k());
        AbstractC1735a0.y0(this.f32999u, editText.getId());
        editText.setSaveEnabled(false);
        editText.setLongClickable(false);
    }
}
