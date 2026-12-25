.class public final LI0/o$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LI0/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LI0/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# static fields
.field public static final b:LI0/o$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LI0/o$b;

    .line 2
    .line 3
    invoke-direct {v0}, LI0/o$b;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LI0/o$b;->b:LI0/o$b;

    .line 7
    .line 8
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
.method public a()F
    .locals 1

    .line 1
    const/high16 v0, 0x7fc00000    # Float.NaN

    .line 2
    .line 3
    return v0
.end method

.method public b()J
    .locals 2

    .line 1
    sget-object v0, La0/Z;->b:La0/Z$a;

    .line 2
    .line 3
    invoke-virtual {v0}, La0/Z$a;->e()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public i()La0/P;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method
