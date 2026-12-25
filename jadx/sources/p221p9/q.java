package p221p9;

import expo.modules.kotlin.exception.CodedException;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class q extends CodedException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(String str) {
        super("No readable files with the uri '" + str + "'. Please use other uri", null, 2, null);
        n.g(str, "uri");
    }
}
