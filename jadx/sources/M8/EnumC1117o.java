package M8;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: M8.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC1117o {
    Unspecified("unspecified"),
    LaunchInExternalBrowserOrApp("launch-in-external-browser-or-app"),
    CallerWillLaunchLink("caller-will-launch-link");


    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f10704q;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f10703w = Ta.a.a(a());

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f10698r = new a(null);

    /* JADX INFO: renamed from: M8.o$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final EnumC1117o a(String str) {
            p026bb.n.g(str, "value");
            switch (str.hashCode()) {
                case -1626174665:
                    if (str.equals("unspecified")) {
                        return EnumC1117o.Unspecified;
                    }
                    break;
                case -1443034407:
                    if (str.equals("LaunchInExternalBrowserOrApp")) {
                        return EnumC1117o.LaunchInExternalBrowserOrApp;
                    }
                    break;
                case -1052017590:
                    if (str.equals("CallerWillLaunchLink")) {
                        return EnumC1117o.CallerWillLaunchLink;
                    }
                    break;
                case 41693975:
                    if (str.equals("Unspecified")) {
                        return EnumC1117o.Unspecified;
                    }
                    break;
                case 228880752:
                    if (str.equals("launch-in-external-browser-or-app")) {
                        return EnumC1117o.LaunchInExternalBrowserOrApp;
                    }
                    break;
                case 1981211227:
                    if (str.equals("caller-will-launch-link")) {
                        return EnumC1117o.CallerWillLaunchLink;
                    }
                    break;
            }
            throw new IllegalArgumentException("Unknown DeveloperBillingLaunchModeAndroid value: " + str);
        }

        private a() {
        }
    }

    EnumC1117o(String str) {
        this.f10704q = str;
    }
}
