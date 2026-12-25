package F4;

import android.graphics.Canvas;
import android.graphics.drawable.NinePatchDrawable;

/* JADX INFO: loaded from: classes.dex */
public final class n extends m {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(NinePatchDrawable ninePatchDrawable) {
        super(ninePatchDrawable);
        p026bb.n.g(ninePatchDrawable, "ninePatchDrawable");
    }

    @Override // F4.m, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        p026bb.n.g(canvas, "canvas");
        if (p301v5.b.d()) {
            p301v5.b.a("RoundedNinePatchDrawable#draw");
        }
        if (!f()) {
            super.draw(canvas);
            if (p301v5.b.d()) {
                p301v5.b.b();
                return;
            }
            return;
        }
        l();
        g();
        canvas.clipPath(this.f5515u);
        super.draw(canvas);
        if (p301v5.b.d()) {
            p301v5.b.b();
        }
    }
}
