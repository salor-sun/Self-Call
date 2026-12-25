package A6;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements LineHeightSpan, i {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f159q;

    public b(float f10) {
        this.f159q = (int) Math.ceil(f10);
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i10, int i11, int i12, int i13, Paint.FontMetricsInt fontMetricsInt) {
        p026bb.n.g(charSequence, "text");
        p026bb.n.g(fontMetricsInt, "fm");
        int i14 = this.f159q;
        int i15 = fontMetricsInt.ascent;
        double d10 = (i14 - ((-i15) + fontMetricsInt.descent)) / 2.0f;
        fontMetricsInt.ascent = i15 - ((int) Math.ceil(d10));
        fontMetricsInt.descent += (int) Math.floor(d10);
        if (i10 == 0) {
            fontMetricsInt.top = fontMetricsInt.ascent;
        }
        if (i11 == charSequence.length()) {
            fontMetricsInt.bottom = fontMetricsInt.descent;
        }
    }
}
