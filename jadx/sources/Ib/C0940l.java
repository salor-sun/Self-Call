package Ib;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: Ib.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0940l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EnumC0939k f7698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f7699b;

    public C0940l(EnumC0939k enumC0939k, boolean z10) {
        p026bb.n.g(enumC0939k, "qualifier");
        this.f7698a = enumC0939k;
        this.f7699b = z10;
    }

    public static /* synthetic */ C0940l b(C0940l c0940l, EnumC0939k enumC0939k, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            enumC0939k = c0940l.f7698a;
        }
        if ((i10 & 2) != 0) {
            z10 = c0940l.f7699b;
        }
        return c0940l.a(enumC0939k, z10);
    }

    public final C0940l a(EnumC0939k enumC0939k, boolean z10) {
        p026bb.n.g(enumC0939k, "qualifier");
        return new C0940l(enumC0939k, z10);
    }

    public final EnumC0939k c() {
        return this.f7698a;
    }

    public final boolean d() {
        return this.f7699b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0940l)) {
            return false;
        }
        C0940l c0940l = (C0940l) obj;
        return this.f7698a == c0940l.f7698a && this.f7699b == c0940l.f7699b;
    }

    public int hashCode() {
        return (this.f7698a.hashCode() * 31) + Boolean.hashCode(this.f7699b);
    }

    public String toString() {
        return "NullabilityQualifierWithMigrationStatus(qualifier=" + this.f7698a + ", isForWarningOnly=" + this.f7699b + ')';
    }

    public /* synthetic */ C0940l(EnumC0939k enumC0939k, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC0939k, (i10 & 2) != 0 ? false : z10);
    }
}
