.class final Ls/b$b;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ls/b;->s(Ljava/lang/Object;LQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:I

.field final synthetic v:Ls/b;

.field final synthetic w:Ljava/lang/Object;


# direct methods
.method constructor <init>(Ls/b;Ljava/lang/Object;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ls/b$b;->v:Ls/b;

    .line 2
    .line 3
    iput-object p2, p0, Ls/b$b;->w:Ljava/lang/Object;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1, p3}, LSa/m;-><init>(ILQa/e;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final A(LQa/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Ls/b$b;->z(LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ls/b$b;

    .line 6
    .line 7
    sget-object v0, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Ls/b$b;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public bridge synthetic c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LQa/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ls/b$b;->A(LQa/e;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Ls/b$b;->u:I

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Ls/b$b;->v:Ls/b;

    .line 12
    .line 13
    invoke-static {p1}, Ls/b;->b(Ls/b;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Ls/b$b;->v:Ls/b;

    .line 17
    .line 18
    iget-object v0, p0, Ls/b$b;->w:Ljava/lang/Object;

    .line 19
    .line 20
    invoke-static {p1, v0}, Ls/b;->a(Ls/b;Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iget-object v0, p0, Ls/b$b;->v:Ls/b;

    .line 25
    .line 26
    invoke-virtual {v0}, Ls/b;->j()Ls/k;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0, p1}, Ls/k;->v(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Ls/b$b;->v:Ls/b;

    .line 34
    .line 35
    invoke-static {v0, p1}, Ls/b;->d(Ls/b;Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    sget-object p1, LMa/D;->a:LMa/D;

    .line 39
    .line 40
    return-object p1

    .line 41
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 42
    .line 43
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 44
    .line 45
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw p1
.end method

.method public final z(LQa/e;)LQa/e;
    .locals 3

    .line 1
    new-instance v0, Ls/b$b;

    .line 2
    .line 3
    iget-object v1, p0, Ls/b$b;->v:Ls/b;

    .line 4
    .line 5
    iget-object v2, p0, Ls/b$b;->w:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, p1}, Ls/b$b;-><init>(Ls/b;Ljava/lang/Object;LQa/e;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method
