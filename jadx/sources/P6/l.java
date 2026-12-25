package P6;

import com.github.penfeizhou.animation.gif.io.GifReader;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class l extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f12862a = new ArrayList();

    @Override // P6.b
    public void a(GifReader gifReader) {
        gifReader.peek();
        gifReader.readUInt16();
        gifReader.readUInt16();
        gifReader.readUInt16();
        gifReader.readUInt16();
        gifReader.peek();
        gifReader.peek();
        gifReader.peek();
        gifReader.peek();
        while (true) {
            e eVarC = e.c(gifReader);
            if (eVarC.b()) {
                return;
            } else {
                this.f12862a.add(eVarC);
            }
        }
    }
}
