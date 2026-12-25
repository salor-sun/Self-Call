package androidx.compose.ui.focus;

import p198o0.InterfaceC2702j;

/* JADX INFO: loaded from: classes.dex */
public interface i extends InterfaceC2702j {
    static /* synthetic */ boolean b0(i iVar, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestFocus-3ESFkO8");
        }
        if ((i11 & 1) != 0) {
            i10 = b.f21752b.b();
        }
        return iVar.b(i10);
    }

    Y.n N();

    boolean b(int i10);
}
