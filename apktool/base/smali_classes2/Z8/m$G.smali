.class public final LZ8/m$G;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ8/m;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic q:LZ8/m;


# direct methods
.method public constructor <init>(LZ8/m;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ8/m$G;->q:LZ8/m;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a([Ljava/lang/Object;LL9/s;)V
    .locals 3

    .line 1
    const-string v0, "<destruct>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "promise"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    aget-object v0, p1, v0

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    aget-object v1, p1, v1

    .line 16
    .line 17
    const/4 v2, 0x2

    .line 18
    aget-object p1, p1, v2

    .line 19
    .line 20
    check-cast p1, Ljava/util/Map;

    .line 21
    .line 22
    check-cast v1, Ljava/util/Map;

    .line 23
    .line 24
    check-cast v0, Ljava/lang/String;

    .line 25
    .line 26
    iget-object p1, p0, LZ8/m$G;->q:LZ8/m;

    .line 27
    .line 28
    invoke-static {p1}, LZ8/m;->s(LZ8/m;)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, LZ8/m$G;->q:LZ8/m;

    .line 32
    .line 33
    invoke-static {p1}, LZ8/m;->w(LZ8/m;)LL9/s;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    if-nez p1, :cond_3

    .line 38
    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    iget-object p1, p0, LZ8/m$G;->q:LZ8/m;

    .line 42
    .line 43
    invoke-static {}, LZ8/n;->b()Ljava/util/Set;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-static {p1, v0, v2}, LZ8/m;->u(LZ8/m;Ljava/lang/String;Ljava/util/Set;)LZ8/c;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    if-eqz p1, :cond_0

    .line 52
    .line 53
    iget-object v0, p0, LZ8/m$G;->q:LZ8/m;

    .line 54
    .line 55
    invoke-static {v0, p1, p2}, LZ8/m;->E(LZ8/m;LZ8/c;LL9/s;)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    new-instance p1, LZ8/e;

    .line 60
    .line 61
    invoke-direct {p1}, LZ8/e;-><init>()V

    .line 62
    .line 63
    .line 64
    throw p1

    .line 65
    :cond_1
    :goto_0
    if-eqz v1, :cond_2

    .line 66
    .line 67
    iget-object p1, p0, LZ8/m$G;->q:LZ8/m;

    .line 68
    .line 69
    const/4 v0, 0x0

    .line 70
    invoke-static {p1, v0, v1}, LZ8/m;->D(LZ8/m;LZ8/c;Ljava/util/Map;)LZ8/c;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    iget-object v0, p0, LZ8/m$G;->q:LZ8/m;

    .line 75
    .line 76
    invoke-static {v0, p1, p2}, LZ8/m;->F(LZ8/m;LZ8/c;LL9/s;)V

    .line 77
    .line 78
    .line 79
    :cond_2
    return-void

    .line 80
    :cond_3
    new-instance p1, LZ8/d;

    .line 81
    .line 82
    invoke-direct {p1}, LZ8/d;-><init>()V

    .line 83
    .line 84
    .line 85
    throw p1
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, [Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p2, LL9/s;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LZ8/m$G;->a([Ljava/lang/Object;LL9/s;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, LMa/D;->a:LMa/D;

    .line 9
    .line 10
    return-object p1
.end method
