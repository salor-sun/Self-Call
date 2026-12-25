package U6;

import com.github.penfeizhou.animation.io.Reader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class m {

    static class a extends IOException {
        a() {
            super("WebP Format error");
        }
    }

    public static boolean a(Reader reader) {
        V6.a aVar = reader instanceof V6.a ? (V6.a) reader : new V6.a(reader);
        try {
            if (!aVar.f("RIFF")) {
                return false;
            }
            aVar.skip(4L);
            if (!aVar.f("WEBP")) {
                return false;
            }
            while (aVar.available() > 0) {
                e eVarC = c(aVar);
                if (eVarC instanceof k) {
                    return ((k) eVarC).e();
                }
            }
        } catch (IOException e10) {
            if (!(e10 instanceof a)) {
                e10.printStackTrace();
            }
        }
        return false;
    }

    public static List b(V6.a aVar) throws a {
        if (!aVar.f("RIFF")) {
            throw new a();
        }
        aVar.skip(4L);
        if (!aVar.f("WEBP")) {
            throw new a();
        }
        ArrayList arrayList = new ArrayList();
        while (aVar.available() > 0) {
            arrayList.add(c(aVar));
        }
        return arrayList;
    }

    static e c(V6.a aVar) {
        e fVar;
        int iPosition = aVar.position();
        int iB = aVar.b();
        int iE = aVar.e();
        if (k.f17397g == iB) {
            fVar = new k();
        } else if (b.f17370f == iB) {
            fVar = new b();
        } else if (c.f17373m == iB) {
            fVar = new c();
        } else if (U6.a.f17369d == iB) {
            fVar = new U6.a();
        } else if (i.f17395d == iB) {
            fVar = new i();
        } else if (j.f17396d == iB) {
            fVar = new j();
        } else if (g.f17394d == iB) {
            fVar = new g();
        } else if (n.f17409d == iB) {
            fVar = new n();
        } else {
            fVar = f.f17393d == iB ? new f() : new e();
        }
        fVar.f17390a = iB;
        fVar.f17391b = iE;
        fVar.f17392c = iPosition;
        fVar.c(aVar);
        return fVar;
    }
}
