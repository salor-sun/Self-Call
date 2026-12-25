.class public final synthetic Lz1/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LW2/f$b;


# instance fields
.field public final synthetic a:Lz1/b;


# direct methods
.method public synthetic constructor <init>(Lz1/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lz1/a;->a:Lz1/b;

    return-void
.end method


# virtual methods
.method public final a()Landroid/os/Bundle;
    .locals 1

    .line 1
    iget-object v0, p0, Lz1/a;->a:Lz1/b;

    invoke-static {v0}, Lz1/b;->a(Lz1/b;)Landroid/os/Bundle;

    move-result-object v0

    return-object v0
.end method
