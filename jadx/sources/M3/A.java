package M3;

import android.graphics.Bitmap;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class A implements D3.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f9538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final G3.b f9539b;

    static class a implements p.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final y f9540a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Z3.d f9541b;

        a(y yVar, Z3.d dVar) {
            this.f9540a = yVar;
            this.f9541b = dVar;
        }

        @Override // M3.p.b
        public void a() {
            this.f9540a.b();
        }

        @Override // M3.p.b
        public void b(G3.d dVar, Bitmap bitmap) throws IOException {
            IOException iOExceptionA = this.f9541b.a();
            if (iOExceptionA != null) {
                if (bitmap == null) {
                    throw iOExceptionA;
                }
                dVar.c(bitmap);
                throw iOExceptionA;
            }
        }
    }

    public A(p pVar, G3.b bVar) {
        this.f9538a = pVar;
        this.f9539b = bVar;
    }

    @Override // D3.j
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public F3.v b(InputStream inputStream, int i10, int i11, D3.h hVar) {
        boolean z10;
        y yVar;
        if (inputStream instanceof y) {
            yVar = (y) inputStream;
            z10 = false;
        } else {
            z10 = true;
            yVar = new y(inputStream, this.f9539b);
        }
        Z3.d dVarB = Z3.d.b(yVar);
        try {
            return this.f9538a.f(new Z3.i(dVarB), i10, i11, hVar, new a(yVar, dVarB));
        } finally {
            dVarB.e();
            if (z10) {
                yVar.e();
            }
        }
    }

    @Override // D3.j
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(InputStream inputStream, D3.h hVar) {
        return this.f9538a.p(inputStream);
    }
}
