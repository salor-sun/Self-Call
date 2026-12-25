package p126ic;

import Ta.a;
import kotlin.enums.EnumEntries;

/* JADX INFO: loaded from: classes2.dex */
public enum N0 {
    INVARIANT("", true, true, 0),
    IN_VARIANCE("in", true, false, -1),
    OUT_VARIANCE("out", false, true, 1);


    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f37821y = a.a(a());

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f37822q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f37823r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f37824s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f37825t;

    N0(String str, boolean z10, boolean z11, int i10) {
        this.f37822q = str;
        this.f37823r = z10;
        this.f37824s = z11;
        this.f37825t = i10;
    }

    public final boolean f() {
        return this.f37824s;
    }

    public final String g() {
        return this.f37822q;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f37822q;
    }
}
