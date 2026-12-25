.class public final LE/h;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LE/h;

.field public static b:Lab/o;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LE/h;

    .line 2
    .line 3
    invoke-direct {v0}, LE/h;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LE/h;->a:LE/h;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    sget-object v1, LE/h$a;->r:LE/h$a;

    .line 10
    .line 11
    const v2, -0x3abe1610

    .line 12
    .line 13
    .line 14
    invoke-static {v2, v0, v1}, LO/g;->c(IZLjava/lang/Object;)LO/b;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sput-object v0, LE/h;->b:Lab/o;

    .line 19
    .line 20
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
.method public final a()Lab/o;
    .locals 1

    .line 1
    sget-object v0, LE/h;->b:Lab/o;

    .line 2
    .line 3
    return-object v0
.end method
