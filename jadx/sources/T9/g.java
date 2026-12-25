package T9;

import expo.modules.kotlin.exception.CodedException;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends CodedException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(String str, String str2) {
        super("Expected to run on " + str2 + " thread, but was run on " + str, null, 2, null);
        p026bb.n.g(str, "currentThreadName");
        p026bb.n.g(str2, "expectedThreadName");
    }
}
