package M8;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public enum F {
    Ios("ios"),
    Android("android");


    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f9690q;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f9689v = Ta.a.a(a());

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f9685r = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    F(String str) {
        this.f9690q = str;
    }

    public final String f() {
        return this.f9690q;
    }
}
