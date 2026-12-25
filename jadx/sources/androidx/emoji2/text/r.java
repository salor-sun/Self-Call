package androidx.emoji2.text;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;

/* JADX INFO: loaded from: classes.dex */
class r implements Spannable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f23701q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Spannable f23702r;

    private static class a {
        static IntStream a(CharSequence charSequence) {
            return charSequence.chars();
        }

        static IntStream b(CharSequence charSequence) {
            return charSequence.codePoints();
        }
    }

    static class b {
        b() {
        }

        boolean a(CharSequence charSequence) {
            return false;
        }
    }

    static class c extends b {
        c() {
        }

        @Override // androidx.emoji2.text.r.b
        boolean a(CharSequence charSequence) {
            return s.a(charSequence);
        }
    }

    r(Spannable spannable) {
        this.f23702r = spannable;
    }

    private void a() {
        Spannable spannable = this.f23702r;
        if (!this.f23701q && c().a(spannable)) {
            this.f23702r = new SpannableString(spannable);
        }
        this.f23701q = true;
    }

    static b c() {
        return Build.VERSION.SDK_INT < 28 ? new b() : new c();
    }

    Spannable b() {
        return this.f23702r;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i10) {
        return this.f23702r.charAt(i10);
    }

    @Override // java.lang.CharSequence
    public IntStream chars() {
        return a.a(this.f23702r);
    }

    @Override // java.lang.CharSequence
    public IntStream codePoints() {
        return a.b(this.f23702r);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f23702r.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f23702r.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f23702r.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public Object[] getSpans(int i10, int i11, Class cls) {
        return this.f23702r.getSpans(i10, i11, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f23702r.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i10, int i11, Class cls) {
        return this.f23702r.nextSpanTransition(i10, i11, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        a();
        this.f23702r.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i10, int i11, int i12) {
        a();
        this.f23702r.setSpan(obj, i10, i11, i12);
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i10, int i11) {
        return this.f23702r.subSequence(i10, i11);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f23702r.toString();
    }

    r(CharSequence charSequence) {
        this.f23702r = new SpannableString(charSequence);
    }
}
