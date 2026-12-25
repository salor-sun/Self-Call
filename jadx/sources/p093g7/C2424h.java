package p093g7;

import android.content.Context;
import javax.inject.Provider;
import p008a7.b;
import p008a7.d;

/* JADX INFO: renamed from: g7.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2424h implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f35911a;

    public C2424h(Provider provider) {
        this.f35911a = provider;
    }

    public static C2424h a(Provider provider) {
        return new C2424h(provider);
    }

    public static String c(Context context) {
        return (String) d.c(AbstractC2422f.b(context), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c((Context) this.f35911a.get());
    }
}
