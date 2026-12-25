package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: renamed from: androidx.appcompat.widget.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
class C1669n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextView f21305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p255s1.f f21306b;

    C1669n(TextView textView) {
        this.f21305a = textView;
        this.f21306b = new p255s1.f(textView, false);
    }

    InputFilter[] a(InputFilter[] inputFilterArr) {
        return this.f21306b.a(inputFilterArr);
    }

    public boolean b() {
        return this.f21306b.b();
    }

    void c(AttributeSet attributeSet, int i10) {
        TypedArray typedArrayObtainStyledAttributes = this.f21305a.getContext().obtainStyledAttributes(attributeSet, p099h.j.f36433g0, i10, 0);
        try {
            boolean z10 = typedArrayObtainStyledAttributes.hasValue(p099h.j.f36503u0) ? typedArrayObtainStyledAttributes.getBoolean(p099h.j.f36503u0, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            e(z10);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    void d(boolean z10) {
        this.f21306b.c(z10);
    }

    void e(boolean z10) {
        this.f21306b.d(z10);
    }

    public TransformationMethod f(TransformationMethod transformationMethod) {
        return this.f21306b.e(transformationMethod);
    }
}
