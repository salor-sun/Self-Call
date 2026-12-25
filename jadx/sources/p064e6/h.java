package p064e6;

import Hc.E;
import Hc.x;
import Wc.AbstractC1568c;
import Wc.C1573h;
import Wc.InterfaceC1575j;
import Wc.a0;
import Wc.r;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends E {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final E f34593r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final f f34594s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private InterfaceC1575j f34595t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f34596u;

    public static final class a extends r {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ h f34597r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(a0 a0Var, h hVar) {
            super(a0Var);
            this.f34597r = hVar;
        }

        @Override // Wc.r, Wc.a0
        public long x(C1573h c1573h, long j10) {
            n.g(c1573h, "sink");
            long jX = super.x(c1573h, j10);
            h hVar = this.f34597r;
            if (jX != -1) {
                hVar.f34596u += jX;
            }
            hVar.f34594s.a(hVar.f34596u, hVar.f34593r.j(), jX == -1);
            return jX;
        }
    }

    public h(E e10, f fVar) {
        n.g(e10, "responseBody");
        n.g(fVar, "progressListener");
        this.f34593r = e10;
        this.f34594s = fVar;
    }

    private final a0 E(a0 a0Var) {
        return new a(a0Var, this);
    }

    public final long J() {
        return this.f34596u;
    }

    @Override // Hc.E
    public InterfaceC1575j P0() {
        if (this.f34595t == null) {
            this.f34595t = AbstractC1568c.a().b(E(this.f34593r.P0()));
        }
        InterfaceC1575j interfaceC1575j = this.f34595t;
        if (interfaceC1575j != null) {
            return interfaceC1575j;
        }
        n.t("bufferedSource");
        return null;
    }

    @Override // Hc.E
    public long j() {
        return this.f34593r.j();
    }

    @Override // Hc.E
    public x m() {
        return this.f34593r.m();
    }
}
