package P6;

import com.github.penfeizhou.animation.gif.io.GifReader;

/* JADX INFO: loaded from: classes2.dex */
public class k implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    byte f12859c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte f12860d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    byte f12861e;

    @Override // P6.b
    public void a(GifReader gifReader) {
        this.f12857a = gifReader.readUInt16();
        this.f12858b = gifReader.readUInt16();
        this.f12859c = gifReader.peek();
        this.f12860d = gifReader.peek();
        this.f12861e = gifReader.peek();
    }

    public boolean b() {
        return (this.f12859c & 128) == 128;
    }

    public int c() {
        return 2 << (this.f12859c & 7);
    }
}
