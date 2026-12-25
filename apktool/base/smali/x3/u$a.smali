.class public final Lx3/u$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lx3/u;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Lx3/S;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lx3/u$a;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Lx3/u;
    .locals 2

    .line 1
    new-instance v0, Lx3/u;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lx3/u;-><init>(Lx3/S;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method
