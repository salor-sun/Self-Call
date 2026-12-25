package p009a8;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c implements m {

    static abstract class a extends c {
        a() {
        }

        @Override // p009a8.m
        public /* bridge */ /* synthetic */ boolean apply(Object obj) {
            return super.b((Character) obj);
        }
    }

    private static final class b extends a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final char f19961q;

        b(char c10) {
            this.f19961q = c10;
        }

        @Override // p009a8.c
        public boolean e(char c10) {
            return c10 == this.f19961q;
        }

        public String toString() {
            return "CharMatcher.is('" + c.g(this.f19961q) + "')";
        }
    }

    /* JADX INFO: renamed from: a8.c$c, reason: collision with other inner class name */
    static abstract class AbstractC0288c extends a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final String f19962q;

        AbstractC0288c(String str) {
            this.f19962q = (String) l.j(str);
        }

        public final String toString() {
            return this.f19962q;
        }
    }

    private static final class d extends AbstractC0288c {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        static final c f19963r = new d();

        private d() {
            super("CharMatcher.none()");
        }

        @Override // p009a8.c
        public int c(CharSequence charSequence, int i10) {
            l.l(i10, charSequence.length());
            return -1;
        }

        @Override // p009a8.c
        public boolean e(char c10) {
            return false;
        }
    }

    protected c() {
    }

    public static c d(char c10) {
        return new b(c10);
    }

    public static c f() {
        return d.f19963r;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String g(char c10) {
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        for (int i10 = 0; i10 < 4; i10++) {
            cArr[5 - i10] = "0123456789ABCDEF".charAt(c10 & 15);
            c10 = (char) (c10 >> 4);
        }
        return String.copyValueOf(cArr);
    }

    public boolean b(Character ch) {
        return e(ch.charValue());
    }

    public int c(CharSequence charSequence, int i10) {
        int length = charSequence.length();
        l.l(i10, length);
        while (i10 < length) {
            if (e(charSequence.charAt(i10))) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public abstract boolean e(char c10);
}
