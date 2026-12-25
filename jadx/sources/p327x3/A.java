package p327x3;

import android.text.TextUtils;
import com.google.android.gms.internal.play_billing.X;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f45156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f45157b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final JSONObject f45158c;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final JSONObject f45159a;

        private a(JSONObject jSONObject) {
            this.f45159a = jSONObject;
        }

        public List a() {
            JSONArray jSONArrayOptJSONArray;
            ArrayList arrayList = new ArrayList();
            if (this.f45159a.has("productIds") && (jSONArrayOptJSONArray = this.f45159a.optJSONArray("productIds")) != null) {
                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                    arrayList.add(jSONArrayOptJSONArray.optString(i10));
                }
            }
            return arrayList;
        }

        public String b() {
            return this.f45159a.optString("purchaseToken");
        }
    }

    public A(String str, String str2) {
        this.f45156a = str;
        this.f45157b = str2;
        this.f45158c = new JSONObject(str);
        X.s();
    }

    private final ArrayList o() {
        ArrayList arrayList = new ArrayList();
        JSONObject jSONObject = this.f45158c;
        if (jSONObject.has("productIds")) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("productIds");
            if (jSONArrayOptJSONArray != null) {
                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                    arrayList.add(jSONArrayOptJSONArray.optString(i10));
                }
            }
        } else if (jSONObject.has("productId")) {
            arrayList.add(jSONObject.optString("productId"));
        }
        return arrayList;
    }

    public C3096a a() {
        JSONObject jSONObject = this.f45158c;
        String strOptString = jSONObject.optString("obfuscatedAccountId");
        String strOptString2 = jSONObject.optString("obfuscatedProfileId");
        if (strOptString == null && strOptString2 == null) {
            return null;
        }
        return new C3096a(strOptString, strOptString2);
    }

    public String b() {
        return this.f45158c.optString("developerPayload");
    }

    public String c() {
        String strOptString = this.f45158c.optString("orderId");
        if (TextUtils.isEmpty(strOptString)) {
            return null;
        }
        return strOptString;
    }

    public String d() {
        return this.f45156a;
    }

    public String e() {
        return this.f45158c.optString("packageName");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A)) {
            return false;
        }
        A a10 = (A) obj;
        return TextUtils.equals(this.f45156a, a10.d()) && TextUtils.equals(this.f45157b, a10.l());
    }

    public a f() {
        JSONObject jSONObjectOptJSONObject = this.f45158c.optJSONObject("pendingPurchaseUpdate");
        if (jSONObjectOptJSONObject == null) {
            return null;
        }
        return new a(jSONObjectOptJSONObject);
    }

    public List g() {
        return o();
    }

    public int h() {
        return this.f45158c.optInt("purchaseState", 1) != 4 ? 1 : 2;
    }

    public int hashCode() {
        return this.f45156a.hashCode();
    }

    public long i() {
        return this.f45158c.optLong("purchaseTime");
    }

    public String j() {
        JSONObject jSONObject = this.f45158c;
        return jSONObject.optString("token", jSONObject.optString("purchaseToken"));
    }

    public int k() {
        return this.f45158c.optInt("quantity", 1);
    }

    public String l() {
        return this.f45157b;
    }

    public boolean m() {
        return this.f45158c.optBoolean("acknowledged", true);
    }

    public boolean n() {
        return this.f45158c.optBoolean("autoRenewing");
    }

    public String toString() {
        return "Purchase. Json: ".concat(String.valueOf(this.f45156a));
    }
}
