.class public final Lf3/I;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lf3/m;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lf3/I$a;
    }
.end annotation


# instance fields
.field private final a:Landroid/graphics/ImageDecoder$Source;

.field private final b:Ljava/lang/AutoCloseable;

.field private final c:Lq3/o;

.field private final d:LGc/h;


# direct methods
.method public constructor <init>(Landroid/graphics/ImageDecoder$Source;Ljava/lang/AutoCloseable;Lq3/o;LGc/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lf3/I;->a:Landroid/graphics/ImageDecoder$Source;

    .line 5
    .line 6
    iput-object p2, p0, Lf3/I;->b:Ljava/lang/AutoCloseable;

    .line 7
    .line 8
    iput-object p3, p0, Lf3/I;->c:Lq3/o;

    .line 9
    .line 10
    iput-object p4, p0, Lf3/I;->d:LGc/h;

    .line 11
    .line 12
    return-void
.end method

.method public static synthetic b(Landroid/graphics/ImageDecoder$DecodeException;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lf3/I;->f(Landroid/graphics/ImageDecoder$DecodeException;)Z

    move-result p0

    return p0
.end method

.method public static final synthetic c(Lf3/I;Landroid/graphics/ImageDecoder;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lf3/I;->e(Landroid/graphics/ImageDecoder;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic d(Lf3/I;)Lq3/o;
    .locals 0

    .line 1
    iget-object p0, p0, Lf3/I;->c:Lq3/o;

    .line 2
    .line 3
    return-object p0
.end method

.method private final e(Landroid/graphics/ImageDecoder;)V
    .locals 2

    .line 1
    new-instance v0, Lf3/H;

    .line 2
    .line 3
    invoke-direct {v0}, Lf3/H;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {p1, v0}, Lf3/C;->a(Landroid/graphics/ImageDecoder;Landroid/graphics/ImageDecoder$OnPartialImageListener;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lf3/I;->c:Lq3/o;

    .line 10
    .line 11
    invoke-static {v0}, Lq3/i;->g(Lq3/o;)Landroid/graphics/Bitmap$Config;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Lw3/b;->d(Landroid/graphics/Bitmap$Config;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x1

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    const/4 v0, 0x3

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move v0, v1

    .line 25
    :goto_0
    invoke-static {p1, v0}, Lf3/D;->a(Landroid/graphics/ImageDecoder;I)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lf3/I;->c:Lq3/o;

    .line 29
    .line 30
    invoke-static {v0}, Lq3/i;->e(Lq3/o;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    xor-int/2addr v0, v1

    .line 35
    invoke-static {p1, v0}, Lf3/E;->a(Landroid/graphics/ImageDecoder;I)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lf3/I;->c:Lq3/o;

    .line 39
    .line 40
    invoke-static {v0}, Lq3/i;->i(Lq3/o;)Landroid/graphics/ColorSpace;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    iget-object v0, p0, Lf3/I;->c:Lq3/o;

    .line 47
    .line 48
    invoke-static {v0}, Lq3/i;->i(Lq3/o;)Landroid/graphics/ColorSpace;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-static {p1, v0}, Lf3/F;->a(Landroid/graphics/ImageDecoder;Landroid/graphics/ColorSpace;)V

    .line 53
    .line 54
    .line 55
    :cond_1
    iget-object v0, p0, Lf3/I;->c:Lq3/o;

    .line 56
    .line 57
    invoke-static {v0}, Lq3/i;->k(Lq3/o;)Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    xor-int/2addr v0, v1

    .line 62
    invoke-static {p1, v0}, Lf3/G;->a(Landroid/graphics/ImageDecoder;Z)V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method private static final f(Landroid/graphics/ImageDecoder$DecodeException;)Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method


# virtual methods
.method public a(LQa/e;)Ljava/lang/Object;
    .locals 7

    .line 1
    instance-of v0, p1, Lf3/I$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lf3/I$b;

    .line 7
    .line 8
    iget v1, v0, Lf3/I$b;->x:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lf3/I$b;->x:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lf3/I$b;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lf3/I$b;-><init>(Lf3/I;LQa/e;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lf3/I$b;->v:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lf3/I$b;->x:I

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    if-ne v2, v3, :cond_1

    .line 37
    .line 38
    iget-object v1, v0, Lf3/I$b;->u:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v1, LGc/h;

    .line 41
    .line 42
    iget-object v0, v0, Lf3/I$b;->t:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v0, Lf3/I;

    .line 45
    .line 46
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 51
    .line 52
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 53
    .line 54
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw p1

    .line 58
    :cond_2
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    iget-object p1, p0, Lf3/I;->d:LGc/h;

    .line 62
    .line 63
    iput-object p0, v0, Lf3/I$b;->t:Ljava/lang/Object;

    .line 64
    .line 65
    iput-object p1, v0, Lf3/I$b;->u:Ljava/lang/Object;

    .line 66
    .line 67
    iput v3, v0, Lf3/I$b;->x:I

    .line 68
    .line 69
    invoke-interface {p1, v0}, LGc/h;->b(LQa/e;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    if-ne v0, v1, :cond_3

    .line 74
    .line 75
    return-object v1

    .line 76
    :cond_3
    move-object v0, p0

    .line 77
    move-object v1, p1

    .line 78
    :goto_1
    :try_start_0
    iget-object p1, v0, Lf3/I;->b:Ljava/lang/AutoCloseable;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 79
    .line 80
    :try_start_1
    new-instance v2, Lbb/z;

    .line 81
    .line 82
    invoke-direct {v2}, Lbb/z;-><init>()V

    .line 83
    .line 84
    .line 85
    iget-object v4, v0, Lf3/I;->a:Landroid/graphics/ImageDecoder$Source;

    .line 86
    .line 87
    new-instance v5, Lf3/I$c;

    .line 88
    .line 89
    invoke-direct {v5, v0, v2}, Lf3/I$c;-><init>(Lf3/I;Lbb/z;)V

    .line 90
    .line 91
    .line 92
    invoke-static {v5}, Lf3/A;->a(Ljava/lang/Object;)Landroid/graphics/ImageDecoder$OnHeaderDecodedListener;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-static {v4, v0}, Lf3/B;->a(Landroid/graphics/ImageDecoder$Source;Landroid/graphics/ImageDecoder$OnHeaderDecodedListener;)Landroid/graphics/Bitmap;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    new-instance v4, Lf3/k;

    .line 101
    .line 102
    const/4 v5, 0x0

    .line 103
    const/4 v6, 0x0

    .line 104
    invoke-static {v0, v5, v3, v6}, Le3/u;->d(Landroid/graphics/Bitmap;ZILjava/lang/Object;)Le3/a;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    iget-boolean v2, v2, Lbb/z;->q:Z

    .line 109
    .line 110
    invoke-direct {v4, v0, v2}, Lf3/k;-><init>(Le3/n;Z)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 111
    .line 112
    .line 113
    :try_start_2
    invoke-static {p1, v6}, LYa/a;->a(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 114
    .line 115
    .line 116
    invoke-interface {v1}, LGc/h;->a()V

    .line 117
    .line 118
    .line 119
    return-object v4

    .line 120
    :catchall_0
    move-exception p1

    .line 121
    goto :goto_2

    .line 122
    :catchall_1
    move-exception v0

    .line 123
    :try_start_3
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 124
    :catchall_2
    move-exception v2

    .line 125
    :try_start_4
    invoke-static {p1, v0}, LYa/a;->a(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 126
    .line 127
    .line 128
    throw v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 129
    :goto_2
    invoke-interface {v1}, LGc/h;->a()V

    .line 130
    .line 131
    .line 132
    throw p1
.end method
