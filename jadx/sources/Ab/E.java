package Ab;

import java.util.EnumMap;

/* JADX INFO: loaded from: classes2.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EnumMap f496a;

    public E(EnumMap enumMap) {
        p026bb.n.g(enumMap, "defaultQualifiers");
        this.f496a = enumMap;
    }

    public final w a(EnumC0630c enumC0630c) {
        return (w) this.f496a.get(enumC0630c);
    }

    public final EnumMap b() {
        return this.f496a;
    }
}
