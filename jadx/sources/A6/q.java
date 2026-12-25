package A6;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* JADX INFO: loaded from: classes2.dex */
public final class q extends ReplacementSpan implements i {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f181q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f182r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f183s;

    public q(int i10, int i11, int i12) {
        this.f181q = i10;
        this.f182r = i11;
        this.f183s = i12;
    }

    public final int a() {
        return this.f183s;
    }

    public final int b() {
        return this.f181q;
    }

    public final int c() {
        return this.f182r;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i10, int i11, float f10, int i12, int i13, int i14, Paint paint) {
        p026bb.n.g(canvas, "canvas");
        p026bb.n.g(paint, "paint");
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
        p026bb.n.g(paint, "paint");
        if (fontMetricsInt != null) {
            int i12 = -this.f183s;
            fontMetricsInt.ascent = i12;
            fontMetricsInt.descent = 0;
            fontMetricsInt.top = i12;
            fontMetricsInt.bottom = 0;
        }
        return this.f182r;
    }
}
