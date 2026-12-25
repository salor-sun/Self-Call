package p352z0;

import java.text.CharacterIterator;

/* JADX INFO: loaded from: classes.dex */
public final class C implements CharacterIterator {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final CharSequence f45774q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f45775r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f45776s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f45777t;

    public C(CharSequence charSequence, int i10, int i11) {
        this.f45774q = charSequence;
        this.f45775r = i10;
        this.f45776s = i11;
        this.f45777t = i10;
    }

    @Override // java.text.CharacterIterator
    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.text.CharacterIterator
    public char current() {
        int i10 = this.f45777t;
        if (i10 == this.f45776s) {
            return (char) 65535;
        }
        return this.f45774q.charAt(i10);
    }

    @Override // java.text.CharacterIterator
    public char first() {
        this.f45777t = this.f45775r;
        return current();
    }

    @Override // java.text.CharacterIterator
    public int getBeginIndex() {
        return this.f45775r;
    }

    @Override // java.text.CharacterIterator
    public int getEndIndex() {
        return this.f45776s;
    }

    @Override // java.text.CharacterIterator
    public int getIndex() {
        return this.f45777t;
    }

    @Override // java.text.CharacterIterator
    public char last() {
        int i10 = this.f45775r;
        int i11 = this.f45776s;
        if (i10 == i11) {
            this.f45777t = i11;
            return (char) 65535;
        }
        int i12 = i11 - 1;
        this.f45777t = i12;
        return this.f45774q.charAt(i12);
    }

    @Override // java.text.CharacterIterator
    public char next() {
        int i10 = this.f45777t + 1;
        this.f45777t = i10;
        int i11 = this.f45776s;
        if (i10 < i11) {
            return this.f45774q.charAt(i10);
        }
        this.f45777t = i11;
        return (char) 65535;
    }

    @Override // java.text.CharacterIterator
    public char previous() {
        int i10 = this.f45777t;
        if (i10 <= this.f45775r) {
            return (char) 65535;
        }
        int i11 = i10 - 1;
        this.f45777t = i11;
        return this.f45774q.charAt(i11);
    }

    @Override // java.text.CharacterIterator
    public char setIndex(int i10) {
        int i11 = this.f45775r;
        if (i10 > this.f45776s || i11 > i10) {
            throw new IllegalArgumentException("invalid position");
        }
        this.f45777t = i10;
        return current();
    }
}
