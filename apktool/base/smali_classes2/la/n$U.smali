.class public final Lla/n$U;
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

.field x:Z

.field y:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LQa/e;Lla/n;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lla/n$U;->w:Lla/n;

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
    invoke-virtual {p0, p1, p2, p3}, Lla/n$U;->z(Lxc/N;[Ljava/lang/Object;LQa/e;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lla/n$U;->u:I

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
    iget-boolean v1, p0, Lla/n$U;->x:Z

    .line 29
    .line 30
    iget-object v4, p0, Lla/n$U;->y:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v4, [Ljava/lang/String;

    .line 33
    .line 34
    iget-object v5, p0, Lla/n$U;->v:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v5, Ljava/lang/String;

    .line 37
    .line 38
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    move-object v11, p0

    .line 42
    goto :goto_1

    .line 43
    :cond_2
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    iget-object p1, p0, Lla/n$U;->v:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast p1, [Ljava/lang/Object;

    .line 49
    .line 50
    const/4 v1, 0x0

    .line 51
    aget-object v5, p1, v1

    .line 52
    .line 53
    aget-object v6, p1, v4

    .line 54
    .line 55
    aget-object p1, p1, v3

    .line 56
    .line 57
    check-cast p1, Ljava/lang/Boolean;

    .line 58
    .line 59
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    check-cast v6, Ljava/lang/String;

    .line 64
    .line 65
    check-cast v5, [Ljava/lang/String;

    .line 66
    .line 67
    iget-object v7, p0, Lla/n$U;->w:Lla/n;

    .line 68
    .line 69
    invoke-static {v7, v1, v4, v2}, Lla/n;->T(Lla/n;ZILjava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    iget-object v8, p0, Lla/n$U;->w:Lla/n;

    .line 73
    .line 74
    if-eqz p1, :cond_3

    .line 75
    .line 76
    new-array v1, v1, [Ljava/lang/String;

    .line 77
    .line 78
    move-object v9, v1

    .line 79
    goto :goto_0

    .line 80
    :cond_3
    move-object v9, v5

    .line 81
    :goto_0
    iput-object v6, p0, Lla/n$U;->v:Ljava/lang/Object;

    .line 82
    .line 83
    iput-object v5, p0, Lla/n$U;->y:Ljava/lang/Object;

    .line 84
    .line 85
    iput-boolean p1, p0, Lla/n$U;->x:Z

    .line 86
    .line 87
    iput v4, p0, Lla/n$U;->u:I

    .line 88
    .line 89
    const/4 v10, 0x0

    .line 90
    const/4 v12, 0x2

    .line 91
    const/4 v13, 0x0

    .line 92
    move-object v11, p0

    .line 93
    invoke-static/range {v8 .. v13}, Lla/n;->R(Lla/n;[Ljava/lang/String;ZLQa/e;ILjava/lang/Object;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    if-ne v1, v0, :cond_4

    .line 98
    .line 99
    goto :goto_2

    .line 100
    :cond_4
    move v1, p1

    .line 101
    move-object v4, v5

    .line 102
    move-object v5, v6

    .line 103
    :goto_1
    iget-object p1, v11, Lla/n$U;->w:Lla/n;

    .line 104
    .line 105
    invoke-static {p1}, Lla/n;->q(Lla/n;)Landroid/content/Context;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    iput-object v2, v11, Lla/n$U;->v:Ljava/lang/Object;

    .line 110
    .line 111
    iput-object v2, v11, Lla/n$U;->y:Ljava/lang/Object;

    .line 112
    .line 113
    iput v3, v11, Lla/n$U;->u:I

    .line 114
    .line 115
    invoke-static {p1, v4, v5, v1, p0}, Lma/b;->a(Landroid/content/Context;[Ljava/lang/String;Ljava/lang/String;ZLQa/e;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    if-ne p1, v0, :cond_5

    .line 120
    .line 121
    :goto_2
    return-object v0

    .line 122
    :cond_5
    return-object p1
.end method

.method public final z(Lxc/N;[Ljava/lang/Object;LQa/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance p1, Lla/n$U;

    .line 2
    .line 3
    iget-object v0, p0, Lla/n$U;->w:Lla/n;

    .line 4
    .line 5
    invoke-direct {p1, p3, v0}, Lla/n$U;-><init>(LQa/e;Lla/n;)V

    .line 6
    .line 7
    .line 8
    iput-object p2, p1, Lla/n$U;->v:Ljava/lang/Object;

    .line 9
    .line 10
    sget-object p2, LMa/D;->a:LMa/D;

    .line 11
    .line 12
    invoke-virtual {p1, p2}, Lla/n$U;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method
