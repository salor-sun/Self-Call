package L9;

import Ma.D;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p336xc.C3134c0;
import p336xc.M;
import p336xc.N;
import p336xc.O;
import p336xc.Q0;

/* JADX INFO: loaded from: classes2.dex */
public final class q implements Iterable, p040cb.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final WeakReference f8632q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Map f8633r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final List f8634s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f8635t;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final S9.f f8636a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f8637b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Object f8638c;

        public a(S9.f fVar, Object obj, Object obj2) {
            p026bb.n.g(fVar, "eventName");
            this.f8636a = fVar;
            this.f8637b = obj;
            this.f8638c = obj2;
        }

        public final void a(p pVar) {
            Object obj;
            p026bb.n.g(pVar, "moduleHolder");
            Object obj2 = this.f8637b;
            if (obj2 != null && (obj = this.f8638c) != null) {
                pVar.m(this.f8636a, obj2, obj);
            } else if (obj2 != null) {
                pVar.l(this.f8636a, obj2);
            } else {
                pVar.k(this.f8636a);
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f8636a == aVar.f8636a && p026bb.n.c(this.f8637b, aVar.f8637b) && p026bb.n.c(this.f8638c, aVar.f8638c);
        }

        public int hashCode() {
            int iHashCode = this.f8636a.hashCode() * 31;
            Object obj = this.f8637b;
            int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
            Object obj2 = this.f8638c;
            return iHashCode2 + (obj2 != null ? obj2.hashCode() : 0);
        }

        public String toString() {
            return "PostponedEvent(eventName=" + this.f8636a + ", sender=" + this.f8637b + ", payload=" + this.f8638c + ")";
        }
    }

    static final class b implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ p f8639q;

        b(p pVar) {
            this.f8639q = pVar;
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final N invoke() {
            return O.a(C3134c0.a().R0(Q0.b(null, 1, null)).R0(new M(this.f8639q.e().e())));
        }
    }

    public q(WeakReference weakReference) {
        p026bb.n.g(weakReference, "runtimeContext");
        this.f8632q = weakReference;
        this.f8633r = new LinkedHashMap();
        this.f8634s = new ArrayList();
    }

    private final void G() {
        synchronized (this) {
            this.f8635t = true;
            D d10 = D.f10906a;
        }
    }

    private final boolean b(S9.f fVar, Object obj, Object obj2) {
        synchronized (this) {
            if (this.f8635t) {
                return false;
            }
            this.f8634s.add(new a(fVar, obj, obj2));
            return true;
        }
    }

    static /* synthetic */ boolean n(q qVar, S9.f fVar, Object obj, Object obj2, int i10, Object obj3) {
        if ((i10 & 2) != 0) {
            obj = null;
        }
        if ((i10 & 4) != 0) {
            obj2 = null;
        }
        return qVar.b(fVar, obj, obj2);
    }

    private final void p() {
        synchronized (this) {
            try {
                for (a aVar : this.f8634s) {
                    Iterator it = iterator();
                    while (it.hasNext()) {
                        aVar.a((p) it.next());
                    }
                }
                this.f8634s.clear();
                D d10 = D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void B(S9.f fVar) {
        p026bb.n.g(fVar, "eventName");
        if (n(this, fVar, null, null, 6, null)) {
            return;
        }
        Iterator it = iterator();
        while (it.hasNext()) {
            ((p) it.next()).k(fVar);
        }
    }

    public final void C(S9.f fVar, Object obj) {
        p026bb.n.g(fVar, "eventName");
        if (n(this, fVar, obj, null, 4, null)) {
            return;
        }
        Iterator it = iterator();
        while (it.hasNext()) {
            ((p) it.next()).l(fVar, obj);
        }
    }

    public final void E(S9.f fVar, Object obj, Object obj2) {
        p026bb.n.g(fVar, "eventName");
        if (b(fVar, obj, obj2)) {
            return;
        }
        Iterator it = iterator();
        while (it.hasNext()) {
            ((p) it.next()).m(fVar, obj, obj2);
        }
    }

    public final void F() {
        Iterator it = iterator();
        while (it.hasNext()) {
            ((p) it.next()).k(S9.f.MODULE_CREATE);
        }
        J();
        G();
        p();
    }

    public final q H(r rVar) {
        p026bb.n.g(rVar, "provider");
        Iterator it = rVar.getModulesList().iterator();
        while (it.hasNext()) {
            W9.c cVar = (W9.c) ((Class) it.next()).getDeclaredConstructor(null).newInstance(null);
            p026bb.n.d(cVar);
            I(cVar);
        }
        return this;
    }

    public final void I(W9.c cVar) {
        p026bb.n.g(cVar, "module");
        p018b3.a.c("[ExpoModulesCore] " + ("ModuleRegistry.register(" + cVar.getClass() + ")"));
        try {
            Object obj = this.f8632q.get();
            if (obj == null) {
                throw new IllegalArgumentException("Cannot create a module for invalid runtime context.");
            }
            cVar.m((x) obj);
            p pVar = new p(cVar);
            cVar.l(Ma.j.b(new b(pVar)));
            x().put(pVar.h(), pVar);
            D d10 = D.f10906a;
            p018b3.a.f();
        } catch (Throwable th) {
            p018b3.a.f();
            throw th;
        }
    }

    public final void J() {
        Iterator it = iterator();
        while (it.hasNext()) {
            ((p) it.next()).n();
        }
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.f8633r.values().iterator();
    }

    public final void o() {
        this.f8633r.clear();
        e.a().c("✅ ModuleRegistry was destroyed");
    }

    public final p q(W9.c cVar) {
        Object next;
        p026bb.n.g(cVar, "module");
        Iterator it = this.f8633r.values().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((p) next).g() != cVar);
        if (next instanceof p) {
            return (p) next;
        }
        return null;
    }

    public final p r(Class cls) {
        p pVar;
        p026bb.n.g(cls, "viewClass");
        Iterator it = this.f8633r.entrySet().iterator();
        do {
            pVar = null;
            if (!it.hasNext()) {
                break;
            }
            p pVar2 = (p) ((Map.Entry) it.next()).getValue();
            if (y(pVar2, cls) != null) {
                pVar = pVar2;
            }
        } while (pVar == null);
        return pVar;
    }

    public final p s(String str) {
        p026bb.n.g(str, "name");
        return (p) this.f8633r.get(str);
    }

    public final Map x() {
        return this.f8633r;
    }

    public final expo.modules.kotlin.views.r y(p pVar, Class cls) {
        Object next;
        p026bb.n.g(pVar, "holder");
        p026bb.n.g(cls, "viewClass");
        Iterator it = pVar.e().h().values().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (p026bb.n.c(((expo.modules.kotlin.views.r) next).k(), cls)) {
                return (expo.modules.kotlin.views.r) next;
            }
        }
        next = null;
        return (expo.modules.kotlin.views.r) next;
    }

    public final boolean z(String str) {
        p026bb.n.g(str, "name");
        return this.f8633r.containsKey(str);
    }
}
