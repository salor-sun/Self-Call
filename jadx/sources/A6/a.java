package A6;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends MetricAffectingSpan implements i {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final float f158q;

    public a(float f10) {
        this.f158q = f10;
    }

    private final void a(TextPaint textPaint) {
        if (Float.isNaN(this.f158q)) {
            return;
        }
        textPaint.setLetterSpacing(this.f158q);
    }

    public final float b() {
        return this.f158q;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        p026bb.n.g(textPaint, "paint");
        a(textPaint);
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        p026bb.n.g(textPaint, "paint");
        a(textPaint);
    }
}
