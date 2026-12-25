package P9;

import U9.r;
import X9.i;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f12891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r f12892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i f12893c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f12894d;

    public d(String str, r rVar, i iVar, boolean z10) {
        n.g(str, "name");
        n.g(rVar, "constructor");
        n.g(iVar, "objectDefinition");
        this.f12891a = str;
        this.f12892b = rVar;
        this.f12893c = iVar;
        this.f12894d = z10;
    }

    public final r a() {
        return this.f12892b;
    }

    public final String b() {
        return this.f12891a;
    }

    public final i c() {
        return this.f12893c;
    }

    public final boolean d() {
        return this.f12894d;
    }
}
