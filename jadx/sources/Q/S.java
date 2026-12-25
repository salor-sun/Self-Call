package Q;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
abstract class S {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final H f13178q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Iterator f13179r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f13180s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Map.Entry f13181t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Map.Entry f13182u;

    public S(H h10, Iterator it) {
        this.f13178q = h10;
        this.f13179r = it;
        this.f13180s = h10.i();
        d();
    }

    protected final void d() {
        this.f13181t = this.f13182u;
        this.f13182u = this.f13179r.hasNext() ? (Map.Entry) this.f13179r.next() : null;
    }

    public final boolean hasNext() {
        return this.f13182u != null;
    }

    protected final Map.Entry i() {
        return this.f13181t;
    }

    public final H m() {
        return this.f13178q;
    }

    protected final Map.Entry n() {
        return this.f13182u;
    }

    public final void remove() {
        if (m().i() != this.f13180s) {
            throw new ConcurrentModificationException();
        }
        Map.Entry entry = this.f13181t;
        if (entry == null) {
            throw new IllegalStateException();
        }
        this.f13178q.remove(entry.getKey());
        this.f13181t = null;
        Ma.D d10 = Ma.D.f10906a;
        this.f13180s = m().i();
    }
}
