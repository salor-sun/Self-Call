.class public final LZ8/m$A;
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
    iput-object p1, p0, LZ8/m$A;->q:LZ8/m;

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
    .locals 10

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
    aget-object v1, p1, v0

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    aget-object p1, p1, v2

    .line 11
    .line 12
    check-cast p1, Ljava/lang/String;

    .line 13
    .line 14
    check-cast v1, Ljava/util/Map;

    .line 15
    .line 16
    iget-object p1, p0, LZ8/m$A;->q:LZ8/m;

    .line 17
    .line 18
    invoke-static {p1}, LZ8/m;->r(LZ8/m;)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, LZ8/m$A;->q:LZ8/m;

    .line 22
    .line 23
    const/4 v3, 0x0

    .line 24
    invoke-static {p1, v3, v1}, LZ8/m;->D(LZ8/m;LZ8/c;Ljava/util/Map;)LZ8/c;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p1}, LZ8/c;->K()Ljava/util/ArrayList;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iget-object v1, p0, LZ8/m$A;->q:LZ8/m;

    .line 33
    .line 34
    invoke-static {v1}, LZ8/m;->B(LZ8/m;)Landroid/content/ContentResolver;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    const-string v4, "com.android.contacts"

    .line 39
    .line 40
    invoke-virtual {v1, v4, p1}, Landroid/content/ContentResolver;->applyBatch(Ljava/lang/String;Ljava/util/ArrayList;)[Landroid/content/ContentProviderResult;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    const-string v1, "applyBatch(...)"

    .line 45
    .line 46
    invoke-static {p1, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    array-length v1, p1

    .line 50
    if-nez v1, :cond_0

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    move v2, v0

    .line 54
    :goto_0
    if-nez v2, :cond_2

    .line 55
    .line 56
    iget-object v1, p0, LZ8/m$A;->q:LZ8/m;

    .line 57
    .line 58
    invoke-static {v1}, LZ8/m;->B(LZ8/m;)Landroid/content/ContentResolver;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    aget-object p1, p1, v0

    .line 63
    .line 64
    iget-object v5, p1, Landroid/content/ContentProviderResult;->uri:Landroid/net/Uri;

    .line 65
    .line 66
    invoke-static {v5}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    const-string p1, "contact_id"

    .line 70
    .line 71
    filled-new-array {p1}, [Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v6

    .line 75
    const/4 v8, 0x0

    .line 76
    const/4 v9, 0x0

    .line 77
    const/4 v7, 0x0

    .line 78
    invoke-virtual/range {v4 .. v9}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    if-eqz p1, :cond_1

    .line 83
    .line 84
    :try_start_0
    invoke-interface {p1}, Landroid/database/Cursor;->moveToNext()Z

    .line 85
    .line 86
    .line 87
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 88
    .line 89
    .line 90
    move-result-wide v0

    .line 91
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 95
    invoke-static {p1, v3}, LXa/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 96
    .line 97
    .line 98
    return-object v0

    .line 99
    :catchall_0
    move-exception v0

    .line 100
    move-object v1, v0

    .line 101
    goto :goto_1

    .line 102
    :cond_1
    :try_start_1
    new-instance v0, LZ8/s;

    .line 103
    .line 104
    invoke-direct {v0}, LZ8/s;-><init>()V

    .line 105
    .line 106
    .line 107
    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 108
    :goto_1
    :try_start_2
    throw v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 109
    :catchall_1
    move-exception v0

    .line 110
    invoke-static {p1, v1}, LXa/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 111
    .line 112
    .line 113
    throw v0

    .line 114
    :cond_2
    new-instance p1, LZ8/a;

    .line 115
    .line 116
    invoke-direct {p1}, LZ8/a;-><init>()V

    .line 117
    .line 118
    .line 119
    throw p1
.end method

.method public bridge synthetic c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, [Ljava/lang/Object;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LZ8/m$A;->a([Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
