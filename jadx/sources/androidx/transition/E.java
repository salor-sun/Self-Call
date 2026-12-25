package androidx.transition;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
abstract class E extends B {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f26064d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f26065e = true;

    static class a {
        static void a(View view, Matrix matrix) {
            view.setAnimationMatrix(matrix);
        }

        static void b(View view, Matrix matrix) {
            view.transformMatrixToGlobal(matrix);
        }

        static void c(View view, Matrix matrix) {
            view.transformMatrixToLocal(matrix);
        }
    }

    E() {
    }

    @Override // androidx.transition.B
    public void g(View view, Matrix matrix) {
        if (f26064d) {
            try {
                a.b(view, matrix);
            } catch (NoSuchMethodError unused) {
                f26064d = false;
            }
        }
    }

    @Override // androidx.transition.B
    public void h(View view, Matrix matrix) {
        if (f26065e) {
            try {
                a.c(view, matrix);
            } catch (NoSuchMethodError unused) {
                f26065e = false;
            }
        }
    }
}
