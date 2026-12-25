package p175m5;

import p026bb.n;
import p203o5.k;

/* JADX INFO: loaded from: classes.dex */
public final class a extends RuntimeException {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final k f39323q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String str, k kVar) {
        super(str);
        n.g(kVar, "encodedImage");
        this.f39323q = kVar;
    }

    public final k a() {
        return this.f39323q;
    }
}
