.class public final synthetic LC8/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final synthetic a:LC8/e$a;


# direct methods
.method public synthetic constructor <init>(LC8/e$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LC8/d;->a:LC8/e$a;

    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 1

    .line 1
    iget-object v0, p0, LC8/d;->a:LC8/e$a;

    invoke-static {v0, p1}, LC8/e$a;->d(LC8/e$a;Landroid/animation/ValueAnimator;)V

    return-void
.end method
