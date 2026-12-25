.class public abstract LG/D;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:LG/h2;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method private constructor <init>(Lab/a;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, LG/p0;

    invoke-direct {v0, p1}, LG/p0;-><init>(Lab/a;)V

    iput-object v0, p0, LG/D;->a:LG/h2;

    return-void
.end method

.method public synthetic constructor <init>(Lab/a;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LG/D;-><init>(Lab/a;)V

    return-void
.end method


# virtual methods
.method public a()LG/h2;
    .locals 1

    .line 1
    iget-object v0, p0, LG/D;->a:LG/h2;

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract b(LG/X0;LG/h2;)LG/h2;
.end method
