package p001a0;

import android.graphics.Matrix;
import android.graphics.Shader;

/* JADX INFO: loaded from: classes.dex */
public final class B0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Matrix f19700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Shader f19701b;

    private final Matrix b() {
        Matrix matrix = this.f19700a;
        if (matrix != null) {
            return matrix;
        }
        Matrix matrix2 = new Matrix();
        this.f19700a = matrix2;
        return matrix2;
    }

    public final Shader a() {
        return this.f19701b;
    }

    public final void c(Shader shader) {
        Matrix matrix = this.f19700a;
        if (matrix != null && shader != null) {
            shader.setLocalMatrix(matrix);
        }
        this.f19701b = shader;
    }

    public final void d(float[] fArr) {
        Matrix matrix;
        if (fArr == null) {
            matrix = null;
            this.f19700a = null;
        } else {
            Matrix matrixB = b();
            J.a(matrixB, fArr);
            matrix = matrixB;
        }
        Shader shader = this.f19701b;
        if (shader != null) {
            shader.setLocalMatrix(matrix);
        }
    }
}
