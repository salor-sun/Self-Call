package R1;

import D1.C0739v;
import E2.r;
import G1.AbstractC0879a;
import G1.M;
import O2.C1206b;
import O2.C1209e;
import O2.C1212h;
import O2.K;
import p102h2.I;
import p102h2.InterfaceC2472p;
import p102h2.InterfaceC2473q;

/* JADX INFO: loaded from: classes.dex */
public final class a implements f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final I f14043f = new I();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final InterfaceC2472p f14044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0739v f14045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final M f14046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final r.a f14047d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f14048e;

    a(InterfaceC2472p interfaceC2472p, C0739v c0739v, M m10, r.a aVar, boolean z10) {
        this.f14044a = interfaceC2472p;
        this.f14045b = c0739v;
        this.f14046c = m10;
        this.f14047d = aVar;
        this.f14048e = z10;
    }

    @Override // R1.f
    public boolean b(InterfaceC2473q interfaceC2473q) {
        return this.f14044a.n(interfaceC2473q, f14043f) == 0;
    }

    @Override // R1.f
    public void d(p102h2.r rVar) {
        this.f14044a.d(rVar);
    }

    @Override // R1.f
    public void e() {
        this.f14044a.b(0L, 0L);
    }

    @Override // R1.f
    public boolean f() {
        InterfaceC2472p interfaceC2472pH = this.f14044a.h();
        return (interfaceC2472pH instanceof K) || (interfaceC2472pH instanceof B2.h);
    }

    @Override // R1.f
    public boolean g() {
        InterfaceC2472p interfaceC2472pH = this.f14044a.h();
        return (interfaceC2472pH instanceof C1212h) || (interfaceC2472pH instanceof C1206b) || (interfaceC2472pH instanceof C1209e) || (interfaceC2472pH instanceof A2.f);
    }

    @Override // R1.f
    public f h() {
        InterfaceC2472p fVar;
        AbstractC0879a.g(!f());
        AbstractC0879a.h(this.f14044a.h() == this.f14044a, "Can't recreate wrapped extractors. Outer type: " + this.f14044a.getClass());
        InterfaceC2472p interfaceC2472p = this.f14044a;
        if (interfaceC2472p instanceof k) {
            fVar = new k(this.f14045b.f3346d, this.f14046c, this.f14047d, this.f14048e);
        } else if (interfaceC2472p instanceof C1212h) {
            fVar = new C1212h();
        } else if (interfaceC2472p instanceof C1206b) {
            fVar = new C1206b();
        } else if (interfaceC2472p instanceof C1209e) {
            fVar = new C1209e();
        } else {
            if (!(interfaceC2472p instanceof A2.f)) {
                throw new IllegalStateException("Unexpected extractor type for recreation: " + this.f14044a.getClass().getSimpleName());
            }
            fVar = new A2.f();
        }
        return new a(fVar, this.f14045b, this.f14046c, this.f14047d, this.f14048e);
    }
}
