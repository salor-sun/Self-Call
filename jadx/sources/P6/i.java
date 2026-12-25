package P6;

import com.github.penfeizhou.animation.gif.io.GifReader;

/* JADX INFO: loaded from: classes2.dex */
public class i extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f12845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte f12846b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12847c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12848d;

    @Override // P6.b
    public void a(GifReader gifReader) throws h.a {
        this.f12845a = gifReader.peek() & 255;
        this.f12846b = gifReader.peek();
        this.f12847c = gifReader.readUInt16();
        this.f12848d = gifReader.peek() & 255;
        if (gifReader.peek() != 0) {
            throw new h.a();
        }
    }

    public int c() {
        return (this.f12846b >> 2) & 7;
    }

    public boolean d() {
        return (this.f12846b & 1) == 1;
    }
}
