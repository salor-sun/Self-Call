package p290u8;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class q {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f43565f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f43566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f43567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f43568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f43569d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f43570e;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final q a(String str) {
            n.g(str, "json");
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("ringDuration", 0);
            String strOptString = jSONObject.optString("callerName", "");
            n.f(strOptString, "optString(...)");
            String strOptString2 = jSONObject.optString("callerNumber", "");
            n.f(strOptString2, "optString(...)");
            String strOptString3 = jSONObject.optString("ringMode", "sound");
            n.f(strOptString3, "optString(...)");
            if (iOptInt <= 0) {
                iOptInt = 10;
            }
            String strOptString4 = jSONObject.optString("audioMessage", "");
            n.f(strOptString4, "optString(...)");
            return new q(strOptString, strOptString2, strOptString3, iOptInt, strOptString4);
        }

        private a() {
        }
    }

    public q(String str, String str2, String str3, int i10, String str4) {
        n.g(str, "callerName");
        n.g(str2, "callerNumber");
        n.g(str3, "ringMode");
        n.g(str4, "audioMessageUri");
        this.f43566a = str;
        this.f43567b = str2;
        this.f43568c = str3;
        this.f43569d = i10;
        this.f43570e = str4;
    }

    public final String a() {
        return this.f43570e;
    }

    public final String b() {
        return this.f43566a;
    }

    public final String c() {
        return this.f43567b;
    }

    public final int d() {
        return this.f43569d;
    }

    public final String e() {
        return this.f43568c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return n.c(this.f43566a, qVar.f43566a) && n.c(this.f43567b, qVar.f43567b) && n.c(this.f43568c, qVar.f43568c) && this.f43569d == qVar.f43569d && n.c(this.f43570e, qVar.f43570e);
    }

    public int hashCode() {
        return (((((((this.f43566a.hashCode() * 31) + this.f43567b.hashCode()) * 31) + this.f43568c.hashCode()) * 31) + Integer.hashCode(this.f43569d)) * 31) + this.f43570e.hashCode();
    }

    public String toString() {
        return "RingParams(callerName=" + this.f43566a + ", callerNumber=" + this.f43567b + ", ringMode=" + this.f43568c + ", ringDurationSeconds=" + this.f43569d + ", audioMessageUri=" + this.f43570e + ")";
    }
}
