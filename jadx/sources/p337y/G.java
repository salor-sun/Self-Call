package p337y;

import androidx.compose.ui.layout.j;
import androidx.compose.ui.layout.m;
import p170m0.t;

/* JADX INFO: loaded from: classes.dex */
public interface G {
    static /* synthetic */ long a(G g10, int i10, int i11, int i12, int i13, boolean z10, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createConstraints-xF2OJ5Q");
        }
        if ((i14 & 16) != 0) {
            z10 = false;
        }
        return g10.b(i10, i11, i12, i13, z10);
    }

    long b(int i10, int i11, int i12, int i13, boolean z10);

    void c(int i10, int[] iArr, int[] iArr2, j jVar);

    t e(m[] mVarArr, j jVar, int i10, int[] iArr, int i11, int i12, int[] iArr2, int i13, int i14, int i15);

    int f(m mVar);

    int g(m mVar);
}
