.class public final Lf2/k$d;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lf2/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation


# instance fields
.field private final a:Landroid/content/Context;

.field private b:Z

.field private c:LU1/E;

.field private d:LU1/q$b;

.field private e:J

.field private f:Z

.field private g:Landroid/os/Handler;

.field private h:Lf2/I;

.field private i:I

.field private j:F

.field private k:Lf2/J;

.field private l:Z

.field private m:J

.field private n:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lf2/k$d;->a:Landroid/content/Context;

    .line 5
    .line 6
    sget-object v0, LU1/E;->a:LU1/E;

    .line 7
    .line 8
    iput-object v0, p0, Lf2/k$d;->c:LU1/E;

    .line 9
    .line 10
    invoke-static {p1}, LU1/q$b;->a(Landroid/content/Context;)LU1/q$b;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iput-object p1, p0, Lf2/k$d;->d:LU1/q$b;

    .line 15
    .line 16
    const/high16 p1, 0x41f00000    # 30.0f

    .line 17
    .line 18
    iput p1, p0, Lf2/k$d;->j:F

    .line 19
    .line 20
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    iput-wide v0, p0, Lf2/k$d;->m:J

    .line 26
    .line 27
    return-void
.end method

.method static synthetic a(Lf2/k$d;)LU1/q$b;
    .locals 0

    .line 1
    iget-object p0, p0, Lf2/k$d;->d:LU1/q$b;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic b(Lf2/k$d;)LU1/E;
    .locals 0

    .line 1
    iget-object p0, p0, Lf2/k$d;->c:LU1/E;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic c(Lf2/k$d;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lf2/k$d;->l:Z

    .line 2
    .line 3
    return p0
.end method

.method static synthetic d(Lf2/k$d;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lf2/k$d;->m:J

    .line 2
    .line 3
    return-wide v0
.end method

.method static synthetic e(Lf2/k$d;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lf2/k$d;->n:Z

    .line 2
    .line 3
    return p0
.end method

.method static synthetic f(Lf2/k$d;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lf2/k$d;->f:Z

    .line 2
    .line 3
    return p0
.end method

.method static synthetic g(Lf2/k$d;)F
    .locals 0

    .line 1
    iget p0, p0, Lf2/k$d;->j:F

    .line 2
    .line 3
    return p0
.end method

.method static synthetic h(Lf2/k$d;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lf2/k$d;->a:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic i(Lf2/k$d;)I
    .locals 0

    .line 1
    iget p0, p0, Lf2/k$d;->i:I

    .line 2
    .line 3
    return p0
.end method

.method static synthetic j(Lf2/k$d;)Lf2/J;
    .locals 0

    .line 1
    iget-object p0, p0, Lf2/k$d;->k:Lf2/J;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic k(Lf2/k$d;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lf2/k$d;->g:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic l(Lf2/k$d;)Lf2/I;
    .locals 0

    .line 1
    iget-object p0, p0, Lf2/k$d;->h:Lf2/I;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic m(Lf2/k$d;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lf2/k$d;->e:J

    .line 2
    .line 3
    return-wide v0
.end method


# virtual methods
.method public n()Lf2/k;
    .locals 3

    .line 1
    iget-boolean v0, p0, Lf2/k$d;->b:Z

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
    iget-object v0, p0, Lf2/k$d;->g:Landroid/os/Handler;

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    iget-object v2, p0, Lf2/k$d;->h:Lf2/I;

    .line 13
    .line 14
    if-eqz v2, :cond_1

    .line 15
    .line 16
    :cond_0
    if-eqz v0, :cond_2

    .line 17
    .line 18
    iget-object v0, p0, Lf2/k$d;->h:Lf2/I;

    .line 19
    .line 20
    if-eqz v0, :cond_2

    .line 21
    .line 22
    :cond_1
    move v0, v1

    .line 23
    goto :goto_0

    .line 24
    :cond_2
    const/4 v0, 0x0

    .line 25
    :goto_0
    invoke-static {v0}, LG1/a;->g(Z)V

    .line 26
    .line 27
    .line 28
    iput-boolean v1, p0, Lf2/k$d;->b:Z

    .line 29
    .line 30
    new-instance v0, Lf2/k;

    .line 31
    .line 32
    invoke-direct {v0, p0}, Lf2/k;-><init>(Lf2/k$d;)V

    .line 33
    .line 34
    .line 35
    return-object v0
.end method

.method public o(Z)Lf2/k$d;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lf2/k$d;->n:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public p(J)Lf2/k$d;
    .locals 0

    .line 1
    iput-wide p1, p0, Lf2/k$d;->m:J

    .line 2
    .line 3
    return-object p0
.end method

.method public q(Z)Lf2/k$d;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lf2/k$d;->l:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public r(J)Lf2/k$d;
    .locals 0

    .line 1
    iput-wide p1, p0, Lf2/k$d;->e:J

    .line 2
    .line 3
    return-object p0
.end method

.method public s(LU1/q$b;)Lf2/k$d;
    .locals 0

    .line 1
    iput-object p1, p0, Lf2/k$d;->d:LU1/q$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public t(Z)Lf2/k$d;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lf2/k$d;->f:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public u(Landroid/os/Handler;)Lf2/k$d;
    .locals 0

    .line 1
    iput-object p1, p0, Lf2/k$d;->g:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public v(Lf2/I;)Lf2/k$d;
    .locals 0

    .line 1
    iput-object p1, p0, Lf2/k$d;->h:Lf2/I;

    .line 2
    .line 3
    return-object p0
.end method

.method public w(I)Lf2/k$d;
    .locals 0

    .line 1
    iput p1, p0, Lf2/k$d;->i:I

    .line 2
    .line 3
    return-object p0
.end method

.method public x(LU1/E;)Lf2/k$d;
    .locals 0

    .line 1
    iput-object p1, p0, Lf2/k$d;->c:LU1/E;

    .line 2
    .line 3
    return-object p0
.end method
