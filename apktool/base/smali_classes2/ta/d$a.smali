.class final Lta/d$a;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lta/d;->a(Landroid/content/ContentResolver;Landroid/net/Uri;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;LQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic A:[Ljava/lang/String;

.field final synthetic B:Ljava/lang/String;

.field final synthetic C:Lkotlin/jvm/functions/Function2;

.field u:I

.field private synthetic v:Ljava/lang/Object;

.field final synthetic w:Ljava/lang/String;

.field final synthetic x:Landroid/content/ContentResolver;

.field final synthetic y:Landroid/net/Uri;

.field final synthetic z:Ljava/lang/String;


# direct methods
.method constructor <init>(Ljava/lang/String;Landroid/content/ContentResolver;Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lta/d$a;->w:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lta/d$a;->x:Landroid/content/ContentResolver;

    .line 4
    .line 5
    iput-object p3, p0, Lta/d$a;->y:Landroid/net/Uri;

    .line 6
    .line 7
    iput-object p4, p0, Lta/d$a;->z:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p5, p0, Lta/d$a;->A:[Ljava/lang/String;

    .line 10
    .line 11
    iput-object p6, p0, Lta/d$a;->B:Ljava/lang/String;

    .line 12
    .line 13
    iput-object p7, p0, Lta/d$a;->C:Lkotlin/jvm/functions/Function2;

    .line 14
    .line 15
    const/4 p1, 0x2

    .line 16
    invoke-direct {p0, p1, p8}, LSa/m;-><init>(ILQa/e;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 9

    .line 1
    new-instance v0, Lta/d$a;

    .line 2
    .line 3
    iget-object v1, p0, Lta/d$a;->w:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, Lta/d$a;->x:Landroid/content/ContentResolver;

    .line 6
    .line 7
    iget-object v3, p0, Lta/d$a;->y:Landroid/net/Uri;

    .line 8
    .line 9
    iget-object v4, p0, Lta/d$a;->z:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v5, p0, Lta/d$a;->A:[Ljava/lang/String;

    .line 12
    .line 13
    iget-object v6, p0, Lta/d$a;->B:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v7, p0, Lta/d$a;->C:Lkotlin/jvm/functions/Function2;

    .line 16
    .line 17
    move-object v8, p2

    .line 18
    invoke-direct/range {v0 .. v8}, Lta/d$a;-><init>(Ljava/lang/String;Landroid/content/ContentResolver;Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;LQa/e;)V

    .line 19
    .line 20
    .line 21
    iput-object p1, v0, Lta/d$a;->v:Ljava/lang/Object;

    .line 22
    .line 23
    return-object v0
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lta/d$a;->u:I

    .line 5
    .line 6
    if-nez v0, :cond_2

    .line 7
    .line 8
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lta/d$a;->v:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p1, Lxc/N;

    .line 14
    .line 15
    iget-object v0, p0, Lta/d$a;->w:Ljava/lang/String;

    .line 16
    .line 17
    filled-new-array {v0}, [Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    iget-object v1, p0, Lta/d$a;->x:Landroid/content/ContentResolver;

    .line 22
    .line 23
    iget-object v2, p0, Lta/d$a;->y:Landroid/net/Uri;

    .line 24
    .line 25
    iget-object v4, p0, Lta/d$a;->z:Ljava/lang/String;

    .line 26
    .line 27
    iget-object v5, p0, Lta/d$a;->A:[Ljava/lang/String;

    .line 28
    .line 29
    iget-object v6, p0, Lta/d$a;->B:Ljava/lang/String;

    .line 30
    .line 31
    invoke-virtual/range {v1 .. v6}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    const/4 v0, 0x0

    .line 36
    if-eqz v1, :cond_1

    .line 37
    .line 38
    iget-object v2, p0, Lta/d$a;->w:Ljava/lang/String;

    .line 39
    .line 40
    iget-object v3, p0, Lta/d$a;->C:Lkotlin/jvm/functions/Function2;

    .line 41
    .line 42
    :try_start_0
    invoke-static {p1}, Lxc/O;->f(Lxc/N;)V

    .line 43
    .line 44
    .line 45
    invoke-interface {v1, v2}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    invoke-interface {v1}, Landroid/database/Cursor;->moveToFirst()Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    if-eqz v2, :cond_0

    .line 54
    .line 55
    invoke-static {p1}, LSa/b;->c(I)Ljava/lang/Integer;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-interface {v3, v1, p1}, Lkotlin/jvm/functions/Function2;->w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 63
    goto :goto_0

    .line 64
    :catchall_0
    move-exception v0

    .line 65
    move-object p1, v0

    .line 66
    goto :goto_1

    .line 67
    :cond_0
    move-object p1, v0

    .line 68
    :goto_0
    invoke-static {v1, v0}, LXa/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 69
    .line 70
    .line 71
    return-object p1

    .line 72
    :goto_1
    :try_start_1
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 73
    :catchall_1
    move-exception v0

    .line 74
    invoke-static {v1, p1}, LXa/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 75
    .line 76
    .line 77
    throw v0

    .line 78
    :cond_1
    return-object v0

    .line 79
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 80
    .line 81
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 82
    .line 83
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    throw p1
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
    invoke-virtual {p0, p1, p2}, Lta/d$a;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lta/d$a;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lta/d$a;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lta/d$a;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
