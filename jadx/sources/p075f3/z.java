package p075f3;

import Ma.D;
import Wc.AbstractC1580o;
import Wc.InterfaceC1575j;
import Wc.K;
import Wc.Q;
import p026bb.n;
import p313w3.E;

/* JADX INFO: loaded from: classes.dex */
public final class z implements w {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AbstractC1580o f35487q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final w.a f35488r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Object f35489s = new Object();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f35490t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private InterfaceC1575j f35491u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Q f35492v;

    public z(InterfaceC1575j interfaceC1575j, AbstractC1580o abstractC1580o, w.a aVar) {
        this.f35487q = abstractC1580o;
        this.f35488r = aVar;
        this.f35491u = interfaceC1575j;
    }

    private final void a() {
        if (this.f35490t) {
            throw new IllegalStateException("closed");
        }
    }

    @Override // p075f3.w
    public Q K0() {
        Q q10;
        synchronized (this.f35489s) {
            a();
            q10 = this.f35492v;
        }
        return q10;
    }

    @Override // p075f3.w
    public InterfaceC1575j P0() {
        synchronized (this.f35489s) {
            a();
            InterfaceC1575j interfaceC1575j = this.f35491u;
            if (interfaceC1575j != null) {
                return interfaceC1575j;
            }
            AbstractC1580o fileSystem = getFileSystem();
            Q q10 = this.f35492v;
            n.d(q10);
            InterfaceC1575j interfaceC1575jD = K.d(fileSystem.q(q10));
            this.f35491u = interfaceC1575jD;
            return interfaceC1575jD;
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this.f35489s) {
            try {
                this.f35490t = true;
                InterfaceC1575j interfaceC1575j = this.f35491u;
                if (interfaceC1575j != null) {
                    E.h(interfaceC1575j);
                }
                Q q10 = this.f35492v;
                if (q10 != null) {
                    getFileSystem().h(q10);
                }
                D d10 = D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p075f3.w
    public AbstractC1580o getFileSystem() {
        return this.f35487q;
    }

    @Override // p075f3.w
    public w.a getMetadata() {
        return this.f35488r;
    }
}
