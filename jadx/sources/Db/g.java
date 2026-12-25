package Db;

import Hb.InterfaceC0913a;
import Hb.InterfaceC0916d;
import Na.AbstractC1199u;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements p265sb.h {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final k f3774q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final InterfaceC0916d f3775r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f3776s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final p112hc.h f3777t;

    public g(k kVar, InterfaceC0916d interfaceC0916d, boolean z10) {
        p026bb.n.g(kVar, "c");
        p026bb.n.g(interfaceC0916d, "annotationOwner");
        this.f3774q = kVar;
        this.f3775r = interfaceC0916d;
        this.f3776s = z10;
        this.f3777t = kVar.a().u().e(new f(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p265sb.c b(g gVar, InterfaceC0913a interfaceC0913a) {
        p026bb.n.g(interfaceC0913a, "annotation");
        return Bb.d.f2149a.e(interfaceC0913a, gVar.f3774q, gVar.f3776s);
    }

    @Override // p265sb.h
    public p265sb.c h(Qb.c cVar) {
        p265sb.c cVar2;
        p026bb.n.g(cVar, "fqName");
        InterfaceC0913a interfaceC0913aH = this.f3775r.h(cVar);
        return (interfaceC0913aH == null || (cVar2 = (p265sb.c) this.f3777t.c(interfaceC0913aH)) == null) ? Bb.d.f2149a.a(cVar, this.f3775r, this.f3774q) : cVar2;
    }

    @Override // p265sb.h
    public boolean isEmpty() {
        return this.f3775r.getAnnotations().isEmpty() && !this.f3775r.G();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return p294uc.l.A(p294uc.l.M(p294uc.l.J(AbstractC1199u.Z(this.f3775r.getAnnotations()), this.f3777t), Bb.d.f2149a.a(ob.o.a.f40971y, this.f3775r, this.f3774q))).iterator();
    }

    @Override // p265sb.h
    public boolean k(Qb.c cVar) {
        return sb.h.b.b(this, cVar);
    }

    public /* synthetic */ g(k kVar, InterfaceC0916d interfaceC0916d, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(kVar, interfaceC0916d, (i10 & 4) != 0 ? false : z10);
    }
}
