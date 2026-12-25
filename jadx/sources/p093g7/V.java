package p093g7;

import android.content.Context;
import javax.inject.Provider;
import p008a7.b;

/* JADX INFO: loaded from: classes2.dex */
public final class V implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f35893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider f35894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider f35895c;

    public V(Provider provider, Provider provider2, Provider provider3) {
        this.f35893a = provider;
        this.f35894b = provider2;
        this.f35895c = provider3;
    }

    public static V a(Provider provider, Provider provider2, Provider provider3) {
        return new V(provider, provider2, provider3);
    }

    public static U c(Context context, String str, int i10) {
        return new U(context, str, i10);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public U get() {
        return c((Context) this.f35893a.get(), (String) this.f35894b.get(), ((Integer) this.f35895c.get()).intValue());
    }
}
