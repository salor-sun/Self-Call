package Da;

import kotlin.enums.EnumEntries;

/* JADX INFO: loaded from: classes2.dex */
public enum a {
    ALL("all"),
    LIMITED("limited"),
    NONE("none");


    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f3742v = Ta.a.a(a());

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f3743q;

    a(String str) {
        this.f3743q = str;
    }

    public final String f() {
        return this.f3743q;
    }
}
