package p093g7;

import p008a7.b;
import p008a7.d;

/* JADX INFO: renamed from: g7.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2423g implements b {

    /* JADX INFO: renamed from: g7.g$a */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final C2423g f35910a = new C2423g();
    }

    public static C2423g a() {
        return a.f35910a;
    }

    public static String b() {
        return (String) d.c(AbstractC2422f.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public String get() {
        return b();
    }
}
