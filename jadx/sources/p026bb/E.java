package p026bb;

import Na.AbstractC1193n;
import java.util.Arrays;
import java.util.Collections;
import p125ib.d;
import p125ib.f;
import p125ib.g;
import p125ib.i;
import p125ib.l;
import p125ib.m;
import p125ib.n;
import p125ib.p;
import p167lb.b1;

/* JADX INFO: loaded from: classes2.dex */
public abstract class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final F f27318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final d[] f27319b;

    static {
        F f10 = null;
        try {
            f10 = (F) b1.class.newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (f10 == null) {
            f10 = new F();
        }
        f27318a = f10;
        f27319b = new d[0];
    }

    public static g a(AbstractC1953k abstractC1953k) {
        return f27318a.a(abstractC1953k);
    }

    public static d b(Class cls) {
        return f27318a.b(cls);
    }

    public static f c(Class cls) {
        return f27318a.c(cls, "");
    }

    public static i d(q qVar) {
        return f27318a.d(qVar);
    }

    public static n e(Class cls) {
        return f27318a.i(b(cls), Collections.EMPTY_LIST, true);
    }

    public static n f(Class cls, p pVar) {
        return f27318a.i(b(cls), Collections.singletonList(pVar), true);
    }

    public static n g(Class cls, p pVar, p pVar2) {
        return f27318a.i(b(cls), Arrays.asList(pVar, pVar2), true);
    }

    public static n h(Class cls, p... pVarArr) {
        return f27318a.i(b(cls), AbstractC1193n.I0(pVarArr), true);
    }

    public static l i(u uVar) {
        return f27318a.e(uVar);
    }

    public static m j(w wVar) {
        return f27318a.f(wVar);
    }

    public static String k(InterfaceC1952j interfaceC1952j) {
        return f27318a.g(interfaceC1952j);
    }

    public static String l(p pVar) {
        return f27318a.h(pVar);
    }

    public static n m(Class cls) {
        return f27318a.i(b(cls), Collections.EMPTY_LIST, false);
    }

    public static n n(Class cls, p pVar) {
        return f27318a.i(b(cls), Collections.singletonList(pVar), false);
    }

    public static n o(Class cls, p pVar, p pVar2) {
        return f27318a.i(b(cls), Arrays.asList(pVar, pVar2), false);
    }
}
