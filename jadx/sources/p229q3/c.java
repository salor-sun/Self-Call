package p229q3;

import Ta.a;
import kotlin.enums.EnumEntries;

/* JADX INFO: loaded from: classes.dex */
public enum c {
    ENABLED(true, true),
    READ_ONLY(true, false),
    WRITE_ONLY(false, true),
    DISABLED(false, false);


    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f41906x = a.a(a());

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f41907q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f41908r;

    c(boolean z10, boolean z11) {
        this.f41907q = z10;
        this.f41908r = z11;
    }

    public final boolean f() {
        return this.f41907q;
    }

    public final boolean g() {
        return this.f41908r;
    }
}
