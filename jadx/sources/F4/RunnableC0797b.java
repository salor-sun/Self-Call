package F4;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;

/* JADX INFO: renamed from: F4.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class RunnableC0797b extends g implements Runnable {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f5413u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f5414v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    float f5415w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f5416x;

    public RunnableC0797b(Drawable drawable, int i10) {
        this(drawable, i10, true);
    }

    private int x() {
        return (int) ((20.0f / this.f5413u) * 360.0f);
    }

    private void y() {
        if (this.f5416x) {
            return;
        }
        this.f5416x = true;
        scheduleSelf(this, SystemClock.uptimeMillis() + 20);
    }

    @Override // F4.g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int iSave = canvas.save();
        Rect bounds = getBounds();
        int i10 = bounds.right;
        int i11 = bounds.left;
        int i12 = i10 - i11;
        int i13 = bounds.bottom;
        int i14 = bounds.top;
        int i15 = i13 - i14;
        float f10 = this.f5415w;
        if (!this.f5414v) {
            f10 = 360.0f - f10;
        }
        canvas.rotate(f10, i11 + (i12 / 2), i14 + (i15 / 2));
        super.draw(canvas);
        canvas.restoreToCount(iSave);
        y();
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f5416x = false;
        this.f5415w += x();
        invalidateSelf();
    }

    public RunnableC0797b(Drawable drawable, int i10, boolean z10) {
        super((Drawable) p132j4.k.g(drawable));
        this.f5415w = 0.0f;
        this.f5416x = false;
        this.f5413u = i10;
        this.f5414v = z10;
    }
}
