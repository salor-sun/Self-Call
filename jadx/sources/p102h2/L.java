package p102h2;

import D1.C0739v;
import G1.AbstractC0879a;
import G1.H;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;

/* JADX INFO: loaded from: classes.dex */
public final class L implements InterfaceC2472p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f36872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f36873b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f36874c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f36875d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f36876e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private r f36877f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private O f36878g;

    public L(int i10, int i11, String str) {
        this.f36872a = i10;
        this.f36873b = i11;
        this.f36874c = str;
    }

    private void c(String str) {
        O oF = this.f36877f.f(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET, 4);
        this.f36878g = oF;
        oF.e(new C0739v.b().W(str).y0(str).P());
        this.f36877f.r();
        this.f36877f.g(new M(-9223372036854775807L));
        this.f36876e = 1;
    }

    private void e(InterfaceC2473q interfaceC2473q) {
        int iB = ((O) AbstractC0879a.e(this.f36878g)).b(interfaceC2473q, IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET, true);
        if (iB != -1) {
            this.f36875d += iB;
            return;
        }
        this.f36876e = 2;
        this.f36878g.a(0L, 1, this.f36875d, 0, null);
        this.f36875d = 0;
    }

    @Override // p102h2.InterfaceC2472p
    public void b(long j10, long j11) {
        if (j10 == 0 || this.f36876e == 1) {
            this.f36876e = 1;
            this.f36875d = 0;
        }
    }

    @Override // p102h2.InterfaceC2472p
    public void d(r rVar) {
        this.f36877f = rVar;
        c(this.f36874c);
    }

    @Override // p102h2.InterfaceC2472p
    public boolean g(InterfaceC2473q interfaceC2473q) {
        AbstractC0879a.g((this.f36872a == -1 || this.f36873b == -1) ? false : true);
        H h10 = new H(this.f36873b);
        interfaceC2473q.o(h10.f(), 0, this.f36873b);
        return h10.U() == this.f36872a;
    }

    @Override // p102h2.InterfaceC2472p
    public int n(InterfaceC2473q interfaceC2473q, I i10) {
        int i11 = this.f36876e;
        if (i11 == 1) {
            e(interfaceC2473q);
            return 0;
        }
        if (i11 == 2) {
            return -1;
        }
        throw new IllegalStateException();
    }

    @Override // p102h2.InterfaceC2472p
    public void a() {
    }
}
