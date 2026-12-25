package p048d4;

import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import p026bb.n;
import p244r4.c;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f34255a = new e();

    private e() {
    }

    public static final String a(d dVar) {
        n.g(dVar, "key");
        try {
            if (!(dVar instanceof f)) {
                return f34255a.c(dVar);
            }
            List listD = ((f) dVar).d();
            n.f(listD, "getCacheKeys(...)");
            e eVar = f34255a;
            Object obj = listD.get(0);
            n.f(obj, "get(...)");
            return eVar.c((d) obj);
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException(e10);
        }
    }

    public static final List b(d dVar) {
        n.g(dVar, "key");
        try {
            if (!(dVar instanceof f)) {
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(dVar.c() ? dVar.a() : f34255a.c(dVar));
                return arrayList;
            }
            List listD = ((f) dVar).d();
            n.f(listD, "getCacheKeys(...)");
            ArrayList arrayList2 = new ArrayList(listD.size());
            int size = listD.size();
            for (int i10 = 0; i10 < size; i10++) {
                e eVar = f34255a;
                Object obj = listD.get(i10);
                n.f(obj, "get(...)");
                arrayList2.add(eVar.c((d) obj));
            }
            return arrayList2;
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException(e10);
        }
    }

    private final String c(d dVar) {
        String strA = dVar.a();
        n.f(strA, "getUriString(...)");
        Charset charsetForName = Charset.forName("UTF-8");
        n.f(charsetForName, "forName(...)");
        byte[] bytes = strA.getBytes(charsetForName);
        n.f(bytes, "getBytes(...)");
        String strA2 = c.a(bytes);
        n.f(strA2, "makeSHA1HashBase64(...)");
        return strA2;
    }
}
