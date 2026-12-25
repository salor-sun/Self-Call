.class public final Lla/n$r;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lab/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lla/n;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field u:I

.field synthetic v:Ljava/lang/Object;

.field final synthetic w:Lla/n;


# direct methods
.method public constructor <init>(LQa/e;Lla/n;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lla/n$r;->w:Lla/n;

    .line 2
    .line 3
    const/4 p2, 0x3

    .line 4
    invoke-direct {p0, p2, p1}, LSa/m;-><init>(ILQa/e;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lxc/N;

    .line 2
    .line 3
    check-cast p2, [Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p3, LQa/e;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lla/n$r;->z(Lxc/N;[Ljava/lang/Object;LQa/e;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lla/n$r;->u:I

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x2

    .line 9
    const/4 v4, 0x1

    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    if-eq v1, v4, :cond_1

    .line 13
    .line 14
    if-ne v1, v3, :cond_0

    .line 15
    .line 16
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    return-object p1

    .line 20
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 23
    .line 24
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p1

    .line 28
    :cond_1
    iget-object v1, p0, Lla/n$r;->v:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v1, [Ljava/lang/String;

    .line 31
    .line 32
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, Lla/n$r;->v:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p1, [Ljava/lang/Object;

    .line 42
    .line 43
    const/4 v1, 0x0

    .line 44
    aget-object p1, p1, v1

    .line 45
    .line 46
    check-cast p1, [Ljava/lang/String;

    .line 47
    .line 48
    iget-object v5, p0, Lla/n$r;->w:Lla/n;

    .line 49
    .line 50
    invoke-static {v5, v1, v4, v2}, Lla/n;->T(Lla/n;ZILjava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    iget-object v1, p0, Lla/n$r;->w:Lla/n;

    .line 54
    .line 55
    iput-object p1, p0, Lla/n$r;->v:Ljava/lang/Object;

    .line 56
    .line 57
    iput v4, p0, Lla/n$r;->u:I

    .line 58
    .line 59
    invoke-static {v1, p1, v4, p0}, Lla/n;->v(Lla/n;[Ljava/lang/String;ZLQa/e;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    if-ne v1, v0, :cond_3

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_3
    move-object v1, p1

    .line 67
    :goto_0
    iget-object p1, p0, Lla/n$r;->w:Lla/n;

    .line 68
    .line 69
    invoke-static {p1}, Lla/n;->q(Lla/n;)Landroid/content/Context;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    iput-object v2, p0, Lla/n$r;->v:Ljava/lang/Object;

    .line 74
    .line 75
    iput v3, p0, Lla/n$r;->u:I

    .line 76
    .line 77
    invoke-static {p1, v1, p0}, Loa/d;->a(Landroid/content/Context;[Ljava/lang/String;LQa/e;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    if-ne p1, v0, :cond_4

    .line 82
    .line 83
    :goto_1
    return-object v0

    .line 84
    :cond_4
    return-object p1
.end method

.method public final z(Lxc/N;[Ljava/lang/Object;LQa/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance p1, Lla/n$r;

    .line 2
    .line 3
    iget-object v0, p0, Lla/n$r;->w:Lla/n;

    .line 4
    .line 5
    invoke-direct {p1, p3, v0}, Lla/n$r;-><init>(LQa/e;Lla/n;)V

    .line 6
    .line 7
    .line 8
    iput-object p2, p1, Lla/n$r;->v:Ljava/lang/Object;

    .line 9
    .line 10
    sget-object p2, LMa/D;->a:LMa/D;

    .line 11
    .line 12
    invoke-virtual {p1, p2}, Lla/n$r;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method
