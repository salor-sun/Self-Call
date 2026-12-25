.class public final LZ8/m$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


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
    iput-object p1, p0, LZ8/m$f;->q:LZ8/m;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    const-string v0, "<destruct>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    aget-object p1, p1, v0

    .line 8
    .line 9
    check-cast p1, Ljava/util/Map;

    .line 10
    .line 11
    iget-object v1, p0, LZ8/m$f;->q:LZ8/m;

    .line 12
    .line 13
    invoke-static {v1}, LZ8/m;->r(LZ8/m;)V

    .line 14
    .line 15
    .line 16
    const-string v1, "id"

    .line 17
    .line 18
    invoke-interface {p1, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Ljava/lang/String;

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 v1, 0x0

    .line 32
    :goto_0
    iget-object v2, p0, LZ8/m$f;->q:LZ8/m;

    .line 33
    .line 34
    invoke-static {}, LZ8/n;->b()Ljava/util/Set;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    invoke-static {v2, v1, v3}, LZ8/m;->u(LZ8/m;Ljava/lang/String;Ljava/util/Set;)LZ8/c;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    if-eqz v2, :cond_3

    .line 43
    .line 44
    iget-object v3, p0, LZ8/m$f;->q:LZ8/m;

    .line 45
    .line 46
    invoke-static {v3, v2, p1}, LZ8/m;->D(LZ8/m;LZ8/c;Ljava/util/Map;)LZ8/c;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p1}, LZ8/c;->M()Ljava/util/ArrayList;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    iget-object v2, p0, LZ8/m$f;->q:LZ8/m;

    .line 55
    .line 56
    invoke-static {v2}, LZ8/m;->B(LZ8/m;)Landroid/content/ContentResolver;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    const-string v3, "com.android.contacts"

    .line 61
    .line 62
    invoke-virtual {v2, v3, p1}, Landroid/content/ContentResolver;->applyBatch(Ljava/lang/String;Ljava/util/ArrayList;)[Landroid/content/ContentProviderResult;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    const-string v2, "applyBatch(...)"

    .line 67
    .line 68
    invoke-static {p1, v2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    array-length p1, p1

    .line 72
    if-nez p1, :cond_1

    .line 73
    .line 74
    const/4 v0, 0x1

    .line 75
    :cond_1
    if-nez v0, :cond_2

    .line 76
    .line 77
    return-object v1

    .line 78
    :cond_2
    new-instance p1, LZ8/h;

    .line 79
    .line 80
    invoke-direct {p1}, LZ8/h;-><init>()V

    .line 81
    .line 82
    .line 83
    throw p1

    .line 84
    :cond_3
    new-instance p1, LZ8/e;

    .line 85
    .line 86
    invoke-direct {p1}, LZ8/e;-><init>()V

    .line 87
    .line 88
    .line 89
    throw p1
.end method

.method public bridge synthetic c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, [Ljava/lang/Object;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LZ8/m$f;->a([Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
