package M8;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public enum G {
    Unknown("unknown"),
    Apple("apple"),
    Google("google"),
    Horizon("horizon"),
    Amazon("amazon");


    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f9707q;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f9706y = Ta.a.a(a());

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f9699r = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final G a(String str) {
            p026bb.n.g(str, "value");
            switch (str.hashCode()) {
                case -1532845701:
                    if (str.equals("Horizon")) {
                        return G.Horizon;
                    }
                    break;
                case -1414265340:
                    if (str.equals("amazon")) {
                        return G.Amazon;
                    }
                    break;
                case -1240244679:
                    if (str.equals("google")) {
                        return G.Google;
                    }
                    break;
                case -284840886:
                    if (str.equals("unknown")) {
                        return G.Unknown;
                    }
                    break;
                case 63476538:
                    if (str.equals("Apple")) {
                        return G.Apple;
                    }
                    break;
                case 93029210:
                    if (str.equals("apple")) {
                        return G.Apple;
                    }
                    break;
                case 1097468315:
                    if (str.equals("horizon")) {
                        return G.Horizon;
                    }
                    break;
                case 1379812394:
                    if (str.equals("Unknown")) {
                        return G.Unknown;
                    }
                    break;
                case 1964569124:
                    if (str.equals("Amazon")) {
                        return G.Amazon;
                    }
                    break;
                case 2138589785:
                    if (str.equals("Google")) {
                        return G.Google;
                    }
                    break;
            }
            throw new IllegalArgumentException("Unknown IapStore value: " + str);
        }

        private a() {
        }
    }

    G(String str) {
        this.f9707q = str;
    }

    public final String f() {
        return this.f9707q;
    }

    public final String g() {
        return this.f9707q;
    }
}
