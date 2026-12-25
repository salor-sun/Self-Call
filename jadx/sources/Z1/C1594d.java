package Z1;

import D1.InterfaceC0730l;
import G1.AbstractC0879a;
import android.net.Uri;
import java.io.EOFException;
import java.util.Map;
import p023b8.AbstractC1937u;
import p102h2.C2466j;
import p102h2.InterfaceC2472p;
import p102h2.InterfaceC2473q;

/* JADX INFO: renamed from: Z1.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1594d implements Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p102h2.u f19309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private InterfaceC2472p f19310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC2473q f19311c;

    public C1594d(p102h2.u uVar) {
        this.f19309a = uVar;
    }

    @Override // Z1.Q
    public void a() {
        InterfaceC2472p interfaceC2472p = this.f19310b;
        if (interfaceC2472p != null) {
            interfaceC2472p.a();
            this.f19310b = null;
        }
        this.f19311c = null;
    }

    @Override // Z1.Q
    public void b(long j10, long j11) {
        ((InterfaceC2472p) AbstractC0879a.e(this.f19310b)).b(j10, j11);
    }

    @Override // Z1.Q
    public int c(p102h2.I i10) {
        return ((InterfaceC2472p) AbstractC0879a.e(this.f19310b)).n((InterfaceC2473q) AbstractC0879a.e(this.f19311c), i10);
    }

    @Override // Z1.Q
    public void d() {
        InterfaceC2472p interfaceC2472p = this.f19310b;
        if (interfaceC2472p == null) {
            return;
        }
        InterfaceC2472p interfaceC2472pH = interfaceC2472p.h();
        if (interfaceC2472pH instanceof A2.f) {
            ((A2.f) interfaceC2472pH).l();
        }
    }

    @Override // Z1.Q
    public long e() {
        InterfaceC2473q interfaceC2473q = this.f19311c;
        if (interfaceC2473q != null) {
            return interfaceC2473q.getPosition();
        }
        return -1L;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    @Override // Z1.Q
    public void f(InterfaceC0730l interfaceC0730l, Uri uri, Map map, long j10, long j11, p102h2.r rVar) throws o0 {
        C2466j c2466j = new C2466j(interfaceC0730l, j10, j11);
        this.f19311c = c2466j;
        if (this.f19310b != null) {
            return;
        }
        InterfaceC2472p[] interfaceC2472pArrD = this.f19309a.d(uri, map);
        AbstractC1937u.a aVarX = AbstractC1937u.x(interfaceC2472pArrD.length);
        if (interfaceC2472pArrD.length == 1) {
            this.f19310b = interfaceC2472pArrD[0];
        } else {
            for (InterfaceC2472p interfaceC2472p : interfaceC2472pArrD) {
                try {
                    if (interfaceC2472p.g(c2466j)) {
                        this.f19310b = interfaceC2472p;
                        AbstractC0879a.g(true);
                        c2466j.d();
                        break;
                    } else {
                        aVarX.j(interfaceC2472p.k());
                        boolean z10 = this.f19310b != null || c2466j.getPosition() == j10;
                        AbstractC0879a.g(z10);
                        c2466j.d();
                    }
                } catch (EOFException unused) {
                    if (this.f19310b != null || c2466j.getPosition() == j10) {
                    }
                } catch (Throwable th) {
                    AbstractC0879a.g(this.f19310b != null || c2466j.getPosition() == j10);
                    c2466j.d();
                    throw th;
                }
                AbstractC0879a.g(z10);
                c2466j.d();
            }
            if (this.f19310b == null) {
                throw new o0("None of the available extractors (" + p009a8.f.g(", ").d(p023b8.A.k(AbstractC1937u.B(interfaceC2472pArrD), new p009a8.e() { // from class: Z1.c
                    @Override // p009a8.e
                    public final Object apply(Object obj) {
                        return ((InterfaceC2472p) obj).h().getClass().getSimpleName();
                    }
                })) + ") could read the stream.", (Uri) AbstractC0879a.e(uri), aVarX.k());
            }
        }
        this.f19310b.d(rVar);
    }
}
