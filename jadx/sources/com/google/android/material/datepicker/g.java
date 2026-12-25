package com.google.android.material.datepicker;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import com.google.android.material.textfield.TextInputLayout;
import java.text.DateFormat;
import java.text.ParseException;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
abstract class g extends com.google.android.material.internal.l {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final TextInputLayout f32325q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final String f32326r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final DateFormat f32327s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final C2292a f32328t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f32329u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Runnable f32330v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Runnable f32331w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f32332x = 0;

    g(final String str, DateFormat dateFormat, TextInputLayout textInputLayout, C2292a c2292a) {
        this.f32326r = str;
        this.f32327s = dateFormat;
        this.f32325q = textInputLayout;
        this.f32328t = c2292a;
        this.f32329u = textInputLayout.getContext().getString(B7.i.f1531L);
        this.f32330v = new Runnable() { // from class: com.google.android.material.datepicker.e
            @Override // java.lang.Runnable
            public final void run() {
                g.b(this.f32321q, str);
            }
        };
    }

    public static /* synthetic */ void a(g gVar, long j10) {
        gVar.getClass();
        gVar.f32325q.setError(String.format(gVar.f32329u, gVar.g(k.a(j10))));
        gVar.d();
    }

    public static /* synthetic */ void b(g gVar, String str) {
        TextInputLayout textInputLayout = gVar.f32325q;
        DateFormat dateFormat = gVar.f32327s;
        Context context = textInputLayout.getContext();
        textInputLayout.setError(context.getString(B7.i.f1526G) + "\n" + String.format(context.getString(B7.i.f1528I), gVar.g(str)) + "\n" + String.format(context.getString(B7.i.f1527H), gVar.g(dateFormat.format(new Date(C.k().getTimeInMillis())))));
        gVar.d();
    }

    private Runnable c(final long j10) {
        return new Runnable() { // from class: com.google.android.material.datepicker.f
            @Override // java.lang.Runnable
            public final void run() {
                g.a(this.f32323q, j10);
            }
        };
    }

    private String g(String str) {
        return str.replace(' ', (char) 160);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (!Locale.getDefault().getLanguage().equals(Locale.KOREAN.getLanguage()) && editable.length() != 0 && editable.length() < this.f32326r.length() && editable.length() >= this.f32332x) {
            char cCharAt = this.f32326r.charAt(editable.length());
            if (Character.isLetterOrDigit(cCharAt)) {
                return;
            }
            editable.append(cCharAt);
        }
    }

    @Override // com.google.android.material.internal.l, android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        this.f32332x = charSequence.length();
    }

    abstract void d();

    abstract void e(Long l10);

    public void f(View view, Runnable runnable) {
        view.post(runnable);
    }

    @Override // com.google.android.material.internal.l, android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        this.f32325q.removeCallbacks(this.f32330v);
        this.f32325q.removeCallbacks(this.f32331w);
        this.f32325q.setError(null);
        e(null);
        if (TextUtils.isEmpty(charSequence) || charSequence.length() < this.f32326r.length()) {
            return;
        }
        try {
            Date date = this.f32327s.parse(charSequence.toString());
            this.f32325q.setError(null);
            long time = date.getTime();
            if (this.f32328t.g().r(time) && this.f32328t.s(time)) {
                e(Long.valueOf(date.getTime()));
                return;
            }
            Runnable runnableC = c(time);
            this.f32331w = runnableC;
            f(this.f32325q, runnableC);
        } catch (ParseException unused) {
            f(this.f32325q, this.f32330v);
        }
    }
}
