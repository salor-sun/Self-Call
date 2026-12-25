.class public abstract Lta/a;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:Landroid/net/Uri;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "external"

    .line 2
    .line 3
    invoke-static {v0}, Landroid/provider/MediaStore$Files;->getContentUri(Ljava/lang/String;)Landroid/net/Uri;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "getContentUri(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    sput-object v0, Lta/a;->a:Landroid/net/Uri;

    .line 13
    .line 14
    return-void
.end method

.method public static final a()Landroid/net/Uri;
    .locals 1

    .line 1
    sget-object v0, Lta/a;->a:Landroid/net/Uri;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final b(Landroid/content/ContentResolver;Ljava/lang/String;LQa/e;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-static {}, Lxc/c0;->b()Lxc/J;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lta/a$a;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, p1, v2}, Lta/a$a;-><init>(Landroid/content/ContentResolver;Ljava/lang/String;LQa/e;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0, v1, p2}, Lxc/i;->f(LQa/i;Lkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static final c(Landroid/content/ContentResolver;Ljava/lang/String;LQa/e;)Ljava/lang/Object;
    .locals 10

    .line 1
    sget-object v1, Lta/a;->a:Landroid/net/Uri;

    .line 2
    .line 3
    sget-object v3, Lta/a$b;->z:Lta/a$b;

    .line 4
    .line 5
    filled-new-array {p1}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v5

    .line 9
    const/16 v8, 0x20

    .line 10
    .line 11
    const/4 v9, 0x0

    .line 12
    const-string v2, "_data"

    .line 13
    .line 14
    const-string v4, "bucket_id = ?"

    .line 15
    .line 16
    const/4 v6, 0x0

    .line 17
    move-object v0, p0

    .line 18
    move-object v7, p2

    .line 19
    invoke-static/range {v0 .. v9}, Lta/d;->b(Landroid/content/ContentResolver;Landroid/net/Uri;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;LQa/e;ILjava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

.method public static final d(Landroid/content/ContentResolver;Ljava/lang/String;LQa/e;)Ljava/lang/Object;
    .locals 10

    .line 1
    sget-object v1, Lta/a;->a:Landroid/net/Uri;

    .line 2
    .line 3
    sget-object v3, Lta/a$c;->z:Lta/a$c;

    .line 4
    .line 5
    filled-new-array {p1}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v5

    .line 9
    const/16 v8, 0x20

    .line 10
    .line 11
    const/4 v9, 0x0

    .line 12
    const-string v2, "bucket_id"

    .line 13
    .line 14
    const-string v4, "relative_path = ?"

    .line 15
    .line 16
    const/4 v6, 0x0

    .line 17
    move-object v0, p0

    .line 18
    move-object v7, p2

    .line 19
    invoke-static/range {v0 .. v9}, Lta/d;->b(Landroid/content/ContentResolver;Landroid/net/Uri;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;LQa/e;ILjava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

.method public static final e(Landroid/content/ContentResolver;Ljava/lang/String;LQa/e;)Ljava/lang/Object;
    .locals 11

    .line 1
    instance-of v0, p2, Lta/a$d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lta/a$d;

    .line 7
    .line 8
    iget v1, v0, Lta/a$d;->u:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lta/a$d;->u:I

    .line 18
    .line 19
    :goto_0
    move-object v8, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance v0, Lta/a$d;

    .line 22
    .line 23
    invoke-direct {v0, p2}, Lta/a$d;-><init>(LQa/e;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-object p2, v8, Lta/a$d;->t:Ljava/lang/Object;

    .line 28
    .line 29
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iget v1, v8, Lta/a$d;->u:I

    .line 34
    .line 35
    const/4 v2, 0x1

    .line 36
    if-eqz v1, :cond_2

    .line 37
    .line 38
    if-ne v1, v2, :cond_1

    .line 39
    .line 40
    invoke-static {p2}, LMa/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_2
    invoke-static {p2}, LMa/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    move p2, v2

    .line 56
    sget-object v2, Lta/a;->a:Landroid/net/Uri;

    .line 57
    .line 58
    sget-object v4, Lta/a$e;->q:Lta/a$e;

    .line 59
    .line 60
    filled-new-array {p1}, [Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v6

    .line 64
    iput p2, v8, Lta/a$d;->u:I

    .line 65
    .line 66
    const-string v3, "relative_path"

    .line 67
    .line 68
    const-string v5, "bucket_id = ?"

    .line 69
    .line 70
    const/4 v7, 0x0

    .line 71
    const/16 v9, 0x20

    .line 72
    .line 73
    const/4 v10, 0x0

    .line 74
    move-object v1, p0

    .line 75
    invoke-static/range {v1 .. v10}, Lta/d;->b(Landroid/content/ContentResolver;Landroid/net/Uri;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;LQa/e;ILjava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    if-ne p2, v0, :cond_3

    .line 80
    .line 81
    return-object v0

    .line 82
    :cond_3
    :goto_2
    check-cast p2, LAa/b;

    .line 83
    .line 84
    if-eqz p2, :cond_4

    .line 85
    .line 86
    invoke-virtual {p2}, LAa/b;->g()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    return-object p0

    .line 91
    :cond_4
    const/4 p0, 0x0

    .line 92
    return-object p0
.end method

.method public static final f(Landroid/content/ContentResolver;Ljava/lang/String;LQa/e;)Ljava/lang/Object;
    .locals 10

    .line 1
    sget-object v1, Lta/a;->a:Landroid/net/Uri;

    .line 2
    .line 3
    sget-object v3, Lta/a$f;->z:Lta/a$f;

    .line 4
    .line 5
    filled-new-array {p1}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v5

    .line 9
    const/16 v8, 0x20

    .line 10
    .line 11
    const/4 v9, 0x0

    .line 12
    const-string v2, "bucket_display_name"

    .line 13
    .line 14
    const-string v4, "bucket_id = ?"

    .line 15
    .line 16
    const/4 v6, 0x0

    .line 17
    move-object v0, p0

    .line 18
    move-object v7, p2

    .line 19
    invoke-static/range {v0 .. v9}, Lta/d;->b(Landroid/content/ContentResolver;Landroid/net/Uri;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;LQa/e;ILjava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method
