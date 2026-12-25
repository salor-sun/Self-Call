package androidx.media3.exoplayer;

import D1.C0739v;
import G1.InterfaceC0887i;
import M1.K1;

/* JADX INFO: loaded from: classes.dex */
public interface N0 extends L0.b {

    public interface a {
        void a();

        void b();
    }

    default long C(long j10, long j11) {
        if (getState() == 1) {
            return (g() || c()) ? 1000000L : 10000L;
        }
        return 10000L;
    }

    void D(int i10, K1 k10, InterfaceC0887i interfaceC0887i);

    void F(C0739v[] c0739vArr, Z1.c0 c0Var, long j10, long j11, Z1.D.b bVar);

    O0 G();

    default void J(float f10, float f11) {
    }

    Z1.c0 M();

    long N();

    void O(long j10);

    L1.H P();

    void Q(D1.V v10);

    void a();

    boolean c();

    int d();

    void disable();

    boolean g();

    String getName();

    int getState();

    void i(long j10, long j11);

    boolean j();

    default void m() {
    }

    void n();

    void r(L1.J j10, C0739v[] c0739vArr, Z1.c0 c0Var, long j11, boolean z10, boolean z11, long j12, long j13, Z1.D.b bVar);

    void reset();

    void start();

    void stop();

    void w();

    boolean z();
}
