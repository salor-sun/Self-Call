package p093g7;

import p008a7.b;

/* JADX INFO: renamed from: g7.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2425i implements b {

    /* JADX INFO: renamed from: g7.i$a */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final C2425i f35912a = new C2425i();
    }

    public static C2425i a() {
        return a.f35912a;
    }

    public static int c() {
        return AbstractC2422f.c();
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer get() {
        return Integer.valueOf(c());
    }
}
