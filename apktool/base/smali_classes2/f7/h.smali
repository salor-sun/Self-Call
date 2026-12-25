.class public final synthetic Lf7/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh7/b$a;


# instance fields
.field public final synthetic a:Lg7/c;


# direct methods
.method public synthetic constructor <init>(Lg7/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lf7/h;->a:Lg7/c;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lf7/h;->a:Lg7/c;

    invoke-interface {v0}, Lg7/c;->j()Lb7/a;

    move-result-object v0

    return-object v0
.end method
