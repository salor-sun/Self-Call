package S3;

import androidx.lifecycle.AbstractC1803k;
import androidx.lifecycle.B;
import androidx.lifecycle.InterfaceC1809q;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class k implements j, InterfaceC1809q {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Set f16145q = new HashSet();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final AbstractC1803k f16146r;

    k(AbstractC1803k abstractC1803k) {
        this.f16146r = abstractC1803k;
        abstractC1803k.a(this);
    }

    @Override // S3.j
    public void a(l lVar) {
        this.f16145q.remove(lVar);
    }

    @Override // S3.j
    public void b(l lVar) {
        this.f16145q.add(lVar);
        if (this.f16146r.b() == AbstractC1803k.b.DESTROYED) {
            lVar.d();
        } else if (this.f16146r.b().f(AbstractC1803k.b.STARTED)) {
            lVar.c();
        } else {
            lVar.a();
        }
    }

    @B(AbstractC1803k.a.ON_DESTROY)
    public void onDestroy(androidx.lifecycle.r rVar) {
        Iterator it = Z3.l.k(this.f16145q).iterator();
        while (it.hasNext()) {
            ((l) it.next()).d();
        }
        rVar.y().d(this);
    }

    @B(AbstractC1803k.a.ON_START)
    public void onStart(androidx.lifecycle.r rVar) {
        Iterator it = Z3.l.k(this.f16145q).iterator();
        while (it.hasNext()) {
            ((l) it.next()).c();
        }
    }

    @B(AbstractC1803k.a.ON_STOP)
    public void onStop(androidx.lifecycle.r rVar) {
        Iterator it = Z3.l.k(this.f16145q).iterator();
        while (it.hasNext()) {
            ((l) it.next()).a();
        }
    }
}
