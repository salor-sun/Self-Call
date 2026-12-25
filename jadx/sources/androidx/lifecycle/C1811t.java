package androidx.lifecycle;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: androidx.lifecycle.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1811t extends AbstractC1803k {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f24259k = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f24260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p197o.a f24261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AbstractC1803k.b f24262d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final WeakReference f24263e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f24264f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f24265g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f24266h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ArrayList f24267i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Ac.t f24268j;

    /* JADX INFO: renamed from: androidx.lifecycle.t$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AbstractC1803k.b a(AbstractC1803k.b bVar, AbstractC1803k.b bVar2) {
            p026bb.n.g(bVar, "state1");
            return (bVar2 == null || bVar2.compareTo(bVar) >= 0) ? bVar : bVar2;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.t$b */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private AbstractC1803k.b f24269a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private InterfaceC1807o f24270b;

        public b(InterfaceC1809q interfaceC1809q, AbstractC1803k.b bVar) {
            p026bb.n.g(bVar, "initialState");
            p026bb.n.d(interfaceC1809q);
            this.f24270b = C1814w.f(interfaceC1809q);
            this.f24269a = bVar;
        }

        public final void a(r rVar, AbstractC1803k.a aVar) {
            p026bb.n.g(aVar, "event");
            AbstractC1803k.b bVarF = aVar.f();
            this.f24269a = C1811t.f24259k.a(this.f24269a, bVarF);
            InterfaceC1807o interfaceC1807o = this.f24270b;
            p026bb.n.d(rVar);
            interfaceC1807o.j(rVar, aVar);
            this.f24269a = bVarF;
        }

        public final AbstractC1803k.b b() {
            return this.f24269a;
        }
    }

    private C1811t(r rVar, boolean z10) {
        this.f24260b = z10;
        this.f24261c = new p197o.a();
        AbstractC1803k.b bVar = AbstractC1803k.b.INITIALIZED;
        this.f24262d = bVar;
        this.f24267i = new ArrayList();
        this.f24263e = new WeakReference(rVar);
        this.f24268j = Ac.I.a(bVar);
    }

    private final void e(r rVar) {
        Iterator itDescendingIterator = this.f24261c.descendingIterator();
        p026bb.n.f(itDescendingIterator, "descendingIterator(...)");
        while (itDescendingIterator.hasNext() && !this.f24266h) {
            Map.Entry entry = (Map.Entry) itDescendingIterator.next();
            p026bb.n.d(entry);
            InterfaceC1809q interfaceC1809q = (InterfaceC1809q) entry.getKey();
            b bVar = (b) entry.getValue();
            while (bVar.b().compareTo(this.f24262d) > 0 && !this.f24266h && this.f24261c.contains(interfaceC1809q)) {
                AbstractC1803k.a aVarA = AbstractC1803k.a.Companion.a(bVar.b());
                if (aVarA == null) {
                    throw new IllegalStateException("no event down from " + bVar.b());
                }
                m(aVarA.f());
                bVar.a(rVar, aVarA);
                l();
            }
        }
    }

    private final AbstractC1803k.b f(InterfaceC1809q interfaceC1809q) {
        b bVar;
        Map.Entry entryQ = this.f24261c.q(interfaceC1809q);
        AbstractC1803k.b bVar2 = null;
        AbstractC1803k.b bVarB = (entryQ == null || (bVar = (b) entryQ.getValue()) == null) ? null : bVar.b();
        if (!this.f24267i.isEmpty()) {
            ArrayList arrayList = this.f24267i;
            bVar2 = (AbstractC1803k.b) arrayList.get(arrayList.size() - 1);
        }
        a aVar = f24259k;
        return aVar.a(aVar.a(this.f24262d, bVarB), bVar2);
    }

    private final void g(String str) {
        if (!this.f24260b || AbstractC1813v.a()) {
            return;
        }
        throw new IllegalStateException(("Method " + str + " must be called on the main thread").toString());
    }

    private final void h(r rVar) {
        o.b.d dVarF = this.f24261c.f();
        p026bb.n.f(dVarF, "iteratorWithAdditions(...)");
        while (dVarF.hasNext() && !this.f24266h) {
            Map.Entry entry = (Map.Entry) dVarF.next();
            InterfaceC1809q interfaceC1809q = (InterfaceC1809q) entry.getKey();
            b bVar = (b) entry.getValue();
            while (bVar.b().compareTo(this.f24262d) < 0 && !this.f24266h && this.f24261c.contains(interfaceC1809q)) {
                m(bVar.b());
                AbstractC1803k.a aVarB = AbstractC1803k.a.Companion.b(bVar.b());
                if (aVarB == null) {
                    throw new IllegalStateException("no event up from " + bVar.b());
                }
                bVar.a(rVar, aVarB);
                l();
            }
        }
    }

    private final boolean j() {
        if (this.f24261c.size() == 0) {
            return true;
        }
        Map.Entry entryA = this.f24261c.a();
        p026bb.n.d(entryA);
        AbstractC1803k.b bVarB = ((b) entryA.getValue()).b();
        Map.Entry entryJ = this.f24261c.j();
        p026bb.n.d(entryJ);
        AbstractC1803k.b bVarB2 = ((b) entryJ.getValue()).b();
        return bVarB == bVarB2 && this.f24262d == bVarB2;
    }

    private final void k(AbstractC1803k.b bVar) {
        if (this.f24262d == bVar) {
            return;
        }
        AbstractC1812u.a((r) this.f24263e.get(), this.f24262d, bVar);
        this.f24262d = bVar;
        if (this.f24265g || this.f24264f != 0) {
            this.f24266h = true;
            return;
        }
        this.f24265g = true;
        o();
        this.f24265g = false;
        if (this.f24262d == AbstractC1803k.b.DESTROYED) {
            this.f24261c = new p197o.a();
        }
    }

    private final void l() {
        ArrayList arrayList = this.f24267i;
        arrayList.remove(arrayList.size() - 1);
    }

    private final void m(AbstractC1803k.b bVar) {
        this.f24267i.add(bVar);
    }

    private final void o() {
        r rVar = (r) this.f24263e.get();
        if (rVar == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (!j()) {
            this.f24266h = false;
            AbstractC1803k.b bVar = this.f24262d;
            Map.Entry entryA = this.f24261c.a();
            p026bb.n.d(entryA);
            if (bVar.compareTo(((b) entryA.getValue()).b()) < 0) {
                e(rVar);
            }
            Map.Entry entryJ = this.f24261c.j();
            if (!this.f24266h && entryJ != null && this.f24262d.compareTo(((b) entryJ.getValue()).b()) > 0) {
                h(rVar);
            }
        }
        this.f24266h = false;
        this.f24268j.setValue(b());
    }

    @Override // androidx.lifecycle.AbstractC1803k
    public void a(InterfaceC1809q interfaceC1809q) {
        r rVar;
        p026bb.n.g(interfaceC1809q, "observer");
        g("addObserver");
        AbstractC1803k.b bVar = this.f24262d;
        AbstractC1803k.b bVar2 = AbstractC1803k.b.DESTROYED;
        if (bVar != bVar2) {
            bVar2 = AbstractC1803k.b.INITIALIZED;
        }
        b bVar3 = new b(interfaceC1809q, bVar2);
        if (((b) this.f24261c.o(interfaceC1809q, bVar3)) == null && (rVar = (r) this.f24263e.get()) != null) {
            boolean z10 = this.f24264f != 0 || this.f24265g;
            AbstractC1803k.b bVarF = f(interfaceC1809q);
            this.f24264f++;
            while (bVar3.b().compareTo(bVarF) < 0 && this.f24261c.contains(interfaceC1809q)) {
                m(bVar3.b());
                AbstractC1803k.a aVarB = AbstractC1803k.a.Companion.b(bVar3.b());
                if (aVarB == null) {
                    throw new IllegalStateException("no event up from " + bVar3.b());
                }
                bVar3.a(rVar, aVarB);
                l();
                bVarF = f(interfaceC1809q);
            }
            if (!z10) {
                o();
            }
            this.f24264f--;
        }
    }

    @Override // androidx.lifecycle.AbstractC1803k
    public AbstractC1803k.b b() {
        return this.f24262d;
    }

    @Override // androidx.lifecycle.AbstractC1803k
    public void d(InterfaceC1809q interfaceC1809q) {
        p026bb.n.g(interfaceC1809q, "observer");
        g("removeObserver");
        this.f24261c.p(interfaceC1809q);
    }

    public void i(AbstractC1803k.a aVar) {
        p026bb.n.g(aVar, "event");
        g("handleLifecycleEvent");
        k(aVar.f());
    }

    public void n(AbstractC1803k.b bVar) {
        p026bb.n.g(bVar, "state");
        g("setCurrentState");
        k(bVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1811t(r rVar) {
        this(rVar, true);
        p026bb.n.g(rVar, "provider");
    }
}
