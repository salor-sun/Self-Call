.class public final Lexpo/modules/quickactions/a$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lexpo/modules/quickactions/a;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# static fields
.field public static final q:Lexpo/modules/quickactions/a$d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lexpo/modules/quickactions/a$d;

    invoke-direct {v0}, Lexpo/modules/quickactions/a$d;-><init>()V

    sput-object v0, Lexpo/modules/quickactions/a$d;->q:Lexpo/modules/quickactions/a$d;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Lib/n;
    .locals 2

    .line 1
    sget-object v0, Lib/p;->c:Lib/p$a;

    .line 2
    .line 3
    const-class v1, Lexpo/modules/quickactions/ActionObject;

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
    move-result-object v0

    .line 13
    const-class v1, Ljava/util/List;

    .line 14
    .line 15
    invoke-static {v1, v0}, Lbb/E;->n(Ljava/lang/Class;Lib/p;)Lib/n;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lexpo/modules/quickactions/a$d;->a()Lib/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
