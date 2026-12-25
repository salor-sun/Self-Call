package p336xc;

import Ma.D;
import Qa.e;
import Qa.f;
import Qa.i;
import Ra.b;
import Sa.h;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Y {
    public static final Object a(long j10, e eVar) {
        if (j10 <= 0) {
            return D.f10906a;
        }
        C3157o c3157o = new C3157o(b.c(eVar), 1);
        c3157o.D();
        if (j10 < Long.MAX_VALUE) {
            b(c3157o.a()).r0(j10, c3157o);
        }
        Object objW = c3157o.w();
        if (objW == b.e()) {
            h.c(eVar);
        }
        return objW == b.e() ? objW : D.f10906a;
    }

    public static final X b(i iVar) {
        i.b bVarM = iVar.m(f.f13808c);
        X x10 = bVarM instanceof X ? (X) bVarM : null;
        return x10 == null ? U.a() : x10;
    }
}
