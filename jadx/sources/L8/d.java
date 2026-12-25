package L8;

import android.view.View;
import android.view.WindowInsets;
import androidx.core.view.D0;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d {
    public static final X0.b a(View view, int i10, WindowInsets windowInsets, boolean z10) {
        n.g(view, "<this>");
        if (windowInsets == null) {
            X0.b bVar = X0.b.f18408e;
            n.f(bVar, "NONE");
            return bVar;
        }
        D0 d0Z = D0.z(windowInsets, view);
        n.f(d0Z, "toWindowInsetsCompat(...)");
        if (z10) {
            X0.b bVarG = d0Z.g(i10);
            n.d(bVarG);
            return bVarG;
        }
        X0.b bVarF = d0Z.f(i10);
        n.d(bVarF);
        return bVarF;
    }

    public static /* synthetic */ X0.b b(View view, int i10, WindowInsets windowInsets, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            windowInsets = view.getRootWindowInsets();
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return a(view, i10, windowInsets, z10);
    }
}
