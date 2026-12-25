package androidx.media3.exoplayer.hls;

import G1.AbstractC0879a;
import I1.B;
import I1.n;
import android.net.Uri;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
class a implements I1.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final I1.f f24825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f24826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f24827c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CipherInputStream f24828d;

    public a(I1.f fVar, byte[] bArr, byte[] bArr2) {
        this.f24825a = fVar;
        this.f24826b = bArr;
        this.f24827c = bArr2;
    }

    @Override // I1.f
    public void close() {
        if (this.f24828d != null) {
            this.f24828d = null;
            this.f24825a.close();
        }
    }

    @Override // I1.f
    public final Uri f() {
        return this.f24825a.f();
    }

    @Override // I1.f
    public final long g(n nVar) {
        try {
            Cipher cipherP = p();
            try {
                cipherP.init(2, new SecretKeySpec(this.f24826b, "AES"), new IvParameterSpec(this.f24827c));
                I1.l lVar = new I1.l(this.f24825a, nVar);
                this.f24828d = new CipherInputStream(lVar, cipherP);
                lVar.b();
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e10) {
                throw new RuntimeException(e10);
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e11) {
            throw new RuntimeException(e11);
        }
    }

    @Override // I1.f
    public final Map h() {
        return this.f24825a.h();
    }

    @Override // I1.f
    public final void i(B b10) {
        AbstractC0879a.e(b10);
        this.f24825a.i(b10);
    }

    protected Cipher p() {
        return Cipher.getInstance("AES/CBC/PKCS7Padding");
    }

    @Override // D1.InterfaceC0730l
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        AbstractC0879a.e(this.f24828d);
        int i12 = this.f24828d.read(bArr, i10, i11);
        if (i12 < 0) {
            return -1;
        }
        return i12;
    }
}
