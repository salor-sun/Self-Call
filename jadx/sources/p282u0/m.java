package p282u0;

import I.c;
import K0.p;
import K0.q;
import Ma.g;
import android.support.v4.media.session.b;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p156l0.a;
import p170m0.i;
import p170m0.j;
import p198o0.AbstractC2691d0;
import p296v0.k;
import p296v0.s;
import p296v0.w;
import p296v0.x;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {
    private static final boolean a(s sVar) {
        c(sVar);
        b.a(p296v0.m.a(sVar.y(), x.f44485a.L()));
        return false;
    }

    private static final List b(s sVar) {
        return sVar.n(false, false, false);
    }

    public static final Function2 c(s sVar) {
        return (Function2) p296v0.m.a(sVar.y(), k.f44418a.u());
    }

    private static final void d(s sVar, int i10, Function1 function1) {
        c cVar = new c(new s[16], 0);
        List listB = b(sVar);
        while (true) {
            cVar.h(cVar.o(), listB);
            while (cVar.o() != 0) {
                s sVar2 = (s) cVar.t(cVar.o() - 1);
                if (!w.c(sVar2) && !sVar2.y().n(x.f44485a.f())) {
                    AbstractC2691d0 abstractC2691d0F = sVar2.f();
                    if (abstractC2691d0F == null) {
                        a.c("Expected semantics node to have a coordinator.");
                        throw new g();
                    }
                    i iVarV = abstractC2691d0F.v();
                    p pVarA = q.a(j.c(iVarV));
                    if (pVarA.k()) {
                        continue;
                    } else if (a(sVar2)) {
                        int i11 = i10 + 1;
                        function1.c(new l(sVar2, i11, pVarA, iVarV));
                        d(sVar2, i11, function1);
                    } else {
                        listB = b(sVar2);
                    }
                }
            }
            return;
        }
    }

    static /* synthetic */ void e(s sVar, int i10, Function1 function1, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        d(sVar, i10, function1);
    }
}
