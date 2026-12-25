package p166la;

import kotlin.enums.EnumEntries;

/* JADX INFO: loaded from: classes2.dex */
public enum a {
    ALL("all"),
    LIMITED("limited"),
    NONE("none");


    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f38778v = Ta.a.a(a());

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f38779q;

    a(String str) {
        this.f38779q = str;
    }

    public final String f() {
        return this.f38779q;
    }
}
