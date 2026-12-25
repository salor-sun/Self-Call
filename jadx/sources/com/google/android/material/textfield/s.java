package com.google.android.material.textfield;

import android.content.Context;
import android.text.Editable;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EditText;
import com.google.android.material.internal.CheckableImageButton;
import p087g1.AbstractC2414c;

/* JADX INFO: loaded from: classes2.dex */
abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final TextInputLayout f32931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final r f32932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Context f32933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final CheckableImageButton f32934d;

    s(r rVar) {
        this.f32931a = rVar.f32914q;
        this.f32932b = rVar;
        this.f32933c = rVar.getContext();
        this.f32934d = rVar.r();
    }

    void a(Editable editable) {
    }

    void b(CharSequence charSequence, int i10, int i11, int i12) {
    }

    int c() {
        return 0;
    }

    int d() {
        return 0;
    }

    View.OnFocusChangeListener e() {
        return null;
    }

    View.OnClickListener f() {
        return null;
    }

    View.OnFocusChangeListener g() {
        return null;
    }

    AbstractC2414c.b h() {
        return null;
    }

    boolean i(int i10) {
        return true;
    }

    boolean j() {
        return false;
    }

    boolean k() {
        return false;
    }

    boolean l() {
        return false;
    }

    boolean m() {
        return false;
    }

    void n(EditText editText) {
    }

    void p(View view, AccessibilityEvent accessibilityEvent) {
    }

    void q(boolean z10) {
    }

    final void r() {
        this.f32932b.L(false);
    }

    void s() {
    }

    boolean t() {
        return false;
    }

    void u() {
    }

    void o(View view, p087g1.B b10) {
    }
}
