.class public final Lq3/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lq3/q;


# instance fields
.field private final a:Le3/r;

.field private final b:Lw3/A;

.field private final c:Lw3/m;


# direct methods
.method public constructor <init>(Le3/r;Lw3/A;Lw3/s;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lq3/a;->a:Le3/r;

    .line 5
    .line 6
    iput-object p2, p0, Lq3/a;->b:Lw3/A;

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    invoke-static {p1}, Lw3/n;->a(Lw3/s;)Lw3/m;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, Lq3/a;->c:Lw3/m;

    .line 14
    .line 15
    return-void
.end method

.method private final f(Lq3/f;)Landroidx/lifecycle/k;
    .locals 0

    .line 1
    invoke-virtual {p1}, Lq3/f;->y()Lu3/a;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lq3/f;->c()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-static {p1}, Lw3/d;->e(Landroid/content/Context;)Landroidx/lifecycle/k;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method private final g(Lq3/f;Lr3/f;)Z
    .locals 4

    .line 1
    invoke-static {p1}, Lq3/i;->l(Lq3/f;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    const/4 v2, 0x0

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    invoke-static {}, Lw3/F;->e()[Landroid/graphics/Bitmap$Config;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {p1}, Lq3/i;->f(Lq3/f;)Landroid/graphics/Bitmap$Config;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    invoke-static {v0, v3}, LNa/n;->M([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move v0, v2

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    :goto_0
    move v0, v1

    .line 31
    :goto_1
    invoke-static {p1}, Lq3/i;->f(Lq3/f;)Landroid/graphics/Bitmap$Config;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    invoke-static {v3}, Lw3/b;->d(Landroid/graphics/Bitmap$Config;)Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-eqz v3, :cond_3

    .line 40
    .line 41
    invoke-static {p1}, Lq3/i;->f(Lq3/f;)Landroid/graphics/Bitmap$Config;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-direct {p0, p1, v3}, Lq3/a;->i(Lq3/f;Landroid/graphics/Bitmap$Config;)Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    if-eqz p1, :cond_2

    .line 50
    .line 51
    iget-object p1, p0, Lq3/a;->c:Lw3/m;

    .line 52
    .line 53
    invoke-interface {p1, p2}, Lw3/m;->b(Lr3/f;)Z

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    if-eqz p1, :cond_2

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_2
    move p1, v2

    .line 61
    goto :goto_3

    .line 62
    :cond_3
    :goto_2
    move p1, v1

    .line 63
    :goto_3
    if-eqz v0, :cond_4

    .line 64
    .line 65
    if-eqz p1, :cond_4

    .line 66
    .line 67
    return v1

    .line 68
    :cond_4
    return v2
.end method

.method private final h(Lq3/o;)Z
    .locals 0

    .line 1
    invoke-static {p1}, Lq3/i;->g(Lq3/o;)Landroid/graphics/Bitmap$Config;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, Lw3/b;->d(Landroid/graphics/Bitmap$Config;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_1

    .line 10
    .line 11
    iget-object p1, p0, Lq3/a;->c:Lw3/m;

    .line 12
    .line 13
    invoke-interface {p1}, Lw3/m;->a()Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p1, 0x0

    .line 21
    return p1

    .line 22
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 23
    return p1
.end method

.method private final i(Lq3/f;Landroid/graphics/Bitmap$Config;)Z
    .locals 1

    .line 1
    invoke-static {p2}, Lw3/b;->d(Landroid/graphics/Bitmap$Config;)Z

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    const/4 v0, 0x1

    .line 6
    if-nez p2, :cond_0

    .line 7
    .line 8
    return v0

    .line 9
    :cond_0
    invoke-static {p1}, Lq3/i;->b(Lq3/f;)Z

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    if-nez p2, :cond_1

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    return p1

    .line 17
    :cond_1
    invoke-virtual {p1}, Lq3/f;->y()Lu3/a;

    .line 18
    .line 19
    .line 20
    return v0
.end method

.method private final j(Lq3/f;Lr3/f;)Le3/l;
    .locals 4

    .line 1
    invoke-static {p1}, Lq3/i;->f(Lq3/f;)Landroid/graphics/Bitmap$Config;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p1}, Lq3/i;->d(Lq3/f;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-direct {p0, p1, p2}, Lq3/a;->g(Lq3/f;Lr3/f;)Z

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    if-nez p2, :cond_0

    .line 14
    .line 15
    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 16
    .line 17
    :cond_0
    if-eqz v1, :cond_1

    .line 18
    .line 19
    invoke-static {p1}, Lq3/i;->l(Lq3/f;)Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    if-eqz p2, :cond_1

    .line 28
    .line 29
    sget-object p2, Landroid/graphics/Bitmap$Config;->ALPHA_8:Landroid/graphics/Bitmap$Config;

    .line 30
    .line 31
    if-eq v0, p2, :cond_1

    .line 32
    .line 33
    const/4 p2, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 p2, 0x0

    .line 36
    :goto_0
    new-instance v1, Le3/l$a;

    .line 37
    .line 38
    invoke-virtual {p1}, Lq3/f;->g()Lq3/f$b;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v2}, Lq3/f$b;->f()Le3/l;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-virtual {v2}, Le3/l;->b()Ljava/util/Map;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-virtual {p1}, Lq3/f;->k()Le3/l;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    invoke-virtual {v3}, Le3/l;->b()Ljava/util/Map;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    invoke-static {v2, v3}, LNa/O;->o(Ljava/util/Map;Ljava/util/Map;)Ljava/util/Map;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-direct {v1, v2}, Le3/l$a;-><init>(Ljava/util/Map;)V

    .line 63
    .line 64
    .line 65
    invoke-static {p1}, Lq3/i;->f(Lq3/f;)Landroid/graphics/Bitmap$Config;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    if-eq v0, v2, :cond_2

    .line 70
    .line 71
    sget-object v2, Le3/l$c;->b:Le3/l$c$a;

    .line 72
    .line 73
    invoke-static {v2}, Lq3/i;->h(Le3/l$c$a;)Le3/l$c;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    invoke-virtual {v1, v2, v0}, Le3/l$a;->b(Le3/l$c;Ljava/lang/Object;)Le3/l$a;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    :cond_2
    invoke-static {p1}, Lq3/i;->d(Lq3/f;)Z

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    if-eq p2, p1, :cond_3

    .line 86
    .line 87
    sget-object p1, Le3/l$c;->b:Le3/l$c$a;

    .line 88
    .line 89
    invoke-static {p1}, Lq3/i;->c(Le3/l$c$a;)Le3/l$c;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    invoke-virtual {v1, p1, p2}, Le3/l$a;->b(Le3/l$c;Ljava/lang/Object;)Le3/l$a;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    :cond_3
    invoke-virtual {v1}, Le3/l$a;->a()Le3/l;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    return-object p1
.end method

.method private final k(Lq3/f;Lr3/h;)Lr3/c;
    .locals 1

    .line 1
    invoke-virtual {p1}, Lq3/f;->h()Lq3/f$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lq3/f$c;->m()Lr3/h;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    sget-object v0, Lr3/h;->b:Lr3/h;

    .line 12
    .line 13
    invoke-static {p2, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    if-eqz p2, :cond_0

    .line 18
    .line 19
    sget-object p1, Lr3/c;->r:Lr3/c;

    .line 20
    .line 21
    return-object p1

    .line 22
    :cond_0
    invoke-virtual {p1}, Lq3/f;->y()Lu3/a;

    .line 23
    .line 24
    .line 25
    sget-object p1, Lr3/c;->q:Lr3/c;

    .line 26
    .line 27
    return-object p1
.end method

.method private final l(Lq3/f;)Lr3/e;
    .locals 0

    .line 1
    invoke-virtual {p1}, Lq3/f;->y()Lu3/a;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lq3/f;->w()Lr3/e;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

.method private final m(Lq3/f;)Lr3/h;
    .locals 0

    .line 1
    invoke-virtual {p1}, Lq3/f;->y()Lu3/a;

    .line 2
    .line 3
    .line 4
    sget-object p1, Lr3/h;->b:Lr3/h;

    .line 5
    .line 6
    return-object p1
.end method


# virtual methods
.method public a(Lq3/f;Ll3/d$c;)Z
    .locals 1

    .line 1
    invoke-virtual {p2}, Ll3/d$c;->b()Le3/n;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    instance-of v0, p2, Le3/a;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast p2, Le3/a;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p2, 0x0

    .line 13
    :goto_0
    if-nez p2, :cond_1

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    return p1

    .line 17
    :cond_1
    invoke-virtual {p2}, Le3/a;->d()Landroid/graphics/Bitmap;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    invoke-static {p2}, Lw3/b;->c(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap$Config;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-direct {p0, p1, p2}, Lq3/a;->i(Lq3/f;Landroid/graphics/Bitmap$Config;)Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    return p1
.end method

.method public b(Lq3/f;Lxc/w0;Z)Lq3/p;
    .locals 1

    .line 1
    invoke-virtual {p1}, Lq3/f;->y()Lu3/a;

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lq3/i;->j(Lq3/f;)Landroidx/lifecycle/k;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    if-eqz p3, :cond_0

    .line 11
    .line 12
    invoke-direct {p0, p1}, Lq3/a;->f(Lq3/f;)Landroidx/lifecycle/k;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :cond_1
    :goto_0
    if-eqz v0, :cond_2

    .line 19
    .line 20
    new-instance p1, Lq3/k;

    .line 21
    .line 22
    invoke-direct {p1, v0, p2}, Lq3/k;-><init>(Landroidx/lifecycle/k;Lxc/w0;)V

    .line 23
    .line 24
    .line 25
    return-object p1

    .line 26
    :cond_2
    invoke-static {p2}, Lq3/b;->f(Lxc/w0;)Lxc/w0;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-static {p1}, Lq3/b;->e(Lxc/w0;)Lq3/b;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    return-object p1
.end method

.method public c(Lq3/o;)Lq3/o;
    .locals 15

    .line 1
    invoke-virtual/range {p1 .. p1}, Lq3/o;->f()Le3/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct/range {p0 .. p1}, Lq3/a;->h(Lq3/o;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Le3/l;->d()Le3/l$a;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sget-object v1, Le3/l$c;->b:Le3/l$c$a;

    .line 16
    .line 17
    invoke-static {v1}, Lq3/i;->h(Le3/l$c$a;)Le3/l$c;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 22
    .line 23
    invoke-virtual {v0, v1, v2}, Le3/l$a;->b(Le3/l$c;Ljava/lang/Object;)Le3/l$a;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, Le3/l$a;->a()Le3/l;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const/4 v1, 0x1

    .line 32
    :goto_0
    move-object v12, v0

    .line 33
    goto :goto_1

    .line 34
    :cond_0
    const/4 v1, 0x0

    .line 35
    goto :goto_0

    .line 36
    :goto_1
    if-eqz v1, :cond_1

    .line 37
    .line 38
    const/16 v13, 0x1ff

    .line 39
    .line 40
    const/4 v14, 0x0

    .line 41
    const/4 v3, 0x0

    .line 42
    const/4 v4, 0x0

    .line 43
    const/4 v5, 0x0

    .line 44
    const/4 v6, 0x0

    .line 45
    const/4 v7, 0x0

    .line 46
    const/4 v8, 0x0

    .line 47
    const/4 v9, 0x0

    .line 48
    const/4 v10, 0x0

    .line 49
    const/4 v11, 0x0

    .line 50
    move-object/from16 v2, p1

    .line 51
    .line 52
    invoke-static/range {v2 .. v14}, Lq3/o;->b(Lq3/o;Landroid/content/Context;Lr3/f;Lr3/e;Lr3/c;Ljava/lang/String;LWc/o;Lq3/c;Lq3/c;Lq3/c;Le3/l;ILjava/lang/Object;)Lq3/o;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    return-object v0

    .line 57
    :cond_1
    return-object p1
.end method

.method public d(Lq3/f;)Lq3/f;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-static {p1, v0, v1, v0}, Lq3/f;->A(Lq3/f;Landroid/content/Context;ILjava/lang/Object;)Lq3/f$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lq3/a;->a:Le3/r;

    .line 8
    .line 9
    invoke-interface {v1}, Le3/r;->b()Lq3/f$b;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0, v1}, Lq3/f$a;->c(Lq3/f$b;)Lq3/f$a;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p1}, Lq3/f;->h()Lq3/f$c;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1}, Lq3/f$c;->m()Lr3/h;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    if-nez v1, :cond_0

    .line 26
    .line 27
    invoke-direct {p0, p1}, Lq3/a;->m(Lq3/f;)Lr3/h;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v0, v1}, Lq3/f$a;->g(Lr3/h;)Lq3/f$a;

    .line 32
    .line 33
    .line 34
    :cond_0
    invoke-virtual {p1}, Lq3/f;->h()Lq3/f$c;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v2}, Lq3/f$c;->l()Lr3/e;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    if-nez v2, :cond_1

    .line 43
    .line 44
    invoke-direct {p0, p1}, Lq3/a;->l(Lq3/f;)Lr3/e;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-virtual {v0, v2}, Lq3/f$a;->f(Lr3/e;)Lq3/f$a;

    .line 49
    .line 50
    .line 51
    :cond_1
    invoke-virtual {p1}, Lq3/f;->h()Lq3/f$c;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-virtual {v2}, Lq3/f$c;->k()Lr3/c;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    if-nez v2, :cond_2

    .line 60
    .line 61
    invoke-direct {p0, p1, v1}, Lq3/a;->k(Lq3/f;Lr3/h;)Lr3/c;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {v0, p1}, Lq3/f$a;->e(Lr3/c;)Lq3/f$a;

    .line 66
    .line 67
    .line 68
    :cond_2
    invoke-virtual {v0}, Lq3/f$a;->a()Lq3/f;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    return-object p1
.end method

.method public e(Lq3/f;Lr3/f;)Lq3/o;
    .locals 11

    .line 1
    new-instance v0, Lq3/o;

    .line 2
    .line 3
    invoke-virtual {p1}, Lq3/f;->c()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p1}, Lq3/f;->w()Lr3/e;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    invoke-virtual {p1}, Lq3/f;->v()Lr3/c;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    invoke-virtual {p1}, Lq3/f;->i()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    invoke-virtual {p1}, Lq3/f;->n()LWc/o;

    .line 20
    .line 21
    .line 22
    move-result-object v6

    .line 23
    invoke-virtual {p1}, Lq3/f;->s()Lq3/c;

    .line 24
    .line 25
    .line 26
    move-result-object v7

    .line 27
    invoke-virtual {p1}, Lq3/f;->j()Lq3/c;

    .line 28
    .line 29
    .line 30
    move-result-object v8

    .line 31
    invoke-virtual {p1}, Lq3/f;->t()Lq3/c;

    .line 32
    .line 33
    .line 34
    move-result-object v9

    .line 35
    invoke-direct {p0, p1, p2}, Lq3/a;->j(Lq3/f;Lr3/f;)Le3/l;

    .line 36
    .line 37
    .line 38
    move-result-object v10

    .line 39
    move-object v2, p2

    .line 40
    invoke-direct/range {v0 .. v10}, Lq3/o;-><init>(Landroid/content/Context;Lr3/f;Lr3/e;Lr3/c;Ljava/lang/String;LWc/o;Lq3/c;Lq3/c;Lq3/c;Le3/l;)V

    .line 41
    .line 42
    .line 43
    return-object v0
.end method
