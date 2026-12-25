package M8;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: M8.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC1071h {
    Unspecified("unspecified"),
    DeveloperRendered("developer-rendered"),
    GoogleRendered("google-rendered");


    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f10276q;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f10275w = Ta.a.a(a());

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f10270r = new a(null);

    /* JADX INFO: renamed from: M8.h$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final EnumC1071h a(String str) {
            p026bb.n.g(str, "value");
            switch (str.hashCode()) {
                case -1805713576:
                    if (str.equals("developer-rendered")) {
                        return EnumC1071h.DeveloperRendered;
                    }
                    break;
                case -1626174665:
                    if (str.equals("unspecified")) {
                        return EnumC1071h.Unspecified;
                    }
                    break;
                case -1111927351:
                    if (str.equals("google-rendered")) {
                        return EnumC1071h.GoogleRendered;
                    }
                    break;
                case -1045133778:
                    if (str.equals("GoogleRendered")) {
                        return EnumC1071h.GoogleRendered;
                    }
                    break;
                case 41693975:
                    if (str.equals("Unspecified")) {
                        return EnumC1071h.Unspecified;
                    }
                    break;
                case 1517904511:
                    if (str.equals("DeveloperRendered")) {
                        return EnumC1071h.DeveloperRendered;
                    }
                    break;
            }
            throw new IllegalArgumentException("Unknown BillingChoiceScreenTypeAndroid value: " + str);
        }

        private a() {
        }
    }

    EnumC1071h(String str) {
        this.f10276q = str;
    }

    public final String f() {
        return this.f10276q;
    }
}
