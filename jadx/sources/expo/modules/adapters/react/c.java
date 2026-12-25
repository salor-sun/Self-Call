package expo.modules.adapters.react;

import com.facebook.react.P;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p067e9.d;

/* JADX INFO: loaded from: classes2.dex */
public class c implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Collection f34804a = new ArrayList();

    public void a(P p10) {
        this.f34804a.add(p10);
    }

    public Collection b() {
        return this.f34804a;
    }

    @Override // p067e9.d
    public List e() {
        return Collections.singletonList(c.class);
    }
}
