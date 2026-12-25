package androidx.compose.ui.platform;

import android.graphics.Matrix;
import android.view.View;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: androidx.compose.ui.platform.j0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C1702j0 implements InterfaceC1700i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f22427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f22428b;

    public /* synthetic */ C1702j0(float[] fArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(fArr);
    }

    private final void b(float[] fArr, Matrix matrix) {
        p001a0.J.b(this.f22427a, matrix);
        M.i(fArr, this.f22427a);
    }

    private final void c(float[] fArr, float f10, float f11) {
        M.j(fArr, f10, f11, this.f22427a);
    }

    private final void d(View view, float[] fArr) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            d((View) parent, fArr);
            c(fArr, -view.getScrollX(), -view.getScrollY());
            c(fArr, view.getLeft(), view.getTop());
        } else {
            int[] iArr = this.f22428b;
            view.getLocationInWindow(iArr);
            c(fArr, -view.getScrollX(), -view.getScrollY());
            c(fArr, iArr[0], iArr[1]);
        }
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            return;
        }
        b(fArr, matrix);
    }

    @Override // androidx.compose.ui.platform.InterfaceC1700i0
    public void a(View view, float[] fArr) {
        p001a0.i0.h(fArr);
        d(view, fArr);
    }

    private C1702j0(float[] fArr) {
        this.f22427a = fArr;
        this.f22428b = new int[2];
    }
}
