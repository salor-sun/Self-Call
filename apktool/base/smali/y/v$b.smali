.class public final Ly/v$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ly/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ly/v$b;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(LT/d$b;)Ly/v;
    .locals 1

    .line 1
    new-instance v0, Ly/v$d;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ly/v$d;-><init>(LT/d$b;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
