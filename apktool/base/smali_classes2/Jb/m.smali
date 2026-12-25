.class LJb/m;
.super Ljava/lang/Object;

# interfaces
.implements Lab/a;


# static fields
.field public static final q:LJb/m;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LJb/m;

    .line 2
    .line 3
    invoke-direct {v0}, LJb/m;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LJb/m;->q:LJb/m;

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
.method public invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-static {}, LJb/n;->b()Ljava/util/Collection;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
