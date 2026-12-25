.class public final Ld6/b;
.super Lu5/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ld6/b$a;
    }
.end annotation


# static fields
.field public static final D:Ld6/b$a;


# instance fields
.field private final B:Lcom/facebook/react/bridge/ReadableMap;

.field private final C:Ld6/a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ld6/b$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Ld6/b$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Ld6/b;->D:Ld6/b$a;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(Lu5/c;Lcom/facebook/react/bridge/ReadableMap;Ld6/a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lu5/b;-><init>(Lu5/c;)V

    .line 3
    iput-object p2, p0, Ld6/b;->B:Lcom/facebook/react/bridge/ReadableMap;

    .line 4
    iput-object p3, p0, Ld6/b;->C:Ld6/a;

    return-void
.end method

.method public synthetic constructor <init>(Lu5/c;Lcom/facebook/react/bridge/ReadableMap;Ld6/a;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Ld6/b;-><init>(Lu5/c;Lcom/facebook/react/bridge/ReadableMap;Ld6/a;)V

    return-void
.end method


# virtual methods
.method public final A()Ld6/a;
    .locals 1

    .line 1
    iget-object v0, p0, Ld6/b;->C:Ld6/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final B()Lcom/facebook/react/bridge/ReadableMap;
    .locals 1

    .line 1
    iget-object v0, p0, Ld6/b;->B:Lcom/facebook/react/bridge/ReadableMap;

    .line 2
    .line 3
    return-object v0
.end method
