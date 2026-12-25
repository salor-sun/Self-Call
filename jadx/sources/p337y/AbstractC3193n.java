package p337y;

import G.AbstractC0807b1;
import G.AbstractC0867w;
import G.InterfaceC0838m;
import G.InterfaceC0869w1;
import K0.b;
import Ma.D;
import O.g;
import T.d;
import androidx.compose.ui.e;
import androidx.compose.ui.layout.v;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import kotlin.jvm.functions.Function2;
import p012ab.o;
import p170m0.s;
import p170m0.t;
import p170m0.z;

/* JADX INFO: renamed from: y.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3193n {

    /* JADX INFO: renamed from: y.n$a */
    static final class a implements Function2 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ o f45474q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ C3195p f45475r;

        a(o oVar, C3195p c3195p) {
            this.f45474q = oVar;
            this.f45475r = c3195p;
        }

        public final void a(InterfaceC0838m interfaceC0838m, int i10) {
            if (!interfaceC0838m.p((i10 & 3) != 2, i10 & 1)) {
                interfaceC0838m.M();
                return;
            }
            if (AbstractC0867w.L()) {
                AbstractC0867w.U(-431986394, i10, -1, "androidx.compose.foundation.layout.BoxWithConstraints.<anonymous>.<anonymous>.<anonymous> (BoxWithConstraints.kt:65)");
            }
            this.f45474q.r(this.f45475r, interfaceC0838m, 0);
            if (AbstractC0867w.L()) {
                AbstractC0867w.T();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((InterfaceC0838m) obj, ((Number) obj2).intValue());
            return D.f10906a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:38:0x006a  */
    /* JADX WARN: Code duplicated, block: B:40:0x006e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:47:0x0081  */
    /* JADX WARN: Code duplicated, block: B:48:0x0083  */
    /* JADX WARN: Code duplicated, block: B:51:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x008e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094  */
    /* JADX WARN: Code duplicated, block: B:56:0x009b  */
    /* JADX WARN: Code duplicated, block: B:58:0x009e  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:79:? A[RETURN, SYNTHETIC] */
    public static final void c(e eVar, d dVar, boolean z10, final o oVar, InterfaceC0838m interfaceC0838m, final int i10, final int i11) {
        e eVar2;
        int i12;
        d dVar2;
        int i13;
        boolean z11;
        int i14;
        int i15;
        boolean z12;
        e eVar3;
        d dVarN;
        InterfaceC0869w1 interfaceC0869w1M;
        final s sVarI;
        boolean zW;
        Object objC;
        InterfaceC0838m interfaceC0838mJ = interfaceC0838m.j(380139498);
        int i16 = i11 & 1;
        if (i16 != 0) {
            i12 = i10 | 6;
            eVar2 = eVar;
        } else if ((i10 & 6) == 0) {
            eVar2 = eVar;
            i12 = (interfaceC0838mJ.W(eVar2) ? 4 : 2) | i10;
        } else {
            eVar2 = eVar;
            i12 = i10;
        }
        int i17 = i11 & 2;
        if (i17 == 0) {
            if ((i10 & 48) == 0) {
                dVar2 = dVar;
                i12 |= interfaceC0838mJ.W(dVar2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & 384) == 0) {
                    z11 = z10;
                    if (interfaceC0838mJ.a(z11)) {
                        i14 = IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER;
                    } else {
                        i14 = IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
                    }
                    i12 |= i14;
                }
                if ((i11 & 8) != 0) {
                    i12 |= 3072;
                } else if ((i10 & 3072) == 0) {
                    if (interfaceC0838mJ.E(oVar)) {
                        i15 = 2048;
                    } else {
                        i15 = IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
                    }
                    i12 |= i15;
                }
                if ((i12 & 1171) != 1170) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (interfaceC0838mJ.p(z12, i12 & 1)) {
                    if (i16 != 0) {
                        eVar3 = e.f21722a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i17 != 0) {
                        dVarN = d.f16442a.n();
                    } else {
                        dVarN = dVar2;
                    }
                    if (i13 != 0) {
                        z11 = false;
                    }
                    if (AbstractC0867w.L()) {
                        AbstractC0867w.U(380139498, i12, -1, "androidx.compose.foundation.layout.BoxWithConstraints (BoxWithConstraints.kt:61)");
                    }
                    sVarI = AbstractC3185f.i(dVarN, z11);
                    zW = interfaceC0838mJ.W(sVarI) | ((i12 & 7168) == 2048);
                    objC = interfaceC0838mJ.C();
                    if (zW || objC == InterfaceC0838m.f5942a.a()) {
                        objC = new Function2() { // from class: y.l
                            @Override // kotlin.jvm.functions.Function2
                            public final Object w(Object obj, Object obj2) {
                                return AbstractC3193n.d(sVarI, oVar, (z) obj, (b) obj2);
                            }
                        };
                        interfaceC0838mJ.u(objC);
                    }
                    v.a(eVar3, (Function2) objC, interfaceC0838mJ, i12 & 14, 0);
                    if (AbstractC0867w.L()) {
                        AbstractC0867w.T();
                    }
                } else {
                    interfaceC0838mJ.M();
                    eVar3 = eVar2;
                    dVarN = dVar2;
                }
                interfaceC0869w1M = interfaceC0838mJ.m();
                if (interfaceC0869w1M != null) {
                    final e eVar4 = eVar3;
                    final d dVar3 = dVarN;
                    final boolean z13 = z11;
                    interfaceC0869w1M.a(new Function2() { // from class: y.m
                        @Override // kotlin.jvm.functions.Function2
                        public final Object w(Object obj, Object obj2) {
                            return AbstractC3193n.e(eVar4, dVar3, z13, oVar, i10, i11, (InterfaceC0838m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 384;
            z11 = z10;
            if ((i11 & 8) != 0) {
                i12 |= 3072;
            } else if ((i10 & 3072) == 0) {
                if (interfaceC0838mJ.E(oVar)) {
                    i15 = 2048;
                } else {
                    i15 = IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
                }
                i12 |= i15;
            }
            if ((i12 & 1171) != 1170) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (interfaceC0838mJ.p(z12, i12 & 1)) {
                if (i16 != 0) {
                    eVar3 = e.f21722a;
                } else {
                    eVar3 = eVar2;
                }
                if (i17 != 0) {
                    dVarN = d.f16442a.n();
                } else {
                    dVarN = dVar2;
                }
                if (i13 != 0) {
                    z11 = false;
                }
                if (AbstractC0867w.L()) {
                    AbstractC0867w.U(380139498, i12, -1, "androidx.compose.foundation.layout.BoxWithConstraints (BoxWithConstraints.kt:61)");
                }
                sVarI = AbstractC3185f.i(dVarN, z11);
                zW = interfaceC0838mJ.W(sVarI) | ((i12 & 7168) == 2048);
                objC = interfaceC0838mJ.C();
                if (zW) {
                    objC = new Function2() { // from class: y.l
                        @Override // kotlin.jvm.functions.Function2
                        public final Object w(Object obj, Object obj2) {
                            return AbstractC3193n.d(sVarI, oVar, (z) obj, (b) obj2);
                        }
                    };
                    interfaceC0838mJ.u(objC);
                } else {
                    objC = new Function2() { // from class: y.l
                        @Override // kotlin.jvm.functions.Function2
                        public final Object w(Object obj, Object obj2) {
                            return AbstractC3193n.d(sVarI, oVar, (z) obj, (b) obj2);
                        }
                    };
                    interfaceC0838mJ.u(objC);
                }
                v.a(eVar3, (Function2) objC, interfaceC0838mJ, i12 & 14, 0);
                if (AbstractC0867w.L()) {
                    AbstractC0867w.T();
                }
            } else {
                interfaceC0838mJ.M();
                eVar3 = eVar2;
                dVarN = dVar2;
            }
            interfaceC0869w1M = interfaceC0838mJ.m();
            if (interfaceC0869w1M != null) {
                final e eVar5 = eVar3;
                final d dVar4 = dVarN;
                final boolean z14 = z11;
                interfaceC0869w1M.a(new Function2() { // from class: y.m
                    @Override // kotlin.jvm.functions.Function2
                    public final Object w(Object obj, Object obj2) {
                        return AbstractC3193n.e(eVar5, dVar4, z14, oVar, i10, i11, (InterfaceC0838m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 48;
        dVar2 = dVar;
        i13 = i11 & 4;
        if (i13 != 0) {
            if ((i10 & 384) == 0) {
                z11 = z10;
                if (interfaceC0838mJ.a(z11)) {
                    i14 = IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER;
                } else {
                    i14 = IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
                }
                i12 |= i14;
            }
            if ((i11 & 8) != 0) {
                i12 |= 3072;
            } else if ((i10 & 3072) == 0) {
                if (interfaceC0838mJ.E(oVar)) {
                    i15 = 2048;
                } else {
                    i15 = IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
                }
                i12 |= i15;
            }
            if ((i12 & 1171) != 1170) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (interfaceC0838mJ.p(z12, i12 & 1)) {
                if (i16 != 0) {
                    eVar3 = e.f21722a;
                } else {
                    eVar3 = eVar2;
                }
                if (i17 != 0) {
                    dVarN = d.f16442a.n();
                } else {
                    dVarN = dVar2;
                }
                if (i13 != 0) {
                    z11 = false;
                }
                if (AbstractC0867w.L()) {
                    AbstractC0867w.U(380139498, i12, -1, "androidx.compose.foundation.layout.BoxWithConstraints (BoxWithConstraints.kt:61)");
                }
                sVarI = AbstractC3185f.i(dVarN, z11);
                zW = interfaceC0838mJ.W(sVarI) | ((i12 & 7168) == 2048);
                objC = interfaceC0838mJ.C();
                if (zW) {
                    objC = new Function2() { // from class: y.l
                        @Override // kotlin.jvm.functions.Function2
                        public final Object w(Object obj, Object obj2) {
                            return AbstractC3193n.d(sVarI, oVar, (z) obj, (b) obj2);
                        }
                    };
                    interfaceC0838mJ.u(objC);
                } else {
                    objC = new Function2() { // from class: y.l
                        @Override // kotlin.jvm.functions.Function2
                        public final Object w(Object obj, Object obj2) {
                            return AbstractC3193n.d(sVarI, oVar, (z) obj, (b) obj2);
                        }
                    };
                    interfaceC0838mJ.u(objC);
                }
                v.a(eVar3, (Function2) objC, interfaceC0838mJ, i12 & 14, 0);
                if (AbstractC0867w.L()) {
                    AbstractC0867w.T();
                }
            } else {
                interfaceC0838mJ.M();
                eVar3 = eVar2;
                dVarN = dVar2;
            }
            interfaceC0869w1M = interfaceC0838mJ.m();
            if (interfaceC0869w1M != null) {
                final e eVar6 = eVar3;
                final d dVar5 = dVarN;
                final boolean z15 = z11;
                interfaceC0869w1M.a(new Function2() { // from class: y.m
                    @Override // kotlin.jvm.functions.Function2
                    public final Object w(Object obj, Object obj2) {
                        return AbstractC3193n.e(eVar6, dVar5, z15, oVar, i10, i11, (InterfaceC0838m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 384;
        z11 = z10;
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            if (interfaceC0838mJ.E(oVar)) {
                i15 = 2048;
            } else {
                i15 = IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
            }
            i12 |= i15;
        }
        if ((i12 & 1171) != 1170) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (interfaceC0838mJ.p(z12, i12 & 1)) {
            if (i16 != 0) {
                eVar3 = e.f21722a;
            } else {
                eVar3 = eVar2;
            }
            if (i17 != 0) {
                dVarN = d.f16442a.n();
            } else {
                dVarN = dVar2;
            }
            if (i13 != 0) {
                z11 = false;
            }
            if (AbstractC0867w.L()) {
                AbstractC0867w.U(380139498, i12, -1, "androidx.compose.foundation.layout.BoxWithConstraints (BoxWithConstraints.kt:61)");
            }
            sVarI = AbstractC3185f.i(dVarN, z11);
            zW = interfaceC0838mJ.W(sVarI) | ((i12 & 7168) == 2048);
            objC = interfaceC0838mJ.C();
            if (zW) {
                objC = new Function2() { // from class: y.l
                    @Override // kotlin.jvm.functions.Function2
                    public final Object w(Object obj, Object obj2) {
                        return AbstractC3193n.d(sVarI, oVar, (z) obj, (b) obj2);
                    }
                };
                interfaceC0838mJ.u(objC);
            } else {
                objC = new Function2() { // from class: y.l
                    @Override // kotlin.jvm.functions.Function2
                    public final Object w(Object obj, Object obj2) {
                        return AbstractC3193n.d(sVarI, oVar, (z) obj, (b) obj2);
                    }
                };
                interfaceC0838mJ.u(objC);
            }
            v.a(eVar3, (Function2) objC, interfaceC0838mJ, i12 & 14, 0);
            if (AbstractC0867w.L()) {
                AbstractC0867w.T();
            }
        } else {
            interfaceC0838mJ.M();
            eVar3 = eVar2;
            dVarN = dVar2;
        }
        interfaceC0869w1M = interfaceC0838mJ.m();
        if (interfaceC0869w1M != null) {
            final e eVar7 = eVar3;
            final d dVar6 = dVarN;
            final boolean z16 = z11;
            interfaceC0869w1M.a(new Function2() { // from class: y.m
                @Override // kotlin.jvm.functions.Function2
                public final Object w(Object obj, Object obj2) {
                    return AbstractC3193n.e(eVar7, dVar6, z16, oVar, i10, i11, (InterfaceC0838m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t d(s sVar, o oVar, z zVar, b bVar) {
        return sVar.d(zVar, zVar.J(D.f10906a, g.c(-431986394, true, new a(oVar, new C3195p(zVar, bVar.q(), null)))), bVar.q());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D e(e eVar, d dVar, boolean z10, o oVar, int i10, int i11, InterfaceC0838m interfaceC0838m, int i12) {
        c(eVar, dVar, z10, oVar, interfaceC0838m, AbstractC0807b1.a(i10 | 1), i11);
        return D.f10906a;
    }
}
