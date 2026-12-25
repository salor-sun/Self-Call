.class public final LH/d$h;
.super LH/d;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LH/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "h"
.end annotation


# static fields
.field public static final c:LH/d$h;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LH/d$h;

    .line 2
    .line 3
    invoke-direct {v0}, LH/d$h;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LH/d$h;->c:LH/d$h;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    invoke-direct {p0, v2, v0, v0, v1}, LH/d;-><init>(IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method protected a(LH/e;LG/d;LG/D1;LG/p1;LH/f;)V
    .locals 0

    .line 1
    const-string p3, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>"

    .line 2
    .line 3
    invoke-static {p2, p3}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p3, 0x0

    .line 7
    invoke-static {p3}, LH/d$t;->a(I)I

    .line 8
    .line 9
    .line 10
    move-result p4

    .line 11
    invoke-interface {p1, p4}, LH/e;->a(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, [Ljava/lang/Object;

    .line 16
    .line 17
    array-length p4, p1

    .line 18
    :goto_0
    if-ge p3, p4, :cond_0

    .line 19
    .line 20
    aget-object p5, p1, p3

    .line 21
    .line 22
    invoke-interface {p2, p5}, LG/d;->h(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    add-int/lit8 p3, p3, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    return-void
.end method
