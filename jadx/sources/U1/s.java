package U1;

import android.media.MediaCodec;

/* JADX INFO: loaded from: classes.dex */
public class s extends K1.e {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final t f17322q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final String f17323r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f17324s;

    public s(Throwable th, t tVar) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Decoder failed: ");
        sb2.append(tVar == null ? null : tVar.f17325a);
        super(sb2.toString(), th);
        this.f17322q = tVar;
        this.f17323r = th instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) th).getDiagnosticInfo() : null;
        this.f17324s = a(th);
    }

    private static int a(Throwable th) {
        if (th instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) th).getErrorCode();
        }
        return 0;
    }
}
