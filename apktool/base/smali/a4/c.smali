.class public abstract La4/c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        La4/c$b;
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(La4/c$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, La4/c;-><init>()V

    return-void
.end method

.method public static a()La4/c;
    .locals 1

    .line 1
    new-instance v0, La4/c$b;

    .line 2
    .line 3
    invoke-direct {v0}, La4/c$b;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method abstract b(Z)V
.end method

.method public abstract c()V
.end method
