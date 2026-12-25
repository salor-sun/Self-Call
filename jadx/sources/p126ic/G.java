package p126ic;

import java.util.Set;
import p026bb.n;
import p251rb.m0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final I0 f37787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f37788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AbstractC2530d0 f37789c;

    public G(I0 i10, Set set, AbstractC2530d0 abstractC2530d0) {
        n.g(i10, "howThisTypeIsUsed");
        this.f37787a = i10;
        this.f37788b = set;
        this.f37789c = abstractC2530d0;
    }

    public abstract AbstractC2530d0 a();

    public abstract I0 b();

    public abstract Set c();

    public abstract G d(m0 m0Var);

    public abstract int hashCode();
}
