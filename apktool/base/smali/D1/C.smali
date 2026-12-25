.class public final synthetic LD1/C;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements La8/e;


# direct methods
.method public synthetic constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LD1/A$k;

    invoke-virtual {p1}, LD1/A$k;->c()Landroid/os/Bundle;

    move-result-object p1

    return-object p1
.end method
