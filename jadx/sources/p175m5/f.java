package p175m5;

import java.io.IOException;
import java.io.InputStream;
import p132j4.b;
import p132j4.k;
import p132j4.p;
import p174m4.a;
import p174m4.g;
import p244r4.d;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f39338g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a f39339h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f39334c = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f39333b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f39335d = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f39337f = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f39336e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f39332a = 0;

    public f(a aVar) {
        this.f39339h = (a) k.g(aVar);
    }

    private boolean a(InputStream inputStream) throws Throwable {
        int i10;
        int i11 = this.f39336e;
        while (this.f39332a != 6 && (i10 = inputStream.read()) != -1) {
            try {
                int i12 = this.f39334c;
                this.f39334c = i12 + 1;
                if (this.f39338g) {
                    this.f39332a = 6;
                    this.f39338g = false;
                    return false;
                }
                int i13 = this.f39332a;
                if (i13 != 0) {
                    if (i13 != 1) {
                        if (i13 != 2) {
                            if (i13 != 3) {
                                if (i13 == 4) {
                                    this.f39332a = 5;
                                } else if (i13 != 5) {
                                    k.i(false);
                                } else {
                                    int i14 = ((this.f39333b << 8) + i10) - 2;
                                    d.a(inputStream, i14);
                                    this.f39334c += i14;
                                    this.f39332a = 2;
                                }
                            } else if (i10 == 255) {
                                this.f39332a = 3;
                            } else if (i10 == 0) {
                                this.f39332a = 2;
                            } else if (i10 == 217) {
                                this.f39338g = true;
                                f(i12 - 1);
                                this.f39332a = 2;
                            } else {
                                if (i10 == 218) {
                                    f(i12 - 1);
                                }
                                if (b(i10)) {
                                    this.f39332a = 4;
                                } else {
                                    this.f39332a = 2;
                                }
                            }
                        } else if (i10 == 255) {
                            this.f39332a = 3;
                        }
                    } else if (i10 == 216) {
                        this.f39332a = 2;
                    } else {
                        this.f39332a = 6;
                    }
                } else if (i10 == 255) {
                    this.f39332a = 1;
                } else {
                    this.f39332a = 6;
                }
                this.f39333b = i10;
            } catch (IOException e10) {
                p.a(e10);
            }
        }
        return (this.f39332a == 6 || this.f39336e == i11) ? false : true;
    }

    private static boolean b(int i10) {
        if (i10 == 1) {
            return false;
        }
        return ((i10 >= 208 && i10 <= 215) || i10 == 217 || i10 == 216) ? false : true;
    }

    private void f(int i10) {
        int i11 = this.f39335d;
        if (i11 > 0) {
            this.f39337f = i10;
        }
        this.f39335d = i11 + 1;
        this.f39336e = i11;
    }

    public int c() {
        return this.f39337f;
    }

    public int d() {
        return this.f39336e;
    }

    public boolean e() {
        return this.f39338g;
    }

    public boolean g(p203o5.k kVar) {
        if (this.f39332a == 6 || kVar.M() <= this.f39334c) {
            return false;
        }
        g gVar = new g(kVar.E(), (byte[]) this.f39339h.get(16384), this.f39339h);
        try {
            d.a(gVar, this.f39334c);
            return a(gVar);
        } catch (IOException e10) {
            p.a(e10);
            return false;
        } finally {
            b.b(gVar);
        }
    }
}
