.class final Landroidx/compose/foundation/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu/p;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/m$a;
    }
.end annotation


# static fields
.field public static final a:Landroidx/compose/foundation/m;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Landroidx/compose/foundation/m;

    invoke-direct {v0}, Landroidx/compose/foundation/m;-><init>()V

    sput-object v0, Landroidx/compose/foundation/m;->a:Landroidx/compose/foundation/m;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public b(Lw/i;)Lo0/j;
    .locals 1

    .line 1
    new-instance v0, Landroidx/compose/foundation/m$a;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Landroidx/compose/foundation/m$a;-><init>(Lw/i;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 0

    if-ne p1, p0, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public hashCode()I
    .locals 1

    const/4 v0, -0x1

    return v0
.end method
