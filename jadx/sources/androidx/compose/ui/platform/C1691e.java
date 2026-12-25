package androidx.compose.ui.platform;

import android.graphics.Rect;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: androidx.compose.ui.platform.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1691e extends AbstractC1685b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static C1691e f22393h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p338y0.N0 f22396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private p296v0.s f22397d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Rect f22398e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f22391f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f22392g = 8;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final I0.h f22394i = I0.h.Rtl;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final I0.h f22395j = I0.h.Ltr;

    /* JADX INFO: renamed from: androidx.compose.ui.platform.e$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C1691e a() {
            if (C1691e.f22393h == null) {
                C1691e.f22393h = new C1691e(null);
            }
            C1691e c1691e = C1691e.f22393h;
            p026bb.n.e(c1691e, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator");
            return c1691e;
        }

        private a() {
        }
    }

    public /* synthetic */ C1691e(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final int i(int i10, I0.h hVar) {
        p338y0.N0 n10 = this.f22396c;
        p338y0.N0 n11 = null;
        if (n10 == null) {
            p026bb.n.t("layoutResult");
            n10 = null;
        }
        int iT = n10.t(i10);
        p338y0.N0 n12 = this.f22396c;
        if (n12 == null) {
            p026bb.n.t("layoutResult");
            n12 = null;
        }
        if (hVar != n12.w(iT)) {
            p338y0.N0 n13 = this.f22396c;
            if (n13 == null) {
                p026bb.n.t("layoutResult");
            } else {
                n11 = n13;
            }
            return n11.t(i10);
        }
        p338y0.N0 n14 = this.f22396c;
        if (n14 == null) {
            p026bb.n.t("layoutResult");
            n14 = null;
        }
        return p338y0.N0.o(n14, i10, false, 2, null) - 1;
    }

    @Override // androidx.compose.ui.platform.InterfaceC1695g
    public int[] a(int i10) {
        int iM;
        p338y0.N0 n10 = null;
        if (d().length() <= 0 || i10 >= d().length()) {
            return null;
        }
        try {
            p296v0.s sVar = this.f22397d;
            if (sVar == null) {
                p026bb.n.t("node");
                sVar = null;
            }
            Z.g gVarK = sVar.k();
            int iRound = Math.round(gVarK.c() - gVarK.h());
            int iE = p111hb.g.e(0, i10);
            p338y0.N0 n11 = this.f22396c;
            if (n11 == null) {
                p026bb.n.t("layoutResult");
                n11 = null;
            }
            int iP = n11.p(iE);
            p338y0.N0 n12 = this.f22396c;
            if (n12 == null) {
                p026bb.n.t("layoutResult");
                n12 = null;
            }
            float fU = n12.u(iP) + iRound;
            p338y0.N0 n13 = this.f22396c;
            if (n13 == null) {
                p026bb.n.t("layoutResult");
                n13 = null;
            }
            p338y0.N0 n14 = this.f22396c;
            if (n14 == null) {
                p026bb.n.t("layoutResult");
                n14 = null;
            }
            if (fU < n13.u(n14.m() - 1)) {
                p338y0.N0 n15 = this.f22396c;
                if (n15 == null) {
                    p026bb.n.t("layoutResult");
                } else {
                    n10 = n15;
                }
                iM = n10.q(fU);
            } else {
                p338y0.N0 n16 = this.f22396c;
                if (n16 == null) {
                    p026bb.n.t("layoutResult");
                } else {
                    n10 = n16;
                }
                iM = n10.m();
            }
            return c(iE, i(iM - 1, f22395j) + 1);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    @Override // androidx.compose.ui.platform.InterfaceC1695g
    public int[] b(int i10) {
        int iQ;
        p338y0.N0 n10 = null;
        if (d().length() <= 0 || i10 <= 0) {
            return null;
        }
        try {
            p296v0.s sVar = this.f22397d;
            if (sVar == null) {
                p026bb.n.t("node");
                sVar = null;
            }
            Z.g gVarK = sVar.k();
            int iRound = Math.round(gVarK.c() - gVarK.h());
            int i11 = p111hb.g.i(d().length(), i10);
            p338y0.N0 n11 = this.f22396c;
            if (n11 == null) {
                p026bb.n.t("layoutResult");
                n11 = null;
            }
            int iP = n11.p(i11);
            p338y0.N0 n12 = this.f22396c;
            if (n12 == null) {
                p026bb.n.t("layoutResult");
                n12 = null;
            }
            float fU = n12.u(iP) - iRound;
            if (fU > 0.0f) {
                p338y0.N0 n13 = this.f22396c;
                if (n13 == null) {
                    p026bb.n.t("layoutResult");
                } else {
                    n10 = n13;
                }
                iQ = n10.q(fU);
            } else {
                iQ = 0;
            }
            if (i11 == d().length() && iQ < iP) {
                iQ++;
            }
            return c(i(iQ, f22394i), i11);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    public final void j(String str, p338y0.N0 n10, p296v0.s sVar) {
        f(str);
        this.f22396c = n10;
        this.f22397d = sVar;
    }

    private C1691e() {
        this.f22398e = new Rect();
    }
}
