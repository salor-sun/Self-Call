package p188n4;

import p132j4.k;
import p146k4.a;

/* JADX INFO: loaded from: classes.dex */
public class b extends a {
    private b(i iVar, a.c cVar, Throwable th) {
        super(iVar, cVar, th);
    }

    protected void finalize() throws Throwable {
        try {
            synchronized (this) {
                if (this.f39689q) {
                    super.finalize();
                    return;
                }
                Object objF = this.f39690r.f();
                a.K("DefaultCloseableReference", "Finalized without closing: %x %x (type = %s)", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(this.f39690r)), objF == null ? null : objF.getClass().getName());
                a.c cVar = this.f39691s;
                if (cVar != null) {
                    cVar.b(this.f39690r, this.f39692t);
                }
                close();
                super.finalize();
            }
        } catch (Throwable th) {
            super.finalize();
            throw th;
        }
    }

    @Override // p188n4.a
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public a clone() {
        k.i(T());
        return new b(this.f39690r, this.f39691s, this.f39692t != null ? new Throwable() : null);
    }

    b(Object obj, h hVar, a.c cVar, Throwable th) {
        super(obj, hVar, cVar, th, true);
    }
}
