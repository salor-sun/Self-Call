.class final LE/m$c;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/m;->a(ZLw/i;LG/m;I)LG/c2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:I

.field final synthetic v:Ls/b;

.field final synthetic w:LE/m;

.field final synthetic x:F

.field final synthetic y:Lw/h;


# direct methods
.method constructor <init>(Ls/b;LE/m;FLw/h;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE/m$c;->v:Ls/b;

    .line 2
    .line 3
    iput-object p2, p0, LE/m$c;->w:LE/m;

    .line 4
    .line 5
    iput p3, p0, LE/m$c;->x:F

    .line 6
    .line 7
    iput-object p4, p0, LE/m$c;->y:Lw/h;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, LSa/m;-><init>(ILQa/e;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 6

    .line 1
    new-instance v0, LE/m$c;

    .line 2
    .line 3
    iget-object v1, p0, LE/m$c;->v:Ls/b;

    .line 4
    .line 5
    iget-object v2, p0, LE/m$c;->w:LE/m;

    .line 6
    .line 7
    iget v3, p0, LE/m$c;->x:F

    .line 8
    .line 9
    iget-object v4, p0, LE/m$c;->y:Lw/h;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, LE/m$c;-><init>(Ls/b;LE/m;FLw/h;LQa/e;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, LE/m$c;->u:I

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
    iget-object p1, p0, LE/m$c;->v:Ls/b;

    .line 28
    .line 29
    invoke-virtual {p1}, Ls/b;->k()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, LK0/h;

    .line 34
    .line 35
    invoke-virtual {p1}, LK0/h;->p()F

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    iget-object v1, p0, LE/m$c;->w:LE/m;

    .line 40
    .line 41
    invoke-static {v1}, LE/m;->b(LE/m;)F

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    invoke-static {p1, v1}, LK0/h;->m(FF)Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    const/4 v1, 0x0

    .line 50
    if-eqz p1, :cond_2

    .line 51
    .line 52
    new-instance p1, Lw/n;

    .line 53
    .line 54
    sget-object v3, LZ/e;->b:LZ/e$a;

    .line 55
    .line 56
    invoke-virtual {v3}, LZ/e$a;->c()J

    .line 57
    .line 58
    .line 59
    move-result-wide v3

    .line 60
    invoke-direct {p1, v3, v4, v1}, Lw/n;-><init>(JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 61
    .line 62
    .line 63
    move-object v1, p1

    .line 64
    :cond_2
    iget-object p1, p0, LE/m$c;->v:Ls/b;

    .line 65
    .line 66
    iget v3, p0, LE/m$c;->x:F

    .line 67
    .line 68
    iget-object v4, p0, LE/m$c;->y:Lw/h;

    .line 69
    .line 70
    iput v2, p0, LE/m$c;->u:I

    .line 71
    .line 72
    invoke-static {p1, v3, v1, v4, p0}, LE/u;->c(Ls/b;FLw/h;Lw/h;LQa/e;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    if-ne p1, v0, :cond_3

    .line 77
    .line 78
    return-object v0

    .line 79
    :cond_3
    :goto_0
    sget-object p1, LMa/D;->a:LMa/D;

    .line 80
    .line 81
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
    invoke-virtual {p0, p1, p2}, LE/m$c;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, LE/m$c;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LE/m$c;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, LE/m$c;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
