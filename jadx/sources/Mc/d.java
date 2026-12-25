package Mc;

import Hc.C0917a;
import Hc.F;
import Hc.r;
import Hc.u;
import Hc.z;
import Ma.D;
import java.io.IOException;
import java.net.Socket;
import java.util.List;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f10986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0917a f10987b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f10988c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final r f10989d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private j.b f10990e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private j f10991f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f10992g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f10993h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f10994i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private F f10995j;

    public d(g gVar, C0917a c0917a, e eVar, r rVar) {
        n.g(gVar, "connectionPool");
        n.g(c0917a, "address");
        n.g(eVar, "call");
        n.g(rVar, "eventListener");
        this.f10986a = gVar;
        this.f10987b = c0917a;
        this.f10988c = eVar;
        this.f10989d = rVar;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x012c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0146  */
    /* JADX WARN: Code duplicated, block: B:76:0x0147 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private final f b(int i10, int i11, int i12, int i13, boolean z10) throws IOException {
        List listA;
        f fVar;
        Socket socketX;
        if (this.f10988c.J()) {
            throw new IOException("Canceled");
        }
        f fVarM = this.f10988c.m();
        if (fVarM != null) {
            synchronized (fVarM) {
                try {
                    socketX = (fVarM.p() || !g(fVarM.A().a().l())) ? this.f10988c.x() : null;
                    D d10 = D.f10906a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f10988c.m() != null) {
                if (socketX == null) {
                    return fVarM;
                }
                throw new IllegalStateException("Check failed.");
            }
            if (socketX != null) {
                Ic.e.n(socketX);
            }
            this.f10989d.l(this.f10988c, fVarM);
        }
        this.f10992g = 0;
        this.f10993h = 0;
        this.f10994i = 0;
        if (this.f10986a.a(this.f10987b, this.f10988c, null, false)) {
            f fVarM2 = this.f10988c.m();
            n.d(fVarM2);
            this.f10989d.k(this.f10988c, fVarM2);
            return fVarM2;
        }
        F fC = this.f10995j;
        try {
            if (fC == null) {
                j.b bVar = this.f10990e;
                if (bVar != null) {
                    n.d(bVar);
                    if (bVar.b()) {
                        j.b bVar2 = this.f10990e;
                        n.d(bVar2);
                        fC = bVar2.c();
                    }
                    fVar = new f(this.f10986a, fC);
                    this.f10988c.A(fVar);
                    fVar.f(i10, i11, i12, i13, z10, this.f10988c, this.f10989d);
                    this.f10988c.A(null);
                    this.f10988c.l().y().a(fVar.A());
                    if (this.f10986a.a(this.f10987b, this.f10988c, listA, true)) {
                        f fVarM3 = this.f10988c.m();
                        n.d(fVarM3);
                        this.f10995j = fC;
                        Ic.e.n(fVar.E());
                        this.f10989d.k(this.f10988c, fVarM3);
                        return fVarM3;
                    }
                    synchronized (fVar) {
                        this.f10986a.e(fVar);
                        this.f10988c.e(fVar);
                        D d11 = D.f10906a;
                    }
                    this.f10989d.k(this.f10988c, fVar);
                    return fVar;
                }
                j jVar = this.f10991f;
                if (jVar == null) {
                    jVar = new j(this.f10987b, this.f10988c.l().y(), this.f10988c, this.f10989d);
                    this.f10991f = jVar;
                }
                j.b bVarC = jVar.c();
                this.f10990e = bVarC;
                listA = bVarC.a();
                if (this.f10988c.J()) {
                    throw new IOException("Canceled");
                }
                if (this.f10986a.a(this.f10987b, this.f10988c, listA, false)) {
                    f fVarM4 = this.f10988c.m();
                    n.d(fVarM4);
                    this.f10989d.k(this.f10988c, fVarM4);
                    return fVarM4;
                }
                fC = bVarC.c();
                fVar = new f(this.f10986a, fC);
                this.f10988c.A(fVar);
                fVar.f(i10, i11, i12, i13, z10, this.f10988c, this.f10989d);
                this.f10988c.A(null);
                this.f10988c.l().y().a(fVar.A());
                if (this.f10986a.a(this.f10987b, this.f10988c, listA, true)) {
                    f fVarM5 = this.f10988c.m();
                    n.d(fVarM5);
                    this.f10995j = fC;
                    Ic.e.n(fVar.E());
                    this.f10989d.k(this.f10988c, fVarM5);
                    return fVarM5;
                }
                synchronized (fVar) {
                    this.f10986a.e(fVar);
                    this.f10988c.e(fVar);
                    D d12 = D.f10906a;
                    this.f10989d.k(this.f10988c, fVar);
                    return fVar;
                }
            }
            n.d(fC);
            this.f10995j = null;
            fVar.f(i10, i11, i12, i13, z10, this.f10988c, this.f10989d);
            this.f10988c.A(null);
            this.f10988c.l().y().a(fVar.A());
            if (this.f10986a.a(this.f10987b, this.f10988c, listA, true)) {
                f fVarM6 = this.f10988c.m();
                n.d(fVarM6);
                this.f10995j = fC;
                Ic.e.n(fVar.E());
                this.f10989d.k(this.f10988c, fVarM6);
                return fVarM6;
            }
            synchronized (fVar) {
                this.f10986a.e(fVar);
                this.f10988c.e(fVar);
                D d13 = D.f10906a;
                this.f10989d.k(this.f10988c, fVar);
                return fVar;
            }
        } catch (Throwable th2) {
            this.f10988c.A(null);
            throw th2;
        }
        listA = null;
        fVar = new f(this.f10986a, fC);
        this.f10988c.A(fVar);
    }

    private final f c(int i10, int i11, int i12, int i13, boolean z10, boolean z11) throws IOException {
        while (true) {
            f fVarB = b(i10, i11, i12, i13, z10);
            boolean z12 = z10;
            int i14 = i13;
            int i15 = i12;
            int i16 = i11;
            int i17 = i10;
            if (fVarB.u(z11)) {
                return fVarB;
            }
            fVarB.z();
            if (this.f10995j == null) {
                j.b bVar = this.f10990e;
                if (bVar != null ? bVar.b() : true) {
                    continue;
                } else {
                    j jVar = this.f10991f;
                    if (!(jVar != null ? jVar.a() : true)) {
                        throw new IOException("exhausted all routes");
                    }
                }
            }
            i10 = i17;
            i11 = i16;
            i12 = i15;
            i13 = i14;
            z10 = z12;
        }
    }

    private final F f() {
        f fVarM;
        if (this.f10992g > 1 || this.f10993h > 1 || this.f10994i > 0 || (fVarM = this.f10988c.m()) == null) {
            return null;
        }
        synchronized (fVarM) {
            if (fVarM.q() != 0) {
                return null;
            }
            if (Ic.e.j(fVarM.A().a().l(), this.f10987b.l())) {
                return fVarM.A();
            }
            return null;
        }
    }

    public final Nc.d a(z zVar, Nc.g gVar) {
        n.g(zVar, "client");
        n.g(gVar, "chain");
        try {
            try {
                return c(gVar.f(), gVar.h(), gVar.j(), zVar.G(), zVar.N(), !n.c(gVar.i().j(), "GET")).w(zVar, gVar);
            } catch (i e10) {
                e = e10;
                i iVar = e;
                h(iVar.c());
                throw iVar;
            } catch (IOException e11) {
                e = e11;
                IOException iOException = e;
                h(iOException);
                throw new i(iOException);
            }
        } catch (i e12) {
            e = e12;
        } catch (IOException e13) {
            e = e13;
        }
    }

    public final C0917a d() {
        return this.f10987b;
    }

    public final boolean e() {
        j jVar;
        if (this.f10992g == 0 && this.f10993h == 0 && this.f10994i == 0) {
            return false;
        }
        if (this.f10995j != null) {
            return true;
        }
        F f10 = f();
        if (f10 != null) {
            this.f10995j = f10;
            return true;
        }
        j.b bVar = this.f10990e;
        if ((bVar == null || !bVar.b()) && (jVar = this.f10991f) != null) {
            return jVar.a();
        }
        return true;
    }

    public final boolean g(u uVar) {
        n.g(uVar, "url");
        u uVarL = this.f10987b.l();
        return uVar.m() == uVarL.m() && n.c(uVar.h(), uVarL.h());
    }

    public final void h(IOException iOException) {
        n.g(iOException, "e");
        this.f10995j = null;
        if ((iOException instanceof Pc.n) && ((Pc.n) iOException).f13121q == Pc.b.REFUSED_STREAM) {
            this.f10992g++;
        } else if (iOException instanceof Pc.a) {
            this.f10993h++;
        } else {
            this.f10994i++;
        }
    }
}
