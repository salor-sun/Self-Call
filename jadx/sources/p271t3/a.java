package p271t3;

import android.graphics.RectF;
import p019b4.f;
import p019b4.g;
import p061e3.n;
import p229q3.o;
import p257s3.b;
import p257s3.e;

/* JADX INFO: loaded from: classes.dex */
final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f43204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f f43205b;

    public a(g gVar) {
        this.f43204a = gVar;
    }

    @Override // p271t3.b
    public void a(o oVar) {
        String strA = b.a(oVar);
        if (strA != null) {
            f fVar = new f();
            fVar.a(strA);
            this.f43205b = fVar;
        }
    }

    @Override // p271t3.b
    public void b(String str) {
        this.f43204a.y(str);
    }

    @Override // p271t3.b
    public void c(String str) {
        this.f43204a.v(str);
    }

    @Override // p271t3.b
    public void d(float[] fArr) {
        g gVar = this.f43204a;
        float f10 = fArr[0];
        float f11 = fArr[1];
        gVar.w(f10, f11, fArr[2] - f10, fArr[3] - f11);
    }

    @Override // p271t3.b
    public float[] e() {
        RectF rectFG = this.f43204a.g();
        if (rectFG != null) {
            return new float[]{rectFG.left, rectFG.top, rectFG.right, rectFG.bottom};
        }
        return null;
    }

    @Override // p271t3.b
    public n f(int i10, int i11) {
        return new e(this.f43204a, this.f43205b, i10, i11);
    }

    @Override // p271t3.b
    public float getHeight() {
        return this.f43204a.f();
    }

    @Override // p271t3.b
    public float getWidth() {
        return this.f43204a.h();
    }
}
