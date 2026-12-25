package p315w5;

import p006a5.c;
import p026bb.n;
import p133j5.z;

/* JADX INFO: loaded from: classes.dex */
public final class f implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f44943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f44944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f44945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f44946d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f44947e;

    public f(int i10, boolean z10, d dVar, Integer num, boolean z11) {
        this.f44943a = i10;
        this.f44944b = z10;
        this.f44945c = dVar;
        this.f44946d = num;
        this.f44947e = z11;
    }

    private final c a(c cVar, boolean z10) {
        d dVar = this.f44945c;
        if (dVar != null) {
            return dVar.createImageTranscoder(cVar, z10);
        }
        return null;
    }

    private final c b(c cVar, boolean z10) {
        Integer num = this.f44946d;
        if (num == null) {
            return null;
        }
        if (num != null && num.intValue() == 0) {
            return c(cVar, z10);
        }
        if (num == null || num.intValue() != 1) {
            throw new IllegalArgumentException("Invalid ImageTranscoderType");
        }
        return d(cVar, z10);
    }

    private final c c(c cVar, boolean z10) {
        return com.facebook.imagepipeline.nativecode.c.a(this.f44943a, this.f44944b, this.f44947e).createImageTranscoder(cVar, z10);
    }

    private final c d(c cVar, boolean z10) {
        c cVarCreateImageTranscoder = new h(this.f44943a).createImageTranscoder(cVar, z10);
        n.f(cVarCreateImageTranscoder, "createImageTranscoder(...)");
        return cVarCreateImageTranscoder;
    }

    @Override // p315w5.d
    public c createImageTranscoder(c cVar, boolean z10) {
        n.g(cVar, "imageFormat");
        c cVarA = a(cVar, z10);
        if (cVarA == null) {
            cVarA = b(cVar, z10);
        }
        if (cVarA == null && z.a()) {
            cVarA = c(cVar, z10);
        }
        return cVarA == null ? d(cVar, z10) : cVarA;
    }
}
