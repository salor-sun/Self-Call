package p157l1;

import Na.AbstractC1199u;
import java.util.ArrayList;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList f38717a = new ArrayList();

    public final void a(b bVar) {
        n.g(bVar, "listener");
        this.f38717a.add(bVar);
    }

    public final void b() {
        for (int iN = AbstractC1199u.n(this.f38717a); -1 < iN; iN--) {
            ((b) this.f38717a.get(iN)).c();
        }
    }

    public final void c(b bVar) {
        n.g(bVar, "listener");
        this.f38717a.remove(bVar);
    }
}
