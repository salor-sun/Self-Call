package p079f7;

import Z6.e;
import android.content.Context;
import java.util.concurrent.Executor;
import javax.inject.Provider;
import p008a7.b;
import p093g7.InterfaceC2419c;
import p093g7.InterfaceC2420d;
import p121i7.a;

/* JADX INFO: loaded from: classes2.dex */
public final class s implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f35563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider f35564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider f35565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Provider f35566d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Provider f35567e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Provider f35568f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Provider f35569g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Provider f35570h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Provider f35571i;

    public s(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9) {
        this.f35563a = provider;
        this.f35564b = provider2;
        this.f35565c = provider3;
        this.f35566d = provider4;
        this.f35567e = provider5;
        this.f35568f = provider6;
        this.f35569g = provider7;
        this.f35570h = provider8;
        this.f35571i = provider9;
    }

    public static s a(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9) {
        return new s(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static r c(Context context, e eVar, InterfaceC2420d interfaceC2420d, x xVar, Executor executor, p107h7.b bVar, a aVar, a aVar2, InterfaceC2419c interfaceC2419c) {
        return new r(context, eVar, interfaceC2420d, xVar, executor, bVar, aVar, aVar2, interfaceC2419c);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r get() {
        return c((Context) this.f35563a.get(), (e) this.f35564b.get(), (InterfaceC2420d) this.f35565c.get(), (x) this.f35566d.get(), (Executor) this.f35567e.get(), (p107h7.b) this.f35568f.get(), (a) this.f35569g.get(), (a) this.f35570h.get(), (InterfaceC2419c) this.f35571i.get());
    }
}
