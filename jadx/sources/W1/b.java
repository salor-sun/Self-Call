package W1;

import android.net.Uri;
import java.io.InputStream;
import java.util.List;
import p046d2.o;

/* JADX INFO: loaded from: classes.dex */
public final class b implements o.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o.a f18194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f18195b;

    public b(o.a aVar, List list) {
        this.f18194a = aVar;
        this.f18195b = list;
    }

    @Override // d2.o.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a a(Uri uri, InputStream inputStream) {
        a aVar = (a) this.f18194a.a(uri, inputStream);
        List list = this.f18195b;
        return (list == null || list.isEmpty()) ? aVar : (a) aVar.a(this.f18195b);
    }
}
