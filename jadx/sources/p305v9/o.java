package p305v9;

import expo.modules.kotlin.exception.CodedException;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends CodedException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Exception exc) {
        super("Failed to load the image: " + exc.getMessage(), null, 2, null);
        n.g(exc, "exception");
    }
}
