package A6;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends CharacterStyle implements i {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final float f176q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final float f177r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final float f178s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f179t;

    public o(float f10, float f11, float f12, int i10) {
        this.f176q = f10;
        this.f177r = f11;
        this.f178s = f12;
        this.f179t = i10;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        p026bb.n.g(textPaint, "textPaint");
        textPaint.setShadowLayer(this.f178s, this.f176q, this.f177r, this.f179t);
    }
}
