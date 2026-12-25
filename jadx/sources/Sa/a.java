package Sa;

import Ma.q;
import Ma.r;
import java.io.Serializable;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements Qa.e, e, Serializable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Qa.e f16253q;

    public a(Qa.e eVar) {
        this.f16253q = eVar;
    }

    @Override // Qa.e
    public final void H(Object obj) {
        Qa.e eVar = this;
        while (true) {
            h.b(eVar);
            a aVar = (a) eVar;
            Qa.e eVar2 = aVar.f16253q;
            n.d(eVar2);
            try {
                Object objT = aVar.t(obj);
                if (objT == Ra.b.e()) {
                    return;
                } else {
                    obj = q.b(objT);
                }
            } catch (Throwable th) {
                q.a aVar2 = q.f10928r;
                obj = q.b(r.a(th));
            }
            aVar.u();
            if (!(eVar2 instanceof a)) {
                eVar2.H(obj);
                return;
            }
            eVar = eVar2;
        }
    }

    public e f() {
        Qa.e eVar = this.f16253q;
        if (eVar instanceof e) {
            return (e) eVar;
        }
        return null;
    }

    public Qa.e m(Object obj, Qa.e eVar) {
        n.g(eVar, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public final Qa.e n() {
        return this.f16253q;
    }

    public StackTraceElement s() {
        return g.d(this);
    }

    protected abstract Object t(Object obj);

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Continuation at ");
        Object objS = s();
        if (objS == null) {
            objS = getClass().getName();
        }
        sb2.append(objS);
        return sb2.toString();
    }

    protected void u() {
    }
}
