.class public final LN1/P$g;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN1/P;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "g"
.end annotation


# instance fields
.field private final a:Landroid/content/Context;

.field private b:LN1/e;

.field private c:LE1/p;

.field private d:Z

.field private e:Z

.field private f:Z

.field private g:LN1/P$e;

.field private h:LN1/P$f;

.field private i:LN1/P$d;

.field private j:Z

.field private k:Landroidx/media3/exoplayer/ExoPlayer$a;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, LN1/P$g;->j:Z

    .line 6
    .line 7
    iput-object p1, p0, LN1/P$g;->a:Landroid/content/Context;

    .line 8
    .line 9
    sget-object p1, LN1/e;->c:LN1/e;

    .line 10
    .line 11
    iput-object p1, p0, LN1/P$g;->b:LN1/e;

    .line 12
    .line 13
    sget-object p1, LN1/P$e;->a:LN1/P$e;

    .line 14
    .line 15
    iput-object p1, p0, LN1/P$g;->g:LN1/P$e;

    .line 16
    .line 17
    sget-object p1, LN1/P$f;->a:LN1/P$f;

    .line 18
    .line 19
    iput-object p1, p0, LN1/P$g;->h:LN1/P$f;

    .line 20
    .line 21
    return-void
.end method

.method static synthetic a(LN1/P$g;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, LN1/P$g;->a:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic b(LN1/P$g;)Landroidx/media3/exoplayer/ExoPlayer$a;
    .locals 0

    .line 1
    iget-object p0, p0, LN1/P$g;->k:Landroidx/media3/exoplayer/ExoPlayer$a;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic c(LN1/P$g;)LN1/P$f;
    .locals 0

    .line 1
    iget-object p0, p0, LN1/P$g;->h:LN1/P$f;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic d(LN1/P$g;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LN1/P$g;->j:Z

    .line 2
    .line 3
    return p0
.end method

.method static synthetic e(LN1/P$g;)LN1/e;
    .locals 0

    .line 1
    iget-object p0, p0, LN1/P$g;->b:LN1/e;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic f(LN1/P$g;)LE1/p;
    .locals 0

    .line 1
    iget-object p0, p0, LN1/P$g;->c:LE1/p;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic g(LN1/P$g;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LN1/P$g;->d:Z

    .line 2
    .line 3
    return p0
.end method

.method static synthetic h(LN1/P$g;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LN1/P$g;->e:Z

    .line 2
    .line 3
    return p0
.end method

.method static synthetic i(LN1/P$g;)LN1/P$e;
    .locals 0

    .line 1
    iget-object p0, p0, LN1/P$g;->g:LN1/P$e;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic j(LN1/P$g;)LN1/P$d;
    .locals 0

    .line 1
    iget-object p0, p0, LN1/P$g;->i:LN1/P$d;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public k()LN1/P;
    .locals 2

    .line 1
    iget-boolean v0, p0, LN1/P$g;->f:Z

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
    iput-boolean v1, p0, LN1/P$g;->f:Z

    .line 9
    .line 10
    iget-object v0, p0, LN1/P$g;->c:LE1/p;

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    new-instance v0, LN1/P$i;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    new-array v1, v1, [LE1/o;

    .line 18
    .line 19
    invoke-direct {v0, v1}, LN1/P$i;-><init>([LE1/o;)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, LN1/P$g;->c:LE1/p;

    .line 23
    .line 24
    :cond_0
    iget-object v0, p0, LN1/P$g;->i:LN1/P$d;

    .line 25
    .line 26
    if-nez v0, :cond_1

    .line 27
    .line 28
    new-instance v0, LN1/E;

    .line 29
    .line 30
    iget-object v1, p0, LN1/P$g;->a:Landroid/content/Context;

    .line 31
    .line 32
    invoke-direct {v0, v1}, LN1/E;-><init>(Landroid/content/Context;)V

    .line 33
    .line 34
    .line 35
    iput-object v0, p0, LN1/P$g;->i:LN1/P$d;

    .line 36
    .line 37
    :cond_1
    new-instance v0, LN1/P;

    .line 38
    .line 39
    const/4 v1, 0x0

    .line 40
    invoke-direct {v0, p0, v1}, LN1/P;-><init>(LN1/P$g;LN1/P$a;)V

    .line 41
    .line 42
    .line 43
    return-object v0
.end method

.method public l(Z)LN1/P$g;
    .locals 0

    .line 1
    iput-boolean p1, p0, LN1/P$g;->e:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public m(Z)LN1/P$g;
    .locals 0

    .line 1
    iput-boolean p1, p0, LN1/P$g;->d:Z

    .line 2
    .line 3
    return-object p0
.end method
