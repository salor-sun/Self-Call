package F4;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class o extends g {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final Matrix f5521A;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private q f5522u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Object f5523v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public PointF f5524w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f5525x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f5526y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Matrix f5527z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Drawable drawable, q qVar) {
        super(drawable);
        p026bb.n.g(qVar, "scaleType");
        this.f5521A = new Matrix();
        this.f5522u = qVar;
    }

    private final void y() {
        Drawable current = getCurrent();
        if (current == null) {
            return;
        }
        if (this.f5525x == current.getIntrinsicWidth() && this.f5526y == current.getIntrinsicHeight()) {
            return;
        }
        x();
    }

    public final q A() {
        return this.f5522u;
    }

    public final void B(PointF pointF) {
        if (p132j4.i.a(this.f5524w, pointF)) {
            return;
        }
        if (pointF == null) {
            this.f5524w = null;
        } else {
            if (this.f5524w == null) {
                this.f5524w = new PointF();
            }
            PointF pointF2 = this.f5524w;
            p026bb.n.d(pointF2);
            pointF2.set(pointF);
        }
        x();
        invalidateSelf();
    }

    public final void C(q qVar) {
        p026bb.n.g(qVar, "scaleType");
        if (p132j4.i.a(this.f5522u, qVar)) {
            return;
        }
        this.f5522u = qVar;
        this.f5523v = null;
        x();
        invalidateSelf();
    }

    @Override // F4.g, F4.D
    public void d(Matrix matrix) {
        p026bb.n.g(matrix, "transform");
        u(matrix);
        y();
        Matrix matrix2 = this.f5527z;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
    }

    @Override // F4.g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        p026bb.n.g(canvas, "canvas");
        y();
        if (this.f5527z == null) {
            super.draw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.clipRect(getBounds());
        canvas.concat(this.f5527z);
        super.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // F4.g, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        p026bb.n.g(rect, "bounds");
        x();
    }

    @Override // F4.g
    public Drawable v(Drawable drawable) {
        Drawable drawableV = super.v(drawable);
        x();
        return drawableV;
    }

    public final void x() {
        float f10;
        Drawable current = getCurrent();
        if (current == null) {
            this.f5526y = 0;
            this.f5525x = 0;
            this.f5527z = null;
            return;
        }
        Rect bounds = getBounds();
        p026bb.n.f(bounds, "getBounds(...)");
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        int intrinsicWidth = current.getIntrinsicWidth();
        this.f5525x = intrinsicWidth;
        int intrinsicHeight = current.getIntrinsicHeight();
        this.f5526y = intrinsicHeight;
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            current.setBounds(bounds);
            this.f5527z = null;
            return;
        }
        if (intrinsicWidth == iWidth && intrinsicHeight == iHeight) {
            current.setBounds(bounds);
            this.f5527z = null;
            return;
        }
        if (this.f5522u == q.f5528a) {
            current.setBounds(bounds);
            this.f5527z = null;
            return;
        }
        current.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        this.f5521A.reset();
        q qVar = this.f5522u;
        Matrix matrix = this.f5521A;
        PointF pointF = this.f5524w;
        float f11 = 0.5f;
        if (pointF != null) {
            p026bb.n.d(pointF);
            f10 = pointF.x;
        } else {
            f10 = 0.5f;
        }
        PointF pointF2 = this.f5524w;
        if (pointF2 != null) {
            p026bb.n.d(pointF2);
            f11 = pointF2.y;
        }
        qVar.a(matrix, bounds, intrinsicWidth, intrinsicHeight, f10, f11);
        this.f5527z = this.f5521A;
    }

    public final PointF z() {
        return this.f5524w;
    }
}
