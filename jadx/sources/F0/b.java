package F0;

import android.graphics.Matrix;
import android.graphics.Shader;
import java.util.List;
import p001a0.P;
import p001a0.Q;
import p001a0.S;
import p001a0.v0;
import p001a0.w0;
import p338y0.C3224m;
import p338y0.C3241v;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final void a(C3224m c3224m, S s10, P p10, float f10, w0 w0Var, I0.j jVar, p029c0.g gVar, int i10) {
        s10.l();
        if (c3224m.x().size() <= 1) {
            b(c3224m, s10, p10, f10, w0Var, jVar, gVar, i10);
        } else {
            if (!(p10 instanceof v0)) {
                throw new Ma.n();
            }
            List listX = c3224m.x();
            int size = listX.size();
            float fMax = 0.0f;
            float height = 0.0f;
            for (int i11 = 0; i11 < size; i11++) {
                C3241v c3241v = (C3241v) listX.get(i11);
                height += c3241v.e().getHeight();
                fMax = Math.max(fMax, c3241v.e().getWidth());
            }
            Shader shaderB = ((v0) p10).b(Z.k.d((((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(height)) & 4294967295L)));
            Matrix matrix = new Matrix();
            shaderB.getLocalMatrix(matrix);
            List listX2 = c3224m.x();
            int size2 = listX2.size();
            for (int i12 = 0; i12 < size2; i12++) {
                C3241v c3241v2 = (C3241v) listX2.get(i12);
                c3241v2.e().r(s10, Q.a(shaderB), f10, w0Var, jVar, gVar, i10);
                s10.f(0.0f, c3241v2.e().getHeight());
                matrix.setTranslate(0.0f, -c3241v2.e().getHeight());
                shaderB.setLocalMatrix(matrix);
            }
        }
        s10.g();
    }

    private static final void b(C3224m c3224m, S s10, P p10, float f10, w0 w0Var, I0.j jVar, p029c0.g gVar, int i10) {
        List listX = c3224m.x();
        int size = listX.size();
        for (int i11 = 0; i11 < size; i11++) {
            C3241v c3241v = (C3241v) listX.get(i11);
            c3241v.e().r(s10, p10, f10, w0Var, jVar, gVar, i10);
            s10.f(0.0f, c3241v.e().getHeight());
        }
    }
}
