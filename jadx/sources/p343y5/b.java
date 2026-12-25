package p343y5;

import Na.AbstractC1199u;
import W0.h;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p119i5.d;
import p175m5.c;
import p203o5.e;
import p203o5.j;
import p203o5.k;
import p203o5.p;
import p244r4.f;
import p308vc.q;

/* JADX INFO: loaded from: classes.dex */
public final class b implements c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f45727c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f45728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f45729b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public b(Resources resources) {
        n.g(resources, "resources");
        this.f45728a = resources;
        this.f45729b = new ConcurrentHashMap();
    }

    private final int b(String str) {
        Map map = this.f45729b;
        Object objValueOf = map.get(str);
        if (objValueOf == null) {
            Uri uri = Uri.parse(str);
            n.f(uri, "parse(...)");
            objValueOf = Integer.valueOf(c(uri));
            map.put(str, objValueOf);
        }
        return ((Number) objValueOf).intValue();
    }

    private final int c(Uri uri) {
        Integer numN;
        if (!f.m(uri) && !f.o(uri)) {
            throw new IllegalStateException(("Unsupported uri " + uri).toString());
        }
        List<String> pathSegments = uri.getPathSegments();
        n.f(pathSegments, "getPathSegments(...)");
        String str = (String) AbstractC1199u.x0(pathSegments);
        if (str != null && (numN = q.n(str)) != null) {
            return numN.intValue();
        }
        throw new IllegalStateException(("Unable to read resource ID from " + uri.getPath()).toString());
    }

    @Override // p175m5.c
    public e a(k kVar, int i10, p pVar, d dVar) {
        n.g(kVar, "encodedImage");
        n.g(pVar, "qualityInfo");
        n.g(dVar, "options");
        try {
            String strP = kVar.P();
            if (strP == null) {
                throw new IllegalStateException("No source in encoded image");
            }
            Drawable drawableF = h.f(this.f45728a, b(strP), null);
            if (drawableF != null) {
                return new j(drawableF);
            }
            return null;
        } catch (Throwable th) {
            p146k4.a.n("XmlFormatDecoder", "Cannot decode xml", th);
            return null;
        }
    }
}
