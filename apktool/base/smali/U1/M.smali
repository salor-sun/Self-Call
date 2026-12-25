.class public final synthetic LU1/M;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# instance fields
.field public final synthetic q:LU1/N$f;


# direct methods
.method public synthetic constructor <init>(LU1/N$f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LU1/M;->q:LU1/N$f;

    return-void
.end method


# virtual methods
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 1

    .line 1
    iget-object v0, p0, LU1/M;->q:LU1/N$f;

    invoke-static {v0, p1, p2}, LU1/N;->a(LU1/N$f;Ljava/lang/Object;Ljava/lang/Object;)I

    move-result p1

    return p1
.end method
