package p125ib;

import kotlin.enums.EnumEntries;

/* JADX INFO: loaded from: classes2.dex */
public interface j extends b {

    public enum a {
        INSTANCE,
        EXTENSION_RECEIVER,
        VALUE;


        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f37748u = Ta.a.a(a());
    }

    boolean C();

    boolean a();

    int getIndex();

    String getName();

    n getType();

    a l();
}
