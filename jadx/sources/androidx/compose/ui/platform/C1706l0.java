package androidx.compose.ui.platform;

import android.graphics.Matrix;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: renamed from: androidx.compose.ui.platform.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C1706l0 implements InterfaceC1700i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Matrix f22434a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f22435b = new int[2];

    @Override // androidx.compose.ui.platform.InterfaceC1700i0
    public void a(View view, float[] fArr) {
        this.f22434a.reset();
        view.transformMatrixToGlobal(this.f22434a);
        ViewParent parent = view.getParent();
        while (parent instanceof View) {
            view = parent;
            parent = view.getParent();
        }
        view.getLocationOnScreen(this.f22435b);
        int[] iArr = this.f22435b;
        int i10 = iArr[0];
        int i11 = iArr[1];
        view.getLocationInWindow(iArr);
        int[] iArr2 = this.f22435b;
        this.f22434a.postTranslate(iArr2[0] - i10, iArr2[1] - i11);
        p001a0.J.b(fArr, this.f22434a);
    }
}
