package p207o9;

import expo.modules.kotlin.exception.CodedException;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class u extends CodedException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(String str) {
        super("Unable to download a file: " + str, null, 2, null);
        n.g(str, "reason");
    }
}
