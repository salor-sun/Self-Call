.class public final Lqa/e$G0;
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
.field public static final q:Lqa/e$G0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lqa/e$G0;

    .line 2
    .line 3
    invoke-direct {v0}, Lqa/e$G0;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lqa/e$G0;->q:Lqa/e$G0;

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
    .locals 3

    .line 1
    sget-object v0, Lib/p;->c:Lib/p$a;

    .line 2
    .line 3
    const-class v1, Lexpo/modules/medialibrary/next/records/AssetField;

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
    const-class v2, Lexpo/modules/medialibrary/next/records/SortDescriptor;

    .line 14
    .line 15
    invoke-static {v2}, Lbb/E;->m(Ljava/lang/Class;)Lib/n;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v0, v2}, Lib/p$a;->d(Lib/n;)Lib/p;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const-class v2, Lexpo/modules/kotlin/types/Either;

    .line 24
    .line 25
    invoke-static {v2, v1, v0}, Lbb/E;->o(Ljava/lang/Class;Lib/p;Lib/p;)Lib/n;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lqa/e$G0;->a()Lib/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
