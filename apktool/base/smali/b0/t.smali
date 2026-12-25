.class public final synthetic Lb0/t;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lb0/n;


# instance fields
.field public final synthetic a:Lb0/F;


# direct methods
.method public synthetic constructor <init>(Lb0/F;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb0/t;->a:Lb0/F;

    return-void
.end method


# virtual methods
.method public final a(D)D
    .locals 1

    .line 1
    iget-object v0, p0, Lb0/t;->a:Lb0/F;

    invoke-static {v0, p1, p2}, Lb0/F;->k(Lb0/F;D)D

    move-result-wide p1

    return-wide p1
.end method
