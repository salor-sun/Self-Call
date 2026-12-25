package K1;

import G1.AbstractC0879a;
import android.media.MediaCodec;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f8117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f8118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f8120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f8121e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8122f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f8123g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8124h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final MediaCodec.CryptoInfo f8125i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final b f8126j;

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final MediaCodec.CryptoInfo f8127a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final MediaCodec.CryptoInfo.Pattern f8128b;

        /* JADX INFO: Access modifiers changed from: private */
        public void b(int i10, int i11) {
            this.f8128b.set(i10, i11);
            this.f8127a.setPattern(this.f8128b);
        }

        private b(MediaCodec.CryptoInfo cryptoInfo) {
            this.f8127a = cryptoInfo;
            this.f8128b = new MediaCodec.CryptoInfo.Pattern(0, 0);
        }
    }

    public c() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.f8125i = cryptoInfo;
        this.f8126j = new b(cryptoInfo);
    }

    public MediaCodec.CryptoInfo a() {
        return this.f8125i;
    }

    public void b(int i10) {
        if (i10 == 0) {
            return;
        }
        if (this.f8120d == null) {
            int[] iArr = new int[1];
            this.f8120d = iArr;
            this.f8125i.numBytesOfClearData = iArr;
        }
        int[] iArr2 = this.f8120d;
        iArr2[0] = iArr2[0] + i10;
    }

    public void c(int i10, int[] iArr, int[] iArr2, byte[] bArr, byte[] bArr2, int i11, int i12, int i13) {
        this.f8122f = i10;
        this.f8120d = iArr;
        this.f8121e = iArr2;
        this.f8118b = bArr;
        this.f8117a = bArr2;
        this.f8119c = i11;
        this.f8123g = i12;
        this.f8124h = i13;
        MediaCodec.CryptoInfo cryptoInfo = this.f8125i;
        cryptoInfo.numSubSamples = i10;
        cryptoInfo.numBytesOfClearData = iArr;
        cryptoInfo.numBytesOfEncryptedData = iArr2;
        cryptoInfo.key = bArr;
        cryptoInfo.iv = bArr2;
        cryptoInfo.mode = i11;
        ((b) AbstractC0879a.e(this.f8126j)).b(i12, i13);
    }
}
