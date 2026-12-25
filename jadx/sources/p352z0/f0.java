package p352z0;

import D0.a;
import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharSequence f45814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f45815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f45816c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final TextPaint f45817d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f45818e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final TextDirectionHeuristic f45819f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Layout.Alignment f45820g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f45821h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final TextUtils.TruncateAt f45822i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f45823j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final float f45824k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final float f45825l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f45826m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f45827n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f45828o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f45829p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f45830q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f45831r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f45832s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int[] f45833t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int[] f45834u;

    public f0(CharSequence charSequence, int i10, int i11, TextPaint textPaint, int i12, TextDirectionHeuristic textDirectionHeuristic, Layout.Alignment alignment, int i13, TextUtils.TruncateAt truncateAt, int i14, float f10, float f11, int i15, boolean z10, boolean z11, int i16, int i17, int i18, int i19, int[] iArr, int[] iArr2) {
        this.f45814a = charSequence;
        this.f45815b = i10;
        this.f45816c = i11;
        this.f45817d = textPaint;
        this.f45818e = i12;
        this.f45819f = textDirectionHeuristic;
        this.f45820g = alignment;
        this.f45821h = i13;
        this.f45822i = truncateAt;
        this.f45823j = i14;
        this.f45824k = f10;
        this.f45825l = f11;
        this.f45826m = i15;
        this.f45827n = z10;
        this.f45828o = z11;
        this.f45829p = i16;
        this.f45830q = i17;
        this.f45831r = i18;
        this.f45832s = i19;
        this.f45833t = iArr;
        this.f45834u = iArr2;
        if (!(i10 >= 0 && i10 <= i11)) {
            a.a("invalid start value");
        }
        if (!(i11 >= 0 && i11 <= charSequence.length())) {
            a.a("invalid end value");
        }
        if (!(i13 >= 0)) {
            a.a("invalid maxLines value");
        }
        if (!(i12 >= 0)) {
            a.a("invalid width value");
        }
        if (!(i14 >= 0)) {
            a.a("invalid ellipsizedWidth value");
        }
        if (f10 >= 0.0f) {
            return;
        }
        a.a("invalid lineSpacingMultiplier value");
    }

    public final Layout.Alignment a() {
        return this.f45820g;
    }

    public final int b() {
        return this.f45829p;
    }

    public final TextUtils.TruncateAt c() {
        return this.f45822i;
    }

    public final int d() {
        return this.f45823j;
    }

    public final int e() {
        return this.f45816c;
    }

    public final int f() {
        return this.f45832s;
    }

    public final boolean g() {
        return this.f45827n;
    }

    public final int h() {
        return this.f45826m;
    }

    public final int[] i() {
        return this.f45833t;
    }

    public final int j() {
        return this.f45830q;
    }

    public final int k() {
        return this.f45831r;
    }

    public final float l() {
        return this.f45825l;
    }

    public final float m() {
        return this.f45824k;
    }

    public final int n() {
        return this.f45821h;
    }

    public final TextPaint o() {
        return this.f45817d;
    }

    public final int[] p() {
        return this.f45834u;
    }

    public final int q() {
        return this.f45815b;
    }

    public final CharSequence r() {
        return this.f45814a;
    }

    public final TextDirectionHeuristic s() {
        return this.f45819f;
    }

    public final boolean t() {
        return this.f45828o;
    }

    public final int u() {
        return this.f45818e;
    }
}
