package T9;

import expo.modules.kotlin.exception.CodedException;

/* JADX INFO: loaded from: classes2.dex */
public final class y extends b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(p125ib.n nVar, CodedException codedException) {
        super("Cannot create a record of the type: '" + nVar + "'.", codedException);
        p026bb.n.g(nVar, "recordType");
        p026bb.n.g(codedException, "cause");
    }
}
