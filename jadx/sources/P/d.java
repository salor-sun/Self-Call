package P;

import G.InterfaceC0852q1;
import java.util.Arrays;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
final class d implements m, InterfaceC0852q1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private i f12530q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private e f12531r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f12532s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Object f12533t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Object[] f12534u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private e.a f12535v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final p012ab.a f12536w = new p012ab.a() { // from class: P.c
        @Override // p012ab.a
        public final Object invoke() {
            return d.h(this.f12529q);
        }
    };

    public d(i iVar, e eVar, String str, Object obj, Object[] objArr) {
        this.f12530q = iVar;
        this.f12531r = eVar;
        this.f12532s = str;
        this.f12533t = obj;
        this.f12534u = objArr;
    }

    private final void f() {
        e eVar = this.f12531r;
        if (this.f12535v == null) {
            if (eVar != null) {
                b.f(eVar, this.f12536w.invoke());
                this.f12535v = eVar.d(this.f12532s, this.f12536w);
                return;
            }
            return;
        }
        throw new IllegalArgumentException(("entry(" + this.f12535v + ") is not null").toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object h(d dVar) {
        i iVar = dVar.f12530q;
        Object obj = dVar.f12533t;
        if (obj != null) {
            return iVar.b(dVar, obj);
        }
        throw new IllegalArgumentException("Value should be initialized");
    }

    @Override // G.InterfaceC0852q1
    public void a() {
        f();
    }

    @Override // G.InterfaceC0852q1
    public void c() {
        e.a aVar = this.f12535v;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // G.InterfaceC0852q1
    public void d() {
        e.a aVar = this.f12535v;
        if (aVar != null) {
            aVar.a();
        }
    }

    public final Object e(Object[] objArr) {
        if (Arrays.equals(objArr, this.f12534u)) {
            return this.f12533t;
        }
        return null;
    }

    public final void g(i iVar, e eVar, String str, Object obj, Object[] objArr) {
        boolean z10;
        boolean z11 = true;
        if (this.f12531r != eVar) {
            this.f12531r = eVar;
            z10 = true;
        } else {
            z10 = false;
        }
        if (n.c(this.f12532s, str)) {
            z11 = z10;
        } else {
            this.f12532s = str;
        }
        this.f12530q = iVar;
        this.f12533t = obj;
        this.f12534u = objArr;
        e.a aVar = this.f12535v;
        if (aVar == null || !z11) {
            return;
        }
        if (aVar != null) {
            aVar.a();
        }
        this.f12535v = null;
        f();
    }
}
