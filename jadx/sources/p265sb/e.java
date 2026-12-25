package p265sb;

import Ta.a;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public enum e {
    ALL(null, 1, null),
    FIELD(null, 1, null),
    FILE(null, 1, null),
    PROPERTY(null, 1, null),
    PROPERTY_GETTER("get"),
    PROPERTY_SETTER("set"),
    RECEIVER(null, 1, null),
    CONSTRUCTOR_PARAMETER("param"),
    SETTER_PARAMETER("setparam"),
    PROPERTY_DELEGATE_FIELD("delegate");


    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f43043C = a.a(a());

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f43053q;

    e(String str) {
        this.f43053q = str == null ? p238qc.a.f(name()) : str;
    }

    public final String f() {
        return this.f43053q;
    }

    /* synthetic */ e(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str);
    }
}
