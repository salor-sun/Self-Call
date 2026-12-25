package Y6;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class p implements W6.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f18968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f18969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s f18970c;

    p(Set set, o oVar, s sVar) {
        this.f18968a = set;
        this.f18969b = oVar;
        this.f18970c = sVar;
    }

    @Override // W6.g
    public W6.f a(String str, Class cls, W6.b bVar, W6.e eVar) {
        if (this.f18968a.contains(bVar)) {
            return new r(this.f18969b, str, bVar, eVar, this.f18970c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", bVar, this.f18968a));
    }
}
