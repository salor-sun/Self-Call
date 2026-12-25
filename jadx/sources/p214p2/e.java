package p214p2;

import p102h2.A;
import p102h2.J;
import p102h2.K;
import p102h2.O;
import p102h2.r;

/* JADX INFO: loaded from: classes.dex */
public final class e implements r {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final long f41045q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final r f41046r;

    class a extends A {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ J f41047b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(J j10, J j11) {
            super(j10);
            this.f41047b = j11;
        }

        @Override // p102h2.A, p102h2.J
        public J.a f(long j10) {
            J.a aVarF = this.f41047b.f(j10);
            K k10 = aVarF.f36865a;
            K k11 = new K(k10.f36870a, k10.f36871b + e.this.f41045q);
            K k12 = aVarF.f36866b;
            return new J.a(k11, new K(k12.f36870a, k12.f36871b + e.this.f41045q));
        }
    }

    public e(long j10, r rVar) {
        this.f41045q = j10;
        this.f41046r = rVar;
    }

    @Override // p102h2.r
    public O f(int i10, int i11) {
        return this.f41046r.f(i10, i11);
    }

    @Override // p102h2.r
    public void g(J j10) {
        this.f41046r.g(new a(j10, j10));
    }

    @Override // p102h2.r
    public void r() {
        this.f41046r.r();
    }
}
