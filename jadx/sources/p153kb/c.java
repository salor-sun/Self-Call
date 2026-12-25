package p153kb;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import p026bb.n;
import p125ib.g;
import p125ib.k;
import p125ib.t;
import p167lb.A;
import p167lb.K0;
import p167lb.U0;
import p167lb.j1;
import p181mb.h;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {
    public static final Constructor a(g gVar) {
        h hVarB0;
        n.g(gVar, "<this>");
        A aB = j1.b(gVar);
        Member memberB = (aB == null || (hVarB0 = aB.b0()) == null) ? null : hVarB0.b();
        if (memberB instanceof Constructor) {
            return (Constructor) memberB;
        }
        return null;
    }

    public static final Field b(k kVar) {
        n.g(kVar, "<this>");
        K0 k0D = j1.d(kVar);
        if (k0D != null) {
            return k0D.s0();
        }
        return null;
    }

    public static final Method c(k kVar) {
        n.g(kVar, "<this>");
        return d(kVar.r0());
    }

    public static final Method d(g gVar) {
        h hVarB0;
        n.g(gVar, "<this>");
        A aB = j1.b(gVar);
        Member memberB = (aB == null || (hVarB0 = aB.b0()) == null) ? null : hVarB0.b();
        if (memberB instanceof Method) {
            return (Method) memberB;
        }
        return null;
    }

    public static final Method e(p125ib.h hVar) {
        n.g(hVar, "<this>");
        return d(hVar.j());
    }

    public static final Type f(p125ib.n nVar) {
        n.g(nVar, "<this>");
        Type typeK = ((U0) nVar).k();
        return typeK == null ? t.f(nVar) : typeK;
    }
}
