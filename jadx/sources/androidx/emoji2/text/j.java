package androidx.emoji2.text;

import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* JADX INFO: loaded from: classes.dex */
public abstract class j extends ReplacementSpan {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final p f23666r;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Paint.FontMetricsInt f23665q = new Paint.FontMetricsInt();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private short f23667s = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private short f23668t = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f23669u = 1.0f;

    j(p pVar) {
        p073f1.g.h(pVar, "rasterizer cannot be null");
        this.f23666r = pVar;
    }

    public final p a() {
        return this.f23666r;
    }

    final int b() {
        return this.f23667s;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
        paint.getFontMetricsInt(this.f23665q);
        Paint.FontMetricsInt fontMetricsInt2 = this.f23665q;
        this.f23669u = (Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f) / this.f23666r.e();
        this.f23668t = (short) (this.f23666r.e() * this.f23669u);
        short sI = (short) (this.f23666r.i() * this.f23669u);
        this.f23667s = sI;
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt3 = this.f23665q;
            fontMetricsInt.ascent = fontMetricsInt3.ascent;
            fontMetricsInt.descent = fontMetricsInt3.descent;
            fontMetricsInt.top = fontMetricsInt3.top;
            fontMetricsInt.bottom = fontMetricsInt3.bottom;
        }
        return sI;
    }
}
