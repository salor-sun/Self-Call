package p224pc;

import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p040cb.a;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c implements Iterable, a {
    public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract int a();

    public abstract void b(int i10, Object obj);

    public abstract Object get(int i10);

    @Override // java.lang.Iterable
    public abstract Iterator iterator();

    private c() {
    }
}
