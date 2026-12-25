package androidx.compose.ui.platform;

import android.view.ViewGroup;

/* JADX INFO: renamed from: androidx.compose.ui.platform.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C1698h0 extends androidx.compose.ui.e.c implements p254s0.a {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private ViewGroup f22421E;

    public C1698h0(ViewGroup viewGroup) {
        this.f22421E = viewGroup;
    }

    @Override // p254s0.a
    public Object A0(p170m0.i iVar, p012ab.a aVar, Qa.e eVar) {
        long jE = p170m0.j.e(iVar);
        Z.g gVar = (Z.g) aVar.invoke();
        Z.g gVarN = gVar != null ? gVar.n(jE) : null;
        if (gVarN != null) {
            this.f22421E.requestRectangleOnScreen(p001a0.s0.b(gVarN), false);
        }
        return Ma.D.f10906a;
    }

    public final void M1(ViewGroup viewGroup) {
        this.f22421E = viewGroup;
    }
}
