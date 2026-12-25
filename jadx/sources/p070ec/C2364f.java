package p070ec;

import Lb.b;
import Lb.o;
import Nb.d;
import Nb.f;
import Wb.g;
import p026bb.n;
import p056dc.a;
import p126ic.S;
import p251rb.H;
import p251rb.M;
import p265sb.c;

/* JADX INFO: renamed from: ec.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2364f extends AbstractC2359a implements InterfaceC2363e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C2365g f34725b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2364f(H h10, M m10, a aVar) {
        super(aVar);
        n.g(h10, "module");
        n.g(m10, "notFoundClasses");
        n.g(aVar, "protocol");
        this.f34725b = new C2365g(h10, m10);
    }

    @Override // p070ec.InterfaceC2366h
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public c l(b bVar, d dVar) {
        n.g(bVar, "proto");
        n.g(dVar, "nameResolver");
        return this.f34725b.a(bVar, dVar);
    }

    @Override // p070ec.InterfaceC2363e
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public g d(N n10, o oVar, S s10) {
        n.g(n10, "container");
        n.g(oVar, "proto");
        n.g(s10, "expectedType");
        return null;
    }

    @Override // p070ec.InterfaceC2363e
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public g i(N n10, o oVar, S s10) {
        n.g(n10, "container");
        n.g(oVar, "proto");
        n.g(s10, "expectedType");
        b.C0139b.c cVar = (b.C0139b.c) f.a(oVar, m().b());
        if (cVar == null) {
            return null;
        }
        return this.f34725b.f(s10, cVar, n10.b());
    }
}
