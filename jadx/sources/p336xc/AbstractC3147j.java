package p336xc;

import Qa.f;
import Qa.i;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: xc.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class AbstractC3147j {
    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    public static final Object a(i iVar, Function2 function2) {
        AbstractC3144h0 abstractC3144h0A;
        i iVarK;
        Thread threadCurrentThread = Thread.currentThread();
        f fVar = (f) iVar.m(f.f13808c);
        if (fVar == null) {
            abstractC3144h0A = S0.f45317a.b();
            iVarK = H.k(C3160p0.f45382q, iVar.R0(abstractC3144h0A));
        } else {
            AbstractC3144h0 abstractC3144h0 = fVar instanceof AbstractC3144h0 ? (AbstractC3144h0) fVar : null;
            if (abstractC3144h0 == null) {
                abstractC3144h0A = S0.f45317a.a();
            } else {
                AbstractC3144h0 abstractC3144h1 = abstractC3144h0.k1() ? abstractC3144h0 : null;
                if (abstractC3144h1 == null) {
                    abstractC3144h0A = S0.f45317a.a();
                } else {
                    abstractC3144h0A = abstractC3144h1;
                }
            }
            iVarK = H.k(C3160p0.f45382q, iVar);
        }
        C3141g c3141g = new C3141g(iVarK, threadCurrentThread, abstractC3144h0A);
        c3141g.a1(P.DEFAULT, c3141g, function2);
        return c3141g.b1();
    }
}
