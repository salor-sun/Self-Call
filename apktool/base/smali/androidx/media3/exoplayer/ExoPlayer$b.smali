.class public final Landroidx/media3/exoplayer/ExoPlayer$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/ExoPlayer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field A:J

.field B:J

.field C:Z

.field D:Z

.field E:LL1/I;

.field F:Z

.field G:Z

.field H:Ljava/lang/String;

.field I:Z

.field J:Landroidx/media3/exoplayer/g1;

.field final a:Landroid/content/Context;

.field b:LG1/i;

.field c:J

.field d:La8/q;

.field e:La8/q;

.field f:La8/q;

.field g:La8/q;

.field h:La8/q;

.field i:La8/e;

.field j:Landroid/os/Looper;

.field k:I

.field l:LD1/b;

.field m:Z

.field n:I

.field o:Z

.field p:Z

.field q:Z

.field r:I

.field s:I

.field t:Z

.field u:LL1/M;

.field v:LL1/L;

.field w:J

.field x:J

.field y:J

.field z:LL1/G;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    new-instance v0, LL1/x;

    invoke-direct {v0, p1}, LL1/x;-><init>(Landroid/content/Context;)V

    new-instance v1, LL1/y;

    invoke-direct {v1, p1}, LL1/y;-><init>(Landroid/content/Context;)V

    invoke-direct {p0, p1, v0, v1}, Landroidx/media3/exoplayer/ExoPlayer$b;-><init>(Landroid/content/Context;La8/q;La8/q;)V

    return-void
.end method

.method private constructor <init>(Landroid/content/Context;La8/q;La8/q;)V
    .locals 8

    .line 2
    new-instance v4, LL1/z;

    invoke-direct {v4, p1}, LL1/z;-><init>(Landroid/content/Context;)V

    new-instance v5, LL1/A;

    invoke-direct {v5}, LL1/A;-><init>()V

    new-instance v6, LL1/B;

    invoke-direct {v6, p1}, LL1/B;-><init>(Landroid/content/Context;)V

    new-instance v7, LL1/C;

    invoke-direct {v7}, LL1/C;-><init>()V

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    invoke-direct/range {v0 .. v7}, Landroidx/media3/exoplayer/ExoPlayer$b;-><init>(Landroid/content/Context;La8/q;La8/q;La8/q;La8/q;La8/q;La8/e;)V

    return-void
.end method

.method private constructor <init>(Landroid/content/Context;La8/q;La8/q;La8/q;La8/q;La8/q;La8/e;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-static {p1}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/content/Context;

    iput-object p1, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->a:Landroid/content/Context;

    .line 5
    iput-object p2, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->d:La8/q;

    .line 6
    iput-object p3, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->e:La8/q;

    .line 7
    iput-object p4, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->f:La8/q;

    .line 8
    iput-object p5, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->g:La8/q;

    .line 9
    iput-object p6, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->h:La8/q;

    .line 10
    iput-object p7, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->i:La8/e;

    .line 11
    invoke-static {}, LG1/Y;->b0()Landroid/os/Looper;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->j:Landroid/os/Looper;

    .line 12
    sget-object p1, LD1/b;->h:LD1/b;

    iput-object p1, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->l:LD1/b;

    const/4 p1, 0x0

    .line 13
    iput p1, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->n:I

    const/4 p2, 0x1

    .line 14
    iput p2, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->r:I

    .line 15
    iput p1, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->s:I

    .line 16
    iput-boolean p2, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->t:Z

    .line 17
    sget-object p1, LL1/M;->g:LL1/M;

    iput-object p1, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->u:LL1/M;

    const-wide/16 p3, 0x1388

    .line 18
    iput-wide p3, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->w:J

    const-wide/16 p3, 0x3a98

    .line 19
    iput-wide p3, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->x:J

    const-wide/16 p3, 0xbb8

    .line 20
    iput-wide p3, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->y:J

    .line 21
    sget-object p1, LL1/L;->i:LL1/L;

    iput-object p1, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->v:LL1/L;

    .line 22
    new-instance p1, Landroidx/media3/exoplayer/i$b;

    invoke-direct {p1}, Landroidx/media3/exoplayer/i$b;-><init>()V

    invoke-virtual {p1}, Landroidx/media3/exoplayer/i$b;->a()Landroidx/media3/exoplayer/i;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->z:LL1/G;

    .line 23
    sget-object p1, LG1/i;->a:LG1/i;

    iput-object p1, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->b:LG1/i;

    const-wide/16 p3, 0x1f4

    .line 24
    iput-wide p3, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->A:J

    const-wide/16 p3, 0x7d0

    .line 25
    iput-wide p3, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->B:J

    .line 26
    iput-boolean p2, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->D:Z

    .line 27
    const-string p1, ""

    iput-object p1, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->H:Ljava/lang/String;

    const/16 p1, -0x3e8

    .line 28
    iput p1, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->k:I

    .line 29
    new-instance p1, Landroidx/media3/exoplayer/l;

    invoke-direct {p1}, Landroidx/media3/exoplayer/l;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->J:Landroidx/media3/exoplayer/g1;

    return-void
.end method

.method public static synthetic a(Landroid/content/Context;)LL1/K;
    .locals 1

    .line 1
    new-instance v0, LL1/d;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LL1/d;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static synthetic b(Landroid/content/Context;)LZ1/D$a;
    .locals 2

    .line 1
    new-instance v0, LZ1/r;

    .line 2
    .line 3
    new-instance v1, Lh2/m;

    .line 4
    .line 5
    invoke-direct {v1}, Lh2/m;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, p0, v1}, LZ1/r;-><init>(Landroid/content/Context;Lh2/u;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static synthetic c(Landroid/content/Context;)Ld2/d;
    .locals 0

    .line 1
    invoke-static {p0}, Ld2/i;->n(Landroid/content/Context;)Ld2/i;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Landroid/content/Context;)Lc2/G;
    .locals 1

    .line 1
    new-instance v0, Lc2/n;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lc2/n;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public e()Landroidx/media3/exoplayer/ExoPlayer;
    .locals 2

    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->F:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    xor-int/2addr v0, v1

    .line 5
    invoke-static {v0}, LG1/a;->g(Z)V

    .line 6
    .line 7
    .line 8
    iput-boolean v1, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->F:Z

    .line 9
    .line 10
    new-instance v0, Landroidx/media3/exoplayer/Y;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-direct {v0, p0, v1}, Landroidx/media3/exoplayer/Y;-><init>(Landroidx/media3/exoplayer/ExoPlayer$b;LD1/N;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public f(LD1/b;Z)Landroidx/media3/exoplayer/ExoPlayer$b;
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->F:Z

    .line 2
    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    invoke-static {v0}, LG1/a;->g(Z)V

    .line 6
    .line 7
    .line 8
    invoke-static {p1}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, LD1/b;

    .line 13
    .line 14
    iput-object p1, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->l:LD1/b;

    .line 15
    .line 16
    iput-boolean p2, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->m:Z

    .line 17
    .line 18
    return-object p0
.end method

.method public g(Landroid/os/Looper;)Landroidx/media3/exoplayer/ExoPlayer$b;
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->F:Z

    .line 2
    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    invoke-static {v0}, LG1/a;->g(Z)V

    .line 6
    .line 7
    .line 8
    invoke-static {p1}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->j:Landroid/os/Looper;

    .line 12
    .line 13
    return-object p0
.end method

.method public h(J)Landroidx/media3/exoplayer/ExoPlayer$b;
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v0, p1, v0

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-lez v0, :cond_0

    .line 7
    .line 8
    move v0, v1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    invoke-static {v0}, LG1/a;->a(Z)V

    .line 12
    .line 13
    .line 14
    iget-boolean v0, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->F:Z

    .line 15
    .line 16
    xor-int/2addr v0, v1

    .line 17
    invoke-static {v0}, LG1/a;->g(Z)V

    .line 18
    .line 19
    .line 20
    iput-wide p1, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->w:J

    .line 21
    .line 22
    return-object p0
.end method

.method public i(J)Landroidx/media3/exoplayer/ExoPlayer$b;
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v0, p1, v0

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-lez v0, :cond_0

    .line 7
    .line 8
    move v0, v1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    invoke-static {v0}, LG1/a;->a(Z)V

    .line 12
    .line 13
    .line 14
    iget-boolean v0, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->F:Z

    .line 15
    .line 16
    xor-int/2addr v0, v1

    .line 17
    invoke-static {v0}, LG1/a;->g(Z)V

    .line 18
    .line 19
    .line 20
    iput-wide p1, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->x:J

    .line 21
    .line 22
    return-object p0
.end method
