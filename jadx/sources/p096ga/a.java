package p096ga;

import expo.modules.kotlin.exception.CodedException;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends CodedException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String str) {
        super("Namespace: `" + str + "` is not a valid namespace. Namespace should be a valid UUID string", null, 2, null);
        n.g(str, "namespace");
    }
}
