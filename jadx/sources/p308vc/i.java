package p308vc;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
final class i implements Iterator, p040cb.a {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final a f44831v = new a(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final CharSequence f44832q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f44833r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f44834s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f44835t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f44836u;

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public i(CharSequence charSequence) {
        n.g(charSequence, "string");
        this.f44832q = charSequence;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f44833r = 0;
        int i10 = this.f44835t;
        int i11 = this.f44834s;
        this.f44834s = this.f44836u + i10;
        return this.f44832q.subSequence(i11, i10).toString();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i10;
        int i11;
        int i12 = this.f44833r;
        if (i12 != 0) {
            return i12 == 1;
        }
        if (this.f44836u < 0) {
            this.f44833r = 2;
            return false;
        }
        int length = this.f44832q.length();
        int length2 = this.f44832q.length();
        for (int i13 = this.f44834s; i13 < length2; i13++) {
            char cCharAt = this.f44832q.charAt(i13);
            if (cCharAt == '\n' || cCharAt == '\r') {
                i10 = (cCharAt == '\r' && (i11 = i13 + 1) < this.f44832q.length() && this.f44832q.charAt(i11) == '\n') ? 2 : 1;
                length = i13;
                this.f44833r = 1;
                this.f44836u = i10;
                this.f44835t = length;
                return true;
            }
        }
        i10 = -1;
        this.f44833r = 1;
        this.f44836u = i10;
        this.f44835t = length;
        return true;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
