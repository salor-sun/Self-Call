package p313w3;

import kotlin.enums.EnumEntries;

/* JADX INFO: loaded from: classes.dex */
public interface s {

    public enum a {
        Verbose,
        Debug,
        Info,
        Warn,
        Error;


        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f44923w = Ta.a.a(a());
    }

    a a();

    void b(String str, a aVar, String str2, Throwable th);
}
