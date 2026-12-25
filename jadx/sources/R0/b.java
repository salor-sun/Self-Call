package R0;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList f13968a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f13969b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Q0.f f13970c;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Q0.e.b f13971a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Q0.e.b f13972b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f13973c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f13974d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f13975e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f13976f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f13977g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f13978h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f13979i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f13980j;
    }

    /* JADX INFO: renamed from: R0.b$b, reason: collision with other inner class name */
    public interface InterfaceC0204b {
        void a();

        void b(Q0.e eVar, a aVar);
    }

    public b(Q0.f fVar) {
        this.f13970c = fVar;
    }

    private boolean a(InterfaceC0204b interfaceC0204b, Q0.e eVar, boolean z10) {
        this.f13969b.f13971a = eVar.y();
        this.f13969b.f13972b = eVar.M();
        this.f13969b.f13973c = eVar.P();
        this.f13969b.f13974d = eVar.v();
        a aVar = this.f13969b;
        aVar.f13979i = false;
        aVar.f13980j = z10;
        Q0.e.b bVar = aVar.f13971a;
        Q0.e.b bVar2 = Q0.e.b.MATCH_CONSTRAINT;
        boolean z11 = bVar == bVar2;
        boolean z12 = aVar.f13972b == bVar2;
        boolean z13 = z11 && eVar.f13335Q > 0.0f;
        boolean z14 = z12 && eVar.f13335Q > 0.0f;
        if (z13 && eVar.f13371n[0] == 4) {
            aVar.f13971a = Q0.e.b.FIXED;
        }
        if (z14 && eVar.f13371n[1] == 4) {
            aVar.f13972b = Q0.e.b.FIXED;
        }
        interfaceC0204b.b(eVar, aVar);
        eVar.E0(this.f13969b.f13975e);
        eVar.h0(this.f13969b.f13976f);
        eVar.g0(this.f13969b.f13978h);
        eVar.b0(this.f13969b.f13977g);
        a aVar2 = this.f13969b;
        aVar2.f13980j = false;
        return aVar2.f13979i;
    }

    private void b(Q0.f fVar) {
        int size = fVar.f13488w0.size();
        InterfaceC0204b interfaceC0204bU0 = fVar.U0();
        for (int i10 = 0; i10 < size; i10++) {
            Q0.e eVar = (Q0.e) fVar.f13488w0.get(i10);
            if (!(eVar instanceof Q0.h) && (!eVar.f13353e.f14031e.f14001j || !eVar.f13355f.f14031e.f14001j)) {
                Q0.e.b bVarS = eVar.s(0);
                Q0.e.b bVarS2 = eVar.s(1);
                Q0.e.b bVar = Q0.e.b.MATCH_CONSTRAINT;
                if (bVarS != bVar || eVar.f13367l == 1 || bVarS2 != bVar || eVar.f13369m == 1) {
                    a(interfaceC0204bU0, eVar, false);
                }
            }
        }
        interfaceC0204bU0.a();
    }

    private void c(Q0.f fVar, String str, int i10, int i11) {
        int iE = fVar.E();
        int iD = fVar.D();
        fVar.u0(0);
        fVar.t0(0);
        fVar.E0(i10);
        fVar.h0(i11);
        fVar.u0(iE);
        fVar.t0(iD);
        this.f13970c.K0();
    }

    public long d(Q0.f fVar, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        boolean zR0;
        int i19;
        long j10;
        boolean z10;
        boolean z11;
        int i20;
        InterfaceC0204b interfaceC0204b;
        boolean z12;
        boolean z13;
        boolean zT0;
        int i21;
        InterfaceC0204b interfaceC0204bU0 = fVar.U0();
        int size = fVar.f13488w0.size();
        int iP = fVar.P();
        int iV = fVar.v();
        boolean zB = Q0.k.b(i10, IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
        boolean z14 = zB || Q0.k.b(i10, 64);
        if (z14) {
            for (int i22 = 0; i22 < size; i22++) {
                Q0.e eVar = (Q0.e) fVar.f13488w0.get(i22);
                Q0.e.b bVarY = eVar.y();
                Q0.e.b bVar = Q0.e.b.MATCH_CONSTRAINT;
                boolean z15 = (bVarY == bVar) && (eVar.M() == bVar) && eVar.t() > 0.0f;
                if ((eVar.V() && z15) || ((eVar.X() && z15) || (eVar instanceof Q0.l) || eVar.V() || eVar.X())) {
                    z14 = false;
                    break;
                }
            }
        }
        if (z14) {
            boolean z16 = P0.d.f12570r;
        }
        int i23 = 2;
        if (z14 && ((i13 == 1073741824 && i15 == 1073741824) || zB)) {
            int iMin = Math.min(fVar.C(), i14);
            int iMin2 = Math.min(fVar.B(), i16);
            if (i13 == 1073741824 && fVar.P() != iMin) {
                fVar.E0(iMin);
                fVar.X0();
            }
            if (i15 == 1073741824 && fVar.v() != iMin2) {
                fVar.h0(iMin2);
                fVar.X0();
            }
            if (i13 == 1073741824 && i15 == 1073741824) {
                zR0 = fVar.R0(zB);
                i19 = 2;
            } else {
                boolean zS0 = fVar.S0(zB);
                if (i13 == 1073741824) {
                    zT0 = zS0 & fVar.T0(zB, 0);
                    i21 = 1;
                } else {
                    zT0 = zS0;
                    i21 = 0;
                }
                if (i15 == 1073741824) {
                    boolean zT1 = fVar.T0(zB, 1) & zT0;
                    i19 = i21 + 1;
                    zR0 = zT1;
                } else {
                    i19 = i21;
                    zR0 = zT0;
                }
            }
            if (zR0) {
                fVar.I0(i13 == 1073741824, i15 == 1073741824);
            }
        } else {
            zR0 = false;
            i19 = 0;
        }
        long j11 = 0;
        if (zR0 && i19 == 2) {
            return 0L;
        }
        if (size > 0) {
            b(fVar);
        }
        int iV0 = fVar.V0();
        int size2 = this.f13968a.size();
        if (size > 0) {
            c(fVar, "First pass", iP, iV);
        }
        if (size2 > 0) {
            Q0.e.b bVarY2 = fVar.y();
            Q0.e.b bVar2 = Q0.e.b.WRAP_CONTENT;
            boolean z17 = bVarY2 == bVar2;
            boolean z18 = fVar.M() == bVar2;
            int iMax = Math.max(fVar.P(), this.f13970c.E());
            int iMax2 = Math.max(fVar.v(), this.f13970c.D());
            int i24 = 0;
            boolean zA = false;
            while (i24 < size2) {
                long j12 = j11;
                Q0.e eVar2 = (Q0.e) this.f13968a.get(i24);
                if (eVar2 instanceof Q0.l) {
                    int iP2 = eVar2.P();
                    int iV2 = eVar2.v();
                    boolean zA2 = zA | a(interfaceC0204bU0, eVar2, true);
                    z12 = z18;
                    int iP3 = eVar2.P();
                    int iV3 = eVar2.v();
                    if (iP3 != iP2) {
                        eVar2.E0(iP3);
                        if (z17 && eVar2.I() > iMax) {
                            iMax = Math.max(iMax, eVar2.I() + eVar2.m(Q0.d.b.RIGHT).c());
                        }
                        z13 = true;
                    } else {
                        z13 = zA2;
                    }
                    if (iV3 != iV2) {
                        eVar2.h0(iV3);
                        if (z12 && eVar2.p() > iMax2) {
                            iMax2 = Math.max(iMax2, eVar2.p() + eVar2.m(Q0.d.b.BOTTOM).c());
                        }
                        z13 = true;
                    }
                    zA = z13 | ((Q0.l) eVar2).V0();
                } else {
                    z12 = z18;
                }
                i24++;
                j11 = j12;
                z18 = z12;
                i23 = 2;
            }
            j10 = j11;
            boolean z19 = z18;
            int i25 = 0;
            for (int i26 = i23; i25 < i26; i26 = 2) {
                int i27 = 0;
                while (i27 < size2) {
                    Q0.e eVar3 = (Q0.e) this.f13968a.get(i27);
                    if (((eVar3 instanceof Q0.i) && !(eVar3 instanceof Q0.l)) || (eVar3 instanceof Q0.h) || eVar3.O() == 8 || ((eVar3.f13353e.f14031e.f14001j && eVar3.f13355f.f14031e.f14001j) || (eVar3 instanceof Q0.l))) {
                        i20 = i25;
                        interfaceC0204b = interfaceC0204bU0;
                    } else {
                        int iP4 = eVar3.P();
                        int iV4 = eVar3.v();
                        int iN = eVar3.n();
                        i20 = i25;
                        zA |= a(interfaceC0204bU0, eVar3, true);
                        int iP5 = eVar3.P();
                        interfaceC0204b = interfaceC0204bU0;
                        int iV5 = eVar3.v();
                        if (iP5 != iP4) {
                            eVar3.E0(iP5);
                            if (z17 && eVar3.I() > iMax) {
                                iMax = Math.max(iMax, eVar3.I() + eVar3.m(Q0.d.b.RIGHT).c());
                            }
                            zA = true;
                        }
                        if (iV5 != iV4) {
                            eVar3.h0(iV5);
                            if (z19 && eVar3.p() > iMax2) {
                                iMax2 = Math.max(iMax2, eVar3.p() + eVar3.m(Q0.d.b.BOTTOM).c());
                            }
                            zA = true;
                        }
                        if (eVar3.S() && iN != eVar3.n()) {
                            zA = true;
                        }
                    }
                    i27++;
                    interfaceC0204bU0 = interfaceC0204b;
                    i25 = i20;
                }
                int i28 = i25;
                InterfaceC0204b interfaceC0204b2 = interfaceC0204bU0;
                if (zA) {
                    c(fVar, "intermediate pass", iP, iV);
                    zA = false;
                }
                i25 = i28 + 1;
                interfaceC0204bU0 = interfaceC0204b2;
            }
            if (zA) {
                c(fVar, "2nd pass", iP, iV);
                if (fVar.P() < iMax) {
                    fVar.E0(iMax);
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (fVar.v() < iMax2) {
                    fVar.h0(iMax2);
                    z11 = true;
                } else {
                    z11 = z10;
                }
                if (z11) {
                    c(fVar, "3rd pass", iP, iV);
                }
            }
        } else {
            j10 = 0;
        }
        fVar.g1(iV0);
        return j10;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0032  */
    public void e(Q0.f fVar) {
        this.f13968a.clear();
        int size = fVar.f13488w0.size();
        for (int i10 = 0; i10 < size; i10++) {
            Q0.e eVar = (Q0.e) fVar.f13488w0.get(i10);
            Q0.e.b bVarY = eVar.y();
            Q0.e.b bVar = Q0.e.b.MATCH_CONSTRAINT;
            if (bVarY != bVar) {
                Q0.e.b bVarY2 = eVar.y();
                Q0.e.b bVar2 = Q0.e.b.MATCH_PARENT;
                if (bVarY2 == bVar2 || eVar.M() == bVar || eVar.M() == bVar2) {
                    this.f13968a.add(eVar);
                }
            } else {
                this.f13968a.add(eVar);
            }
        }
        fVar.X0();
    }
}
