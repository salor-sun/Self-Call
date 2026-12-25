.class final Ly/v$c;
.super Ly/v;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ly/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "c"
.end annotation


# static fields
.field public static final e:Ly/v$c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ly/v$c;

    .line 2
    .line 3
    invoke-direct {v0}, Ly/v$c;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ly/v$c;->e:Ly/v$c;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Ly/v;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public a(ILK0/t;Landroidx/compose/ui/layout/m;I)I
    .locals 0

    .line 1
    sget-object p3, LK0/t;->q:LK0/t;

    .line 2
    .line 3
    if-ne p2, p3, :cond_0

    .line 4
    .line 5
    return p1

    .line 6
    :cond_0
    const/4 p1, 0x0

    .line 7
    return p1
.end method
