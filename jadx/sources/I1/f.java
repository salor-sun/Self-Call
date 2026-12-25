package I1;

import D1.InterfaceC0730l;
import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface f extends InterfaceC0730l {

    public interface a {
        f a();
    }

    void close();

    Uri f();

    long g(n nVar);

    default Map h() {
        return Collections.EMPTY_MAP;
    }

    void i(B b10);
}
