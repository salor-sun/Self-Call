.class public final Lo9/i$m;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lab/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo9/i;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field u:I

.field synthetic v:Ljava/lang/Object;

.field final synthetic w:Lbb/D;


# direct methods
.method public constructor <init>(LQa/e;Lbb/D;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lo9/i$m;->w:Lbb/D;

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
    invoke-virtual {p0, p1, p2, p3}, Lo9/i$m;->z(Lxc/N;[Ljava/lang/Object;LQa/e;)Ljava/lang/Object;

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
    iget v1, p0, Lo9/i$m;->u:I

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
    goto :goto_1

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
    iget-object p1, p0, Lo9/i$m;->v:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p1, [Ljava/lang/Object;

    .line 30
    .line 31
    const/4 v1, 0x0

    .line 32
    aget-object p1, p1, v1

    .line 33
    .line 34
    check-cast p1, Landroid/net/Uri;

    .line 35
    .line 36
    iget-object v1, p0, Lo9/i$m;->w:Lbb/D;

    .line 37
    .line 38
    iget-object v1, v1, Lbb/D;->q:Ljava/lang/Object;

    .line 39
    .line 40
    const/4 v3, 0x0

    .line 41
    if-nez v1, :cond_2

    .line 42
    .line 43
    const-string v1, "filePickerLauncher"

    .line 44
    .line 45
    invoke-static {v1}, Lbb/n;->t(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    move-object v1, v3

    .line 49
    goto :goto_0

    .line 50
    :cond_2
    check-cast v1, LN9/f;

    .line 51
    .line 52
    :goto_0
    new-instance v4, Lo9/e;

    .line 53
    .line 54
    sget-object v5, Lo9/r;->r:Lo9/r;

    .line 55
    .line 56
    invoke-direct {v4, p1, v3, v5}, Lo9/e;-><init>(Landroid/net/Uri;Ljava/lang/String;Lo9/r;)V

    .line 57
    .line 58
    .line 59
    iput v2, p0, Lo9/i$m;->u:I

    .line 60
    .line 61
    invoke-virtual {v1, v4, p0}, LN9/f;->a(Ljava/io/Serializable;LQa/e;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    if-ne p1, v0, :cond_3

    .line 66
    .line 67
    return-object v0

    .line 68
    :cond_3
    :goto_1
    check-cast p1, Lo9/f;

    .line 69
    .line 70
    instance-of v0, p1, Lo9/f$b;

    .line 71
    .line 72
    if-eqz v0, :cond_4

    .line 73
    .line 74
    check-cast p1, Lo9/f$b;

    .line 75
    .line 76
    invoke-virtual {p1}, Lo9/f$b;->a()Lexpo/modules/filesystem/FileSystemPath;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    const-string v0, "null cannot be cast to non-null type expo.modules.filesystem.FileSystemDirectory"

    .line 81
    .line 82
    invoke-static {p1, v0}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    check-cast p1, Lexpo/modules/filesystem/FileSystemDirectory;

    .line 86
    .line 87
    return-object p1

    .line 88
    :cond_4
    instance-of p1, p1, Lo9/f$a;

    .line 89
    .line 90
    if-eqz p1, :cond_5

    .line 91
    .line 92
    new-instance p1, Lo9/q;

    .line 93
    .line 94
    invoke-direct {p1}, Lo9/q;-><init>()V

    .line 95
    .line 96
    .line 97
    throw p1

    .line 98
    :cond_5
    new-instance p1, LMa/n;

    .line 99
    .line 100
    invoke-direct {p1}, LMa/n;-><init>()V

    .line 101
    .line 102
    .line 103
    throw p1
.end method

.method public final z(Lxc/N;[Ljava/lang/Object;LQa/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance p1, Lo9/i$m;

    .line 2
    .line 3
    iget-object v0, p0, Lo9/i$m;->w:Lbb/D;

    .line 4
    .line 5
    invoke-direct {p1, p3, v0}, Lo9/i$m;-><init>(LQa/e;Lbb/D;)V

    .line 6
    .line 7
    .line 8
    iput-object p2, p1, Lo9/i$m;->v:Ljava/lang/Object;

    .line 9
    .line 10
    sget-object p2, LMa/D;->a:LMa/D;

    .line 11
    .line 12
    invoke-virtual {p1, p2}, Lo9/i$m;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method
