package M8;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: M8.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC1059d {
    None("none"),
    UserChoice("user-choice"),
    AlternativeOnly("alternative-only");


    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f10218q;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f10217w = Ta.a.a(a());

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f10212r = new a(null);

    /* JADX INFO: renamed from: M8.d$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final EnumC1059d a(String str) {
            p026bb.n.g(str, "value");
            switch (str.hashCode()) {
                case -2044784157:
                    if (str.equals("user-choice")) {
                        return EnumC1059d.UserChoice;
                    }
                    break;
                case -1514152500:
                    if (str.equals("alternative-only")) {
                        return EnumC1059d.AlternativeOnly;
                    }
                    break;
                case -1178612372:
                    if (str.equals("UserChoice")) {
                        return EnumC1059d.UserChoice;
                    }
                    break;
                case 2433880:
                    if (str.equals("None")) {
                        return EnumC1059d.None;
                    }
                    break;
                case 3387192:
                    if (str.equals("none")) {
                        return EnumC1059d.None;
                    }
                    break;
                case 1033360601:
                    if (str.equals("AlternativeOnly")) {
                        return EnumC1059d.AlternativeOnly;
                    }
                    break;
            }
            throw new IllegalArgumentException("Unknown AlternativeBillingModeAndroid value: " + str);
        }

        private a() {
        }
    }

    EnumC1059d(String str) {
        this.f10218q = str;
    }
}
