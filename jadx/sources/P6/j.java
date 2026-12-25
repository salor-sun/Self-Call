package P6;

import com.github.penfeizhou.animation.gif.io.GifReader;

/* JADX INFO: loaded from: classes2.dex */
public class j implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12852d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f12853e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f12854f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12855g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f12856h;

    @Override // P6.b
    public void a(GifReader gifReader) {
        this.f12849a = gifReader.readUInt16();
        this.f12850b = gifReader.readUInt16();
        this.f12851c = gifReader.readUInt16();
        this.f12852d = gifReader.readUInt16();
        this.f12853e = gifReader.peek();
        if (c()) {
            c cVar = new c(d());
            this.f12854f = cVar;
            cVar.a(gifReader);
        }
        this.f12855g = gifReader.peek() & 255;
        this.f12856h = gifReader.position();
        while (true) {
            byte bPeek = gifReader.peek();
            if (bPeek == 0) {
                return;
            } else {
                gifReader.skip(bPeek & 255);
            }
        }
    }

    public boolean b() {
        return (this.f12853e & 64) == 64;
    }

    public boolean c() {
        return (this.f12853e & 128) == 128;
    }

    public int d() {
        return 2 << (this.f12853e & 15);
    }
}
