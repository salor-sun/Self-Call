.class public final LC9/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD3/j;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;LD3/h;)Z
    .locals 0

    .line 1
    check-cast p1, Ljava/io/InputStream;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LC9/a;->d(Ljava/io/InputStream;LD3/h;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public bridge synthetic b(Ljava/lang/Object;IILD3/h;)LF3/v;
    .locals 0

    .line 1
    check-cast p1, Ljava/io/InputStream;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, LC9/a;->c(Ljava/io/InputStream;IILD3/h;)LF3/v;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public c(Ljava/io/InputStream;IILD3/h;)LF3/v;
    .locals 3

    .line 1
    const-string v0, "source"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "options"

    .line 7
    .line 8
    invoke-static {p4, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    :try_start_0
    invoke-static {p1}, Lb4/g;->l(Ljava/io/InputStream;)Lb4/g;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const-string p4, "getFromInputStream(...)"

    .line 16
    .line 17
    invoke-static {p1, p4}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1}, Lb4/g;->g()Landroid/graphics/RectF;

    .line 21
    .line 22
    .line 23
    move-result-object p4

    .line 24
    if-nez p4, :cond_2

    .line 25
    .line 26
    invoke-virtual {p1}, Lb4/g;->h()F

    .line 27
    .line 28
    .line 29
    move-result p4

    .line 30
    invoke-virtual {p1}, Lb4/g;->f()F

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    const/high16 v1, -0x40800000    # -1.0f

    .line 35
    .line 36
    cmpg-float v2, p4, v1

    .line 37
    .line 38
    if-nez v2, :cond_0

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    cmpg-float v1, v0, v1

    .line 42
    .line 43
    if-nez v1, :cond_1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    const/4 v1, 0x0

    .line 47
    invoke-virtual {p1, v1, v1, p4, v0}, Lb4/g;->w(FFFF)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :catch_0
    move-exception p1

    .line 52
    goto :goto_1

    .line 53
    :cond_2
    :goto_0
    int-to-float p2, p2

    .line 54
    invoke-virtual {p1, p2}, Lb4/g;->x(F)V

    .line 55
    .line 56
    .line 57
    int-to-float p2, p3

    .line 58
    invoke-virtual {p1, p2}, Lb4/g;->u(F)V

    .line 59
    .line 60
    .line 61
    new-instance p2, LL3/g;

    .line 62
    .line 63
    invoke-direct {p2, p1}, LL3/g;-><init>(Ljava/lang/Object;)V
    :try_end_0
    .catch Lb4/j; {:try_start_0 .. :try_end_0} :catch_0

    .line 64
    .line 65
    .line 66
    return-object p2

    .line 67
    :goto_1
    new-instance p2, Ljava/io/IOException;

    .line 68
    .line 69
    const-string p3, "Cannot load SVG from stream"

    .line 70
    .line 71
    invoke-direct {p2, p3, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 72
    .line 73
    .line 74
    throw p2
.end method

.method public d(Ljava/io/InputStream;LD3/h;)Z
    .locals 1

    .line 1
    const-string v0, "source"

    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "options"

    invoke-static {p2, p1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x1

    return p1
.end method
