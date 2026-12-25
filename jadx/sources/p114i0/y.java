package p114i0;

import androidx.compose.ui.e;
import androidx.compose.ui.input.pointer.PointerHoverIconModifierElement;

/* JADX INFO: loaded from: classes.dex */
public abstract class y {
    public static final e a(e eVar, x xVar, boolean z10) {
        return eVar.c(new PointerHoverIconModifierElement(xVar, z10));
    }

    public static /* synthetic */ e b(e eVar, x xVar, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return a(eVar, xVar, z10);
    }
}
