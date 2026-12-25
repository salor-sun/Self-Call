package p075f3;

import Ma.D;
import Wc.AbstractC1580o;
import Wc.InterfaceC1575j;
import Wc.K;
import Wc.Q;
import p313w3.E;

/* JADX INFO: loaded from: classes.dex */
public final class v implements w {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Q f35476q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final AbstractC1580o f35477r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final String f35478s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final AutoCloseable f35479t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final w.a f35480u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Object f35481v = new Object();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f35482w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private InterfaceC1575j f35483x;

    public v(Q q10, AbstractC1580o abstractC1580o, String str, AutoCloseable autoCloseable, w.a aVar) {
        this.f35476q = q10;
        this.f35477r = abstractC1580o;
        this.f35478s = str;
        this.f35479t = autoCloseable;
        this.f35480u = aVar;
    }

    private final void a() {
        if (this.f35482w) {
            throw new IllegalStateException("closed");
        }
    }

    @Override // p075f3.w
    public Q K0() {
        return b();
    }

    @Override // p075f3.w
    public InterfaceC1575j P0() {
        synchronized (this.f35481v) {
            a();
            InterfaceC1575j interfaceC1575j = this.f35483x;
            if (interfaceC1575j != null) {
                return interfaceC1575j;
            }
            InterfaceC1575j interfaceC1575jD = K.d(getFileSystem().q(this.f35476q));
            this.f35483x = interfaceC1575jD;
            return interfaceC1575jD;
        }
    }

    public Q b() {
        Q q10;
        synchronized (this.f35481v) {
            a();
            q10 = this.f35476q;
        }
        return q10;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this.f35481v) {
            try {
                this.f35482w = true;
                InterfaceC1575j interfaceC1575j = this.f35483x;
                if (interfaceC1575j != null) {
                    E.h(interfaceC1575j);
                }
                AutoCloseable autoCloseable = this.f35479t;
                if (autoCloseable != null) {
                    E.i(autoCloseable);
                }
                D d10 = D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String e() {
        return this.f35478s;
    }

    @Override // p075f3.w
    public AbstractC1580o getFileSystem() {
        return this.f35477r;
    }

    @Override // p075f3.w
    public w.a getMetadata() {
        return this.f35480u;
    }
}
