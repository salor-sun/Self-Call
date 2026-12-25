.class public final LH/d$f;
.super LH/d;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LH/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "f"
.end annotation


# static fields
.field public static final c:LH/d$f;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LH/d$f;

    .line 2
    .line 3
    invoke-direct {v0}, LH/d$f;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LH/d$f;->c:LH/d$f;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 3

    .line 1
    const/4 v0, 0x3

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    invoke-direct {p0, v2, v2, v0, v1}, LH/d;-><init>(IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method protected a(LH/e;LG/d;LG/D1;LG/p1;LH/f;)V
    .locals 0

    .line 1
    invoke-static {p3, p4}, LG/w;->v(LG/D1;LG/p1;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
