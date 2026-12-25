package A0;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* JADX INFO: loaded from: classes.dex */
public final class l extends CharacterStyle {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f39a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f40b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f41c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f42d;

    public l(int i10, float f10, float f11, float f12) {
        this.f39a = i10;
        this.f40b = f10;
        this.f41c = f11;
        this.f42d = f12;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        textPaint.setShadowLayer(this.f42d, this.f40b, this.f41c, this.f39a);
    }
}
