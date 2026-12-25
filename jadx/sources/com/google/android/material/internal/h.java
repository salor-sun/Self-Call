package com.google.android.material.internal;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
final class h {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final int f32582n = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CharSequence f32583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TextPaint f32584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f32585c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f32587e;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f32594l;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f32586d = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Layout.Alignment f32588f = Layout.Alignment.ALIGN_NORMAL;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f32589g = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f32590h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f32591i = 1.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f32592j = f32582n;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f32593k = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private TextUtils.TruncateAt f32595m = null;

    static class a extends Exception {
    }

    private h(CharSequence charSequence, TextPaint textPaint, int i10) {
        this.f32583a = charSequence;
        this.f32584b = textPaint;
        this.f32585c = i10;
        this.f32587e = charSequence.length();
    }

    public static h b(CharSequence charSequence, TextPaint textPaint, int i10) {
        return new h(charSequence, textPaint, i10);
    }

    public StaticLayout a() {
        if (this.f32583a == null) {
            this.f32583a = "";
        }
        int iMax = Math.max(0, this.f32585c);
        CharSequence charSequenceEllipsize = this.f32583a;
        if (this.f32589g == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.f32584b, iMax, this.f32595m);
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.f32587e);
        this.f32587e = iMin;
        if (this.f32594l && this.f32589g == 1) {
            this.f32588f = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, this.f32586d, iMin, this.f32584b, iMax);
        builderObtain.setAlignment(this.f32588f);
        builderObtain.setIncludePad(this.f32593k);
        builderObtain.setTextDirection(this.f32594l ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.f32595m;
        if (truncateAt != null) {
            builderObtain.setEllipsize(truncateAt);
        }
        builderObtain.setMaxLines(this.f32589g);
        float f10 = this.f32590h;
        if (f10 != 0.0f || this.f32591i != 1.0f) {
            builderObtain.setLineSpacing(f10, this.f32591i);
        }
        if (this.f32589g > 1) {
            builderObtain.setHyphenationFrequency(this.f32592j);
        }
        return builderObtain.build();
    }

    public h c(Layout.Alignment alignment) {
        this.f32588f = alignment;
        return this;
    }

    public h d(TextUtils.TruncateAt truncateAt) {
        this.f32595m = truncateAt;
        return this;
    }

    public h e(int i10) {
        this.f32592j = i10;
        return this;
    }

    public h f(boolean z10) {
        this.f32593k = z10;
        return this;
    }

    public h g(boolean z10) {
        this.f32594l = z10;
        return this;
    }

    public h h(float f10, float f11) {
        this.f32590h = f10;
        this.f32591i = f11;
        return this;
    }

    public h i(int i10) {
        this.f32589g = i10;
        return this;
    }

    public h j(i iVar) {
        return this;
    }
}
