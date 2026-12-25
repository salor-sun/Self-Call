.class public Ld9/d;
.super Ld9/a;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const-string v0, "Current activity not found. Make sure to call this method while your application is in foreground."

    .line 2
    .line 3
    invoke-direct {p0, v0}, Ld9/a;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "E_CURRENT_ACTIVITY_NOT_FOUND"

    .line 2
    .line 3
    return-object v0
.end method
