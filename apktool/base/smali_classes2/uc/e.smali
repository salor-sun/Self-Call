.class final Luc/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Luc/i;
.implements Luc/c;


# static fields
.field public static final a:Luc/e;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Luc/e;

    .line 2
    .line 3
    invoke-direct {v0}, Luc/e;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Luc/e;->a:Luc/e;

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
.method public bridge synthetic a(I)Luc/i;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Luc/e;->b(I)Luc/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public b(I)Luc/e;
    .locals 0

    .line 1
    sget-object p1, Luc/e;->a:Luc/e;

    .line 2
    .line 3
    return-object p1
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 1

    .line 1
    sget-object v0, LNa/G;->q:LNa/G;

    .line 2
    .line 3
    return-object v0
.end method
