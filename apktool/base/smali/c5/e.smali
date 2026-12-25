.class public Lc5/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc5/d;


# static fields
.field static e:Lc5/c;

.field static f:Lc5/c;


# instance fields
.field private final a:Ld5/b;

.field private final b:Lg5/d;

.field private final c:Z

.field private final d:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "com.facebook.animated.gif.GifImage"

    .line 2
    .line 3
    invoke-static {v0}, Lc5/e;->g(Ljava/lang/String;)Lc5/c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lc5/e;->e:Lc5/c;

    .line 8
    .line 9
    const-string v0, "com.facebook.animated.webp.WebPImage"

    .line 10
    .line 11
    invoke-static {v0}, Lc5/e;->g(Ljava/lang/String;)Lc5/c;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lc5/e;->f:Lc5/c;

    .line 16
    .line 17
    return-void
.end method

.method public constructor <init>(Ld5/b;Lg5/d;Z)V
    .locals 1

    const/4 v0, 0x1

    .line 1
    invoke-direct {p0, p1, p2, p3, v0}, Lc5/e;-><init>(Ld5/b;Lg5/d;ZZ)V

    return-void
.end method

.method public constructor <init>(Ld5/b;Lg5/d;ZZ)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lc5/e;->a:Ld5/b;

    .line 4
    iput-object p2, p0, Lc5/e;->b:Lg5/d;

    .line 5
    iput-boolean p3, p0, Lc5/e;->c:Z

    .line 6
    iput-boolean p4, p0, Lc5/e;->d:Z

    return-void
.end method

.method private c(IILandroid/graphics/Bitmap$Config;)Ln4/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lc5/e;->b:Lg5/d;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lg5/d;->d(IILandroid/graphics/Bitmap$Config;)Ln4/a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Ln4/a;->M()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    check-cast p2, Landroid/graphics/Bitmap;

    .line 12
    .line 13
    const/4 p3, 0x0

    .line 14
    invoke-virtual {p2, p3}, Landroid/graphics/Bitmap;->eraseColor(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, Ln4/a;->M()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    check-cast p2, Landroid/graphics/Bitmap;

    .line 22
    .line 23
    const/4 p3, 0x1

    .line 24
    invoke-virtual {p2, p3}, Landroid/graphics/Bitmap;->setHasAlpha(Z)V

    .line 25
    .line 26
    .line 27
    return-object p1
.end method

.method private d(Lb5/c;Landroid/graphics/Bitmap$Config;I)Ln4/a;
    .locals 3

    .line 1
    invoke-interface {p1}, Lb5/c;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-interface {p1}, Lb5/c;->getHeight()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-direct {p0, v0, v1, p2}, Lc5/e;->c(IILandroid/graphics/Bitmap$Config;)Ln4/a;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    invoke-static {p1}, Lb5/e;->b(Lb5/c;)Lb5/e;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iget-object v0, p0, Lc5/e;->a:Ld5/b;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-interface {v0, p1, v1}, Ld5/b;->a(Lb5/e;Landroid/graphics/Rect;)Lb5/a;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    new-instance v0, Ld5/d;

    .line 25
    .line 26
    iget-boolean v1, p0, Lc5/e;->c:Z

    .line 27
    .line 28
    new-instance v2, Lc5/e$a;

    .line 29
    .line 30
    invoke-direct {v2, p0}, Lc5/e$a;-><init>(Lc5/e;)V

    .line 31
    .line 32
    .line 33
    invoke-direct {v0, p1, v1, v2}, Ld5/d;-><init>(Lb5/a;ZLd5/d$b;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p2}, Ln4/a;->M()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    check-cast p1, Landroid/graphics/Bitmap;

    .line 41
    .line 42
    invoke-virtual {v0, p3, p1}, Ld5/d;->h(ILandroid/graphics/Bitmap;)V

    .line 43
    .line 44
    .line 45
    return-object p2
.end method

.method private e(Lb5/c;Landroid/graphics/Bitmap$Config;)Ljava/util/List;
    .locals 5

    .line 1
    invoke-static {p1}, Lb5/e;->b(Lb5/c;)Lb5/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lc5/e;->a:Ld5/b;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-interface {v0, p1, v1}, Ld5/b;->a(Lb5/e;Landroid/graphics/Rect;)Lb5/a;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    new-instance v0, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-interface {p1}, Lb5/a;->a()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 19
    .line 20
    .line 21
    new-instance v1, Ld5/d;

    .line 22
    .line 23
    iget-boolean v2, p0, Lc5/e;->c:Z

    .line 24
    .line 25
    new-instance v3, Lc5/e$b;

    .line 26
    .line 27
    invoke-direct {v3, p0, v0}, Lc5/e$b;-><init>(Lc5/e;Ljava/util/List;)V

    .line 28
    .line 29
    .line 30
    invoke-direct {v1, p1, v2, v3}, Ld5/d;-><init>(Lb5/a;ZLd5/d$b;)V

    .line 31
    .line 32
    .line 33
    const/4 v2, 0x0

    .line 34
    :goto_0
    invoke-interface {p1}, Lb5/a;->a()I

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    if-ge v2, v3, :cond_0

    .line 39
    .line 40
    invoke-interface {p1}, Lb5/a;->getWidth()I

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    invoke-interface {p1}, Lb5/a;->getHeight()I

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    invoke-direct {p0, v3, v4, p2}, Lc5/e;->c(IILandroid/graphics/Bitmap$Config;)Ln4/a;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    invoke-virtual {v3}, Ln4/a;->M()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    check-cast v4, Landroid/graphics/Bitmap;

    .line 57
    .line 58
    invoke-virtual {v1, v2, v4}, Ld5/d;->h(ILandroid/graphics/Bitmap;)V

    .line 59
    .line 60
    .line 61
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    add-int/lit8 v2, v2, 0x1

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_0
    return-object v0
.end method

.method private f(Ljava/lang/String;Li5/d;Lb5/c;Landroid/graphics/Bitmap$Config;)Lo5/e;
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-boolean v1, p2, Li5/d;->d:Z

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    invoke-interface {p3}, Lb5/c;->a()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    add-int/lit8 v1, v1, -0x1

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    move-object v2, v0

    .line 16
    goto :goto_3

    .line 17
    :cond_0
    move v1, v2

    .line 18
    :goto_0
    iget-boolean v3, p2, Li5/d;->g:Z

    .line 19
    .line 20
    if-eqz v3, :cond_1

    .line 21
    .line 22
    invoke-direct {p0, p3, p4, v1}, Lc5/e;->d(Lb5/c;Landroid/graphics/Bitmap$Config;I)Ln4/a;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    sget-object p2, Lo5/o;->d:Lo5/p;

    .line 27
    .line 28
    invoke-static {p1, p2, v2}, Lo5/f;->r(Ln4/a;Lo5/p;I)Lo5/f;

    .line 29
    .line 30
    .line 31
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    invoke-static {v0}, Ln4/a;->E(Ln4/a;)V

    .line 33
    .line 34
    .line 35
    invoke-static {v0}, Ln4/a;->B(Ljava/lang/Iterable;)V

    .line 36
    .line 37
    .line 38
    return-object p1

    .line 39
    :cond_1
    :try_start_1
    iget-boolean v2, p2, Li5/d;->f:Z

    .line 40
    .line 41
    if-eqz v2, :cond_2

    .line 42
    .line 43
    invoke-direct {p0, p3, p4}, Lc5/e;->e(Lb5/c;Landroid/graphics/Bitmap$Config;)Ljava/util/List;

    .line 44
    .line 45
    .line 46
    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 47
    :try_start_2
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    check-cast v3, Ln4/a;

    .line 52
    .line 53
    invoke-static {v3}, Ln4/a;->u(Ln4/a;)Ln4/a;

    .line 54
    .line 55
    .line 56
    move-result-object v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 57
    goto :goto_1

    .line 58
    :catchall_1
    move-exception p1

    .line 59
    goto :goto_3

    .line 60
    :cond_2
    move-object v2, v0

    .line 61
    move-object v3, v2

    .line 62
    :goto_1
    :try_start_3
    iget-boolean p2, p2, Li5/d;->c:Z

    .line 63
    .line 64
    if-eqz p2, :cond_3

    .line 65
    .line 66
    if-nez v3, :cond_3

    .line 67
    .line 68
    invoke-direct {p0, p3, p4, v1}, Lc5/e;->d(Lb5/c;Landroid/graphics/Bitmap$Config;I)Ln4/a;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    goto :goto_2

    .line 73
    :catchall_2
    move-exception p1

    .line 74
    move-object v0, v3

    .line 75
    goto :goto_3

    .line 76
    :cond_3
    :goto_2
    invoke-static {p3}, Lb5/e;->f(Lb5/c;)Lb5/f;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    invoke-virtual {p2, v3}, Lb5/f;->k(Ln4/a;)Lb5/f;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    invoke-virtual {p2, v1}, Lb5/f;->j(I)Lb5/f;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    invoke-virtual {p2, v2}, Lb5/f;->i(Ljava/util/List;)Lb5/f;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    invoke-virtual {p2, v0}, Lb5/f;->h(Lx5/a;)Lb5/f;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    invoke-virtual {p2, p1}, Lb5/f;->l(Ljava/lang/String;)Lb5/f;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-virtual {p1}, Lb5/f;->a()Lb5/e;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    new-instance p2, Lo5/c;

    .line 105
    .line 106
    iget-boolean p3, p0, Lc5/e;->d:Z

    .line 107
    .line 108
    invoke-direct {p2, p1, p3}, Lo5/c;-><init>(Lb5/e;Z)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 109
    .line 110
    .line 111
    invoke-static {v3}, Ln4/a;->E(Ln4/a;)V

    .line 112
    .line 113
    .line 114
    invoke-static {v2}, Ln4/a;->B(Ljava/lang/Iterable;)V

    .line 115
    .line 116
    .line 117
    return-object p2

    .line 118
    :goto_3
    invoke-static {v0}, Ln4/a;->E(Ln4/a;)V

    .line 119
    .line 120
    .line 121
    invoke-static {v2}, Ln4/a;->B(Ljava/lang/Iterable;)V

    .line 122
    .line 123
    .line 124
    throw p1
.end method

.method private static g(Ljava/lang/String;)Lc5/c;
    .locals 0

    .line 1
    :try_start_0
    invoke-static {p0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lc5/c;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    return-object p0

    .line 12
    :catchall_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method


# virtual methods
.method public a(Lo5/k;Li5/d;Landroid/graphics/Bitmap$Config;)Lo5/e;
    .locals 5

    .line 1
    sget-object v0, Lc5/e;->e:Lc5/c;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p1}, Lo5/k;->m()Ln4/a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lj4/k;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    :try_start_0
    invoke-virtual {v0}, Ln4/a;->M()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lm4/h;

    .line 17
    .line 18
    invoke-interface {v1}, Lm4/h;->i()Ljava/nio/ByteBuffer;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    sget-object v2, Lc5/e;->e:Lc5/c;

    .line 25
    .line 26
    invoke-interface {v1}, Lm4/h;->i()Ljava/nio/ByteBuffer;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-interface {v2, v1, p2}, Lc5/c;->d(Ljava/nio/ByteBuffer;Li5/d;)Lb5/c;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    goto :goto_0

    .line 35
    :catchall_0
    move-exception p1

    .line 36
    goto :goto_1

    .line 37
    :cond_0
    sget-object v2, Lc5/e;->e:Lc5/c;

    .line 38
    .line 39
    invoke-interface {v1}, Lm4/h;->n()J

    .line 40
    .line 41
    .line 42
    move-result-wide v3

    .line 43
    invoke-interface {v1}, Lm4/h;->size()I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    invoke-interface {v2, v3, v4, v1, p2}, Lc5/c;->e(JILi5/d;)Lb5/c;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    :goto_0
    invoke-virtual {p1}, Lo5/k;->P()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-direct {p0, p1, p2, v1, p3}, Lc5/e;->f(Ljava/lang/String;Li5/d;Lb5/c;Landroid/graphics/Bitmap$Config;)Lo5/e;

    .line 56
    .line 57
    .line 58
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 59
    invoke-static {v0}, Ln4/a;->E(Ln4/a;)V

    .line 60
    .line 61
    .line 62
    return-object p1

    .line 63
    :goto_1
    invoke-static {v0}, Ln4/a;->E(Ln4/a;)V

    .line 64
    .line 65
    .line 66
    throw p1

    .line 67
    :cond_1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 68
    .line 69
    const-string p2, "To encode animated gif please add the dependency to the animated-gif module"

    .line 70
    .line 71
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    throw p1
.end method

.method public b(Lo5/k;Li5/d;Landroid/graphics/Bitmap$Config;)Lo5/e;
    .locals 5

    .line 1
    sget-object v0, Lc5/e;->f:Lc5/c;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p1}, Lo5/k;->m()Ln4/a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lj4/k;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    :try_start_0
    invoke-virtual {v0}, Ln4/a;->M()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lm4/h;

    .line 17
    .line 18
    invoke-interface {v1}, Lm4/h;->i()Ljava/nio/ByteBuffer;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    sget-object v2, Lc5/e;->f:Lc5/c;

    .line 25
    .line 26
    invoke-interface {v1}, Lm4/h;->i()Ljava/nio/ByteBuffer;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-interface {v2, v1, p2}, Lc5/c;->d(Ljava/nio/ByteBuffer;Li5/d;)Lb5/c;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    goto :goto_0

    .line 35
    :catchall_0
    move-exception p1

    .line 36
    goto :goto_1

    .line 37
    :cond_0
    sget-object v2, Lc5/e;->f:Lc5/c;

    .line 38
    .line 39
    invoke-interface {v1}, Lm4/h;->n()J

    .line 40
    .line 41
    .line 42
    move-result-wide v3

    .line 43
    invoke-interface {v1}, Lm4/h;->size()I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    invoke-interface {v2, v3, v4, v1, p2}, Lc5/c;->e(JILi5/d;)Lb5/c;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    :goto_0
    invoke-virtual {p1}, Lo5/k;->P()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-direct {p0, p1, p2, v1, p3}, Lc5/e;->f(Ljava/lang/String;Li5/d;Lb5/c;Landroid/graphics/Bitmap$Config;)Lo5/e;

    .line 56
    .line 57
    .line 58
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 59
    invoke-static {v0}, Ln4/a;->E(Ln4/a;)V

    .line 60
    .line 61
    .line 62
    return-object p1

    .line 63
    :goto_1
    invoke-static {v0}, Ln4/a;->E(Ln4/a;)V

    .line 64
    .line 65
    .line 66
    throw p1

    .line 67
    :cond_1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 68
    .line 69
    const-string p2, "To encode animated webp please add the dependency to the animated-webp module"

    .line 70
    .line 71
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    throw p1
.end method
