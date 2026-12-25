package Xb;

import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements Comparable {
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(a aVar) {
        n.g(aVar, "other");
        int iCompareTo = f().compareTo(aVar.f());
        if (iCompareTo == 0 && !g() && aVar.g()) {
            return 1;
        }
        return iCompareTo;
    }

    public abstract b f();

    public abstract boolean g();
}
