package A6;

import android.graphics.Color;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends CharacterStyle implements UpdateAppearance, i {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final float f169q;

    public h(float f10) {
        this.f169q = f10;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        p026bb.n.g(textPaint, "paint");
        textPaint.setAlpha(p055db.a.c(Color.alpha(textPaint.getColor()) * this.f169q));
        int i10 = textPaint.bgColor;
        if (i10 != 0) {
            textPaint.bgColor = Color.argb(p055db.a.c(Color.alpha(i10) * this.f169q), Color.red(textPaint.bgColor), Color.green(textPaint.bgColor), Color.blue(textPaint.bgColor));
        }
    }
}
