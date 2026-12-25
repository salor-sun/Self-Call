.class final LBc/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LQa/e;


# static fields
.field public static final q:LBc/n;

.field private static final r:LQa/i;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LBc/n;

    .line 2
    .line 3
    invoke-direct {v0}, LBc/n;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LBc/n;->q:LBc/n;

    .line 7
    .line 8
    sget-object v0, LQa/j;->q:LQa/j;

    .line 9
    .line 10
    sput-object v0, LBc/n;->r:LQa/i;

    .line 11
    .line 12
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
.method public H(Ljava/lang/Object;)V
    .locals 0

    .line 1
    return-void
.end method

.method public a()LQa/i;
    .locals 1

    .line 1
    sget-object v0, LBc/n;->r:LQa/i;

    .line 2
    .line 3
    return-object v0
.end method
