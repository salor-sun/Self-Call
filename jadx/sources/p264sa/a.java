package p264sa;

import android.database.Cursor;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: sa.a$a, reason: collision with other inner class name */
    public static final class C0577a implements Iterable, p040cb.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Cursor f43033q;

        /* JADX INFO: renamed from: sa.a$a$a, reason: collision with other inner class name */
        public static final class C0578a implements Iterator, p040cb.a {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private boolean f43034q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            private boolean f43035r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ Cursor f43036s;

            C0578a(Cursor cursor) {
                this.f43036s = cursor;
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Cursor next() {
                if (!this.f43034q && !this.f43036s.moveToNext()) {
                    throw new NoSuchElementException();
                }
                this.f43034q = false;
                return this.f43036s;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                if (!this.f43034q) {
                    this.f43035r = this.f43036s.moveToNext();
                    this.f43034q = true;
                }
                return this.f43035r;
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }
        }

        C0577a(Cursor cursor) {
            this.f43033q = cursor;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return new C0578a(this.f43033q);
        }
    }

    public static final Iterable a(Cursor cursor) {
        n.g(cursor, "<this>");
        return new C0577a(cursor);
    }
}
