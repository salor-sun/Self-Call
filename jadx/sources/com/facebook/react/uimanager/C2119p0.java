package com.facebook.react.uimanager;

import android.os.SystemClock;
import android.view.View;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.react.uimanager.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C2119p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Object f30206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final EventDispatcher f30207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final ReactApplicationContext f30208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final C2107j0 f30209d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final K0 f30210e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final v0 f30211f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final G f30212g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int[] f30213h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f30214i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private volatile boolean f30215j;

    /* JADX INFO: renamed from: com.facebook.react.uimanager.p0$a */
    class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ X f30216q;

        a(X x10) {
            this.f30216q = x10;
        }

        @Override // java.lang.Runnable
        public void run() {
            C2119p0.this.f30209d.b(this.f30216q);
        }
    }

    static {
        G5.b.a("UIImplementation", G5.a.ERROR);
    }

    C2119p0(ReactApplicationContext reactApplicationContext, K0 k10, EventDispatcher eventDispatcher, int i10) {
        this(reactApplicationContext, k10, new v0(reactApplicationContext, new F(k10), i10), eventDispatcher);
    }

    private void A(X x10) {
        if (x10.i()) {
            for (int i10 = 0; i10 < x10.c(); i10++) {
                A(x10.b(i10));
            }
            x10.a0(this.f30212g);
        }
    }

    private void L(X x10) {
        G.j(x10);
        this.f30209d.g(x10.N());
        for (int iC = x10.c() - 1; iC >= 0; iC--) {
            L(x10.b(iC));
        }
        x10.k();
    }

    private void c(X x10) {
        NativeModule nativeModule = (ViewManager) A5.a.c(this.f30210e.g(x10.w()));
        if (!(nativeModule instanceof InterfaceC2124t)) {
            throw new C2125u("Trying to use view " + x10.w() + " as a parent, but its Manager doesn't extends ViewGroupManager");
        }
        InterfaceC2124t interfaceC2124t = (InterfaceC2124t) nativeModule;
        if (interfaceC2124t == null || !interfaceC2124t.needsCustomLayoutForChildren()) {
            return;
        }
        throw new C2125u("Trying to measure a view using measureLayout/measureLayoutRelativeToParent relative to an ancestor that requires custom layout for it's children (" + x10.w() + "). Use measure instead.");
    }

    private boolean e(int i10, String str) {
        if (this.f30209d.c(i10) != null) {
            return true;
        }
        String str2 = "Unable to execute operation " + str + " on view with tag: " + i10 + ", since the view does not exist";
        if (I5.a.f7553b) {
            throw new C2125u(str2);
        }
        p146k4.a.I("ReactNative", str2);
        return false;
    }

    private void n() {
        if (this.f30211f.U()) {
            m(-1);
        }
    }

    private void y(int i10, int i11, int[] iArr) {
        X xC = this.f30209d.c(i10);
        X xC2 = this.f30209d.c(i11);
        if (xC == null || xC2 == null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Tag ");
            if (xC != null) {
                i10 = i11;
            }
            sb2.append(i10);
            sb2.append(" does not exist");
            throw new C2125u(sb2.toString());
        }
        if (xC != xC2) {
            for (X parent = xC.getParent(); parent != xC2; parent = parent.getParent()) {
                if (parent == null) {
                    throw new C2125u("Tag " + i11 + " is not an ancestor of tag " + i10);
                }
            }
        }
        z(xC, xC2, iArr);
    }

    private void z(X x10, X x11, int[] iArr) {
        int iRound;
        int iRound2;
        if (x10 == x11 || x10.Q()) {
            iRound = 0;
            iRound2 = 0;
        } else {
            iRound = Math.round(x10.C());
            iRound2 = Math.round(x10.z());
            for (X parent = x10.getParent(); parent != x11; parent = parent.getParent()) {
                A5.a.c(parent);
                c(parent);
                iRound += Math.round(parent.C());
                iRound2 += Math.round(parent.z());
            }
            c(x11);
        }
        iArr[0] = iRound;
        iArr[1] = iRound2;
        iArr[2] = x10.S();
        iArr[3] = x10.H();
    }

    public void B() {
        this.f30215j = false;
        this.f30210e.j();
    }

    public void C() {
    }

    public void D() {
        this.f30211f.V();
    }

    public void E() {
        this.f30211f.Y();
    }

    public void F(InterfaceC2117o0 interfaceC2117o0) {
        this.f30211f.W(interfaceC2117o0);
    }

    public void G() {
        this.f30211f.X();
    }

    public void H(View view, int i10, C2113m0 c2113m0) {
        synchronized (this.f30206a) {
            X xH = h();
            xH.y(i10);
            xH.r(c2113m0);
            c2113m0.runOnNativeModulesQueueThread(new a(xH));
            this.f30211f.y(i10, view);
        }
    }

    public void I(int i10) {
        synchronized (this.f30206a) {
            this.f30209d.h(i10);
        }
    }

    public void J(int i10) {
        I(i10);
        this.f30211f.J(i10);
    }

    protected final void K(X x10) {
        L(x10);
        x10.a();
    }

    public int M(int i10) {
        if (this.f30209d.f(i10)) {
            return i10;
        }
        X xN = N(i10);
        if (xN != null) {
            return xN.V();
        }
        p146k4.a.I("ReactNative", "Warning : attempted to resolve a non-existent react shadow node. reactTag=" + i10);
        return 0;
    }

    public final X N(int i10) {
        return this.f30209d.c(i10);
    }

    protected final ViewManager O(String str) {
        return this.f30210e.i(str);
    }

    public void P(int i10, int i11) {
        this.f30211f.K(i10, i11);
    }

    public void Q(int i10, ReadableArray readableArray) {
        if (this.f30215j) {
            synchronized (this.f30206a) {
                try {
                    X xC = this.f30209d.c(i10);
                    for (int i11 = 0; i11 < readableArray.size(); i11++) {
                        X xC2 = this.f30209d.c(readableArray.getInt(i11));
                        if (xC2 == null) {
                            throw new C2125u("Trying to add unknown view tag: " + readableArray.getInt(i11));
                        }
                        xC.v(xC2, i11);
                    }
                    this.f30212g.k(xC, readableArray);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void R(int i10, boolean z10) {
        X xC = this.f30209d.c(i10);
        if (xC == null) {
            return;
        }
        while (xC.U() == E.NONE) {
            xC = xC.getParent();
        }
        this.f30211f.L(xC.N(), i10, z10);
    }

    public void S(boolean z10) {
        this.f30211f.M(z10);
    }

    public void T(p190n6.a aVar) {
        this.f30211f.Z(aVar);
    }

    public void U(int i10, Object obj) {
        X xC = this.f30209d.c(i10);
        if (xC != null) {
            xC.u(obj);
            n();
        } else {
            p146k4.a.I("ReactNative", "Attempt to set local data for view with unknown tag: " + i10);
        }
    }

    public void V(int i10, Z z10) {
        UiThreadUtil.assertOnUiThread();
        this.f30211f.S().updateProperties(i10, z10);
    }

    public void W(int i10, int i11, int i12, int i13, int i14) {
        X xC = this.f30209d.c(i10);
        if (xC == null) {
            p146k4.a.I("ReactNative", "Tried to update size of non-existent tag: " + i10);
            return;
        }
        xC.l(4, i12);
        xC.l(1, i11);
        xC.l(5, i14);
        xC.l(3, i13);
        n();
    }

    public void X(int i10, int i11, int i12) {
        X xC = this.f30209d.c(i10);
        if (xC != null) {
            xC.R(i11);
            xC.e(i12);
            n();
        } else {
            p146k4.a.I("ReactNative", "Tried to update size of non-existent tag: " + i10);
        }
    }

    public void Y(int i10, int i11, int i12) {
        X xC = this.f30209d.c(i10);
        if (xC != null) {
            Z(xC, i11, i12);
            return;
        }
        p146k4.a.I("ReactNative", "Tried to update non-existent root tag: " + i10);
    }

    public void Z(X x10, int i10, int i11) {
        x10.f(i10, i11);
    }

    public void a(InterfaceC2117o0 interfaceC2117o0) {
        this.f30211f.N(interfaceC2117o0);
    }

    public void a0(int i10, String str, ReadableMap readableMap) {
        if (this.f30215j) {
            if (this.f30210e.g(str) == null) {
                throw new C2125u("Got unknown view type: " + str);
            }
            X xC = this.f30209d.c(i10);
            if (xC == null) {
                throw new C2125u("Trying to update non-existent view with tag " + i10);
            }
            if (readableMap != null) {
                Z z10 = new Z(readableMap);
                xC.G(z10);
                t(xC, str, z10);
            }
        }
    }

    protected void b(X x10, float f10, float f11, List list) {
        if (x10.i()) {
            if (x10.W(f10, f11) && x10.X() && !this.f30209d.f(x10.N())) {
                list.add(x10);
            }
            Iterable iterableM = x10.M();
            if (iterableM != null) {
                Iterator it = iterableM.iterator();
                while (it.hasNext()) {
                    b((X) it.next(), x10.C() + f10, x10.z() + f11, list);
                }
            }
            x10.j(f10, f11, this.f30211f, this.f30212g);
            x10.d();
            this.f30212g.p(x10);
        }
    }

    protected void b0() {
        E6.a.c(0L, "UIImplementation.updateViewHierarchy");
        for (int i10 = 0; i10 < this.f30209d.d(); i10++) {
            try {
                X xC = this.f30209d.c(this.f30209d.e(i10));
                if (xC.getWidthMeasureSpec() != null && xC.getHeightMeasureSpec() != null) {
                    E6.b.a(0L, "UIImplementation.notifyOnBeforeLayoutRecursive").a("rootTag", xC.N()).c();
                    try {
                        A(xC);
                        E6.a.i(0L);
                        d(xC);
                        E6.b.a(0L, "UIImplementation.applyUpdatesRecursive").a("rootTag", xC.N()).c();
                        try {
                            ArrayList<X> arrayList = new ArrayList();
                            b(xC, 0.0f, 0.0f, arrayList);
                            for (X x10 : arrayList) {
                                this.f30207b.d(I.A(-1, x10.N(), x10.A(), x10.t(), x10.S(), x10.H()));
                            }
                            E6.a.i(0L);
                        } catch (Throwable th) {
                            E6.a.i(0L);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        E6.a.i(0L);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                E6.a.i(0L);
                throw th3;
            }
        }
        E6.a.i(0L);
    }

    public void c0(int i10, int i11, Callback callback) {
        X xC = this.f30209d.c(i10);
        X xC2 = this.f30209d.c(i11);
        if (xC == null || xC2 == null) {
            callback.invoke(Boolean.FALSE);
        } else {
            callback.invoke(Boolean.valueOf(xC.E(xC2)));
        }
    }

    protected void d(X x10) {
        E6.b.a(0L, "cssRoot.calculateLayout").a("rootTag", x10.N()).c();
        long jUptimeMillis = SystemClock.uptimeMillis();
        try {
            int iIntValue = x10.getWidthMeasureSpec().intValue();
            int iIntValue2 = x10.getHeightMeasureSpec().intValue();
            float size = Float.NaN;
            float size2 = View.MeasureSpec.getMode(iIntValue) == 0 ? Float.NaN : View.MeasureSpec.getSize(iIntValue);
            if (View.MeasureSpec.getMode(iIntValue2) != 0) {
                size = View.MeasureSpec.getSize(iIntValue2);
            }
            x10.Z(size2, size);
        } finally {
            E6.a.i(0L);
            this.f30214i = SystemClock.uptimeMillis() - jUptimeMillis;
        }
    }

    public void f() {
        this.f30211f.A();
    }

    public void g(ReadableMap readableMap, Callback callback) {
        this.f30211f.B(readableMap, callback);
    }

    protected X h() {
        Y y10 = new Y();
        if (com.facebook.react.modules.i18nmanager.a.f().i(this.f30208c)) {
            y10.g(com.facebook.yoga.h.RTL);
        }
        y10.K("Root");
        return y10;
    }

    protected X i(String str) {
        return this.f30210e.g(str).createShadowNodeInstance(this.f30208c);
    }

    public void j(int i10, String str, int i11, ReadableMap readableMap) {
        Z z10;
        if (this.f30215j) {
            synchronized (this.f30206a) {
                try {
                    X xI = i(str);
                    X xC = this.f30209d.c(i11);
                    A5.a.d(xC, "Root node with tag " + i11 + " doesn't exist");
                    xI.y(i10);
                    xI.K(str);
                    xI.q(xC.N());
                    xI.r(xC.T());
                    this.f30209d.a(xI);
                    if (readableMap != null) {
                        z10 = new Z(readableMap);
                        xI.G(z10);
                    } else {
                        z10 = null;
                    }
                    s(xI, i11, z10);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void k(int i10, int i11, ReadableArray readableArray) {
        if (e(i10, "dispatchViewManagerCommand: " + i11)) {
            this.f30211f.D(i10, i11, readableArray);
        }
    }

    public void l(int i10, String str, ReadableArray readableArray) {
        if (e(i10, "dispatchViewManagerCommand: " + str)) {
            this.f30211f.E(i10, str, readableArray);
        }
    }

    public void m(int i10) {
        E6.b.a(0L, "UIImplementation.dispatchViewUpdates").a("batchId", i10).c();
        long jUptimeMillis = SystemClock.uptimeMillis();
        try {
            b0();
            this.f30212g.o();
            this.f30211f.z(i10, jUptimeMillis, this.f30214i);
        } finally {
            E6.a.i(0L);
        }
    }

    public void o(int i10, float f10, float f11, Callback callback) {
        this.f30211f.F(i10, f10, f11, callback);
    }

    public Map p() {
        return this.f30211f.T();
    }

    public int q() {
        return this.f30211f.S().getRootViewNum();
    }

    v0 r() {
        return this.f30211f;
    }

    protected void s(X x10, int i10, Z z10) {
        if (x10.Q()) {
            return;
        }
        this.f30212g.g(x10, x10.T(), z10);
    }

    protected void t(X x10, String str, Z z10) {
        if (x10.Q()) {
            return;
        }
        this.f30212g.m(x10, str, z10);
    }

    public void u(int i10, ReadableArray readableArray, ReadableArray readableArray2, ReadableArray readableArray3, ReadableArray readableArray4, ReadableArray readableArray5) {
        ReadableArray readableArray6 = readableArray;
        if (this.f30215j) {
            synchronized (this.f30206a) {
                try {
                    X xC = this.f30209d.c(i10);
                    int size = readableArray6 == null ? 0 : readableArray6.size();
                    int size2 = readableArray3 == null ? 0 : readableArray3.size();
                    int size3 = readableArray5 == null ? 0 : readableArray5.size();
                    if (size != 0 && (readableArray2 == null || size != readableArray2.size())) {
                        throw new C2125u("Size of moveFrom != size of moveTo!");
                    }
                    if (size2 != 0 && (readableArray4 == null || size2 != readableArray4.size())) {
                        throw new C2125u("Size of addChildTags != size of addAtIndices!");
                    }
                    int i11 = size + size2;
                    y0[] y0VarArr = new y0[i11];
                    int i12 = size + size3;
                    int[] iArr = new int[i12];
                    int[] iArr2 = new int[i12];
                    int[] iArr3 = new int[size3];
                    if (size > 0) {
                        A5.a.c(readableArray6);
                        A5.a.c(readableArray2);
                        int i13 = 0;
                        while (i13 < size) {
                            int i14 = size;
                            int i15 = readableArray6.getInt(i13);
                            int iN = xC.b(i15).N();
                            y0VarArr[i13] = new y0(iN, readableArray2.getInt(i13));
                            iArr[i13] = i15;
                            iArr2[i13] = iN;
                            i13++;
                            readableArray6 = readableArray;
                            size = i14;
                            i12 = i12;
                        }
                    }
                    int i16 = size;
                    int i17 = i12;
                    if (size2 > 0) {
                        A5.a.c(readableArray3);
                        A5.a.c(readableArray4);
                        for (int i18 = 0; i18 < size2; i18++) {
                            y0VarArr[i16 + i18] = new y0(readableArray3.getInt(i18), readableArray4.getInt(i18));
                        }
                    }
                    if (size3 > 0) {
                        A5.a.c(readableArray5);
                        for (int i19 = 0; i19 < size3; i19++) {
                            int i20 = readableArray5.getInt(i19);
                            int iN2 = xC.b(i20).N();
                            int i21 = i16 + i19;
                            iArr[i21] = i20;
                            iArr2[i21] = iN2;
                            iArr3[i19] = iN2;
                        }
                    }
                    Arrays.sort(y0VarArr, y0.f30349d);
                    Arrays.sort(iArr);
                    int i22 = -1;
                    for (int i23 = i17 - 1; i23 >= 0; i23--) {
                        int i24 = iArr[i23];
                        if (i24 == i22) {
                            throw new C2125u("Repeated indices in Removal list for view tag: " + i10);
                        }
                        xC.I(i24);
                        i22 = iArr[i23];
                    }
                    for (int i25 = 0; i25 < i11; i25++) {
                        y0 y0Var = y0VarArr[i25];
                        X xC2 = this.f30209d.c(y0Var.f30350a);
                        if (xC2 == null) {
                            throw new C2125u("Trying to add unknown view tag: " + y0Var.f30350a);
                        }
                        xC.v(xC2, y0Var.f30351b);
                    }
                    this.f30212g.i(xC, iArr, iArr2, y0VarArr, iArr3);
                    for (int i26 = 0; i26 < size3; i26++) {
                        K(this.f30209d.c(iArr3[i26]));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void v(int i10, Callback callback) {
        if (this.f30215j) {
            this.f30211f.H(i10, callback);
        }
    }

    public void w(int i10, Callback callback) {
        if (this.f30215j) {
            this.f30211f.I(i10, callback);
        }
    }

    public void x(int i10, int i11, Callback callback, Callback callback2) {
        if (this.f30215j) {
            try {
                y(i10, i11, this.f30213h);
                callback2.invoke(Float.valueOf(J.g(this.f30213h[0])), Float.valueOf(J.g(this.f30213h[1])), Float.valueOf(J.g(this.f30213h[2])), Float.valueOf(J.g(this.f30213h[3])));
            } catch (C2125u e10) {
                callback.invoke(e10.getMessage());
            }
        }
    }

    protected C2119p0(ReactApplicationContext reactApplicationContext, K0 k10, v0 v0Var, EventDispatcher eventDispatcher) {
        this.f30206a = new Object();
        C2107j0 c2107j0 = new C2107j0();
        this.f30209d = c2107j0;
        this.f30213h = new int[4];
        this.f30214i = 0L;
        this.f30215j = true;
        this.f30208c = reactApplicationContext;
        this.f30210e = k10;
        this.f30211f = v0Var;
        this.f30212g = new G(v0Var, c2107j0);
        this.f30207b = eventDispatcher;
    }
}
