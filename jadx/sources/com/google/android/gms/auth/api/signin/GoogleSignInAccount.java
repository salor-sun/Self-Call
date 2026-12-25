package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.util.c;
import com.google.android.gms.common.util.d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p219p7.AbstractC2807n;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class GoogleSignInAccount extends p233q7.a implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new a();

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final c f31276D = d.a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final String f31277A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final String f31278B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final Set f31279C = new HashSet();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f31280q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final String f31281r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final String f31282s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final String f31283t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f31284u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Uri f31285v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f31286w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final long f31287x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final String f31288y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    final List f31289z;

    GoogleSignInAccount(int i10, String str, String str2, String str3, String str4, Uri uri, String str5, long j10, String str6, List list, String str7, String str8) {
        this.f31280q = i10;
        this.f31281r = str;
        this.f31282s = str2;
        this.f31283t = str3;
        this.f31284u = str4;
        this.f31285v = uri;
        this.f31286w = str5;
        this.f31287x = j10;
        this.f31288y = str6;
        this.f31289z = list;
        this.f31277A = str7;
        this.f31278B = str8;
    }

    public static GoogleSignInAccount j(String str, String str2, String str3, String str4, String str5, String str6, Uri uri, Long l10, String str7, Set set) {
        return new GoogleSignInAccount(3, str, str2, str3, str4, uri, null, l10.longValue(), AbstractC2807n.d(str7), new ArrayList((Collection) AbstractC2807n.f(set)), str5, str6);
    }

    public static GoogleSignInAccount k(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString("photoUrl");
        Uri uri = !TextUtils.isEmpty(strOptString) ? Uri.parse(strOptString) : null;
        long j10 = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            hashSet.add(new Scope(jSONArray.getString(i10)));
        }
        GoogleSignInAccount googleSignInAccountJ = j(jSONObject.optString("id"), jSONObject.has("tokenId") ? jSONObject.optString("tokenId") : null, jSONObject.has("email") ? jSONObject.optString("email") : null, jSONObject.has("displayName") ? jSONObject.optString("displayName") : null, jSONObject.has("givenName") ? jSONObject.optString("givenName") : null, jSONObject.has("familyName") ? jSONObject.optString("familyName") : null, uri, Long.valueOf(j10), jSONObject.getString("obfuscatedIdentifier"), hashSet);
        googleSignInAccountJ.f31286w = jSONObject.has("serverAuthCode") ? jSONObject.optString("serverAuthCode") : null;
        return googleSignInAccountJ;
    }

    public String a() {
        return this.f31284u;
    }

    public String b() {
        return this.f31283t;
    }

    public String c() {
        return this.f31278B;
    }

    public String d() {
        return this.f31277A;
    }

    public String e() {
        return this.f31281r;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        return googleSignInAccount.f31288y.equals(this.f31288y) && googleSignInAccount.h().equals(h());
    }

    public String f() {
        return this.f31282s;
    }

    public Uri g() {
        return this.f31285v;
    }

    public Set h() {
        HashSet hashSet = new HashSet(this.f31289z);
        hashSet.addAll(this.f31279C);
        return hashSet;
    }

    public int hashCode() {
        return ((this.f31288y.hashCode() + 527) * 31) + h().hashCode();
    }

    public String i() {
        return this.f31286w;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = p233q7.c.a(parcel);
        p233q7.c.f(parcel, 1, this.f31280q);
        p233q7.c.k(parcel, 2, e(), false);
        p233q7.c.k(parcel, 3, f(), false);
        p233q7.c.k(parcel, 4, b(), false);
        p233q7.c.k(parcel, 5, a(), false);
        p233q7.c.j(parcel, 6, g(), i10, false);
        p233q7.c.k(parcel, 7, i(), false);
        p233q7.c.i(parcel, 8, this.f31287x);
        p233q7.c.k(parcel, 9, this.f31288y, false);
        p233q7.c.n(parcel, 10, this.f31289z, false);
        p233q7.c.k(parcel, 11, d(), false);
        p233q7.c.k(parcel, 12, c(), false);
        p233q7.c.b(parcel, iA);
    }
}
