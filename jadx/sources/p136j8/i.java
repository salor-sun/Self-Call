package p136j8;

import java.io.IOException;
import p094g8.b;
import p094g8.c;
import p094g8.g;

/* JADX INFO: loaded from: classes2.dex */
class i implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f38392a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f38393b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f38394c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f38395d;

    i(f fVar) {
        this.f38395d = fVar;
    }

    private void a() {
        if (this.f38392a) {
            throw new b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f38392a = true;
    }

    @Override // p094g8.g
    public g b(String str) throws IOException {
        a();
        this.f38395d.f(this.f38394c, str, this.f38393b);
        return this;
    }

    void c(c cVar, boolean z10) {
        this.f38392a = false;
        this.f38394c = cVar;
        this.f38393b = z10;
    }

    @Override // p094g8.g
    public g d(boolean z10) {
        a();
        this.f38395d.k(this.f38394c, z10, this.f38393b);
        return this;
    }
}
