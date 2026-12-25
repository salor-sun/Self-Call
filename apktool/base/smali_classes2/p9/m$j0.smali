.class public final Lp9/m$j0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lp9/m;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic q:Lp9/m;


# direct methods
.method public constructor <init>(Lp9/m;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp9/m$j0;->q:Lp9/m;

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
    .locals 6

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
    aget-object v2, p1, v2

    .line 19
    .line 20
    const/4 v3, 0x3

    .line 21
    aget-object p1, p1, v3

    .line 22
    .line 23
    check-cast p1, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;

    .line 24
    .line 25
    check-cast v2, Ljava/lang/String;

    .line 26
    .line 27
    check-cast v1, Ljava/lang/String;

    .line 28
    .line 29
    check-cast v0, Ljava/lang/String;

    .line 30
    .line 31
    new-instance v3, Lp9/m$j;

    .line 32
    .line 33
    iget-object v4, p0, Lp9/m$j0;->q:Lp9/m;

    .line 34
    .line 35
    invoke-direct {v3, v2, v4}, Lp9/m$j;-><init>(Ljava/lang/String;Lp9/m;)V

    .line 36
    .line 37
    .line 38
    iget-object v4, p0, Lp9/m$j0;->q:Lp9/m;

    .line 39
    .line 40
    new-instance v5, Lp9/m$k;

    .line 41
    .line 42
    invoke-direct {v5, v3}, Lp9/m$k;-><init>(Lp9/c;)V

    .line 43
    .line 44
    .line 45
    invoke-static {v4, v0, v1, p1, v5}, Lp9/m;->p(Lp9/m;Ljava/lang/String;Ljava/lang/String;Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;Lp9/s;)LHc/B;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    iget-object v0, p0, Lp9/m$j0;->q:Lp9/m;

    .line 50
    .line 51
    invoke-static {v0}, Lp9/m;->E(Lp9/m;)LHc/z;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, p1}, LHc/z;->c(LHc/B;)LHc/e;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    iget-object v0, p0, Lp9/m$j0;->q:Lp9/m;

    .line 63
    .line 64
    invoke-static {v0}, Lp9/m;->G(Lp9/m;)Ljava/util/Map;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    new-instance v1, Lp9/m$e;

    .line 69
    .line 70
    invoke-direct {v1, p1}, Lp9/m$e;-><init>(LHc/e;)V

    .line 71
    .line 72
    .line 73
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    new-instance v0, Lp9/m$i;

    .line 77
    .line 78
    iget-object v1, p0, Lp9/m$j0;->q:Lp9/m;

    .line 79
    .line 80
    invoke-direct {v0, p2, v1}, Lp9/m$i;-><init>(LL9/s;Lp9/m;)V

    .line 81
    .line 82
    .line 83
    invoke-interface {p1, v0}, LHc/e;->P(LHc/f;)V

    .line 84
    .line 85
    .line 86
    return-void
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
    invoke-virtual {p0, p1, p2}, Lp9/m$j0;->a([Ljava/lang/Object;LL9/s;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, LMa/D;->a:LMa/D;

    .line 9
    .line 10
    return-object p1
.end method
