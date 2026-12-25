.class public final Lo9/i$p;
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
    iput-object p2, p0, Lo9/i$p;->w:Lbb/D;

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
    invoke-virtual {p0, p1, p2, p3}, Lo9/i$p;->z(Lxc/N;[Ljava/lang/Object;LQa/e;)Ljava/lang/Object;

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
    iget v1, p0, Lo9/i$p;->u:I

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
    iget-object p1, p0, Lo9/i$p;->v:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p1, [Ljava/lang/Object;

    .line 30
    .line 31
    const/4 v1, 0x0

    .line 32
    aget-object v1, p1, v1

    .line 33
    .line 34
    aget-object p1, p1, v2

    .line 35
    .line 36
    check-cast p1, Ljava/lang/String;

    .line 37
    .line 38
    check-cast v1, Landroid/net/Uri;

    .line 39
    .line 40
    iget-object v3, p0, Lo9/i$p;->w:Lbb/D;

    .line 41
    .line 42
    iget-object v3, v3, Lbb/D;->q:Ljava/lang/Object;

    .line 43
    .line 44
    if-nez v3, :cond_2

    .line 45
    .line 46
    const-string v3, "filePickerLauncher"

    .line 47
    .line 48
    invoke-static {v3}, Lbb/n;->t(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    const/4 v3, 0x0

    .line 52
    goto :goto_0

    .line 53
    :cond_2
    check-cast v3, LN9/f;

    .line 54
    .line 55
    :goto_0
    new-instance v4, Lo9/e;

    .line 56
    .line 57
    sget-object v5, Lo9/r;->q:Lo9/r;

    .line 58
    .line 59
    invoke-direct {v4, v1, p1, v5}, Lo9/e;-><init>(Landroid/net/Uri;Ljava/lang/String;Lo9/r;)V

    .line 60
    .line 61
    .line 62
    iput v2, p0, Lo9/i$p;->u:I

    .line 63
    .line 64
    invoke-virtual {v3, v4, p0}, LN9/f;->a(Ljava/io/Serializable;LQa/e;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    if-ne p1, v0, :cond_3

    .line 69
    .line 70
    return-object v0

    .line 71
    :cond_3
    :goto_1
    check-cast p1, Lo9/f;

    .line 72
    .line 73
    instance-of v0, p1, Lo9/f$b;

    .line 74
    .line 75
    if-eqz v0, :cond_4

    .line 76
    .line 77
    check-cast p1, Lo9/f$b;

    .line 78
    .line 79
    invoke-virtual {p1}, Lo9/f$b;->a()Lexpo/modules/filesystem/FileSystemPath;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    const-string v0, "null cannot be cast to non-null type expo.modules.filesystem.FileSystemFile"

    .line 84
    .line 85
    invoke-static {p1, v0}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    check-cast p1, Lexpo/modules/filesystem/FileSystemFile;

    .line 89
    .line 90
    return-object p1

    .line 91
    :cond_4
    instance-of p1, p1, Lo9/f$a;

    .line 92
    .line 93
    if-eqz p1, :cond_5

    .line 94
    .line 95
    new-instance p1, Lo9/q;

    .line 96
    .line 97
    invoke-direct {p1}, Lo9/q;-><init>()V

    .line 98
    .line 99
    .line 100
    throw p1

    .line 101
    :cond_5
    new-instance p1, LMa/n;

    .line 102
    .line 103
    invoke-direct {p1}, LMa/n;-><init>()V

    .line 104
    .line 105
    .line 106
    throw p1
.end method

.method public final z(Lxc/N;[Ljava/lang/Object;LQa/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance p1, Lo9/i$p;

    .line 2
    .line 3
    iget-object v0, p0, Lo9/i$p;->w:Lbb/D;

    .line 4
    .line 5
    invoke-direct {p1, p3, v0}, Lo9/i$p;-><init>(LQa/e;Lbb/D;)V

    .line 6
    .line 7
    .line 8
    iput-object p2, p1, Lo9/i$p;->v:Ljava/lang/Object;

    .line 9
    .line 10
    sget-object p2, LMa/D;->a:LMa/D;

    .line 11
    .line 12
    invoke-virtual {p1, p2}, Lo9/i$p;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method
