.class public final Lqa/e$H0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lqa/e;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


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
    aget-object v0, p1, v0

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    aget-object p1, p1, v1

    .line 11
    .line 12
    check-cast p1, Lexpo/modules/kotlin/types/Either;

    .line 13
    .line 14
    check-cast v0, Lexpo/modules/medialibrary/next/objects/query/Query;

    .line 15
    .line 16
    const-class v1, Lexpo/modules/medialibrary/next/records/AssetField;

    .line 17
    .line 18
    invoke-static {v1}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {p1, v2}, Lexpo/modules/kotlin/types/Either;->e(Lib/d;)Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_0

    .line 27
    .line 28
    invoke-static {v1}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {p1, v1}, Lexpo/modules/kotlin/types/Either;->b(Lib/d;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    check-cast p1, Lexpo/modules/medialibrary/next/records/AssetField;

    .line 37
    .line 38
    new-instance v1, Lexpo/modules/medialibrary/next/records/SortDescriptor;

    .line 39
    .line 40
    const/4 v2, 0x2

    .line 41
    const/4 v3, 0x0

    .line 42
    invoke-direct {v1, p1, v3, v2, v3}, Lexpo/modules/medialibrary/next/records/SortDescriptor;-><init>(Lexpo/modules/medialibrary/next/records/AssetField;Ljava/lang/Boolean;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v1}, Lexpo/modules/medialibrary/next/objects/query/Query;->W0(Lexpo/modules/medialibrary/next/records/SortDescriptor;)Lexpo/modules/medialibrary/next/objects/query/Query;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    return-object p1

    .line 50
    :cond_0
    const-class v1, Lexpo/modules/medialibrary/next/records/SortDescriptor;

    .line 51
    .line 52
    invoke-static {v1}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-virtual {p1, v1}, Lexpo/modules/kotlin/types/Either;->c(Lib/d;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    check-cast p1, Lexpo/modules/medialibrary/next/records/SortDescriptor;

    .line 61
    .line 62
    invoke-virtual {v0, p1}, Lexpo/modules/medialibrary/next/objects/query/Query;->W0(Lexpo/modules/medialibrary/next/records/SortDescriptor;)Lexpo/modules/medialibrary/next/objects/query/Query;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    return-object p1
.end method

.method public bridge synthetic c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, [Ljava/lang/Object;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lqa/e$H0;->a([Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
