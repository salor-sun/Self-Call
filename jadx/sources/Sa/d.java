package Sa;

import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d extends a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Qa.i f16255r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private transient Qa.e f16256s;

    public d(Qa.e eVar, Qa.i iVar) {
        super(eVar);
        this.f16255r = iVar;
    }

    @Override // Qa.e
    public Qa.i a() {
        Qa.i iVar = this.f16255r;
        n.d(iVar);
        return iVar;
    }

    @Override // Sa.a
    protected void u() {
        Qa.e eVar = this.f16256s;
        if (eVar != null && eVar != this) {
            Qa.i.b bVarM = a().m(Qa.f.f13808c);
            n.d(bVarM);
            ((Qa.f) bVarM).Q0(eVar);
        }
        this.f16256s = c.f16254q;
    }

    public final Qa.e x() {
        Qa.e eVarT = this.f16256s;
        if (eVarT == null) {
            Qa.f fVar = (Qa.f) a().m(Qa.f.f13808c);
            if (fVar == null || (eVarT = fVar.T(this)) == null) {
                eVarT = this;
            }
            this.f16256s = eVarT;
        }
        return eVarT;
    }

    public d(Qa.e eVar) {
        this(eVar, eVar != null ? eVar.a() : null);
    }
}
