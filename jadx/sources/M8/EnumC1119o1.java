package M8;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: M8.o1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC1119o1 {
    Iapkit("iapkit");


    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f10710q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f10709u = Ta.a.a(a());

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f10706r = new a(null);

    /* JADX INFO: renamed from: M8.o1$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final EnumC1119o1 a(String str) {
            p026bb.n.g(str, "value");
            if (p026bb.n.c(str, "iapkit")) {
                return EnumC1119o1.Iapkit;
            }
            if (p026bb.n.c(str, "Iapkit")) {
                return EnumC1119o1.Iapkit;
            }
            throw new IllegalArgumentException("Unknown PurchaseVerificationProvider value: " + str);
        }

        private a() {
        }
    }

    EnumC1119o1(String str) {
        this.f10710q = str;
    }

    public final String f() {
        return this.f10710q;
    }
}
