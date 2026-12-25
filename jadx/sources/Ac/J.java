package Ac;

import Cc.AbstractC0705c;
import java.util.concurrent.atomic.AtomicReference;
import p336xc.C3157o;

/* JADX INFO: loaded from: classes2.dex */
final class J extends Bc.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f697a = new AtomicReference(null);

    @Override // Bc.d
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(H h10) {
        if (AbstractC0705c.a(this.f697a) != null) {
            return false;
        }
        AbstractC0705c.b(this.f697a, I.f695a);
        return true;
    }

    public final Object e(Qa.e eVar) {
        C3157o c3157o = new C3157o(Ra.b.c(eVar), 1);
        c3157o.D();
        if (!p253s.G.a(this.f697a, I.f695a, c3157o)) {
            Ma.q.a aVar = Ma.q.f10928r;
            c3157o.H(Ma.q.b(Ma.D.f10906a));
        }
        Object objW = c3157o.w();
        if (objW == Ra.b.e()) {
            Sa.h.c(eVar);
        }
        return objW == Ra.b.e() ? objW : Ma.D.f10906a;
    }

    @Override // Bc.d
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Qa.e[] b(H h10) {
        AbstractC0705c.b(this.f697a, null);
        return Bc.c.f2181a;
    }

    public final void g() {
        AtomicReference atomicReference = this.f697a;
        while (true) {
            Object objA = AbstractC0705c.a(atomicReference);
            if (objA == null || objA == I.f696b) {
                return;
            }
            if (objA == I.f695a) {
                if (p253s.G.a(this.f697a, objA, I.f696b)) {
                    return;
                }
            } else if (p253s.G.a(this.f697a, objA, I.f695a)) {
                Ma.q.a aVar = Ma.q.f10928r;
                ((C3157o) objA).H(Ma.q.b(Ma.D.f10906a));
                return;
            }
        }
    }

    public final boolean h() {
        Object andSet = this.f697a.getAndSet(I.f695a);
        p026bb.n.d(andSet);
        return andSet == I.f696b;
    }
}
