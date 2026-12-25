package p154kc;

import Ta.a;
import kotlin.enums.EnumEntries;

/* JADX INFO: loaded from: classes2.dex */
public enum b {
    ERROR_CLASS("<Error class: %s>"),
    ERROR_FUNCTION("<Error function>"),
    ERROR_SCOPE("<Error scope>"),
    ERROR_MODULE("<Error module>"),
    ERROR_PROPERTY("<Error property>"),
    ERROR_TYPE("[Error type: %s]"),
    PARENT_OF_ERROR_SCOPE("<Fake parent for error lexical scope>");


    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f38581z = a.a(a());

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f38582q;

    b(String str) {
        this.f38582q = str;
    }

    public final String f() {
        return this.f38582q;
    }
}
