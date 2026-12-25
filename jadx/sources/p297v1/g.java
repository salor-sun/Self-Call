package p297v1;

import androidx.fragment.app.i;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class g extends RuntimeException {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final i f44552q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i iVar, String str) {
        super(str);
        n.g(iVar, "fragment");
        this.f44552q = iVar;
    }

    public final i a() {
        return this.f44552q;
    }
}
