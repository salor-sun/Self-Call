package Q0;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static boolean[] f13474a = new boolean[3];

    static void a(f fVar, P0.d dVar, e eVar) {
        eVar.f13363j = -1;
        eVar.f13365k = -1;
        e.b bVar = fVar.f13331M[0];
        e.b bVar2 = e.b.WRAP_CONTENT;
        if (bVar != bVar2 && eVar.f13331M[0] == e.b.MATCH_PARENT) {
            int i10 = eVar.f13320B.f13304e;
            int iP = fVar.P() - eVar.f13322D.f13304e;
            d dVar2 = eVar.f13320B;
            dVar2.f13306g = dVar.q(dVar2);
            d dVar3 = eVar.f13322D;
            dVar3.f13306g = dVar.q(dVar3);
            dVar.f(eVar.f13320B.f13306g, i10);
            dVar.f(eVar.f13322D.f13306g, iP);
            eVar.f13363j = 2;
            eVar.k0(i10, iP);
        }
        if (fVar.f13331M[1] == bVar2 || eVar.f13331M[1] != e.b.MATCH_PARENT) {
            return;
        }
        int i11 = eVar.f13321C.f13304e;
        int iV = fVar.v() - eVar.f13323E.f13304e;
        d dVar4 = eVar.f13321C;
        dVar4.f13306g = dVar.q(dVar4);
        d dVar5 = eVar.f13323E;
        dVar5.f13306g = dVar.q(dVar5);
        dVar.f(eVar.f13321C.f13306g, i11);
        dVar.f(eVar.f13323E.f13306g, iV);
        if (eVar.f13343Y > 0 || eVar.O() == 8) {
            d dVar6 = eVar.f13324F;
            dVar6.f13306g = dVar.q(dVar6);
            dVar.f(eVar.f13324F.f13306g, eVar.f13343Y + i11);
        }
        eVar.f13365k = 2;
        eVar.z0(i11, iV);
    }

    public static final boolean b(int i10, int i11) {
        return (i10 & i11) == i11;
    }
}
