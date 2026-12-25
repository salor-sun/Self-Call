package p182mc;

import Ta.a;
import kotlin.enums.EnumEntries;

/* JADX INFO: loaded from: classes2.dex */
public enum v {
    IN("in"),
    OUT("out"),
    INV("");


    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f39585v = a.a(a());

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f39586q;

    v(String str) {
        this.f39586q = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f39586q;
    }
}
