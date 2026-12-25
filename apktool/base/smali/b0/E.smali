.class public final synthetic Lb0/E;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lb0/n;


# instance fields
.field public final synthetic a:Lb0/G;


# direct methods
.method public synthetic constructor <init>(Lb0/G;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb0/E;->a:Lb0/G;

    return-void
.end method


# virtual methods
.method public final a(D)D
    .locals 1

    .line 1
    iget-object v0, p0, Lb0/E;->a:Lb0/G;

    invoke-static {v0, p1, p2}, Lb0/F$a;->a(Lb0/G;D)D

    move-result-wide p1

    return-wide p1
.end method
