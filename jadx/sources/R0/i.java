package R0;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
class i extends m {
    public i(Q0.e eVar) {
        super(eVar);
    }

    private void q(f fVar) {
        this.f14034h.f14002k.add(fVar);
        fVar.f14003l.add(this.f14034h);
    }

    @Override // R0.m, R0.d
    public void a(d dVar) {
        Q0.a aVar = (Q0.a) this.f14028b;
        int iL0 = aVar.L0();
        Iterator it = this.f14034h.f14003l.iterator();
        int i10 = 0;
        int i11 = -1;
        while (it.hasNext()) {
            int i12 = ((f) it.next()).f13998g;
            if (i11 == -1 || i12 < i11) {
                i11 = i12;
            }
            if (i10 < i12) {
                i10 = i12;
            }
        }
        if (iL0 == 0 || iL0 == 2) {
            this.f14034h.d(i11 + aVar.M0());
        } else {
            this.f14034h.d(i10 + aVar.M0());
        }
    }

    @Override // R0.m
    void d() {
        Q0.e eVar = this.f14028b;
        if (eVar instanceof Q0.a) {
            this.f14034h.f13993b = true;
            Q0.a aVar = (Q0.a) eVar;
            int iL0 = aVar.L0();
            boolean zK0 = aVar.K0();
            int i10 = 0;
            if (iL0 == 0) {
                this.f14034h.f13996e = f.a.LEFT;
                while (i10 < aVar.f13473x0) {
                    Q0.e eVar2 = aVar.f13472w0[i10];
                    if (zK0 || eVar2.O() != 8) {
                        f fVar = eVar2.f13353e.f14034h;
                        fVar.f14002k.add(this.f14034h);
                        this.f14034h.f14003l.add(fVar);
                    }
                    i10++;
                }
                q(this.f14028b.f13353e.f14034h);
                q(this.f14028b.f13353e.f14035i);
                return;
            }
            if (iL0 == 1) {
                this.f14034h.f13996e = f.a.RIGHT;
                while (i10 < aVar.f13473x0) {
                    Q0.e eVar3 = aVar.f13472w0[i10];
                    if (zK0 || eVar3.O() != 8) {
                        f fVar2 = eVar3.f13353e.f14035i;
                        fVar2.f14002k.add(this.f14034h);
                        this.f14034h.f14003l.add(fVar2);
                    }
                    i10++;
                }
                q(this.f14028b.f13353e.f14034h);
                q(this.f14028b.f13353e.f14035i);
                return;
            }
            if (iL0 == 2) {
                this.f14034h.f13996e = f.a.TOP;
                while (i10 < aVar.f13473x0) {
                    Q0.e eVar4 = aVar.f13472w0[i10];
                    if (zK0 || eVar4.O() != 8) {
                        f fVar3 = eVar4.f13355f.f14034h;
                        fVar3.f14002k.add(this.f14034h);
                        this.f14034h.f14003l.add(fVar3);
                    }
                    i10++;
                }
                q(this.f14028b.f13355f.f14034h);
                q(this.f14028b.f13355f.f14035i);
                return;
            }
            if (iL0 != 3) {
                return;
            }
            this.f14034h.f13996e = f.a.BOTTOM;
            while (i10 < aVar.f13473x0) {
                Q0.e eVar5 = aVar.f13472w0[i10];
                if (zK0 || eVar5.O() != 8) {
                    f fVar4 = eVar5.f13355f.f14035i;
                    fVar4.f14002k.add(this.f14034h);
                    this.f14034h.f14003l.add(fVar4);
                }
                i10++;
            }
            q(this.f14028b.f13355f.f14034h);
            q(this.f14028b.f13355f.f14035i);
        }
    }

    @Override // R0.m
    public void e() {
        Q0.e eVar = this.f14028b;
        if (eVar instanceof Q0.a) {
            int iL0 = ((Q0.a) eVar).L0();
            if (iL0 == 0 || iL0 == 1) {
                this.f14028b.F0(this.f14034h.f13998g);
            } else {
                this.f14028b.G0(this.f14034h.f13998g);
            }
        }
    }

    @Override // R0.m
    void f() {
        this.f14029c = null;
        this.f14034h.c();
    }

    @Override // R0.m
    boolean m() {
        return false;
    }
}
