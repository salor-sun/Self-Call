package p105h5;

import java.util.LinkedHashSet;

/* JADX INFO: renamed from: h5.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2479d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f37114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LinkedHashSet f37115b;

    public C2479d(int i10) {
        this.f37114a = i10;
        this.f37115b = new LinkedHashSet(i10);
    }

    public final synchronized boolean a(Object obj) {
        try {
            if (this.f37115b.size() == this.f37114a) {
                LinkedHashSet linkedHashSet = this.f37115b;
                linkedHashSet.remove(linkedHashSet.iterator().next());
            }
            this.f37115b.remove(obj);
        } catch (Throwable th) {
            throw th;
        }
        return this.f37115b.add(obj);
    }

    public final synchronized boolean b(Object obj) {
        return this.f37115b.contains(obj);
    }
}
