.class public final LEa/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Le9/l;


# static fields
.field public static final a:LEa/p;

.field private static b:Lexpo/modules/quickactions/ActionObject;

.field private static c:Ljava/lang/Number;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LEa/p;

    .line 2
    .line 3
    invoke-direct {v0}, LEa/p;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LEa/p;->a:LEa/p;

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
.method public final a()Lexpo/modules/quickactions/ActionObject;
    .locals 1

    .line 1
    sget-object v0, LEa/p;->b:Lexpo/modules/quickactions/ActionObject;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()Ljava/lang/Number;
    .locals 1

    .line 1
    sget-object v0, LEa/p;->c:Ljava/lang/Number;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c(Lexpo/modules/quickactions/ActionObject;)V
    .locals 0

    .line 1
    sput-object p1, LEa/p;->b:Lexpo/modules/quickactions/ActionObject;

    .line 2
    .line 3
    return-void
.end method

.method public final d(Ljava/lang/Number;)V
    .locals 0

    .line 1
    sput-object p1, LEa/p;->c:Ljava/lang/Number;

    .line 2
    .line 3
    return-void
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "QuickActions"

    .line 2
    .line 3
    return-object v0
.end method
