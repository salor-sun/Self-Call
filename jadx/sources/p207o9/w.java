package p207o9;

import expo.modules.kotlin.exception.CodedException;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class w extends CodedException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(String str) {
        super("Unable to write to a file handle: '" + str + "'", null, 2, null);
        n.g(str, "reason");
    }
}
