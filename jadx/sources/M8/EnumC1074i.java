package M8;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: M8.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC1074i {
    Unspecified("unspecified"),
    UserChoiceBilling("user-choice-billing"),
    ExternalContentLink("external-content-link"),
    ExternalOffer("external-offer"),
    ExternalPayments("external-payments"),
    BillingChoice("billing-choice");


    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f10290q;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f10289z = Ta.a.a(a());

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f10281r = new a(null);

    /* JADX INFO: renamed from: M8.i$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final EnumC1074i a(String str) {
            p026bb.n.g(str, "value");
            switch (str.hashCode()) {
                case -1797848176:
                    if (str.equals("external-content-link")) {
                        return EnumC1074i.ExternalContentLink;
                    }
                    break;
                case -1626174665:
                    if (str.equals("unspecified")) {
                        return EnumC1074i.Unspecified;
                    }
                    break;
                case -1555411494:
                    if (str.equals("external-offer")) {
                        return EnumC1074i.ExternalOffer;
                    }
                    break;
                case -1194159140:
                    if (str.equals("BillingChoice")) {
                        return EnumC1074i.BillingChoice;
                    }
                    break;
                case -1005305105:
                    if (str.equals("external-payments")) {
                        return EnumC1074i.ExternalPayments;
                    }
                    break;
                case 41693975:
                    if (str.equals("Unspecified")) {
                        return EnumC1074i.Unspecified;
                    }
                    break;
                case 143127859:
                    if (str.equals("billing-choice")) {
                        return EnumC1074i.BillingChoice;
                    }
                    break;
                case 446743336:
                    if (str.equals("ExternalContentLink")) {
                        return EnumC1074i.ExternalContentLink;
                    }
                    break;
                case 570112879:
                    if (str.equals("UserChoiceBilling")) {
                        return EnumC1074i.UserChoiceBilling;
                    }
                    break;
                case 779918641:
                    if (str.equals("ExternalOffer")) {
                        return EnumC1074i.ExternalOffer;
                    }
                    break;
                case 926254225:
                    if (str.equals("user-choice-billing")) {
                        return EnumC1074i.UserChoiceBilling;
                    }
                    break;
                case 934486072:
                    if (str.equals("ExternalPayments")) {
                        return EnumC1074i.ExternalPayments;
                    }
                    break;
            }
            throw new IllegalArgumentException("Unknown BillingProgramAndroid value: " + str);
        }

        private a() {
        }
    }

    EnumC1074i(String str) {
        this.f10290q = str;
    }

    public final String f() {
        return this.f10290q;
    }
}
