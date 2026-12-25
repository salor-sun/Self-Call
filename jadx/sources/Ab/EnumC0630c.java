package Ab;

import kotlin.enums.EnumEntries;

/* JADX INFO: renamed from: Ab.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC0630c {
    METHOD_RETURN_TYPE("METHOD"),
    VALUE_PARAMETER("PARAMETER"),
    FIELD("FIELD"),
    TYPE_USE("TYPE_USE"),
    TYPE_PARAMETER_BOUNDS("TYPE_USE"),
    TYPE_PARAMETER("TYPE_PARAMETER");


    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f618y = Ta.a.a(a());

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f619q;

    EnumC0630c(String str) {
        this.f619q = str;
    }

    public final String f() {
        return this.f619q;
    }
}
