package androidx.compose.ui.focus;

import android.os.Trace;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.D;
import p170m0.InterfaceC2660c;
import p198o0.AbstractC2695f0;
import p198o0.AbstractC2701i0;
import p198o0.AbstractC2703k;
import p198o0.AbstractC2705m;
import p198o0.C2687b0;
import p198o0.I;
import p198o0.InterfaceC2698h;
import p198o0.InterfaceC2699h0;

/* JADX INFO: loaded from: classes.dex */
public final class k extends androidx.compose.ui.e.c implements InterfaceC2698h, i, InterfaceC2699h0, p184n0.g {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final Function2 f21785E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final Function1 f21786F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f21787G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f21788H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private Y.o f21789I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final boolean f21790J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private int f21791K;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f21792a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f21793b;

        static {
            int[] iArr = new int[Y.b.values().length];
            try {
                iArr[Y.b.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Y.b.Redirected.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Y.b.Cancelled.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Y.b.RedirectCancelled.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f21792a = iArr;
            int[] iArr2 = new int[Y.o.values().length];
            try {
                iArr2[Y.o.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[Y.o.Captured.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[Y.o.ActiveParent.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[Y.o.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            f21793b = iArr2;
        }
    }

    static final class b extends p026bb.p implements p012ab.a {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ D f21794r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ k f21795s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(D d10, k kVar) {
            super(0);
            this.f21794r = d10;
            this.f21795s = kVar;
        }

        public final void a() {
            this.f21794r.f27317q = this.f21795s.R1();
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Ma.D.f10906a;
        }
    }

    public /* synthetic */ k(int i10, Function2 function2, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, function2, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r10v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [I.c] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [I.c] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v5 */
    public final void Q1(Y.n nVar, Y.n nVar2) {
        C2687b0 c2687b0Q0;
        Function2 function2;
        Y.j focusOwner = AbstractC2703k.m(this).getFocusOwner();
        k kVarG = focusOwner.g();
        if (!p026bb.n.c(nVar, nVar2) && (function2 = this.f21785E) != null) {
            function2.w(nVar, nVar2);
        }
        int iA = AbstractC2695f0.a(4096);
        int iA2 = AbstractC2695f0.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);
        androidx.compose.ui.e.c cVarE0 = e0();
        int i10 = iA | iA2;
        if (!e0().t1()) {
            p156l0.a.b("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.e.c cVarE1 = e0();
        I iL = AbstractC2703k.l(this);
        loop0: while (iL != null) {
            if ((iL.q0().k().j1() & i10) != 0) {
                while (cVarE1 != null) {
                    if ((cVarE1.o1() & i10) != 0) {
                        if (cVarE1 != cVarE0 && (cVarE1.o1() & iA2) != 0) {
                            break loop0;
                        }
                        if ((cVarE1.o1() & iA) != 0) {
                            ?? H10 = cVarE1;
                            ?? cVar = 0;
                            while (H10 != 0) {
                                if (H10 instanceof Y.d) {
                                    Y.d dVar = (Y.d) H10;
                                    if (kVarG == focusOwner.g()) {
                                        dVar.t0(nVar2);
                                    }
                                } else if ((H10.o1() & iA) != 0 && (H10 instanceof AbstractC2705m)) {
                                    androidx.compose.ui.e.c cVarN1 = ((AbstractC2705m) H10).N1();
                                    int i11 = 0;
                                    H10 = H10;
                                    cVar = cVar;
                                    while (cVarN1 != null) {
                                        if ((cVarN1.o1() & iA) != 0) {
                                            i11++;
                                            cVar = cVar;
                                            if (i11 == 1) {
                                                H10 = cVarN1;
                                            } else {
                                                if (cVar == 0) {
                                                    cVar = new I.c(new androidx.compose.ui.e.c[16], 0);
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
                                    if (i11 == 1) {
                                    }
                                }
                                H10 = AbstractC2703k.h(cVar);
                            }
                        }
                    }
                    cVarE1 = cVarE1.q1();
                }
            }
            iL = iL.w0();
            cVarE1 = (iL == null || (c2687b0Q0 = iL.q0()) == null) ? null : c2687b0Q0.o();
        }
        Function1 function1 = this.f21786F;
        if (function1 != null) {
            function1.c(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [androidx.compose.ui.e$c] */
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
    public final f R1() {
        C2687b0 c2687b0Q0;
        g gVar = new g();
        gVar.l(n.d(U1(), this));
        int iA = AbstractC2695f0.a(2048);
        int iA2 = AbstractC2695f0.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);
        androidx.compose.ui.e.c cVarE0 = e0();
        int i10 = iA | iA2;
        if (!e0().t1()) {
            p156l0.a.b("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.e.c cVarE1 = e0();
        I iL = AbstractC2703k.l(this);
        while (iL != null) {
            if ((iL.q0().k().j1() & i10) != 0) {
                while (cVarE1 != null) {
                    if ((cVarE1.o1() & i10) != 0) {
                        if (cVarE1 != cVarE0 && (cVarE1.o1() & iA2) != 0) {
                            return gVar;
                        }
                        if ((cVarE1.o1() & iA) != 0) {
                            ?? H10 = cVarE1;
                            ?? cVar = 0;
                            while (H10 != 0) {
                                if (H10 instanceof Y.k) {
                                    ((Y.k) H10).B0(gVar);
                                } else if ((H10.o1() & iA) != 0 && (H10 instanceof AbstractC2705m)) {
                                    androidx.compose.ui.e.c cVarN1 = ((AbstractC2705m) H10).N1();
                                    int i11 = 0;
                                    H10 = H10;
                                    cVar = cVar;
                                    while (cVarN1 != null) {
                                        if ((cVarN1.o1() & iA) != 0) {
                                            i11++;
                                            cVar = cVar;
                                            if (i11 == 1) {
                                                H10 = cVarN1;
                                            } else {
                                                if (cVar == 0) {
                                                    cVar = new I.c(new androidx.compose.ui.e.c[16], 0);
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
                                    if (i11 == 1) {
                                    }
                                }
                                H10 = AbstractC2703k.h(cVar);
                            }
                        }
                    }
                    cVarE1 = cVarE1.q1();
                }
            }
            iL = iL.w0();
            cVarE1 = (iL == null || (c2687b0Q0 = iL.q0()) == null) ? null : c2687b0Q0.o();
        }
        return gVar;
    }

    public final InterfaceC2660c S1() {
        android.support.v4.media.session.b.a(Q(p170m0.d.a()));
        return null;
    }

    @Override // androidx.compose.ui.focus.i
    /* JADX INFO: renamed from: T1, reason: merged with bridge method [inline-methods] */
    public Y.o N() {
        C2687b0 c2687b0Q0;
        if (!t1()) {
            return Y.o.Inactive;
        }
        Y.j focusOwner = AbstractC2703k.m(this).getFocusOwner();
        k kVarG = focusOwner.g();
        if (kVarG == null) {
            return Y.o.Inactive;
        }
        if (this == kVarG) {
            return focusOwner.l() ? Y.o.Captured : Y.o.Active;
        }
        if (kVarG.t1()) {
            int iA = AbstractC2695f0.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);
            if (!kVarG.e0().t1()) {
                p156l0.a.b("visitAncestors called on an unattached node");
            }
            androidx.compose.ui.e.c cVarQ1 = kVarG.e0().q1();
            I iL = AbstractC2703k.l(kVarG);
            while (iL != null) {
                if ((iL.q0().k().j1() & iA) != 0) {
                    while (cVarQ1 != null) {
                        if ((cVarQ1.o1() & iA) != 0) {
                            androidx.compose.ui.e.c cVarH = cVarQ1;
                            I.c cVar = null;
                            while (cVarH != null) {
                                if (cVarH instanceof k) {
                                    if (this == ((k) cVarH)) {
                                        return Y.o.ActiveParent;
                                    }
                                } else if ((cVarH.o1() & iA) != 0 && (cVarH instanceof AbstractC2705m)) {
                                    int i10 = 0;
                                    for (androidx.compose.ui.e.c cVarN1 = ((AbstractC2705m) cVarH).N1(); cVarN1 != null; cVarN1 = cVarN1.k1()) {
                                        if ((cVarN1.o1() & iA) != 0) {
                                            i10++;
                                            if (i10 == 1) {
                                                cVarH = cVarN1;
                                            } else {
                                                if (cVar == null) {
                                                    cVar = new I.c(new androidx.compose.ui.e.c[16], 0);
                                                }
                                                if (cVarH != null) {
                                                    cVar.b(cVarH);
                                                    cVarH = null;
                                                }
                                                cVar.b(cVarN1);
                                            }
                                        }
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                cVarH = AbstractC2703k.h(cVar);
                            }
                        }
                        cVarQ1 = cVarQ1.q1();
                    }
                }
                iL = iL.w0();
                cVarQ1 = (iL == null || (c2687b0Q0 = iL.q0()) == null) ? null : c2687b0Q0.o();
            }
        }
        return Y.o.Inactive;
    }

    public int U1() {
        return this.f21791K;
    }

    public final void V1() {
        f fVar;
        int i10 = a.f21793b[N().ordinal()];
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3 && i10 != 4) {
                throw new Ma.n();
            }
            return;
        }
        D d10 = new D();
        AbstractC2701i0.a(this, new b(d10, this));
        Object obj = d10.f27317q;
        if (obj == null) {
            p026bb.n.t("focusProperties");
            fVar = null;
        } else {
            fVar = (f) obj;
        }
        if (fVar.g()) {
            return;
        }
        AbstractC2703k.m(this).getFocusOwner().u(true);
    }

    @Override // androidx.compose.ui.focus.i
    public boolean b(int i10) {
        Trace.beginSection("FocusTransactions:requestFocus");
        try {
            boolean zI = false;
            if (!R1().g()) {
                Trace.endSection();
                return false;
            }
            int i11 = a.f21792a[l.h(this, i10).ordinal()];
            if (i11 == 1) {
                zI = l.i(this);
            } else if (i11 == 2) {
                zI = true;
            } else if (i11 != 3 && i11 != 4) {
                throw new Ma.n();
            }
            Trace.endSection();
            return zI;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // p198o0.InterfaceC2699h0
    public void g0() {
        V1();
    }

    @Override // androidx.compose.ui.e.c
    public boolean r1() {
        return this.f21790J;
    }

    @Override // androidx.compose.ui.e.c
    public void x1() {
        int i10 = a.f21793b[N().ordinal()];
        if (i10 == 1 || i10 == 2) {
            Y.j focusOwner = AbstractC2703k.m(this).getFocusOwner();
            focusOwner.m(true, true, false, androidx.compose.ui.focus.b.f21752b.c());
            focusOwner.i();
        } else if (i10 != 3 && i10 != 4) {
            throw new Ma.n();
        }
        this.f21789I = null;
    }

    @Override // androidx.compose.ui.e.c
    public void y1() {
        if (T.f.f16471i && N().a()) {
            AbstractC2703k.m(this).getFocusOwner().m(true, true, true, androidx.compose.ui.focus.b.f21752b.c());
        }
    }

    public /* synthetic */ k(int i10, Function2 function2, Function1 function1, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? n.f21800a.a() : i10, (i11 & 2) != 0 ? null : function2, (i11 & 4) != 0 ? null : function1, null);
    }

    private k(int i10, Function2 function2, Function1 function1) {
        this.f21785E = function2;
        this.f21786F = function1;
        this.f21791K = i10;
    }
}
