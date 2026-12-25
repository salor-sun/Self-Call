package p178m8;

import java.io.IOException;
import java.io.Writer;
import java.util.Objects;
import p150k8.f;
import p262s8.c;

/* JADX INFO: loaded from: classes2.dex */
public abstract class m {
    public static void a(f fVar, c cVar) {
        p192n8.m.f39801V.d(cVar, fVar);
    }

    public static Writer b(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new b(appendable);
    }

    private static final class b extends Writer {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Appendable f39455q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final a f39456r = new a();

        private static class a implements CharSequence {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private char[] f39457q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            private String f39458r;

            private a() {
            }

            void a(char[] cArr) {
                this.f39457q = cArr;
                this.f39458r = null;
            }

            @Override // java.lang.CharSequence
            public char charAt(int i10) {
                return this.f39457q[i10];
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.f39457q.length;
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int i10, int i11) {
                return new String(this.f39457q, i10, i11 - i10);
            }

            @Override // java.lang.CharSequence
            public String toString() {
                if (this.f39458r == null) {
                    this.f39458r = new String(this.f39457q);
                }
                return this.f39458r;
            }
        }

        b(Appendable appendable) {
            this.f39455q = appendable;
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i10, int i11) throws IOException {
            this.f39456r.a(cArr);
            this.f39455q.append(this.f39456r, i10, i11 + i10);
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(CharSequence charSequence) throws IOException {
            this.f39455q.append(charSequence);
            return this;
        }

        @Override // java.io.Writer
        public void write(int i10) throws IOException {
            this.f39455q.append((char) i10);
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(CharSequence charSequence, int i10, int i11) throws IOException {
            this.f39455q.append(charSequence, i10, i11);
            return this;
        }

        @Override // java.io.Writer
        public void write(String str, int i10, int i11) throws IOException {
            Objects.requireNonNull(str);
            this.f39455q.append(str, i10, i11 + i10);
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }
    }
}
