.class public final Lqa/e$q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lqa/e;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# static fields
.field public static final q:Lqa/e$q;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lqa/e$q;

    .line 2
    .line 3
    invoke-direct {v0}, Lqa/e$q;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lqa/e$q;->q:Lqa/e$q;

    .line 7
    .line 8
    return-void
.end method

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
.method public final a()Lib/n;
    .locals 4

    .line 1
    sget-object v0, Lib/p;->c:Lib/p$a;

    .line 2
    .line 3
    const-class v1, Lexpo/modules/medialibrary/next/objects/asset/Asset;

    .line 4
    .line 5
    invoke-static {v1}, Lbb/E;->m(Ljava/lang/Class;)Lib/n;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Lib/p$a;->d(Lib/n;)Lib/p;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const-class v2, Ljava/util/List;

    .line 14
    .line 15
    invoke-static {v2, v1}, Lbb/E;->n(Ljava/lang/Class;Lib/p;)Lib/n;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Lib/p$a;->d(Lib/n;)Lib/p;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    const-class v3, Landroid/net/Uri;

    .line 24
    .line 25
    invoke-static {v3}, Lbb/E;->m(Ljava/lang/Class;)Lib/n;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v0, v3}, Lib/p$a;->d(Lib/n;)Lib/p;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    invoke-static {v2, v3}, Lbb/E;->n(Ljava/lang/Class;Lib/p;)Lib/n;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-virtual {v0, v2}, Lib/p$a;->d(Lib/n;)Lib/p;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    const-class v2, Lexpo/modules/kotlin/types/Either;

    .line 42
    .line 43
    invoke-static {v2, v1, v0}, Lbb/E;->o(Ljava/lang/Class;Lib/p;Lib/p;)Lib/n;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lqa/e$q;->a()Lib/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
