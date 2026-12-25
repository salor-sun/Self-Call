package G;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p336xc.AbstractC3179z0;
import p336xc.InterfaceC3173w0;
import p336xc.InterfaceC3178z;

/* JADX INFO: renamed from: G.s1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0857s1 implements p336xc.N, InterfaceC0852q1 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final a f6042u = new a(null);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f6043v = 8;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final Qa.i f6044w = new C0817f();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Qa.i f6045q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Qa.i f6046r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Object f6047s = this;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private volatile Qa.i f6048t;

    /* JADX INFO: renamed from: G.s1$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: G.s1$b */
    public static final class b extends Qa.a implements p336xc.K {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ S.h f6049r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ C0857s1 f6050s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(xc.K.b bVar, S.h hVar, C0857s1 c0857s1) {
            super(bVar);
            this.f6049r = hVar;
            this.f6050s = c0857s1;
        }

        @Override // p336xc.K
        public void a0(Qa.i iVar, Throwable th) throws Throwable {
            this.f6049r.a(th, this.f6050s);
            Qa.i iVar2 = this.f6050s.f6046r;
            xc.K.b bVar = p336xc.K.f45304n;
            p336xc.K k10 = (p336xc.K) iVar2.m(bVar);
            if (k10 != null) {
                k10.a0(iVar, th);
                return;
            }
            p336xc.K k11 = (p336xc.K) this.f6050s.f6045q.m(bVar);
            if (k11 == null) {
                throw th;
            }
            k11.a0(iVar, th);
        }
    }

    public C0857s1(Qa.i iVar, Qa.i iVar2) {
        this.f6045q = iVar;
        this.f6046r = iVar2;
    }

    @Override // G.InterfaceC0852q1
    public void c() {
        f();
    }

    @Override // G.InterfaceC0852q1
    public void d() {
        f();
    }

    public final void f() {
        synchronized (this.f6047s) {
            try {
                Qa.i iVar = this.f6048t;
                if (iVar == null) {
                    this.f6048t = f6044w;
                } else {
                    AbstractC3179z0.c(iVar, new C0812d0());
                }
                Ma.D d10 = Ma.D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p336xc.N
    public Qa.i getCoroutineContext() {
        Qa.i iVarR0;
        Qa.i iVar = this.f6048t;
        if (iVar == null || iVar == f6044w) {
            S.h hVar = (S.h) this.f6045q.m(S.h.f15621r);
            Qa.i bVar = hVar != null ? new b(p336xc.K.f45304n, hVar, this) : Qa.j.f13810q;
            synchronized (this.f6047s) {
                try {
                    iVarR0 = this.f6048t;
                    if (iVarR0 == null) {
                        Qa.i iVar2 = this.f6045q;
                        iVarR0 = iVar2.R0(AbstractC3179z0.a((InterfaceC3173w0) iVar2.m(InterfaceC3173w0.f45394o))).R0(this.f6046r).R0(bVar);
                    } else if (iVarR0 == f6044w) {
                        Qa.i iVar3 = this.f6045q;
                        InterfaceC3178z interfaceC3178zA = AbstractC3179z0.a((InterfaceC3173w0) iVar3.m(InterfaceC3173w0.f45394o));
                        interfaceC3178zA.j(new C0812d0());
                        iVarR0 = iVar3.R0(interfaceC3178zA).R0(this.f6046r).R0(bVar);
                    }
                    this.f6048t = iVarR0;
                    Ma.D d10 = Ma.D.f10906a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            iVar = iVarR0;
        }
        p026bb.n.d(iVar);
        return iVar;
    }

    @Override // G.InterfaceC0852q1
    public void a() {
    }
}
