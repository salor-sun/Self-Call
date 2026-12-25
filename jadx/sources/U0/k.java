package U0;

import android.content.res.Configuration;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f17076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Configuration f17077b;

    public k(boolean z10) {
        this.f17076a = z10;
    }

    public final boolean a() {
        return this.f17076a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k(boolean z10, Configuration configuration) {
        this(z10);
        p026bb.n.g(configuration, "newConfig");
        this.f17077b = configuration;
    }
}
