package p001a0;

import Z.g;
import Z.i;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class L implements o0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path f19718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RectF f19719c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float[] f19720d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Matrix f19721e;

    public L(Path path) {
        this.f19718b = path;
    }

    private final void k(g gVar) {
        if (Float.isNaN(gVar.e()) || Float.isNaN(gVar.h()) || Float.isNaN(gVar.f()) || Float.isNaN(gVar.c())) {
            M.d("Invalid rectangle, make sure no value is NaN");
        }
    }

    @Override // p001a0.o0
    public boolean a() {
        return this.f19718b.isConvex();
    }

    @Override // p001a0.o0
    public void d(g gVar, o0.b bVar) {
        k(gVar);
        if (this.f19719c == null) {
            this.f19719c = new RectF();
        }
        RectF rectF = this.f19719c;
        n.d(rectF);
        rectF.set(gVar.e(), gVar.h(), gVar.f(), gVar.c());
        Path path = this.f19718b;
        RectF rectF2 = this.f19719c;
        n.d(rectF2);
        path.addRect(rectF2, M.e(bVar));
    }

    @Override // p001a0.o0
    public void e(long j10) {
        Matrix matrix = this.f19721e;
        if (matrix == null) {
            this.f19721e = new Matrix();
        } else {
            n.d(matrix);
            matrix.reset();
        }
        Matrix matrix2 = this.f19721e;
        n.d(matrix2);
        matrix2.setTranslate(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)));
        Path path = this.f19718b;
        Matrix matrix3 = this.f19721e;
        n.d(matrix3);
        path.transform(matrix3);
    }

    @Override // p001a0.o0
    public void g(i iVar, o0.b bVar) {
        if (this.f19719c == null) {
            this.f19719c = new RectF();
        }
        RectF rectF = this.f19719c;
        n.d(rectF);
        rectF.set(iVar.e(), iVar.g(), iVar.f(), iVar.a());
        if (this.f19720d == null) {
            this.f19720d = new float[8];
        }
        float[] fArr = this.f19720d;
        n.d(fArr);
        fArr[0] = Float.intBitsToFloat((int) (iVar.h() >> 32));
        fArr[1] = Float.intBitsToFloat((int) (iVar.h() & 4294967295L));
        fArr[2] = Float.intBitsToFloat((int) (iVar.i() >> 32));
        fArr[3] = Float.intBitsToFloat((int) (iVar.i() & 4294967295L));
        fArr[4] = Float.intBitsToFloat((int) (iVar.c() >> 32));
        fArr[5] = Float.intBitsToFloat((int) (iVar.c() & 4294967295L));
        fArr[6] = Float.intBitsToFloat((int) (iVar.b() >> 32));
        fArr[7] = Float.intBitsToFloat((int) (iVar.b() & 4294967295L));
        Path path = this.f19718b;
        RectF rectF2 = this.f19719c;
        n.d(rectF2);
        float[] fArr2 = this.f19720d;
        n.d(fArr2);
        path.addRoundRect(rectF2, fArr2, M.e(bVar));
    }

    @Override // p001a0.o0
    public g getBounds() {
        if (this.f19719c == null) {
            this.f19719c = new RectF();
        }
        RectF rectF = this.f19719c;
        n.d(rectF);
        this.f19718b.computeBounds(rectF, true);
        return new g(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    @Override // p001a0.o0
    public boolean h(o0 o0Var, o0 o0Var2, int i10) {
        Path.Op op;
        q0.a aVar = q0.f19776a;
        if (q0.f(i10, aVar.a())) {
            op = Path.Op.DIFFERENCE;
        } else if (q0.f(i10, aVar.b())) {
            op = Path.Op.INTERSECT;
        } else if (q0.f(i10, aVar.c())) {
            op = Path.Op.REVERSE_DIFFERENCE;
        } else {
            op = q0.f(i10, aVar.d()) ? Path.Op.UNION : Path.Op.XOR;
        }
        Path path = this.f19718b;
        if (!(o0Var instanceof L)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path pathJ = ((L) o0Var).j();
        if (o0Var2 instanceof L) {
            return path.op(pathJ, ((L) o0Var2).j(), op);
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    @Override // p001a0.o0
    public void i(o0 o0Var, long j10) {
        Path path = this.f19718b;
        if (!(o0Var instanceof L)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        path.addPath(((L) o0Var).j(), Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)));
    }

    @Override // p001a0.o0
    public boolean isEmpty() {
        return this.f19718b.isEmpty();
    }

    public final Path j() {
        return this.f19718b;
    }

    @Override // p001a0.o0
    public void r() {
        this.f19718b.rewind();
    }

    @Override // p001a0.o0
    public void reset() {
        this.f19718b.reset();
    }

    public /* synthetic */ L(Path path, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new Path() : path);
    }
}
