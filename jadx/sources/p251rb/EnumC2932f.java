package p251rb;

import Ta.a;
import kotlin.enums.EnumEntries;

/* JADX INFO: renamed from: rb.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC2932f {
    CLASS("class"),
    INTERFACE("interface"),
    ENUM_CLASS("enum class"),
    ENUM_ENTRY(null),
    ANNOTATION_CLASS("annotation class"),
    OBJECT("object");


    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f42532y = a.a(a());

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f42533q;

    EnumC2932f(String str) {
        this.f42533q = str;
    }

    public final boolean f() {
        return this == OBJECT || this == ENUM_ENTRY;
    }
}
