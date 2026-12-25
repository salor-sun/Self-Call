.class public final synthetic LU1/K;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LU1/N$f;


# instance fields
.field public final synthetic a:LD1/v;


# direct methods
.method public synthetic constructor <init>(LD1/v;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LU1/K;->a:LD1/v;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)I
    .locals 1

    .line 1
    iget-object v0, p0, LU1/K;->a:LD1/v;

    check-cast p1, LU1/t;

    invoke-static {v0, p1}, LU1/N;->c(LD1/v;LU1/t;)I

    move-result p1

    return p1
.end method
