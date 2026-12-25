package G4;

import F4.E;
import F4.F;
import F4.g;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public class c extends g implements E {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    Drawable f6362u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private F f6363v;

    public c(Drawable drawable) {
        super(drawable);
        this.f6362u = null;
    }

    @Override // F4.g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (isVisible()) {
            F f10 = this.f6363v;
            if (f10 != null) {
                f10.onDraw();
            }
            super.draw(canvas);
            Drawable drawable = this.f6362u;
            if (drawable != null) {
                drawable.setBounds(getBounds());
                this.f6362u.draw(canvas);
            }
        }
    }

    @Override // F4.g, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return -1;
    }

    @Override // F4.g, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return -1;
    }

    @Override // F4.E
    public void p(F f10) {
        this.f6363v = f10;
    }

    @Override // F4.g, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        F f10 = this.f6363v;
        if (f10 != null) {
            f10.o(z10);
        }
        return super.setVisible(z10, z11);
    }

    public void x(Drawable drawable) {
        this.f6362u = drawable;
        invalidateSelf();
    }
}
