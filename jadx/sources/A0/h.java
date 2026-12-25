package A0;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* JADX INFO: loaded from: classes.dex */
public final class h implements LineHeightSpan {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f15B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f16C;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final float f17q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f18r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f19s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final boolean f20t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f21u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final float f22v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final boolean f23w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f24x = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f25y = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f26z = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f14A = Integer.MIN_VALUE;

    public h(float f10, int i10, int i11, boolean z10, boolean z11, float f11, boolean z12) {
        this.f17q = f10;
        this.f18r = i10;
        this.f19s = i11;
        this.f20t = z10;
        this.f21u = z11;
        this.f22v = f11;
        this.f23w = z12;
        if ((0.0f <= f11 && f11 <= 1.0f) || f11 == -1.0f) {
            return;
        }
        D0.a.c("topRatio should be in [0..1] range or -1");
    }

    private final void a(Paint.FontMetricsInt fontMetricsInt) {
        int iA = i.a(fontMetricsInt);
        int iCeil = (int) Math.ceil(this.f17q);
        int i10 = iCeil - iA;
        if (this.f23w && i10 <= 0) {
            int i11 = fontMetricsInt.ascent;
            this.f25y = i11;
            int i12 = fontMetricsInt.descent;
            this.f26z = i12;
            this.f24x = i11;
            this.f14A = i12;
            this.f15B = 0;
            this.f16C = 0;
            return;
        }
        float fAbs = this.f22v;
        if (fAbs == -1.0f) {
            fAbs = Math.abs(fontMetricsInt.ascent) / i.a(fontMetricsInt);
        }
        int iCeil2 = (int) (i10 <= 0 ? Math.ceil(i10 * fAbs) : Math.ceil(i10 * (1.0f - fAbs)));
        int i13 = fontMetricsInt.descent;
        int i14 = iCeil2 + i13;
        this.f26z = i14;
        int i15 = i14 - iCeil;
        this.f25y = i15;
        if (this.f20t) {
            i15 = fontMetricsInt.ascent;
        }
        this.f24x = i15;
        if (this.f21u) {
            i14 = i13;
        }
        this.f14A = i14;
        this.f15B = fontMetricsInt.ascent - i15;
        this.f16C = i14 - i13;
    }

    public final h b(int i10, int i11, boolean z10) {
        return new h(this.f17q, i10, i11, z10, this.f21u, this.f22v, this.f23w);
    }

    public final int c() {
        return this.f15B;
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i10, int i11, int i12, int i13, Paint.FontMetricsInt fontMetricsInt) {
        if (i.a(fontMetricsInt) <= 0) {
            return;
        }
        boolean z10 = i10 == this.f18r;
        boolean z11 = i11 == this.f19s;
        if (z10 && z11 && this.f20t && this.f21u) {
            return;
        }
        if (this.f24x == Integer.MIN_VALUE) {
            a(fontMetricsInt);
        }
        fontMetricsInt.ascent = z10 ? this.f24x : this.f25y;
        fontMetricsInt.descent = z11 ? this.f14A : this.f26z;
    }

    public final int d() {
        return this.f16C;
    }

    public final boolean e() {
        return this.f21u;
    }
}
