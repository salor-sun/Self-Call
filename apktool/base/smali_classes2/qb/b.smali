.class final Lqb/b;
.super Lob/i;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lqb/b$a;
    }
.end annotation


# static fields
.field public static final h:Lqb/b$a;

.field private static final i:Lob/i;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lqb/b$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lqb/b$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lqb/b;->h:Lqb/b$a;

    .line 8
    .line 9
    new-instance v0, Lqb/b;

    .line 10
    .line 11
    invoke-direct {v0}, Lqb/b;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lqb/b;->i:Lob/i;

    .line 15
    .line 16
    return-void
.end method

.method private constructor <init>()V
    .locals 2

    .line 1
    new-instance v0, Lhc/f;

    .line 2
    .line 3
    const-string v1, "FallbackBuiltIns"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lhc/f;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0, v0}, Lob/i;-><init>(Lhc/n;)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    invoke-virtual {p0, v0}, Lob/i;->f(Z)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public static final synthetic G0()Lob/i;
    .locals 1

    .line 1
    sget-object v0, Lqb/b;->i:Lob/i;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method protected H0()Ltb/c$a;
    .locals 1

    .line 1
    sget-object v0, Ltb/c$a;->a:Ltb/c$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic N()Ltb/c;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lqb/b;->H0()Ltb/c$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
