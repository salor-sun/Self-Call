package p364zc;

import Qa.i;
import Qa.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p336xc.H;
import p336xc.N;
import p336xc.P;

/* JADX INFO: loaded from: classes2.dex */
public abstract class s {
    public static final v a(N n10, i iVar, int i10, a aVar, P p10, Function1 function1, Function2 function2) {
        t tVar = new t(H.k(n10, iVar), j.b(i10, aVar, null, 4, null));
        if (function1 != null) {
            tVar.S(function1);
        }
        tVar.a1(p10, tVar, function2);
        return tVar;
    }

    public static /* synthetic */ v b(N n10, i iVar, int i10, a aVar, P p10, Function1 function1, Function2 function2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            iVar = j.f13810q;
        }
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            aVar = a.SUSPEND;
        }
        if ((i11 & 8) != 0) {
            p10 = P.DEFAULT;
        }
        if ((i11 & 16) != 0) {
            function1 = null;
        }
        Function1 function3 = function1;
        return a(n10, iVar, i10, aVar, p10, function3, function2);
    }
}
