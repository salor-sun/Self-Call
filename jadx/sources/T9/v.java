package T9;

import expo.modules.kotlin.exception.CodedException;

/* JADX INFO: loaded from: classes2.dex */
public final class v extends b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(p125ib.d dVar, CodedException codedException) {
        super("Error occurred when invoking 'onViewDidUpdateProps' on '" + dVar.A() + "'", codedException);
        p026bb.n.g(dVar, "viewType");
        p026bb.n.g(codedException, "cause");
    }
}
