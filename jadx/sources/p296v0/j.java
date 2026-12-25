package p296v0;

import K0.p;
import android.graphics.Region;
import p001a0.s0;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
final class j implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Region f44412a = new Region();

    @Override // p296v0.D
    public boolean a(D d10) {
        Region region = this.f44412a;
        n.e(d10, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticRegionImpl");
        return region.op(((j) d10).f44412a, Region.Op.INTERSECT);
    }

    @Override // p296v0.D
    public void b(p pVar) {
        this.f44412a.set(pVar.f(), pVar.h(), pVar.g(), pVar.d());
    }

    @Override // p296v0.D
    public boolean c(p pVar) {
        return this.f44412a.op(pVar.f(), pVar.h(), pVar.g(), pVar.d(), Region.Op.DIFFERENCE);
    }

    @Override // p296v0.D
    public p getBounds() {
        return s0.d(this.f44412a.getBounds());
    }

    @Override // p296v0.D
    public boolean isEmpty() {
        return this.f44412a.isEmpty();
    }
}
