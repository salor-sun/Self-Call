package C9;

import D3.h;
import D3.j;
import F3.v;
import java.io.IOException;
import java.io.InputStream;
import p019b4.g;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements j {
    @Override // D3.j
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public v b(InputStream inputStream, int i10, int i11, h hVar) throws IOException {
        n.g(inputStream, "source");
        n.g(hVar, "options");
        try {
            g gVarL = g.l(inputStream);
            n.f(gVarL, "getFromInputStream(...)");
            if (gVarL.g() == null) {
                float fH = gVarL.h();
                float f10 = gVarL.f();
                if (fH != -1.0f && f10 != -1.0f) {
                    gVarL.w(0.0f, 0.0f, fH, f10);
                }
            }
            gVarL.x(i10);
            gVarL.u(i11);
            return new L3.g(gVarL);
        } catch (p019b4.j e10) {
            throw new IOException("Cannot load SVG from stream", e10);
        }
    }

    @Override // D3.j
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(InputStream inputStream, h hVar) {
        n.g(inputStream, "source");
        n.g(hVar, "options");
        return true;
    }
}
