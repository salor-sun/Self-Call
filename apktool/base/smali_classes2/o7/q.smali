.class public final Lo7/q;
.super Lo7/Y;
.source "SourceFile"


# instance fields
.field private final v:Lq/b;

.field private final w:Lo7/e;


# direct methods
.method constructor <init>(Lo7/h;Lo7/e;Lm7/i;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p3}, Lo7/Y;-><init>(Lo7/h;Lm7/i;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lq/b;

    .line 5
    .line 6
    invoke-direct {p1}, Lq/b;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lo7/q;->v:Lq/b;

    .line 10
    .line 11
    iput-object p2, p0, Lo7/q;->w:Lo7/e;

    .line 12
    .line 13
    iget-object p1, p0, Lo7/g;->q:Lo7/h;

    .line 14
    .line 15
    const-string p2, "ConnectionlessLifecycleHelper"

    .line 16
    .line 17
    invoke-interface {p1, p2, p0}, Lo7/h;->t(Ljava/lang/String;Lo7/g;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public static u(Landroid/app/Activity;Lo7/e;Lo7/b;)V
    .locals 2

    .line 1
    invoke-static {p0}, Lo7/g;->c(Landroid/app/Activity;)Lo7/h;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "ConnectionlessLifecycleHelper"

    .line 6
    .line 7
    const-class v1, Lo7/q;

    .line 8
    .line 9
    invoke-interface {p0, v0, v1}, Lo7/h;->d(Ljava/lang/String;Ljava/lang/Class;)Lo7/g;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lo7/q;

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    new-instance v0, Lo7/q;

    .line 18
    .line 19
    invoke-static {}, Lm7/i;->k()Lm7/i;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-direct {v0, p0, p1, v1}, Lo7/q;-><init>(Lo7/h;Lo7/e;Lm7/i;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    const-string p0, "ApiKey cannot be null"

    .line 27
    .line 28
    invoke-static {p2, p0}, Lp7/n;->g(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    iget-object p0, v0, Lo7/q;->v:Lq/b;

    .line 32
    .line 33
    invoke-virtual {p0, p2}, Lq/b;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1, v0}, Lo7/e;->a(Lo7/q;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method private final v()V
    .locals 1

    .line 1
    iget-object v0, p0, Lo7/q;->v:Lq/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Lq/b;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lo7/q;->w:Lo7/e;

    .line 10
    .line 11
    invoke-virtual {v0, p0}, Lo7/e;->a(Lo7/q;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method


# virtual methods
.method public final h()V
    .locals 0

    .line 1
    invoke-super {p0}, Lo7/g;->h()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lo7/q;->v()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final j()V
    .locals 0

    .line 1
    invoke-super {p0}, Lo7/Y;->j()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lo7/q;->v()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final k()V
    .locals 1

    .line 1
    invoke-super {p0}, Lo7/Y;->k()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lo7/q;->w:Lo7/e;

    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lo7/e;->b(Lo7/q;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method protected final m(Lm7/a;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lo7/q;->w:Lo7/e;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lo7/e;->B(Lm7/a;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method protected final n()V
    .locals 1

    .line 1
    iget-object v0, p0, Lo7/q;->w:Lo7/e;

    .line 2
    .line 3
    invoke-virtual {v0}, Lo7/e;->C()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method final t()Lq/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lo7/q;->v:Lq/b;

    .line 2
    .line 3
    return-object v0
.end method
