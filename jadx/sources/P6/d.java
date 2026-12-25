package P6;

import com.github.penfeizhou.animation.gif.io.GifReader;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class d extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f12835a = new ArrayList();

    @Override // P6.b
    public void a(GifReader gifReader) {
        while (true) {
            e eVarC = e.c(gifReader);
            if (eVarC.b()) {
                return;
            } else {
                this.f12835a.add(eVarC);
            }
        }
    }
}
