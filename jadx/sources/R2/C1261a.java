package R2;

import G1.AbstractC0879a;
import G1.InterfaceC0885g;
import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: renamed from: R2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1261a implements InterfaceC0885g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0885g f14849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private C0206a f14850b;

    public C1261a(InterfaceC0885g interfaceC0885g) {
        this.f14849a = interfaceC0885g;
    }

    @Override // G1.InterfaceC0885g
    public com.google.common.util.concurrent.o b(Uri uri) {
        C0206a c0206a = this.f14850b;
        if (c0206a != null && c0206a.b(uri)) {
            return this.f14850b.a();
        }
        com.google.common.util.concurrent.o oVarB = this.f14849a.b(uri);
        this.f14850b = new C0206a(uri, oVarB);
        return oVarB;
    }

    @Override // G1.InterfaceC0885g
    public com.google.common.util.concurrent.o c(byte[] bArr) {
        C0206a c0206a = this.f14850b;
        if (c0206a != null && c0206a.c(bArr)) {
            return this.f14850b.a();
        }
        com.google.common.util.concurrent.o oVarC = this.f14849a.c(bArr);
        this.f14850b = new C0206a(bArr, oVarC);
        return oVarC;
    }

    /* JADX INFO: renamed from: R2.a$a, reason: collision with other inner class name */
    private static class C0206a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f14851a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Uri f14852b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final com.google.common.util.concurrent.o f14853c;

        public C0206a(byte[] bArr, com.google.common.util.concurrent.o oVar) {
            this.f14851a = bArr;
            this.f14852b = null;
            this.f14853c = oVar;
        }

        public com.google.common.util.concurrent.o a() {
            return (com.google.common.util.concurrent.o) AbstractC0879a.i(this.f14853c);
        }

        public boolean b(Uri uri) {
            Uri uri2 = this.f14852b;
            return uri2 != null && uri2.equals(uri);
        }

        public boolean c(byte[] bArr) {
            byte[] bArr2 = this.f14851a;
            return bArr2 != null && Arrays.equals(bArr2, bArr);
        }

        public C0206a(Uri uri, com.google.common.util.concurrent.o oVar) {
            this.f14851a = null;
            this.f14852b = uri;
            this.f14853c = oVar;
        }
    }
}
