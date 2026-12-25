package P6;

import com.github.penfeizhou.animation.gif.io.GifReader;

/* JADX INFO: loaded from: classes2.dex */
public class e implements b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f12836c = new e(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f12837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f12838b;

    public e(int i10) {
        this.f12837a = i10;
    }

    public static e c(GifReader gifReader) {
        int iPeek = gifReader.peek() & 255;
        if (iPeek == 0) {
            return f12836c;
        }
        e eVar = new e(iPeek);
        eVar.f12838b = gifReader.position();
        eVar.a(gifReader);
        return eVar;
    }

    @Override // P6.b
    public void a(GifReader gifReader) {
        gifReader.skip(this.f12837a);
    }

    public boolean b() {
        return this == f12836c;
    }
}
