package p198o0;

import I.c;
import androidx.compose.ui.e;
import kotlin.jvm.functions.Function1;
import p026bb.n;
import p156l0.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class G0 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [I.c] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [I.c] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v6 */
    public static final F0 a(InterfaceC2702j interfaceC2702j, Object obj) {
        C2687b0 c2687b0Q0;
        int iA = AbstractC2695f0.a(262144);
        if (!interfaceC2702j.e0().t1()) {
            a.b("visitAncestors called on an unattached node");
        }
        e.c cVarQ1 = interfaceC2702j.e0().q1();
        I iL = AbstractC2703k.l(interfaceC2702j);
        while (iL != null) {
            if ((iL.q0().k().j1() & iA) != 0) {
                while (cVarQ1 != null) {
                    if ((cVarQ1.o1() & iA) != 0) {
                        ?? H10 = cVarQ1;
                        ?? cVar = 0;
                        while (H10 != 0) {
                            if (H10 instanceof F0) {
                                F0 f10 = (F0) H10;
                                if (n.c(obj, f10.I())) {
                                    return f10;
                                }
                            } else if ((H10.o1() & iA) != 0 && (H10 instanceof AbstractC2705m)) {
                                e.c cVarN1 = ((AbstractC2705m) H10).N1();
                                int i10 = 0;
                                H10 = H10;
                                cVar = cVar;
                                while (cVarN1 != null) {
                                    if ((cVarN1.o1() & iA) != 0) {
                                        i10++;
                                        cVar = cVar;
                                        if (i10 == 1) {
                                            H10 = cVarN1;
                                        } else {
                                            if (cVar == 0) {
                                                cVar = new c(new e.c[16], 0);
                                            }
                                            if (H10 != 0) {
                                                cVar.b(H10);
                                                H10 = 0;
                                            }
                                            cVar.b(cVarN1);
                                        }
                                    }
                                    cVarN1 = cVarN1.k1();
                                    H10 = H10;
                                    cVar = cVar;
                                }
                                if (i10 == 1) {
                                }
                            }
                            H10 = AbstractC2703k.h(cVar);
                        }
                    }
                    cVarQ1 = cVarQ1.q1();
                }
            }
            iL = iL.w0();
            cVarQ1 = (iL == null || (c2687b0Q0 = iL.q0()) == null) ? null : c2687b0Q0.o();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [I.c] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [I.c] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v8 */
    public static final void b(InterfaceC2702j interfaceC2702j, Object obj, Function1 function1) {
        C2687b0 c2687b0Q0;
        int iA = AbstractC2695f0.a(262144);
        if (!interfaceC2702j.e0().t1()) {
            a.b("visitAncestors called on an unattached node");
        }
        e.c cVarQ1 = interfaceC2702j.e0().q1();
        I iL = AbstractC2703k.l(interfaceC2702j);
        while (iL != null) {
            if ((iL.q0().k().j1() & iA) != 0) {
                while (cVarQ1 != null) {
                    if ((cVarQ1.o1() & iA) != 0) {
                        ?? H10 = cVarQ1;
                        ?? cVar = 0;
                        while (H10 != 0) {
                            if (H10 instanceof F0) {
                                F0 f10 = (F0) H10;
                                if (!(n.c(obj, f10.I()) ? ((Boolean) function1.c(f10)).booleanValue() : true)) {
                                    return;
                                }
                            } else {
                                if (((H10.o1() & iA) != 0) && (H10 instanceof AbstractC2705m)) {
                                    e.c cVarN1 = ((AbstractC2705m) H10).N1();
                                    int i10 = 0;
                                    H10 = H10;
                                    cVar = cVar;
                                    while (cVarN1 != null) {
                                        if ((cVarN1.o1() & iA) != 0) {
                                            i10++;
                                            cVar = cVar;
                                            if (i10 == 1) {
                                                H10 = cVarN1;
                                            } else {
                                                if (cVar == 0) {
                                                    cVar = new c(new e.c[16], 0);
                                                }
                                                if (H10 != 0) {
                                                    cVar.b(H10);
                                                    H10 = 0;
                                                }
                                                cVar.b(cVarN1);
                                            }
                                        }
                                        cVarN1 = cVarN1.k1();
                                        H10 = H10;
                                        cVar = cVar;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                            }
                            H10 = AbstractC2703k.h(cVar);
                        }
                    }
                    cVarQ1 = cVarQ1.q1();
                }
            }
            iL = iL.w0();
            cVarQ1 = (iL == null || (c2687b0Q0 = iL.q0()) == null) ? null : c2687b0Q0.o();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [I.c] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [I.c] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v9 */
    public static final void c(F0 f10, Function1 function1) {
        C2687b0 c2687b0Q0;
        int iA = AbstractC2695f0.a(262144);
        if (!f10.e0().t1()) {
            a.b("visitAncestors called on an unattached node");
        }
        e.c cVarQ1 = f10.e0().q1();
        I iL = AbstractC2703k.l(f10);
        while (iL != null) {
            if ((iL.q0().k().j1() & iA) != 0) {
                while (cVarQ1 != null) {
                    if ((cVarQ1.o1() & iA) != 0) {
                        ?? H10 = cVarQ1;
                        ?? cVar = 0;
                        while (H10 != 0) {
                            boolean zBooleanValue = true;
                            if (H10 instanceof F0) {
                                F0 f11 = (F0) H10;
                                if (n.c(f10.I(), f11.I()) && T.c.a(f10, f11)) {
                                    zBooleanValue = ((Boolean) function1.c(f11)).booleanValue();
                                }
                                if (!zBooleanValue) {
                                    return;
                                }
                            } else {
                                if (((H10.o1() & iA) != 0) && (H10 instanceof AbstractC2705m)) {
                                    e.c cVarN1 = ((AbstractC2705m) H10).N1();
                                    int i10 = 0;
                                    H10 = H10;
                                    cVar = cVar;
                                    while (cVarN1 != null) {
                                        if ((cVarN1.o1() & iA) != 0) {
                                            i10++;
                                            cVar = cVar;
                                            if (i10 == 1) {
                                                H10 = cVarN1;
                                            } else {
                                                if (cVar == 0) {
                                                    cVar = new c(new e.c[16], 0);
                                                }
                                                if (H10 != 0) {
                                                    cVar.b(H10);
                                                    H10 = 0;
                                                }
                                                cVar.b(cVarN1);
                                            }
                                        }
                                        cVarN1 = cVarN1.k1();
                                        H10 = H10;
                                        cVar = cVar;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                            }
                            H10 = AbstractC2703k.h(cVar);
                        }
                    }
                    cVarQ1 = cVarQ1.q1();
                }
            }
            iL = iL.w0();
            cVarQ1 = (iL == null || (c2687b0Q0 = iL.q0()) == null) ? null : c2687b0Q0.o();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r14v0, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [I.c] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [I.c] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public static final void d(F0 f10, Function1 function1) {
        int iA = AbstractC2695f0.a(262144);
        if (!f10.e0().t1()) {
            a.b("visitSubtreeIf called on an unattached node");
        }
        c cVar = new c(new e.c[16], 0);
        e.c cVarK1 = f10.e0().k1();
        if (cVarK1 == null) {
            AbstractC2703k.c(cVar, f10.e0(), false);
        } else {
            cVar.b(cVarK1);
        }
        while (cVar.o() != 0) {
            e.c cVar2 = (e.c) cVar.t(cVar.o() - 1);
            if ((cVar2.j1() & iA) != 0) {
                e.c cVarK2 = cVar2;
                while (true) {
                    if (cVarK2 != null) {
                        if ((cVarK2.o1() & iA) != 0) {
                            ?? H10 = cVarK2;
                            ?? cVar3 = 0;
                            while (H10 != 0) {
                                if (H10 instanceof F0) {
                                    F0 f11 = (F0) H10;
                                    E0 e10 = (n.c(f10.I(), f11.I()) && T.c.a(f10, f11)) ? (E0) function1.c(f11) : E0.ContinueTraversal;
                                    if (e10 != E0.CancelTraversal) {
                                        if (e10 == E0.SkipSubtreeAndContinueTraversal) {
                                            break;
                                        }
                                    } else {
                                        return;
                                    }
                                } else if ((H10.o1() & iA) != 0 && (H10 instanceof AbstractC2705m)) {
                                    e.c cVarN1 = ((AbstractC2705m) H10).N1();
                                    int i10 = 0;
                                    H10 = H10;
                                    cVar3 = cVar3;
                                    while (cVarN1 != null) {
                                        if ((cVarN1.o1() & iA) != 0) {
                                            i10++;
                                            cVar3 = cVar3;
                                            if (i10 == 1) {
                                                H10 = cVarN1;
                                            } else {
                                                if (cVar3 == 0) {
                                                    cVar3 = new c(new e.c[16], 0);
                                                }
                                                if (H10 != 0) {
                                                    cVar3.b(H10);
                                                    H10 = 0;
                                                }
                                                cVar3.b(cVarN1);
                                            }
                                        }
                                        cVarN1 = cVarN1.k1();
                                        H10 = H10;
                                        cVar3 = cVar3;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                H10 = AbstractC2703k.h(cVar3);
                            }
                        }
                        cVarK2 = cVarK2.k1();
                    }
                }
            }
            AbstractC2703k.c(cVar, cVar2, false);
        }
    }
}
