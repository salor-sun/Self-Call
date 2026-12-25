package androidx.lifecycle;

/* JADX INFO: renamed from: androidx.lifecycle.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1812u {
    public static final void a(r rVar, AbstractC1803k.b bVar, AbstractC1803k.b bVar2) {
        p026bb.n.g(bVar, "current");
        p026bb.n.g(bVar2, "next");
        if (bVar == AbstractC1803k.b.INITIALIZED && bVar2 == AbstractC1803k.b.DESTROYED) {
            throw new IllegalStateException(("State must be at least '" + AbstractC1803k.b.CREATED + "' to be moved to '" + bVar2 + "' in component " + rVar).toString());
        }
        AbstractC1803k.b bVar3 = AbstractC1803k.b.DESTROYED;
        if (bVar != bVar3 || bVar == bVar2) {
            return;
        }
        throw new IllegalStateException(("State is '" + bVar3 + "' and cannot be moved to `" + bVar2 + "` in component " + rVar).toString());
    }
}
