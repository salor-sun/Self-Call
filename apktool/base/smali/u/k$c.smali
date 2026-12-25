.class final Lu/k$c;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lu/k;->X1(Lw/k;Lw/h;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:I

.field final synthetic v:Lw/k;

.field final synthetic w:Lw/h;

.field final synthetic x:Lxc/d0;


# direct methods
.method constructor <init>(Lw/k;Lw/h;Lxc/d0;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lu/k$c;->v:Lw/k;

    .line 2
    .line 3
    iput-object p2, p0, Lu/k$c;->w:Lw/h;

    .line 4
    .line 5
    iput-object p3, p0, Lu/k$c;->x:Lxc/d0;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, LSa/m;-><init>(ILQa/e;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 3

    .line 1
    new-instance p1, Lu/k$c;

    .line 2
    .line 3
    iget-object v0, p0, Lu/k$c;->v:Lw/k;

    .line 4
    .line 5
    iget-object v1, p0, Lu/k$c;->w:Lw/h;

    .line 6
    .line 7
    iget-object v2, p0, Lu/k$c;->x:Lxc/d0;

    .line 8
    .line 9
    invoke-direct {p1, v0, v1, v2, p2}, Lu/k$c;-><init>(Lw/k;Lw/h;Lxc/d0;LQa/e;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lu/k$c;->u:I

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p1

    .line 24
    :cond_1
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lu/k$c;->v:Lw/k;

    .line 28
    .line 29
    iget-object v1, p0, Lu/k$c;->w:Lw/h;

    .line 30
    .line 31
    iput v2, p0, Lu/k$c;->u:I

    .line 32
    .line 33
    invoke-interface {p1, v1, p0}, Lw/k;->a(Lw/h;LQa/e;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    if-ne p1, v0, :cond_2

    .line 38
    .line 39
    return-object v0

    .line 40
    :cond_2
    :goto_0
    iget-object p1, p0, Lu/k$c;->x:Lxc/d0;

    .line 41
    .line 42
    if-eqz p1, :cond_3

    .line 43
    .line 44
    invoke-interface {p1}, Lxc/d0;->a()V

    .line 45
    .line 46
    .line 47
    :cond_3
    sget-object p1, LMa/D;->a:LMa/D;

    .line 48
    .line 49
    return-object p1
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lxc/N;

    .line 2
    .line 3
    check-cast p2, LQa/e;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lu/k$c;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final z(Lxc/N;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lu/k$c;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lu/k$c;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lu/k$c;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
