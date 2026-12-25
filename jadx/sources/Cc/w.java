package Cc;

import Ma.AbstractC1151c;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
public abstract class w {
    public static final void a(Function1 function1, Object obj, Qa.i iVar) {
        P pB = b(function1, obj, null);
        if (pB != null) {
            p336xc.L.a(iVar, pB);
        }
    }

    public static final P b(Function1 function1, Object obj, P p10) {
        try {
            function1.c(obj);
            return p10;
        } catch (Throwable th) {
            if (p10 != null && p10.getCause() != th) {
                AbstractC1151c.a(p10, th);
                return p10;
            }
            return new P("Exception in undelivered element handler for " + obj, th);
        }
    }

    public static /* synthetic */ P c(Function1 function1, Object obj, P p10, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            p10 = null;
        }
        return b(function1, obj, p10);
    }
}
