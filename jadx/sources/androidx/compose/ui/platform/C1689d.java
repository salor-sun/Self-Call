package androidx.compose.ui.platform;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: androidx.compose.ui.platform.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1689d extends AbstractC1685b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static C1689d f22386f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p338y0.N0 f22389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f22384d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f22385e = 8;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final I0.h f22387g = I0.h.Rtl;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final I0.h f22388h = I0.h.Ltr;

    /* JADX INFO: renamed from: androidx.compose.ui.platform.d$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C1689d a() {
            if (C1689d.f22386f == null) {
                C1689d.f22386f = new C1689d(null);
            }
            C1689d c1689d = C1689d.f22386f;
            p026bb.n.e(c1689d, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator");
            return c1689d;
        }

        private a() {
        }
    }

    public /* synthetic */ C1689d(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final int i(int i10, I0.h hVar) {
        p338y0.N0 n10 = this.f22389c;
        p338y0.N0 n11 = null;
        if (n10 == null) {
            p026bb.n.t("layoutResult");
            n10 = null;
        }
        int iT = n10.t(i10);
        p338y0.N0 n12 = this.f22389c;
        if (n12 == null) {
            p026bb.n.t("layoutResult");
            n12 = null;
        }
        if (hVar != n12.w(iT)) {
            p338y0.N0 n13 = this.f22389c;
            if (n13 == null) {
                p026bb.n.t("layoutResult");
            } else {
                n11 = n13;
            }
            return n11.t(i10);
        }
        p338y0.N0 n14 = this.f22389c;
        if (n14 == null) {
            p026bb.n.t("layoutResult");
            n14 = null;
        }
        return p338y0.N0.o(n14, i10, false, 2, null) - 1;
    }

    @Override // androidx.compose.ui.platform.InterfaceC1695g
    public int[] a(int i10) {
        int iP;
        if (d().length() <= 0 || i10 >= d().length()) {
            return null;
        }
        if (i10 < 0) {
            p338y0.N0 n10 = this.f22389c;
            if (n10 == null) {
                p026bb.n.t("layoutResult");
                n10 = null;
            }
            iP = n10.p(0);
        } else {
            p338y0.N0 n11 = this.f22389c;
            if (n11 == null) {
                p026bb.n.t("layoutResult");
                n11 = null;
            }
            int iP2 = n11.p(i10);
            iP = i(iP2, f22387g) == i10 ? iP2 : iP2 + 1;
        }
        p338y0.N0 n12 = this.f22389c;
        if (n12 == null) {
            p026bb.n.t("layoutResult");
            n12 = null;
        }
        if (iP >= n12.m()) {
            return null;
        }
        return c(i(iP, f22387g), i(iP, f22388h) + 1);
    }

    @Override // androidx.compose.ui.platform.InterfaceC1695g
    public int[] b(int i10) {
        int iP;
        if (d().length() <= 0 || i10 <= 0) {
            return null;
        }
        if (i10 > d().length()) {
            p338y0.N0 n10 = this.f22389c;
            if (n10 == null) {
                p026bb.n.t("layoutResult");
                n10 = null;
            }
            iP = n10.p(d().length());
        } else {
            p338y0.N0 n11 = this.f22389c;
            if (n11 == null) {
                p026bb.n.t("layoutResult");
                n11 = null;
            }
            int iP2 = n11.p(i10);
            iP = i(iP2, f22388h) + 1 == i10 ? iP2 : iP2 - 1;
        }
        if (iP < 0) {
            return null;
        }
        return c(i(iP, f22387g), i(iP, f22388h) + 1);
    }

    public final void j(String str, p338y0.N0 n10) {
        f(str);
        this.f22389c = n10;
    }

    private C1689d() {
    }
}
