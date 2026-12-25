package T9;

import expo.modules.kotlin.exception.CodedException;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends CodedException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(p125ib.d dVar, int i10) {
        super("Unable to find the " + dVar + " view with tag " + i10, null, 2, null);
        p026bb.n.g(dVar, "viewType");
    }
}
