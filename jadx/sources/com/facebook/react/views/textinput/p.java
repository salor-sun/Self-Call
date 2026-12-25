package com.facebook.react.views.textinput;

import android.text.SpannableStringBuilder;
import android.widget.EditText;

/* JADX INFO: loaded from: classes2.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SpannableStringBuilder f30917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f30918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f30919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f30920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f30921e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f30922f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final CharSequence f30923g;

    public p(EditText editText) {
        p026bb.n.g(editText, "editText");
        this.f30917a = new SpannableStringBuilder(editText.getText());
        this.f30918b = editText.getTextSize();
        this.f30919c = editText.getMinLines();
        this.f30920d = editText.getMaxLines();
        this.f30921e = editText.getInputType();
        this.f30922f = editText.getBreakStrategy();
        this.f30923g = editText.getHint();
    }

    public final void a(EditText editText) {
        p026bb.n.g(editText, "editText");
        editText.setText(this.f30917a);
        editText.setTextSize(0, this.f30918b);
        editText.setMinLines(this.f30919c);
        editText.setMaxLines(this.f30920d);
        editText.setInputType(this.f30921e);
        editText.setHint(this.f30923g);
        editText.setBreakStrategy(this.f30922f);
    }
}
