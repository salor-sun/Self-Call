package p027bc;

import Na.AbstractC1199u;
import Qb.f;
import Ub.h;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p026bb.E;
import p026bb.x;
import p112hc.i;
import p112hc.m;
import p112hc.n;
import p125ib.k;
import p251rb.EnumC2932f;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;
import p251rb.Z;
import p251rb.g0;
import p266sc.j;
import p363zb.b;

/* JADX INFO: loaded from: classes2.dex */
public final class q extends l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final /* synthetic */ k[] f27410f = {E.j(new x(q.class, "functions", "getFunctions()Ljava/util/List;", 0)), E.j(new x(q.class, "properties", "getProperties()Ljava/util/List;", 0))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC2931e f27411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f27412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i f27413d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final i f27414e;

    public q(n nVar, InterfaceC2931e interfaceC2931e, boolean z10) {
        p026bb.n.g(nVar, "storageManager");
        p026bb.n.g(interfaceC2931e, "containingClass");
        this.f27411b = interfaceC2931e;
        this.f27412c = z10;
        interfaceC2931e.l();
        EnumC2932f enumC2932f = EnumC2932f.CLASS;
        this.f27413d = nVar.c(new o(this));
        this.f27414e = nVar.c(new p(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List j(q qVar) {
        return AbstractC1199u.o(h.g(qVar.f27411b), h.h(qVar.f27411b));
    }

    private final List n() {
        return (List) m.a(this.f27413d, this, f27410f[0]);
    }

    private final List o() {
        return (List) m.a(this.f27414e, this, f27410f[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List p(q qVar) {
        return qVar.f27412c ? AbstractC1199u.p(h.f(qVar.f27411b)) : AbstractC1199u.l();
    }

    @Override // p027bc.l, p027bc.k
    public Collection c(f fVar, b bVar) {
        p026bb.n.g(fVar, "name");
        p026bb.n.g(bVar, "location");
        List listO = o();
        j jVar = new j();
        for (Object obj : listO) {
            if (p026bb.n.c(((Z) obj).getName(), fVar)) {
                jVar.add(obj);
            }
        }
        return jVar;
    }

    @Override // p027bc.l, p027bc.n
    public /* bridge */ /* synthetic */ InterfaceC2934h f(f fVar, b bVar) {
        return (InterfaceC2934h) k(fVar, bVar);
    }

    public Void k(f fVar, b bVar) {
        p026bb.n.g(fVar, "name");
        p026bb.n.g(bVar, "location");
        return null;
    }

    @Override // p027bc.l, p027bc.n
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public List e(d dVar, Function1 function1) {
        p026bb.n.g(dVar, "kindFilter");
        p026bb.n.g(function1, "nameFilter");
        return AbstractC1199u.F0(n(), o());
    }

    @Override // p027bc.l, p027bc.k
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public j a(f fVar, b bVar) {
        p026bb.n.g(fVar, "name");
        p026bb.n.g(bVar, "location");
        List listN = n();
        j jVar = new j();
        for (Object obj : listN) {
            if (p026bb.n.c(((g0) obj).getName(), fVar)) {
                jVar.add(obj);
            }
        }
        return jVar;
    }
}
