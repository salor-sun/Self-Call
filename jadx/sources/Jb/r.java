package Jb;

import p070ec.C2382y;
import p098gc.InterfaceC2455s;
import p251rb.i0;

/* JADX INFO: loaded from: classes2.dex */
public final class r implements InterfaceC2455s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Zb.d f8006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Zb.d f8007c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C2382y f8008d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f8009e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p098gc.r f8010f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final x f8011g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f8012h;

    public r(Zb.d dVar, Zb.d dVar2, Lb.m mVar, Nb.d dVar3, C2382y c2382y, boolean z10, p098gc.r rVar, x xVar) {
        String string;
        p026bb.n.g(dVar, "className");
        p026bb.n.g(mVar, "packageProto");
        p026bb.n.g(dVar3, "nameResolver");
        p026bb.n.g(rVar, "abiStability");
        this.f8006b = dVar;
        this.f8007c = dVar2;
        this.f8008d = c2382y;
        this.f8009e = z10;
        this.f8010f = rVar;
        this.f8011g = xVar;
        Sb.i.f fVar = Ob.a.f12415m;
        p026bb.n.f(fVar, "packageModuleName");
        Integer num = (Integer) Nb.f.a(mVar, fVar);
        this.f8012h = (num == null || (string = dVar3.getString(num.intValue())) == null) ? "main" : string;
    }

    @Override // p098gc.InterfaceC2455s
    public String a() {
        return "Class '" + d().a().a() + '\'';
    }

    @Override // p251rb.h0
    public i0 b() {
        i0 i0Var = i0.f42541a;
        p026bb.n.f(i0Var, "NO_SOURCE_FILE");
        return i0Var;
    }

    public final Qb.b d() {
        Qb.c cVarG = e().g();
        p026bb.n.f(cVarG, "getPackageFqName(...)");
        return new Qb.b(cVarG, h());
    }

    public Zb.d e() {
        return this.f8006b;
    }

    public Zb.d f() {
        return this.f8007c;
    }

    public final x g() {
        return this.f8011g;
    }

    public final Qb.f h() {
        String strF = e().f();
        p026bb.n.f(strF, "getInternalName(...)");
        Qb.f fVarL = Qb.f.l(p308vc.q.V0(strF, '/', null, 2, null));
        p026bb.n.f(fVarL, "identifier(...)");
        return fVarL;
    }

    public String toString() {
        return r.class.getSimpleName() + ": " + e();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public r(x xVar, Lb.m mVar, Nb.d dVar, C2382y c2382y, boolean z10, p098gc.r rVar) {
        p026bb.n.g(xVar, "kotlinClass");
        p026bb.n.g(mVar, "packageProto");
        p026bb.n.g(dVar, "nameResolver");
        p026bb.n.g(rVar, "abiStability");
        Zb.d dVarB = Zb.d.b(xVar.o());
        p026bb.n.f(dVarB, "byClassId(...)");
        String strE = xVar.d().e();
        Zb.d dVarD = null;
        if (strE != null && strE.length() > 0) {
            dVarD = Zb.d.d(strE);
        }
        this(dVarB, dVarD, mVar, dVar, c2382y, z10, rVar, xVar);
    }
}
