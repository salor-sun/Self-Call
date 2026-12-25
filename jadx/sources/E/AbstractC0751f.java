package E;

import G.InterfaceC0838m;
import G.W0;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import p001a0.AbstractC1629b0;

/* JADX INFO: renamed from: E.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0751f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final W0 f4281a = G.H.j(a.f4282r);

    /* JADX INFO: renamed from: E.f$a */
    static final class a extends p026bb.p implements p012ab.a {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final a f4282r = new a();

        a() {
            super(0);
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C0750e invoke() {
            return AbstractC0751f.e(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 4095, null);
        }
    }

    public static final long a(C0750e c0750e, long j10) {
        p026bb.n.g(c0750e, "$this$contentColorFor");
        if (p001a0.Z.m(j10, c0750e.h())) {
            return c0750e.e();
        }
        if (p001a0.Z.m(j10, c0750e.i())) {
            return c0750e.e();
        }
        if (p001a0.Z.m(j10, c0750e.j())) {
            return c0750e.f();
        }
        if (p001a0.Z.m(j10, c0750e.k())) {
            return c0750e.f();
        }
        if (p001a0.Z.m(j10, c0750e.a())) {
            return c0750e.c();
        }
        if (p001a0.Z.m(j10, c0750e.l())) {
            return c0750e.g();
        }
        return p001a0.Z.m(j10, c0750e.b()) ? c0750e.d() : p001a0.Z.f19739b.e();
    }

    public static final long b(long j10, InterfaceC0838m interfaceC0838m, int i10) {
        long jA = a(G.f3835a.a(interfaceC0838m, 0), j10);
        return jA != p001a0.Z.f19739b.e() ? jA : ((p001a0.Z) interfaceC0838m.R(AbstractC0756k.a())).u();
    }

    public static final W0 c() {
        return f4281a;
    }

    public static final C0750e d(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21) {
        return new C0750e(j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, true, null);
    }

    public static /* synthetic */ C0750e e(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, int i10, Object obj) {
        long jC = (i10 & 1) != 0 ? AbstractC1629b0.c(4284612846L) : j10;
        long jC2 = (i10 & 2) != 0 ? AbstractC1629b0.c(4281794739L) : j11;
        long jC3 = (i10 & 4) != 0 ? AbstractC1629b0.c(4278442694L) : j12;
        long jC4 = (i10 & 8) != 0 ? AbstractC1629b0.c(4278290310L) : j13;
        long jF = (i10 & 16) != 0 ? p001a0.Z.f19739b.f() : j14;
        long jF2 = (i10 & 32) != 0 ? p001a0.Z.f19739b.f() : j15;
        long jC5 = (i10 & 64) != 0 ? AbstractC1629b0.c(4289724448L) : j16;
        long jF3 = (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0 ? p001a0.Z.f19739b.f() : j17;
        long j22 = jC;
        long jA = (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0 ? p001a0.Z.f19739b.a() : j18;
        long jA2 = (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 0 ? p001a0.Z.f19739b.a() : j19;
        long jA3 = (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 0 ? p001a0.Z.f19739b.a() : j20;
        if ((i10 & 2048) != 0) {
            j21 = p001a0.Z.f19739b.f();
        }
        return d(j22, jC2, jC3, jC4, jF, jF2, jC5, jF3, jA, jA2, jA3, j21);
    }
}
