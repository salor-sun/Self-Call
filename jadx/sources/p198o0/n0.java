package p198o0;

import B0.AbstractC0689h;
import B0.InterfaceC0688g;
import C0.I;
import K0.d;
import K0.t;
import Qa.i;
import U.G;
import U.H;
import U.InterfaceC1482k;
import W.c;
import Y.j;
import androidx.compose.ui.layout.m;
import androidx.compose.ui.platform.InterfaceC1699i;
import androidx.compose.ui.platform.InterfaceC1708m0;
import androidx.compose.ui.platform.InterfaceC1710n0;
import androidx.compose.ui.platform.W0;
import androidx.compose.ui.platform.Y0;
import androidx.compose.ui.platform.d1;
import androidx.compose.ui.platform.h1;
import kotlin.jvm.functions.Function2;
import p001a0.f0;
import p044d0.C2331c;
import p114i0.M;
import p114i0.z;
import p296v0.v;

/* JADX INFO: loaded from: classes.dex */
public interface n0 extends M {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f40316l = a.f40317a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f40317a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static boolean f40318b;

        private a() {
        }

        public final boolean a() {
            return f40318b;
        }
    }

    public interface b {
        void j();
    }

    static /* synthetic */ void d(n0 n0Var, I i10, boolean z10, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onRequestRelayout");
        }
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        n0Var.h(i10, z10, z11);
    }

    static /* synthetic */ void p(n0 n0Var, I i10, boolean z10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: forceMeasureTheSubtree");
        }
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        n0Var.k(i10, z10);
    }

    static /* synthetic */ void r(n0 n0Var, I i10, boolean z10, boolean z11, boolean z12, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onRequestMeasure");
        }
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        if ((i11 & 8) != 0) {
            z12 = true;
        }
        n0Var.i(i10, z10, z11, z12);
    }

    static /* synthetic */ m0 v(n0 n0Var, Function2 function2, p012ab.a aVar, C2331c c2331c, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createLayer");
        }
        if ((i10 & 4) != 0) {
            c2331c = null;
        }
        return n0Var.F(function2, aVar, c2331c);
    }

    static /* synthetic */ void y(n0 n0Var, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: measureAndLayout");
        }
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        n0Var.c(z10);
    }

    void C();

    void D();

    m0 F(Function2 function2, p012ab.a aVar, C2331c c2331c);

    void G(p012ab.a aVar);

    void c(boolean z10);

    void f(I i10, int i11);

    long g(long j10);

    InterfaceC1699i getAccessibilityManager();

    InterfaceC1482k getAutofill();

    G getAutofillManager();

    H getAutofillTree();

    InterfaceC1708m0 getClipboard();

    InterfaceC1710n0 getClipboardManager();

    i getCoroutineContext();

    d getDensity();

    c getDragAndDropManager();

    j getFocusOwner();

    AbstractC0689h.b getFontFamilyResolver();

    InterfaceC0688g getFontLoader();

    f0 getGraphicsContext();

    p058e0.a getHapticFeedBack();

    p072f0.b getInputModeManager();

    t getLayoutDirection();

    l0 getOutOfFrameExecutor();

    m.a getPlacementScope();

    z getPointerIconService();

    p310w0.b getRectManager();

    I getRoot();

    v getSemanticsOwner();

    K getSharedDrawScope();

    boolean getShowLayoutBounds();

    p0 getSnapshotObserver();

    W0 getSoftwareKeyboardController();

    I getTextInputService();

    Y0 getTextToolbar();

    d1 getViewConfiguration();

    h1 getWindowInfo();

    void h(I i10, boolean z10, boolean z11);

    void i(I i10, boolean z10, boolean z11, boolean z12);

    void k(I i10, boolean z10);

    void m(I i10);

    void n(I i10);

    void o(I i10);

    void q(I i10);

    void setShowLayoutBounds(boolean z10);

    void t(I i10, int i11);

    void u(I i10);

    void w(float f10);

    void x(I i10);
}
