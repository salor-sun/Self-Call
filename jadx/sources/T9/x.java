package T9;

import expo.modules.kotlin.exception.CodedException;

/* JADX INFO: loaded from: classes2.dex */
public final class x extends b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(String str, p125ib.d dVar, CodedException codedException) {
        super("Cannot set prop '" + str + "' on view '" + dVar + "'", codedException);
        p026bb.n.g(str, "propName");
        p026bb.n.g(dVar, "viewType");
        p026bb.n.g(codedException, "cause");
    }
}
