package G;

import kotlin.jvm.functions.Function2;
import p336xc.AbstractC3149k;
import p336xc.InterfaceC3173w0;

/* JADX INFO: renamed from: G.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0845o0 implements InterfaceC0852q1, p336xc.K {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Qa.i f5968q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Function2 f5969r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final p336xc.N f5970s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private InterfaceC3173w0 f5971t;

    public C0845o0(Qa.i iVar, Function2 function2) {
        this.f5968q = iVar;
        this.f5969r = function2;
        this.f5970s = p336xc.O.a(iVar.R0(iVar.m(S.h.f15621r) != null ? this : Qa.j.f13810q));
    }

    @Override // Qa.i
    public Object M0(Object obj, Function2 function2) {
        return xc.K.a.a(this, obj, function2);
    }

    @Override // Qa.i
    public Qa.i R0(Qa.i iVar) {
        return xc.K.a.d(this, iVar);
    }

    @Override // G.InterfaceC0852q1
    public void a() {
        InterfaceC3173w0 interfaceC3173w0 = this.f5971t;
        if (interfaceC3173w0 != null) {
            p336xc.A0.f(interfaceC3173w0, "Old job was still running!", null, 2, null);
        }
        this.f5971t = AbstractC3149k.d(this.f5970s, null, null, this.f5969r, 3, null);
    }

    @Override // p336xc.K
    public void a0(Qa.i iVar, Throwable th) throws Throwable {
        S.h hVar = (S.h) iVar.m(S.h.f15621r);
        if (hVar != null) {
            hVar.a(th, this);
        }
        p336xc.K k10 = (p336xc.K) this.f5968q.m(p336xc.K.f45304n);
        if (k10 == null) {
            throw th;
        }
        k10.a0(iVar, th);
    }

    @Override // G.InterfaceC0852q1
    public void c() {
        InterfaceC3173w0 interfaceC3173w0 = this.f5971t;
        if (interfaceC3173w0 != null) {
            interfaceC3173w0.j(new C0851q0());
        }
        this.f5971t = null;
    }

    @Override // G.InterfaceC0852q1
    public void d() {
        InterfaceC3173w0 interfaceC3173w0 = this.f5971t;
        if (interfaceC3173w0 != null) {
            interfaceC3173w0.j(new C0851q0());
        }
        this.f5971t = null;
    }

    @Override // Qa.i.b
    public Qa.i.c getKey() {
        return p336xc.K.f45304n;
    }

    @Override // Qa.i.b, Qa.i
    public Qa.i.b m(Qa.i.c cVar) {
        return xc.K.a.b(this, cVar);
    }

    @Override // Qa.i
    public Qa.i p0(Qa.i.c cVar) {
        return xc.K.a.c(this, cVar);
    }
}
