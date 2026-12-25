package L;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class y extends u {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final i f8452t;

    public y(i iVar) {
        this.f8452t = iVar;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Map.Entry next() {
        N.a.a(m());
        s(i() + 2);
        return new c(this.f8452t, d()[i() - 2], d()[i() - 1]);
    }
}
