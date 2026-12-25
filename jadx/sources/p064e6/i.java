package p064e6;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f34598c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharsetDecoder f34599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f34600b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public i(Charset charset) {
        n.g(charset, "charset");
        CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
        n.f(charsetDecoderNewDecoder, "newDecoder(...)");
        this.f34599a = charsetDecoderNewDecoder;
    }

    public final String a(byte[] bArr, int i10) {
        n.g(bArr, "data");
        byte[] bArr2 = this.f34600b;
        if (bArr2 != null) {
            byte[] bArr3 = new byte[bArr2.length + i10];
            System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
            System.arraycopy(bArr, 0, bArr3, bArr2.length, i10);
            i10 += bArr2.length;
            bArr = bArr3;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, 0, i10);
        byte[] bArr4 = null;
        boolean z10 = false;
        int i11 = 0;
        CharBuffer charBufferDecode = null;
        while (!z10 && i11 < 4) {
            try {
                charBufferDecode = this.f34599a.decode(byteBufferWrap);
                z10 = true;
            } catch (CharacterCodingException unused) {
                i11++;
                byteBufferWrap = ByteBuffer.wrap(bArr, 0, i10 - i11);
            }
        }
        if (z10 && i11 > 0) {
            bArr4 = new byte[i11];
            System.arraycopy(bArr, i10 - i11, bArr4, 0, i11);
        }
        this.f34600b = bArr4;
        if (!z10) {
            p146k4.a.I("ReactNative", "failed to decode string from byte array");
            return "";
        }
        if (charBufferDecode == null) {
            return "";
        }
        char[] cArrArray = charBufferDecode.array();
        n.f(cArrArray, "array(...)");
        return new String(cArrArray, 0, charBufferDecode.length());
    }
}
