package Z6;

import android.content.Context;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements p008a7.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f19564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider f19565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider f19566c;

    public j(Provider provider, Provider provider2, Provider provider3) {
        this.f19564a = provider;
        this.f19565b = provider2;
        this.f19566c = provider3;
    }

    public static j a(Provider provider, Provider provider2, Provider provider3) {
        return new j(provider, provider2, provider3);
    }

    public static i c(Context context, p121i7.a aVar, p121i7.a aVar2) {
        return new i(context, aVar, aVar2);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c((Context) this.f19564a.get(), (p121i7.a) this.f19565b.get(), (p121i7.a) this.f19566c.get());
    }
}
