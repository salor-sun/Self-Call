package p256s2;

import D1.C0739v;
import D1.H;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class a implements H.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final C0739v f42805g = new C0739v.b().y0("application/id3").P();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final C0739v f42806h = new C0739v.b().y0("application/x-scte35").P();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f42807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f42808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f42809c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f42810d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f42811e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f42812f;

    public a(String str, String str2, long j10, long j11, byte[] bArr) {
        this.f42807a = str;
        this.f42808b = str2;
        this.f42809c = j10;
        this.f42810d = j11;
        this.f42811e = bArr;
    }

    @Override // D1.H.a
    public C0739v a() {
        String str = this.f42807a;
        str.getClass();
        switch (str) {
            case "urn:scte:scte35:2014:bin":
                return f42806h;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return f42805g;
            default:
                return null;
        }
    }

    @Override // D1.H.a
    public byte[] c() {
        if (a() != null) {
            return this.f42811e;
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.f42809c == aVar.f42809c && this.f42810d == aVar.f42810d && Objects.equals(this.f42807a, aVar.f42807a) && Objects.equals(this.f42808b, aVar.f42808b) && Arrays.equals(this.f42811e, aVar.f42811e)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.f42812f == 0) {
            String str = this.f42807a;
            int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f42808b;
            int iHashCode2 = str2 != null ? str2.hashCode() : 0;
            long j10 = this.f42809c;
            int i10 = (((iHashCode + iHashCode2) * 31) + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.f42810d;
            this.f42812f = ((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31) + Arrays.hashCode(this.f42811e);
        }
        return this.f42812f;
    }

    public String toString() {
        return "EMSG: scheme=" + this.f42807a + ", id=" + this.f42810d + ", durationMs=" + this.f42809c + ", value=" + this.f42808b;
    }
}
