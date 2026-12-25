.class public final LB/W;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lm0/v;


# instance fields
.field private final b:LB/X;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(LB/X;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LB/W;->b:LB/X;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final e()LB/X;
    .locals 1

    .line 1
    iget-object v0, p0, LB/W;->b:LB/X;

    .line 2
    .line 3
    return-object v0
.end method

.method public f(LK0/d;Ljava/lang/Object;)LB/W;
    .locals 0

    .line 1
    return-object p0
.end method

.method public bridge synthetic y(LK0/d;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LB/W;->f(LK0/d;Ljava/lang/Object;)LB/W;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
