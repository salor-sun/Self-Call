.class final LBc/i$a;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LBc/i;->s(LAc/d;LQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:I

.field private synthetic v:Ljava/lang/Object;

.field final synthetic w:LBc/i;

.field final synthetic x:LAc/d;


# direct methods
.method constructor <init>(LBc/i;LAc/d;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LBc/i$a;->w:LBc/i;

    .line 2
    .line 3
    iput-object p2, p0, LBc/i$a;->x:LAc/d;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, LSa/m;-><init>(ILQa/e;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 3

    .line 1
    new-instance v0, LBc/i$a;

    .line 2
    .line 3
    iget-object v1, p0, LBc/i$a;->w:LBc/i;

    .line 4
    .line 5
    iget-object v2, p0, LBc/i$a;->x:LAc/d;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, p2}, LBc/i$a;-><init>(LBc/i;LAc/d;LQa/e;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, LBc/i$a;->v:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, LBc/i$a;->u:I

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
    iget-object p1, p0, LBc/i$a;->v:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p1, Lxc/N;

    .line 30
    .line 31
    new-instance v1, Lbb/D;

    .line 32
    .line 33
    invoke-direct {v1}, Lbb/D;-><init>()V

    .line 34
    .line 35
    .line 36
    iget-object v3, p0, LBc/i$a;->w:LBc/i;

    .line 37
    .line 38
    iget-object v4, v3, LBc/g;->t:LAc/c;

    .line 39
    .line 40
    new-instance v5, LBc/i$a$a;

    .line 41
    .line 42
    iget-object v6, p0, LBc/i$a;->x:LAc/d;

    .line 43
    .line 44
    invoke-direct {v5, v1, p1, v3, v6}, LBc/i$a$a;-><init>(Lbb/D;Lxc/N;LBc/i;LAc/d;)V

    .line 45
    .line 46
    .line 47
    iput v2, p0, LBc/i$a;->u:I

    .line 48
    .line 49
    invoke-interface {v4, v5, p0}, LAc/c;->a(LAc/d;LQa/e;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    if-ne p1, v0, :cond_2

    .line 54
    .line 55
    return-object v0

    .line 56
    :cond_2
    :goto_0
    sget-object p1, LMa/D;->a:LMa/D;

    .line 57
    .line 58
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
    invoke-virtual {p0, p1, p2}, LBc/i$a;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, LBc/i$a;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LBc/i$a;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, LBc/i$a;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
