package M5;

import kotlin.enums.EnumEntries;

/* JADX INFO: loaded from: classes.dex */
public enum f {
    JS("JS"),
    NATIVE("Native");


    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f9650u = Ta.a.a(a());

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f9651q;

    f(String str) {
        this.f9651q = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f9651q;
    }
}
