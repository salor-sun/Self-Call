.class public final LZ8/m$d;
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
    iput-object p1, p0, LZ8/m$d;->q:LZ8/m;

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
    .locals 2

    .line 1
    const-string v0, "<unused var>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "promise"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    check-cast p2, Ljava/util/Map;

    .line 12
    .line 13
    iget-object p1, p0, LZ8/m$d;->q:LZ8/m;

    .line 14
    .line 15
    invoke-static {p1}, LZ8/m;->r(LZ8/m;)V

    .line 16
    .line 17
    .line 18
    const-string p1, "id"

    .line 19
    .line 20
    invoke-interface {p2, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    check-cast p1, Ljava/lang/String;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 p1, 0x0

    .line 34
    :goto_0
    iget-object v0, p0, LZ8/m$d;->q:LZ8/m;

    .line 35
    .line 36
    invoke-static {}, LZ8/n;->b()Ljava/util/Set;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-static {v0, p1, v1}, LZ8/m;->u(LZ8/m;Ljava/lang/String;Ljava/util/Set;)LZ8/c;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    if-eqz p1, :cond_3

    .line 45
    .line 46
    iget-object v0, p0, LZ8/m$d;->q:LZ8/m;

    .line 47
    .line 48
    invoke-static {v0, p1, p2}, LZ8/m;->D(LZ8/m;LZ8/c;Ljava/util/Map;)LZ8/c;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {p1}, LZ8/c;->M()Ljava/util/ArrayList;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    iget-object p2, p0, LZ8/m$d;->q:LZ8/m;

    .line 57
    .line 58
    invoke-static {p2}, LZ8/m;->B(LZ8/m;)Landroid/content/ContentResolver;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    const-string v0, "com.android.contacts"

    .line 63
    .line 64
    invoke-virtual {p2, v0, p1}, Landroid/content/ContentResolver;->applyBatch(Ljava/lang/String;Ljava/util/ArrayList;)[Landroid/content/ContentProviderResult;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    const-string p2, "applyBatch(...)"

    .line 69
    .line 70
    invoke-static {p1, p2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    array-length p1, p1

    .line 74
    if-nez p1, :cond_1

    .line 75
    .line 76
    const/4 p1, 0x1

    .line 77
    goto :goto_1

    .line 78
    :cond_1
    const/4 p1, 0x0

    .line 79
    :goto_1
    if-nez p1, :cond_2

    .line 80
    .line 81
    return-void

    .line 82
    :cond_2
    new-instance p1, LZ8/h;

    .line 83
    .line 84
    invoke-direct {p1}, LZ8/h;-><init>()V

    .line 85
    .line 86
    .line 87
    throw p1

    .line 88
    :cond_3
    new-instance p1, LZ8/e;

    .line 89
    .line 90
    invoke-direct {p1}, LZ8/e;-><init>()V

    .line 91
    .line 92
    .line 93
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
    invoke-virtual {p0, p1, p2}, LZ8/m$d;->a([Ljava/lang/Object;LL9/s;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, LMa/D;->a:LMa/D;

    .line 9
    .line 10
    return-object p1
.end method
