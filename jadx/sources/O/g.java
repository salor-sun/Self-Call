package O;

import G.AbstractC0867w;
import G.C0804a1;
import G.InterfaceC0838m;
import G.Y0;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f11791a = new Object();

    public static final int a(int i10, int i11) {
        return i10 << (((i11 % 10) * 3) + 1);
    }

    public static final b b(InterfaceC0838m interfaceC0838m, int i10, boolean z10, Object obj) {
        f fVar;
        interfaceC0838m.I(Integer.rotateLeft(i10, 1), f11791a);
        Object objC = interfaceC0838m.C();
        if (objC == InterfaceC0838m.f5942a.a()) {
            fVar = new f(i10, z10, obj);
            interfaceC0838m.u(fVar);
        } else {
            p026bb.n.e(objC, "null cannot be cast to non-null type androidx.compose.runtime.internal.ComposableLambdaImpl");
            fVar = (f) objC;
            fVar.t(obj);
        }
        interfaceC0838m.U();
        return fVar;
    }

    public static final b c(int i10, boolean z10, Object obj) {
        return new f(i10, z10, obj);
    }

    public static final int d(int i10) {
        return a(2, i10);
    }

    public static final b e(int i10, boolean z10, Object obj, InterfaceC0838m interfaceC0838m, int i11) {
        if (AbstractC0867w.L()) {
            AbstractC0867w.U(-1573003438, i11, -1, "androidx.compose.runtime.internal.rememberComposableLambda (ComposableLambda.kt:1371)");
        }
        Object objC = interfaceC0838m.C();
        if (objC == InterfaceC0838m.f5942a.a()) {
            objC = new f(i10, z10, obj);
            interfaceC0838m.u(objC);
        }
        f fVar = (f) objC;
        fVar.t(obj);
        if (AbstractC0867w.L()) {
            AbstractC0867w.T();
        }
        return fVar;
    }

    public static final boolean f(Y0 y10, Y0 y11) {
        if (y10 == null) {
            return true;
        }
        if (!(y10 instanceof C0804a1) || !(y11 instanceof C0804a1)) {
            return false;
        }
        C0804a1 c0804a1 = (C0804a1) y10;
        return !c0804a1.u() || p026bb.n.c(y10, y11) || p026bb.n.c(c0804a1.h(), ((C0804a1) y11).h());
    }

    public static final int g(int i10) {
        return a(1, i10);
    }
}
