.class public final Lf2/I$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lf2/I;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private final a:Landroid/os/Handler;

.field private final b:Lf2/I;


# direct methods
.method public constructor <init>(Landroid/os/Handler;Lf2/I;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    if-eqz p2, :cond_0

    .line 5
    .line 6
    invoke-static {p1}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Landroid/os/Handler;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    :goto_0
    iput-object p1, p0, Lf2/I$a;->a:Landroid/os/Handler;

    .line 15
    .line 16
    iput-object p2, p0, Lf2/I$a;->b:Lf2/I;

    .line 17
    .line 18
    return-void
.end method

.method public static synthetic a(Lf2/I$a;Ljava/lang/String;JJ)V
    .locals 6

    .line 1
    iget-object p0, p0, Lf2/I$a;->b:Lf2/I;

    .line 2
    .line 3
    invoke-static {p0}, LG1/Y;->l(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    move-object v0, p0

    .line 8
    check-cast v0, Lf2/I;

    .line 9
    .line 10
    move-object v1, p1

    .line 11
    move-wide v2, p2

    .line 12
    move-wide v4, p4

    .line 13
    invoke-interface/range {v0 .. v5}, Lf2/I;->j(Ljava/lang/String;JJ)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public static synthetic b(Lf2/I$a;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lf2/I$a;->b:Lf2/I;

    .line 2
    .line 3
    invoke-static {p0}, LG1/Y;->l(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lf2/I;

    .line 8
    .line 9
    invoke-interface {p0, p1}, Lf2/I;->q(Ljava/lang/Exception;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static synthetic c(Lf2/I$a;IJ)V
    .locals 0

    .line 1
    iget-object p0, p0, Lf2/I$a;->b:Lf2/I;

    .line 2
    .line 3
    invoke-static {p0}, LG1/Y;->l(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lf2/I;

    .line 8
    .line 9
    invoke-interface {p0, p1, p2, p3}, Lf2/I;->t(IJ)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static synthetic d(Lf2/I$a;LL1/b;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, LL1/b;->c()V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Lf2/I$a;->b:Lf2/I;

    .line 8
    .line 9
    invoke-static {p0}, LG1/Y;->l(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Lf2/I;

    .line 14
    .line 15
    invoke-interface {p0, p1}, Lf2/I;->i(LL1/b;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public static synthetic e(Lf2/I$a;LL1/b;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lf2/I$a;->b:Lf2/I;

    .line 2
    .line 3
    invoke-static {p0}, LG1/Y;->l(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lf2/I;

    .line 8
    .line 9
    invoke-interface {p0, p1}, Lf2/I;->y(LL1/b;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static synthetic f(Lf2/I$a;LD1/i0;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lf2/I$a;->b:Lf2/I;

    .line 2
    .line 3
    invoke-static {p0}, LG1/Y;->l(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lf2/I;

    .line 8
    .line 9
    invoke-interface {p0, p1}, Lf2/I;->b(LD1/i0;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static synthetic g(Lf2/I$a;JI)V
    .locals 0

    .line 1
    iget-object p0, p0, Lf2/I$a;->b:Lf2/I;

    .line 2
    .line 3
    invoke-static {p0}, LG1/Y;->l(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lf2/I;

    .line 8
    .line 9
    invoke-interface {p0, p1, p2, p3}, Lf2/I;->C(JI)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static synthetic h(Lf2/I$a;LD1/v;LL1/c;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lf2/I$a;->b:Lf2/I;

    .line 2
    .line 3
    invoke-static {p0}, LG1/Y;->l(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lf2/I;

    .line 8
    .line 9
    invoke-interface {p0, p1, p2}, Lf2/I;->s(LD1/v;LL1/c;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static synthetic i(Lf2/I$a;Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lf2/I$a;->b:Lf2/I;

    .line 2
    .line 3
    invoke-static {p0}, LG1/Y;->l(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lf2/I;

    .line 8
    .line 9
    invoke-interface {p0, p1}, Lf2/I;->h(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static synthetic j(Lf2/I$a;Ljava/lang/Object;J)V
    .locals 0

    .line 1
    iget-object p0, p0, Lf2/I$a;->b:Lf2/I;

    .line 2
    .line 3
    invoke-static {p0}, LG1/Y;->l(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lf2/I;

    .line 8
    .line 9
    invoke-interface {p0, p1, p2, p3}, Lf2/I;->v(Ljava/lang/Object;J)V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public k(Ljava/lang/String;JJ)V
    .locals 8

    .line 1
    iget-object v0, p0, Lf2/I$a;->a:Landroid/os/Handler;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v1, Lf2/y;

    .line 6
    .line 7
    move-object v2, p0

    .line 8
    move-object v3, p1

    .line 9
    move-wide v4, p2

    .line 10
    move-wide v6, p4

    .line 11
    invoke-direct/range {v1 .. v7}, Lf2/y;-><init>(Lf2/I$a;Ljava/lang/String;JJ)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public l(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lf2/I$a;->a:Landroid/os/Handler;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v1, Lf2/C;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1}, Lf2/C;-><init>(Lf2/I$a;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public m(LL1/b;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, LL1/b;->c()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lf2/I$a;->a:Landroid/os/Handler;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    new-instance v1, Lf2/H;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1}, Lf2/H;-><init>(Lf2/I$a;LL1/b;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public n(IJ)V
    .locals 2

    .line 1
    iget-object v0, p0, Lf2/I$a;->a:Landroid/os/Handler;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v1, Lf2/D;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1, p2, p3}, Lf2/D;-><init>(Lf2/I$a;IJ)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public o(LL1/b;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lf2/I$a;->a:Landroid/os/Handler;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v1, Lf2/F;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1}, Lf2/F;-><init>(Lf2/I$a;LL1/b;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public p(LD1/v;LL1/c;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lf2/I$a;->a:Landroid/os/Handler;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v1, Lf2/G;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1, p2}, Lf2/G;-><init>(Lf2/I$a;LD1/v;LL1/c;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public q(Ljava/lang/Object;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lf2/I$a;->a:Landroid/os/Handler;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    iget-object v2, p0, Lf2/I$a;->a:Landroid/os/Handler;

    .line 10
    .line 11
    new-instance v3, Lf2/A;

    .line 12
    .line 13
    invoke-direct {v3, p0, p1, v0, v1}, Lf2/A;-><init>(Lf2/I$a;Ljava/lang/Object;J)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public r(JI)V
    .locals 2

    .line 1
    iget-object v0, p0, Lf2/I$a;->a:Landroid/os/Handler;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v1, Lf2/E;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1, p2, p3}, Lf2/E;-><init>(Lf2/I$a;JI)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public s(Ljava/lang/Exception;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lf2/I$a;->a:Landroid/os/Handler;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v1, Lf2/B;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1}, Lf2/B;-><init>(Lf2/I$a;Ljava/lang/Exception;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public t(LD1/i0;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lf2/I$a;->a:Landroid/os/Handler;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v1, Lf2/z;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1}, Lf2/z;-><init>(Lf2/I$a;LD1/i0;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method
