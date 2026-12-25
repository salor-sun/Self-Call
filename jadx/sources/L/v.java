package L;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class v extends u {
    @Override // java.util.Iterator
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Map.Entry next() {
        N.a.a(m());
        s(i() + 2);
        return new b(d()[i() - 2], d()[i() - 1]);
    }
}
