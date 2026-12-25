package T7;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f16801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f16802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f16803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f16804d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f16805e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f16806f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f16807g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f16808h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f16809i;

    class a extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f16810c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Matrix f16811d;

        a(List list, Matrix matrix) {
            this.f16810c = list;
            this.f16811d = matrix;
        }

        @Override // T7.m.g
        public void b(Matrix matrix, S7.a aVar, int i10, Canvas canvas) {
            Iterator it = this.f16810c.iterator();
            while (it.hasNext()) {
                ((g) it.next()).b(this.f16811d, aVar, i10, canvas);
            }
        }
    }

    static class b extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final d f16813c;

        public b(d dVar) {
            this.f16813c = dVar;
        }

        @Override // T7.m.g
        public void b(Matrix matrix, S7.a aVar, int i10, Canvas canvas) {
            aVar.a(canvas, matrix, new RectF(this.f16813c.k(), this.f16813c.o(), this.f16813c.l(), this.f16813c.j()), i10, this.f16813c.m(), this.f16813c.n());
        }
    }

    static class c extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final e f16814c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f16815d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f16816e;

        public c(e eVar, float f10, float f11) {
            this.f16814c = eVar;
            this.f16815d = f10;
            this.f16816e = f11;
        }

        @Override // T7.m.g
        public void b(Matrix matrix, S7.a aVar, int i10, Canvas canvas) {
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(this.f16814c.f16825c - this.f16816e, this.f16814c.f16824b - this.f16815d), 0.0f);
            this.f16828a.set(matrix);
            this.f16828a.preTranslate(this.f16815d, this.f16816e);
            this.f16828a.preRotate(c());
            aVar.b(canvas, this.f16828a, rectF, i10);
        }

        float c() {
            return (float) Math.toDegrees(Math.atan((this.f16814c.f16825c - this.f16816e) / (this.f16814c.f16824b - this.f16815d)));
        }
    }

    public static class d extends f {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final RectF f16817h = new RectF();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f16818b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f16819c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f16820d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f16821e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f16822f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f16823g;

        public d(float f10, float f11, float f12, float f13) {
            q(f10);
            u(f11);
            r(f12);
            p(f13);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float j() {
            return this.f16821e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float k() {
            return this.f16818b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float l() {
            return this.f16820d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float m() {
            return this.f16822f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float n() {
            return this.f16823g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float o() {
            return this.f16819c;
        }

        private void p(float f10) {
            this.f16821e = f10;
        }

        private void q(float f10) {
            this.f16818b = f10;
        }

        private void r(float f10) {
            this.f16820d = f10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s(float f10) {
            this.f16822f = f10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void t(float f10) {
            this.f16823g = f10;
        }

        private void u(float f10) {
            this.f16819c = f10;
        }

        @Override // T7.m.f
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f16826a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = f16817h;
            rectF.set(k(), o(), l(), j());
            path.arcTo(rectF, m(), n(), false);
            path.transform(matrix);
        }
    }

    public static class e extends f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f16824b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f16825c;

        @Override // T7.m.f
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f16826a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f16824b, this.f16825c);
            path.transform(matrix);
        }
    }

    public static abstract class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final Matrix f16826a = new Matrix();

        public abstract void a(Matrix matrix, Path path);
    }

    static abstract class g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final Matrix f16827b = new Matrix();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Matrix f16828a = new Matrix();

        g() {
        }

        public final void a(S7.a aVar, int i10, Canvas canvas) {
            b(f16827b, aVar, i10, canvas);
        }

        public abstract void b(Matrix matrix, S7.a aVar, int i10, Canvas canvas);
    }

    public m() {
        n(0.0f, 0.0f);
    }

    private void b(float f10) {
        if (g() == f10) {
            return;
        }
        float fG = ((f10 - g()) + 360.0f) % 360.0f;
        if (fG > 180.0f) {
            return;
        }
        d dVar = new d(i(), j(), i(), j());
        dVar.s(g());
        dVar.t(fG);
        this.f16808h.add(new b(dVar));
        p(f10);
    }

    private void c(g gVar, float f10, float f11) {
        b(f10);
        this.f16808h.add(gVar);
        p(f11);
    }

    private float g() {
        return this.f16805e;
    }

    private float h() {
        return this.f16806f;
    }

    private void p(float f10) {
        this.f16805e = f10;
    }

    private void q(float f10) {
        this.f16806f = f10;
    }

    private void r(float f10) {
        this.f16803c = f10;
    }

    private void s(float f10) {
        this.f16804d = f10;
    }

    private void t(float f10) {
        this.f16801a = f10;
    }

    private void u(float f10) {
        this.f16802b = f10;
    }

    public void a(float f10, float f11, float f12, float f13, float f14, float f15) {
        d dVar = new d(f10, f11, f12, f13);
        dVar.s(f14);
        dVar.t(f15);
        this.f16807g.add(dVar);
        b bVar = new b(dVar);
        float f16 = f14 + f15;
        boolean z10 = f15 < 0.0f;
        if (z10) {
            f14 = (f14 + 180.0f) % 360.0f;
        }
        c(bVar, f14, z10 ? (180.0f + f16) % 360.0f : f16);
        double d10 = f16;
        r(((f10 + f12) * 0.5f) + (((f12 - f10) / 2.0f) * ((float) Math.cos(Math.toRadians(d10)))));
        s(((f11 + f13) * 0.5f) + (((f13 - f11) / 2.0f) * ((float) Math.sin(Math.toRadians(d10)))));
    }

    public void d(Matrix matrix, Path path) {
        int size = this.f16807g.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((f) this.f16807g.get(i10)).a(matrix, path);
        }
    }

    boolean e() {
        return this.f16809i;
    }

    g f(Matrix matrix) {
        b(h());
        return new a(new ArrayList(this.f16808h), new Matrix(matrix));
    }

    float i() {
        return this.f16803c;
    }

    float j() {
        return this.f16804d;
    }

    float k() {
        return this.f16801a;
    }

    float l() {
        return this.f16802b;
    }

    public void m(float f10, float f11) {
        e eVar = new e();
        eVar.f16824b = f10;
        eVar.f16825c = f11;
        this.f16807g.add(eVar);
        c cVar = new c(eVar, i(), j());
        c(cVar, cVar.c() + 270.0f, cVar.c() + 270.0f);
        r(f10);
        s(f11);
    }

    public void n(float f10, float f11) {
        o(f10, f11, 270.0f, 0.0f);
    }

    public void o(float f10, float f11, float f12, float f13) {
        t(f10);
        u(f11);
        r(f10);
        s(f11);
        p(f12);
        q((f12 + f13) % 360.0f);
        this.f16807g.clear();
        this.f16808h.clear();
        this.f16809i = false;
    }
}
