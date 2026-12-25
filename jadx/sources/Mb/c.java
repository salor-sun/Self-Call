package Mb;

import Lb.n;
import Ma.v;
import Sb.g;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Pair;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {
    public static final Pair a(InputStream inputStream) throws IOException {
        n nVarW;
        p026bb.n.g(inputStream, "<this>");
        try {
            a aVarA = a.f10948g.a(inputStream);
            if (aVarA.h()) {
                g gVarD = g.d();
                b.a(gVarD);
                nVarW = n.W(inputStream, gVarD);
            } else {
                nVarW = null;
            }
            Pair pairA = v.a(nVarW, aVarA);
            Xa.c.a(inputStream, null);
            return pairA;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Xa.c.a(inputStream, th);
                throw th2;
            }
        }
    }
}
