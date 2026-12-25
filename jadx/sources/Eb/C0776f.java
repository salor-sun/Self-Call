package Eb;

import Na.AbstractC1193n;
import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;
import p251rb.InterfaceC2935i;

/* JADX INFO: renamed from: Eb.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0776f implements p027bc.k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final /* synthetic */ p125ib.k[] f4724f = {p026bb.E.j(new p026bb.x(C0776f.class, "kotlinScopes", "getKotlinScopes()[Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", 0))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Db.k f4725b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final D f4726c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final G f4727d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p112hc.i f4728e;

    public C0776f(Db.k kVar, Hb.u uVar, D d10) {
        p026bb.n.g(kVar, "c");
        p026bb.n.g(uVar, "jPackage");
        p026bb.n.g(d10, "packageFragment");
        this.f4725b = kVar;
        this.f4726c = d10;
        this.f4727d = new G(kVar, uVar, d10);
        this.f4728e = kVar.e().c(new C0775e(this));
    }

    private final p027bc.k[] j() {
        return (p027bc.k[]) p112hc.m.a(this.f4728e, this, f4724f[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p027bc.k[] k(C0776f c0776f) {
        Collection collectionValues = c0776f.f4726c.V0().values();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            p027bc.k kVarC = c0776f.f4725b.a().b().c(c0776f.f4726c, (Jb.x) it.next());
            if (kVarC != null) {
                arrayList.add(kVarC);
            }
        }
        return (p027bc.k[]) p252rc.a.b(arrayList).toArray(new p027bc.k[0]);
    }

    @Override // p027bc.k
    public Collection a(Qb.f fVar, p363zb.b bVar) {
        p026bb.n.g(fVar, "name");
        p026bb.n.g(bVar, "location");
        l(fVar, bVar);
        G g10 = this.f4727d;
        p027bc.k[] kVarArrJ = j();
        Collection collectionA = g10.a(fVar, bVar);
        for (p027bc.k kVar : kVarArrJ) {
            collectionA = p252rc.a.a(collectionA, kVar.a(fVar, bVar));
        }
        return collectionA == null ? Na.X.d() : collectionA;
    }

    @Override // p027bc.k
    public Set b() {
        p027bc.k[] kVarArrJ = j();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (p027bc.k kVar : kVarArrJ) {
            AbstractC1199u.B(linkedHashSet, kVar.b());
        }
        linkedHashSet.addAll(this.f4727d.b());
        return linkedHashSet;
    }

    @Override // p027bc.k
    public Collection c(Qb.f fVar, p363zb.b bVar) {
        p026bb.n.g(fVar, "name");
        p026bb.n.g(bVar, "location");
        l(fVar, bVar);
        G g10 = this.f4727d;
        p027bc.k[] kVarArrJ = j();
        Collection collectionC = g10.c(fVar, bVar);
        for (p027bc.k kVar : kVarArrJ) {
            collectionC = p252rc.a.a(collectionC, kVar.c(fVar, bVar));
        }
        return collectionC == null ? Na.X.d() : collectionC;
    }

    @Override // p027bc.k
    public Set d() {
        p027bc.k[] kVarArrJ = j();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (p027bc.k kVar : kVarArrJ) {
            AbstractC1199u.B(linkedHashSet, kVar.d());
        }
        linkedHashSet.addAll(this.f4727d.d());
        return linkedHashSet;
    }

    @Override // p027bc.n
    public Collection e(p027bc.d dVar, Function1 function1) {
        p026bb.n.g(dVar, "kindFilter");
        p026bb.n.g(function1, "nameFilter");
        G g10 = this.f4727d;
        p027bc.k[] kVarArrJ = j();
        Collection collectionE = g10.e(dVar, function1);
        for (p027bc.k kVar : kVarArrJ) {
            collectionE = p252rc.a.a(collectionE, kVar.e(dVar, function1));
        }
        return collectionE == null ? Na.X.d() : collectionE;
    }

    @Override // p027bc.n
    public InterfaceC2934h f(Qb.f fVar, p363zb.b bVar) {
        p026bb.n.g(fVar, "name");
        p026bb.n.g(bVar, "location");
        l(fVar, bVar);
        InterfaceC2931e interfaceC2931eF = this.f4727d.f(fVar, bVar);
        if (interfaceC2931eF != null) {
            return interfaceC2931eF;
        }
        InterfaceC2934h interfaceC2934h = null;
        for (p027bc.k kVar : j()) {
            InterfaceC2934h interfaceC2934hF = kVar.f(fVar, bVar);
            if (interfaceC2934hF != null) {
                if (!(interfaceC2934hF instanceof InterfaceC2935i) || !((p251rb.D) interfaceC2934hF).o0()) {
                    return interfaceC2934hF;
                }
                if (interfaceC2934h == null) {
                    interfaceC2934h = interfaceC2934hF;
                }
            }
        }
        return interfaceC2934h;
    }

    @Override // p027bc.k
    public Set g() {
        Set setA = p027bc.m.a(AbstractC1193n.I(j()));
        if (setA == null) {
            return null;
        }
        setA.addAll(this.f4727d.g());
        return setA;
    }

    public final G i() {
        return this.f4727d;
    }

    public void l(Qb.f fVar, p363zb.b bVar) {
        p026bb.n.g(fVar, "name");
        p026bb.n.g(bVar, "location");
        p349yb.a.b(this.f4725b.a().l(), bVar, this.f4726c, fVar);
    }

    public String toString() {
        return "scope for " + this.f4726c;
    }
}
