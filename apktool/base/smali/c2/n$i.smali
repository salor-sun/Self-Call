.class abstract Lc2/n$i;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc2/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x40a
    name = "i"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc2/n$i$a;
    }
.end annotation


# instance fields
.field public final q:I

.field public final r:LD1/X;

.field public final s:I

.field public final t:LD1/v;


# direct methods
.method public constructor <init>(ILD1/X;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lc2/n$i;->q:I

    .line 5
    .line 6
    iput-object p2, p0, Lc2/n$i;->r:LD1/X;

    .line 7
    .line 8
    iput p3, p0, Lc2/n$i;->s:I

    .line 9
    .line 10
    invoke-virtual {p2, p3}, LD1/X;->c(I)LD1/v;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iput-object p1, p0, Lc2/n$i;->t:LD1/v;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public abstract a()I
.end method

.method public abstract f(Lc2/n$i;)Z
.end method
