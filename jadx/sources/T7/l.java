package T7;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes2.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m[] f16783a = new m[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Matrix[] f16784b = new Matrix[4];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Matrix[] f16785c = new Matrix[4];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final PointF f16786d = new PointF();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Path f16787e = new Path();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Path f16788f = new Path();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final m f16789g = new m();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float[] f16790h = new float[2];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float[] f16791i = new float[2];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Path f16792j = new Path();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Path f16793k = new Path();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f16794l = true;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final l f16795a = new l();
    }

    public interface b {
        void a(m mVar, Matrix matrix, int i10);

        void b(m mVar, Matrix matrix, int i10);
    }

    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final k f16796a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Path f16797b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final RectF f16798c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final b f16799d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f16800e;

        c(k kVar, float f10, RectF rectF, b bVar, Path path) {
            this.f16799d = bVar;
            this.f16796a = kVar;
            this.f16800e = f10;
            this.f16798c = rectF;
            this.f16797b = path;
        }
    }

    public l() {
        for (int i10 = 0; i10 < 4; i10++) {
            this.f16783a[i10] = new m();
            this.f16784b[i10] = new Matrix();
            this.f16785c[i10] = new Matrix();
        }
    }

    private float a(int i10) {
        return ((i10 + 1) % 4) * 90;
    }

    private void b(c cVar, int i10) {
        this.f16790h[0] = this.f16783a[i10].k();
        this.f16790h[1] = this.f16783a[i10].l();
        this.f16784b[i10].mapPoints(this.f16790h);
        if (i10 == 0) {
            Path path = cVar.f16797b;
            float[] fArr = this.f16790h;
            path.moveTo(fArr[0], fArr[1]);
        } else {
            Path path2 = cVar.f16797b;
            float[] fArr2 = this.f16790h;
            path2.lineTo(fArr2[0], fArr2[1]);
        }
        this.f16783a[i10].d(this.f16784b[i10], cVar.f16797b);
        b bVar = cVar.f16799d;
        if (bVar != null) {
            bVar.b(this.f16783a[i10], this.f16784b[i10], i10);
        }
    }

    private void c(c cVar, int i10) {
        int i11 = (i10 + 1) % 4;
        this.f16790h[0] = this.f16783a[i10].i();
        this.f16790h[1] = this.f16783a[i10].j();
        this.f16784b[i10].mapPoints(this.f16790h);
        this.f16791i[0] = this.f16783a[i11].k();
        this.f16791i[1] = this.f16783a[i11].l();
        this.f16784b[i11].mapPoints(this.f16791i);
        float[] fArr = this.f16790h;
        float f10 = fArr[0];
        float[] fArr2 = this.f16791i;
        float fMax = Math.max(((float) Math.hypot(f10 - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, 0.0f);
        float fI = i(cVar.f16798c, i10);
        this.f16789g.n(0.0f, 0.0f);
        f fVarJ = j(i10, cVar.f16796a);
        fVarJ.b(fMax, fI, cVar.f16800e, this.f16789g);
        this.f16792j.reset();
        this.f16789g.d(this.f16785c[i10], this.f16792j);
        if (this.f16794l && (fVarJ.a() || l(this.f16792j, i10) || l(this.f16792j, i11))) {
            Path path = this.f16792j;
            path.op(path, this.f16788f, Path.Op.DIFFERENCE);
            this.f16790h[0] = this.f16789g.k();
            this.f16790h[1] = this.f16789g.l();
            this.f16785c[i10].mapPoints(this.f16790h);
            Path path2 = this.f16787e;
            float[] fArr3 = this.f16790h;
            path2.moveTo(fArr3[0], fArr3[1]);
            this.f16789g.d(this.f16785c[i10], this.f16787e);
        } else {
            this.f16789g.d(this.f16785c[i10], cVar.f16797b);
        }
        b bVar = cVar.f16799d;
        if (bVar != null) {
            bVar.a(this.f16789g, this.f16785c[i10], i10);
        }
    }

    private void f(int i10, RectF rectF, PointF pointF) {
        if (i10 == 1) {
            pointF.set(rectF.right, rectF.bottom);
            return;
        }
        if (i10 == 2) {
            pointF.set(rectF.left, rectF.bottom);
        } else if (i10 != 3) {
            pointF.set(rectF.right, rectF.top);
        } else {
            pointF.set(rectF.left, rectF.top);
        }
    }

    private T7.c g(int i10, k kVar) {
        if (i10 == 1) {
            return kVar.l();
        }
        if (i10 != 2) {
            return i10 != 3 ? kVar.t() : kVar.r();
        }
        return kVar.j();
    }

    private d h(int i10, k kVar) {
        if (i10 == 1) {
            return kVar.k();
        }
        if (i10 != 2) {
            return i10 != 3 ? kVar.s() : kVar.q();
        }
        return kVar.i();
    }

    private float i(RectF rectF, int i10) {
        float[] fArr = this.f16790h;
        m mVar = this.f16783a[i10];
        fArr[0] = mVar.f16803c;
        fArr[1] = mVar.f16804d;
        this.f16784b[i10].mapPoints(fArr);
        return (i10 == 1 || i10 == 3) ? Math.abs(rectF.centerX() - this.f16790h[0]) : Math.abs(rectF.centerY() - this.f16790h[1]);
    }

    private f j(int i10, k kVar) {
        if (i10 == 1) {
            return kVar.h();
        }
        if (i10 != 2) {
            return i10 != 3 ? kVar.o() : kVar.p();
        }
        return kVar.n();
    }

    public static l k() {
        return a.f16795a;
    }

    private boolean l(Path path, int i10) {
        this.f16793k.reset();
        this.f16783a[i10].d(this.f16784b[i10], this.f16793k);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.f16793k.computeBounds(rectF, true);
        path.op(this.f16793k, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        return !rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f);
    }

    private void m(c cVar, int i10) {
        h(i10, cVar.f16796a).b(this.f16783a[i10], 90.0f, cVar.f16800e, cVar.f16798c, g(i10, cVar.f16796a));
        float fA = a(i10);
        this.f16784b[i10].reset();
        f(i10, cVar.f16798c, this.f16786d);
        Matrix matrix = this.f16784b[i10];
        PointF pointF = this.f16786d;
        matrix.setTranslate(pointF.x, pointF.y);
        this.f16784b[i10].preRotate(fA);
    }

    private void n(int i10) {
        this.f16790h[0] = this.f16783a[i10].i();
        this.f16790h[1] = this.f16783a[i10].j();
        this.f16784b[i10].mapPoints(this.f16790h);
        float fA = a(i10);
        this.f16785c[i10].reset();
        Matrix matrix = this.f16785c[i10];
        float[] fArr = this.f16790h;
        matrix.setTranslate(fArr[0], fArr[1]);
        this.f16785c[i10].preRotate(fA);
    }

    public void d(k kVar, float f10, RectF rectF, b bVar, Path path) {
        path.rewind();
        this.f16787e.rewind();
        this.f16788f.rewind();
        this.f16788f.addRect(rectF, Path.Direction.CW);
        c cVar = new c(kVar, f10, rectF, bVar, path);
        for (int i10 = 0; i10 < 4; i10++) {
            m(cVar, i10);
            n(i10);
        }
        for (int i11 = 0; i11 < 4; i11++) {
            b(cVar, i11);
            c(cVar, i11);
        }
        path.close();
        this.f16787e.close();
        if (this.f16787e.isEmpty()) {
            return;
        }
        path.op(this.f16787e, Path.Op.UNION);
    }

    public void e(k kVar, float f10, RectF rectF, Path path) {
        d(kVar, f10, rectF, null, path);
    }
}
