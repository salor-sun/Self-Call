package Tb;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: Tb.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC1465a {
    NO_ARGUMENTS(false, false, 3, null),
    UNLESS_EMPTY(true, false, 2, null),
    ALWAYS_PARENTHESIZED(true, true);


    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f16862w = Ta.a.a(a());

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f16863q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f16864r;

    EnumC1465a(boolean z10, boolean z11) {
        this.f16863q = z10;
        this.f16864r = z11;
    }

    public final boolean f() {
        return this.f16863q;
    }

    public final boolean g() {
        return this.f16864r;
    }

    /* synthetic */ EnumC1465a(boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11);
    }
}
