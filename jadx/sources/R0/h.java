package R0;

/* JADX INFO: loaded from: classes.dex */
class h extends m {
    public h(Q0.e eVar) {
        super(eVar);
        eVar.f13353e.f();
        eVar.f13355f.f();
        this.f14032f = ((Q0.h) eVar).K0();
    }

    private void q(f fVar) {
        this.f14034h.f14002k.add(fVar);
        fVar.f14003l.add(this.f14034h);
    }

    @Override // R0.m, R0.d
    public void a(d dVar) {
        f fVar = this.f14034h;
        if (fVar.f13994c && !fVar.f14001j) {
            this.f14034h.d((int) ((((f) fVar.f14003l.get(0)).f13998g * ((Q0.h) this.f14028b).N0()) + 0.5f));
        }
    }

    @Override // R0.m
    void d() {
        Q0.h hVar = (Q0.h) this.f14028b;
        int iL0 = hVar.L0();
        int iM0 = hVar.M0();
        hVar.N0();
        if (hVar.K0() == 1) {
            if (iL0 != -1) {
                this.f14034h.f14003l.add(this.f14028b.f13332N.f13353e.f14034h);
                this.f14028b.f13332N.f13353e.f14034h.f14002k.add(this.f14034h);
                this.f14034h.f13997f = iL0;
            } else if (iM0 != -1) {
                this.f14034h.f14003l.add(this.f14028b.f13332N.f13353e.f14035i);
                this.f14028b.f13332N.f13353e.f14035i.f14002k.add(this.f14034h);
                this.f14034h.f13997f = -iM0;
            } else {
                f fVar = this.f14034h;
                fVar.f13993b = true;
                fVar.f14003l.add(this.f14028b.f13332N.f13353e.f14035i);
                this.f14028b.f13332N.f13353e.f14035i.f14002k.add(this.f14034h);
            }
            q(this.f14028b.f13353e.f14034h);
            q(this.f14028b.f13353e.f14035i);
            return;
        }
        if (iL0 != -1) {
            this.f14034h.f14003l.add(this.f14028b.f13332N.f13355f.f14034h);
            this.f14028b.f13332N.f13355f.f14034h.f14002k.add(this.f14034h);
            this.f14034h.f13997f = iL0;
        } else if (iM0 != -1) {
            this.f14034h.f14003l.add(this.f14028b.f13332N.f13355f.f14035i);
            this.f14028b.f13332N.f13355f.f14035i.f14002k.add(this.f14034h);
            this.f14034h.f13997f = -iM0;
        } else {
            f fVar2 = this.f14034h;
            fVar2.f13993b = true;
            fVar2.f14003l.add(this.f14028b.f13332N.f13355f.f14035i);
            this.f14028b.f13332N.f13355f.f14035i.f14002k.add(this.f14034h);
        }
        q(this.f14028b.f13355f.f14034h);
        q(this.f14028b.f13355f.f14035i);
    }

    @Override // R0.m
    public void e() {
        if (((Q0.h) this.f14028b).K0() == 1) {
            this.f14028b.F0(this.f14034h.f13998g);
        } else {
            this.f14028b.G0(this.f14034h.f13998g);
        }
    }

    @Override // R0.m
    void f() {
        this.f14034h.c();
    }

    @Override // R0.m
    boolean m() {
        return false;
    }
}
