package P4;

import kotlin.enums.EnumEntries;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p188n4.a f12821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f12822b;

    public enum a {
        SUCCESS,
        NEAREST,
        MISSING;


        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f12827u = Ta.a.a(a());
    }

    public l(p188n4.a aVar, a aVar2) {
        n.g(aVar2, "type");
        this.f12821a = aVar;
        this.f12822b = aVar2;
    }

    public final p188n4.a a() {
        return this.f12821a;
    }

    public final a b() {
        return this.f12822b;
    }
}
