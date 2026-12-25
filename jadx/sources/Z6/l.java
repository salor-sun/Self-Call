package Z6;

import android.content.Context;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class l implements p008a7.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f19572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider f19573b;

    public l(Provider provider, Provider provider2) {
        this.f19572a = provider;
        this.f19573b = provider2;
    }

    public static l a(Provider provider, Provider provider2) {
        return new l(provider, provider2);
    }

    public static k c(Context context, Object obj) {
        return new k(context, (i) obj);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public k get() {
        return c((Context) this.f19572a.get(), this.f19573b.get());
    }
}
