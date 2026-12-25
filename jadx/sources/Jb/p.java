package Jb;

import p070ec.InterfaceC2381x;
import p126ic.AbstractC2530d0;
import p126ic.S;
import p126ic.V;

/* JADX INFO: loaded from: classes2.dex */
public final class p implements InterfaceC2381x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f8005a = new p();

    private p() {
    }

    @Override // p070ec.InterfaceC2381x
    public S a(Lb.r rVar, String str, AbstractC2530d0 abstractC2530d0, AbstractC2530d0 abstractC2530d1) {
        p026bb.n.g(rVar, "proto");
        p026bb.n.g(str, "flexibleId");
        p026bb.n.g(abstractC2530d0, "lowerBound");
        p026bb.n.g(abstractC2530d1, "upperBound");
        if (p026bb.n.c(str, "kotlin.jvm.PlatformType")) {
            return rVar.x(Ob.a.f12409g) ? new Fb.k(abstractC2530d0, abstractC2530d1) : V.e(abstractC2530d0, abstractC2530d1);
        }
        return p154kc.l.d(p154kc.k.f38665Y, str, abstractC2530d0.toString(), abstractC2530d1.toString());
    }
}
