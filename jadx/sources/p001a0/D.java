package p001a0;

import android.graphics.Canvas;
import android.graphics.Region;

/* JADX INFO: loaded from: classes.dex */
public final class D implements S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Canvas f19702a = E.f19704a;

    @Override // p001a0.S
    public void a(o0 o0Var, int i10) {
        Canvas canvas = this.f19702a;
        if (!(o0Var instanceof L)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.clipPath(((L) o0Var).j(), q(i10));
    }

    @Override // p001a0.S
    public void b(float f10, float f11, float f12, float f13, int i10) {
        this.f19702a.clipRect(f10, f11, f12, f13, q(i10));
    }

    @Override // p001a0.S
    public void c(float f10, float f11, float f12, float f13, float f14, float f15, m0 m0Var) {
        this.f19702a.drawRoundRect(f10, f11, f12, f13, f14, f15, m0Var.y());
    }

    @Override // p001a0.S
    public void f(float f10, float f11) {
        this.f19702a.translate(f10, f11);
    }

    @Override // p001a0.S
    public void g() {
        this.f19702a.restore();
    }

    @Override // p001a0.S
    public void h(long j10, float f10, m0 m0Var) {
        this.f19702a.drawCircle(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)), f10, m0Var.y());
    }

    @Override // p001a0.S
    public void i() {
        U.f19731a.a(this.f19702a, true);
    }

    @Override // p001a0.S
    public void j(float f10, float f11, float f12, float f13, m0 m0Var) {
        this.f19702a.drawRect(f10, f11, f12, f13, m0Var.y());
    }

    @Override // p001a0.S
    public void k(o0 o0Var, m0 m0Var) {
        Canvas canvas = this.f19702a;
        if (!(o0Var instanceof L)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.drawPath(((L) o0Var).j(), m0Var.y());
    }

    @Override // p001a0.S
    public void l() {
        this.f19702a.save();
    }

    @Override // p001a0.S
    public void m() {
        U.f19731a.a(this.f19702a, false);
    }

    public final Canvas o() {
        return this.f19702a;
    }

    public final void p(Canvas canvas) {
        this.f19702a = canvas;
    }

    public final Region.Op q(int i10) {
        return Y.d(i10, Y.f19736a.a()) ? Region.Op.DIFFERENCE : Region.Op.INTERSECT;
    }
}
