package Q1;

import D1.AbstractC0728j;
import G1.AbstractC0879a;
import G1.Y;
import android.net.Uri;
import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import p023b8.AbstractC1938v;

/* JADX INFO: loaded from: classes.dex */
public final class K implements M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final I1.f.a f13504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f13505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f13506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f13507d;

    public K(String str, boolean z10, I1.f.a aVar) {
        AbstractC0879a.a((z10 && TextUtils.isEmpty(str)) ? false : true);
        this.f13504a = aVar;
        this.f13505b = str;
        this.f13506c = z10;
        this.f13507d = new HashMap();
    }

    @Override // Q1.M
    public byte[] a(UUID uuid, A.d dVar) {
        return x.a(this.f13504a.a(), dVar.b() + "&signedRequest=" + Y.K(dVar.a()), null, Collections.EMPTY_MAP);
    }

    @Override // Q1.M
    public byte[] b(UUID uuid, A.a aVar) throws N {
        String str;
        String strB = aVar.b();
        if (this.f13506c || TextUtils.isEmpty(strB)) {
            strB = this.f13505b;
        }
        if (TextUtils.isEmpty(strB)) {
            I1.n.b bVar = new I1.n.b();
            Uri uri = Uri.EMPTY;
            throw new N(bVar.i(uri).a(), uri, AbstractC1938v.l(), 0L, new IllegalStateException("No license URL"));
        }
        HashMap map = new HashMap();
        UUID uuid2 = AbstractC0728j.f3240e;
        if (uuid2.equals(uuid)) {
            str = "text/xml";
        } else {
            str = AbstractC0728j.f3238c.equals(uuid) ? "application/json" : "application/octet-stream";
        }
        map.put("Content-Type", str);
        if (uuid2.equals(uuid)) {
            map.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (this.f13507d) {
            map.putAll(this.f13507d);
        }
        return x.a(this.f13504a.a(), strB, aVar.a(), map);
    }

    public void c(String str, String str2) {
        AbstractC0879a.e(str);
        AbstractC0879a.e(str2);
        synchronized (this.f13507d) {
            this.f13507d.put(str, str2);
        }
    }
}
