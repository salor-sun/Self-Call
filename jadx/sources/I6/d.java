package I6;

import com.github.penfeizhou.animation.io.Reader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d {

    static class a extends IOException {
        a() {
            super("APNG Format error");
        }
    }

    public static boolean a(Reader reader) {
        J6.a aVar = reader instanceof J6.a ? (J6.a) reader : new J6.a(reader);
        try {
            if (!aVar.a("\u0089PNG") || !aVar.a("\r\n\u001a\n")) {
                throw new a();
            }
            while (aVar.available() > 0) {
                if (c(aVar) instanceof I6.a) {
                    return true;
                }
            }
            return false;
        } catch (IOException e10) {
            if (e10 instanceof a) {
                return false;
            }
            e10.printStackTrace();
            return false;
        }
    }

    public static List b(J6.a aVar) throws a {
        if (!aVar.a("\u0089PNG") || !aVar.a("\r\n\u001a\n")) {
            throw new a();
        }
        ArrayList arrayList = new ArrayList();
        while (aVar.available() > 0) {
            arrayList.add(c(aVar));
        }
        return arrayList;
    }

    private static e c(J6.a aVar) throws IOException {
        e jVar;
        int iPosition = aVar.position();
        int iC = aVar.c();
        int iB = aVar.b();
        if (iB == I6.a.f7558g) {
            jVar = new I6.a();
        } else if (iB == f.f7581n) {
            jVar = new f();
        } else if (iB == g.f7591f) {
            jVar = new g();
        } else if (iB == h.f7593e) {
            jVar = new h();
        } else if (iB == i.f7594e) {
            jVar = new i();
        } else {
            jVar = iB == j.f7595h ? new j() : new e();
        }
        jVar.f7580d = iPosition;
        jVar.f7578b = iB;
        jVar.f7577a = iC;
        jVar.c(aVar);
        jVar.f7579c = aVar.c();
        return jVar;
    }
}
