package p290u8;

import org.json.JSONObject;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f43542a = new f();

    private f() {
    }

    public final String a(JSONObject jSONObject) {
        n.g(jSONObject, "call");
        String strOptString = jSONObject.optString("audioMessage", "");
        n.f(strOptString, "optString(...)");
        return strOptString;
    }

    public final String b(JSONObject jSONObject) {
        String strOptString;
        n.g(jSONObject, "call");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("caller");
        return (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("name")) == null) ? "" : strOptString;
    }

    public final String c(JSONObject jSONObject) {
        String strOptString;
        n.g(jSONObject, "call");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("caller");
        return (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("number")) == null) ? "" : strOptString;
    }

    public final String d(JSONObject jSONObject) {
        n.g(jSONObject, "call");
        String strOptString = jSONObject.optString("id");
        n.f(strOptString, "optString(...)");
        return strOptString;
    }

    public final int e(JSONObject jSONObject) {
        n.g(jSONObject, "call");
        int iOptInt = jSONObject.optInt("ringDuration", 0);
        if (iOptInt > 0) {
            return iOptInt;
        }
        return 10;
    }

    public final String f(JSONObject jSONObject) {
        n.g(jSONObject, "call");
        String strOptString = jSONObject.optString("ringMode", "sound");
        n.f(strOptString, "optString(...)");
        return strOptString;
    }

    public final long g(JSONObject jSONObject) {
        n.g(jSONObject, "call");
        return (long) jSONObject.optDouble("scheduledFor", 0.0d);
    }

    public final q h(JSONObject jSONObject) {
        n.g(jSONObject, "call");
        return new q(b(jSONObject), c(jSONObject), f(jSONObject), e(jSONObject), a(jSONObject));
    }
}
