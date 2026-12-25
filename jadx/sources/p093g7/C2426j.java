package p093g7;

import p008a7.b;
import p008a7.d;

/* JADX INFO: renamed from: g7.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2426j implements b {

    /* JADX INFO: renamed from: g7.j$a */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final C2426j f35913a = new C2426j();
    }

    public static C2426j a() {
        return a.f35913a;
    }

    public static AbstractC2421e c() {
        return (AbstractC2421e) d.c(AbstractC2422f.d(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbstractC2421e get() {
        return c();
    }
}
