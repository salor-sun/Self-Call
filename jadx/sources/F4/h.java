package F4;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class h extends g {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Matrix f5444u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f5445v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final int f5446w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Matrix f5447x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final RectF f5448y;

    public h(Drawable drawable, int i10, int i11) {
        super(drawable);
        this.f5444u = new Matrix();
        this.f5445v = i10 - (i10 % 90);
        this.f5446w = (i11 < 0 || i11 > 8) ? 0 : i11;
        this.f5447x = new Matrix();
        this.f5448y = new RectF();
    }

    @Override // F4.g, F4.D
    public void d(Matrix matrix) {
        p026bb.n.g(matrix, "transform");
        u(matrix);
        if (this.f5444u.isIdentity()) {
            return;
        }
        matrix.preConcat(this.f5444u);
    }

    @Override // F4.g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int i10;
        p026bb.n.g(canvas, "canvas");
        if (this.f5445v <= 0 && ((i10 = this.f5446w) == 0 || i10 == 1)) {
            super.draw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.concat(this.f5444u);
        super.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // F4.g, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        int i10 = this.f5446w;
        return (i10 == 5 || i10 == 7 || this.f5445v % 180 != 0) ? super.getIntrinsicWidth() : super.getIntrinsicHeight();
    }

    @Override // F4.g, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        int i10 = this.f5446w;
        return (i10 == 5 || i10 == 7 || this.f5445v % 180 != 0) ? super.getIntrinsicHeight() : super.getIntrinsicWidth();
    }

    @Override // F4.g, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        int i10;
        p026bb.n.g(rect, "bounds");
        Drawable current = getCurrent();
        if (current == null) {
            return;
        }
        int i11 = this.f5445v;
        if (i11 <= 0 && ((i10 = this.f5446w) == 0 || i10 == 1)) {
            current.setBounds(rect);
            return;
        }
        int i12 = this.f5446w;
        if (i12 == 2) {
            this.f5444u.setScale(-1.0f, 1.0f);
        } else if (i12 == 7) {
            this.f5444u.setRotate(270.0f, rect.centerX(), rect.centerY());
            this.f5444u.postScale(-1.0f, 1.0f);
        } else if (i12 == 4) {
            this.f5444u.setScale(1.0f, -1.0f);
        } else if (i12 != 5) {
            this.f5444u.setRotate(i11, rect.centerX(), rect.centerY());
        } else {
            this.f5444u.setRotate(270.0f, rect.centerX(), rect.centerY());
            this.f5444u.postScale(1.0f, -1.0f);
        }
        this.f5447x.reset();
        this.f5444u.invert(this.f5447x);
        this.f5448y.set(rect);
        this.f5447x.mapRect(this.f5448y);
        RectF rectF = this.f5448y;
        current.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
    }
}
