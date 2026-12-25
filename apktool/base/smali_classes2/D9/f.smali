.class public final LD9/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJ3/n;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;IILD3/h;)LJ3/n$a;
    .locals 0

    .line 1
    check-cast p1, LD9/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, LD9/f;->c(LD9/e;IILD3/h;)LJ3/n$a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic b(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    check-cast p1, LD9/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LD9/f;->d(LD9/e;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public c(LD9/e;IILD3/h;)LJ3/n$a;
    .locals 17

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string v1, "model"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "options"

    .line 9
    .line 10
    move-object/from16 v2, p4

    .line 11
    .line 12
    invoke-static {v2, v1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0}, LD9/e;->a()Landroid/net/Uri;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v1}, Landroid/net/Uri;->getPathSegments()Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    const-string v1, "getPathSegments(...)"

    .line 24
    .line 25
    invoke-static {v2, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const/16 v9, 0x3e

    .line 29
    .line 30
    const/4 v10, 0x0

    .line 31
    const-string v3, "/"

    .line 32
    .line 33
    const/4 v4, 0x0

    .line 34
    const/4 v5, 0x0

    .line 35
    const/4 v6, 0x0

    .line 36
    const/4 v7, 0x0

    .line 37
    const/4 v8, 0x0

    .line 38
    invoke-static/range {v2 .. v10}, LNa/u;->t0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v11

    .line 42
    const/4 v15, 0x4

    .line 43
    const/16 v16, 0x0

    .line 44
    .line 45
    const-string v12, "\\"

    .line 46
    .line 47
    const-string v13, "/"

    .line 48
    .line 49
    const/4 v14, 0x0

    .line 50
    invoke-static/range {v11 .. v16}, Lvc/q;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    new-instance v2, LJ3/n$a;

    .line 55
    .line 56
    new-instance v3, LY3/c;

    .line 57
    .line 58
    invoke-direct {v3, v0}, LY3/c;-><init>(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    new-instance v0, LD9/d;

    .line 62
    .line 63
    invoke-direct {v0, v1}, LD9/d;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    invoke-direct {v2, v3, v0}, LJ3/n$a;-><init>(LD3/f;Lcom/bumptech/glide/load/data/d;)V

    .line 67
    .line 68
    .line 69
    return-object v2
.end method

.method public d(LD9/e;)Z
    .locals 1

    .line 1
    const-string v0, "model"

    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x1

    return p1
.end method
