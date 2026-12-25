.class public final synthetic LO9/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LO9/a;


# instance fields
.field public final synthetic a:Lib/g;


# direct methods
.method public synthetic constructor <init>(Lib/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LO9/d;->a:Lib/g;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LO9/d;->a:Lib/g;

    invoke-static {v0}, LO9/e;->c(Lib/g;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
