package kotlinx.coroutines;

import androidx.exifinterface.media.ExifInterface;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.DispatchedContinuation;
import kotlinx.coroutines.internal.StackTraceRecoveryKt;
import kotlinx.coroutines.internal.ThreadContextKt;
import kotlinx.coroutines.scheduling.Task;
import kotlinx.coroutines.scheduling.TaskContext;

/* JADX INFO: compiled from: DispatchedTask.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m54d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u000e\b \u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00060\u0002j\u0002`\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0010¢\u0006\u0002\b\u0011J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u000eH\u0010¢\u0006\u0002\b\u0014J\u001f\u0010\u0015\u001a\u0002H\u0001\"\u0004\b\u0001\u0010\u00012\b\u0010\u0013\u001a\u0004\u0018\u00010\u000eH\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0018\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00102\b\u0010\u001a\u001a\u0004\u0018\u00010\u0010J\u0006\u0010\u001b\u001a\u00020\fJ\u000f\u0010\u001c\u001a\u0004\u0018\u00010\u000eH ¢\u0006\u0002\b\u001dR\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\bX \u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0012\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, m55d2 = {"Lkotlinx/coroutines/DispatchedTask;", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/scheduling/Task;", "Lkotlinx/coroutines/SchedulerTask;", "resumeMode", "", "(I)V", "delegate", "Lkotlin/coroutines/Continuation;", "getDelegate$kotlinx_coroutines_core", "()Lkotlin/coroutines/Continuation;", "cancelCompletedResult", "", "takenState", "", "cause", "", "cancelCompletedResult$kotlinx_coroutines_core", "getExceptionalResult", "state", "getExceptionalResult$kotlinx_coroutines_core", "getSuccessfulResult", "getSuccessfulResult$kotlinx_coroutines_core", "(Ljava/lang/Object;)Ljava/lang/Object;", "handleFatalException", "exception", "finallyException", "run", "takeState", "takeState$kotlinx_coroutines_core", "kotlinx-coroutines-core"}, m56k = 1, m57mv = {1, 6, 0}, m59xi = 48)
public abstract class DispatchedTask<T> extends Task {
    public int resumeMode;

    public abstract Continuation<T> getDelegate$kotlinx_coroutines_core();

    public abstract Object takeState$kotlinx_coroutines_core();

    public DispatchedTask(int resumeMode) {
        this.resumeMode = resumeMode;
    }

    public void cancelCompletedResult$kotlinx_coroutines_core(Object takenState, Throwable cause) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T getSuccessfulResult$kotlinx_coroutines_core(Object state) {
        return state;
    }

    public Throwable getExceptionalResult$kotlinx_coroutines_core(Object state) {
        CompletedExceptionally completedExceptionally = state instanceof CompletedExceptionally ? (CompletedExceptionally) state : null;
        if (completedExceptionally == null) {
            return null;
        }
        return completedExceptionally.cause;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c5 A[Catch: all -> 0x0101, TryCatch #0 {all -> 0x0101, blocks: (B:41:0x00ad, B:42:0x00b0, B:47:0x00e0, B:37:0x009d, B:45:0x00c5, B:46:0x00d3), top: B:75:0x006e }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00d3 A[Catch: all -> 0x0101, TryCatch #0 {all -> 0x0101, blocks: (B:41:0x00ad, B:42:0x00b0, B:47:0x00e0, B:37:0x009d, B:45:0x00c5, B:46:0x00d3), top: B:75:0x006e }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00eb A[Catch: all -> 0x0115, TRY_LEAVE, TryCatch #3 {all -> 0x0115, blocks: (B:13:0x001e, B:15:0x003b, B:49:0x00e5, B:51:0x00eb, B:62:0x010a, B:66:0x0114, B:64:0x0110, B:16:0x0040), top: B:81:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0110 A[Catch: all -> 0x0115, TryCatch #3 {all -> 0x0115, blocks: (B:13:0x001e, B:15:0x003b, B:49:0x00e5, B:51:0x00eb, B:62:0x010a, B:66:0x0114, B:64:0x0110, B:16:0x0040), top: B:81:0x001e }] */
    @Override // java.lang.Runnable
    public final void run() {
        Object result;
        CancellationException cancellationExceptionRecoverFromStackFrame;
        if (DebugKt.getASSERTIONS_ENABLED()) {
            if (!(this.resumeMode != -1)) {
                throw new AssertionError();
            }
        }
        TaskContext taskContext = this.taskContext;
        Throwable fatalException = null;
        try {
            DispatchedContinuation delegate = (DispatchedContinuation) getDelegate$kotlinx_coroutines_core();
            Continuation<T> continuation = delegate.continuation;
            Object countOrElement$iv = delegate.countOrElement;
            CoroutineContext context$iv = continuation.getContext();
            Object oldValue$iv = ThreadContextKt.updateThreadContext(context$iv, countOrElement$iv);
            Job job = null;
            UndispatchedCoroutine<?> undispatchedCoroutineUpdateUndispatchedCompletion = oldValue$iv != ThreadContextKt.NO_THREAD_ELEMENTS ? CoroutineContextKt.updateUndispatchedCompletion(continuation, context$iv, oldValue$iv) : (UndispatchedCoroutine) null;
            try {
                CoroutineContext context = continuation.getContext();
                Object state = takeState$kotlinx_coroutines_core();
                Throwable exception = getExceptionalResult$kotlinx_coroutines_core(state);
                if (exception == null) {
                    try {
                        if (DispatchedTaskKt.isCancellableMode(this.resumeMode)) {
                            job = (Job) context.get(Job.INSTANCE);
                        }
                        try {
                            if (job == null && !job.isActive()) {
                                CancellationException cause = job.getCancellationException();
                                cancelCompletedResult$kotlinx_coroutines_core(state, cause);
                                Result.Companion companion = Result.INSTANCE;
                                if (DebugKt.getRECOVER_STACK_TRACES()) {
                                    try {
                                        if (continuation instanceof CoroutineStackFrame) {
                                            cancellationExceptionRecoverFromStackFrame = StackTraceRecoveryKt.recoverFromStackFrame(cause, (CoroutineStackFrame) continuation);
                                        }
                                        continuation.resumeWith(Result.m125constructorimpl(ResultKt.createFailure(cancellationExceptionRecoverFromStackFrame)));
                                    } catch (Throwable th) {
                                        th = th;
                                        if (undispatchedCoroutineUpdateUndispatchedCompletion != null || undispatchedCoroutineUpdateUndispatchedCompletion.clearThreadContext()) {
                                            ThreadContextKt.restoreThreadContext(context$iv, oldValue$iv);
                                        }
                                        throw th;
                                    }
                                }
                                cancellationExceptionRecoverFromStackFrame = cause;
                                continuation.resumeWith(Result.m125constructorimpl(ResultKt.createFailure(cancellationExceptionRecoverFromStackFrame)));
                            } else if (exception != null) {
                                Result.Companion companion2 = Result.INSTANCE;
                                continuation.resumeWith(Result.m125constructorimpl(ResultKt.createFailure(exception)));
                            } else {
                                T successfulResult$kotlinx_coroutines_core = getSuccessfulResult$kotlinx_coroutines_core(state);
                                Result.Companion companion3 = Result.INSTANCE;
                                continuation.resumeWith(Result.m125constructorimpl(successfulResult$kotlinx_coroutines_core));
                            }
                            Unit unit = Unit.INSTANCE;
                            if (undispatchedCoroutineUpdateUndispatchedCompletion != null || undispatchedCoroutineUpdateUndispatchedCompletion.clearThreadContext()) {
                                ThreadContextKt.restoreThreadContext(context$iv, oldValue$iv);
                            }
                            try {
                                Result.Companion companion4 = Result.INSTANCE;
                                DispatchedTask<T> dispatchedTask = this;
                                taskContext.afterTask();
                                result = Result.m125constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th2) {
                                th = th2;
                                Result.Companion companion5 = Result.INSTANCE;
                                result = Result.m125constructorimpl(ResultKt.createFailure(th));
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        if (undispatchedCoroutineUpdateUndispatchedCompletion != null) {
                            ThreadContextKt.restoreThreadContext(context$iv, oldValue$iv);
                        } else {
                            ThreadContextKt.restoreThreadContext(context$iv, oldValue$iv);
                        }
                        throw th;
                    }
                } else {
                    if (job == null) {
                        if (exception != null) {
                            Result.Companion companion6 = Result.INSTANCE;
                            continuation.resumeWith(Result.m125constructorimpl(ResultKt.createFailure(exception)));
                        } else {
                            T successfulResult$kotlinx_coroutines_core2 = getSuccessfulResult$kotlinx_coroutines_core(state);
                            Result.Companion companion7 = Result.INSTANCE;
                            continuation.resumeWith(Result.m125constructorimpl(successfulResult$kotlinx_coroutines_core2));
                        }
                    } else if (exception != null) {
                        Result.Companion companion8 = Result.INSTANCE;
                        continuation.resumeWith(Result.m125constructorimpl(ResultKt.createFailure(exception)));
                    } else {
                        T successfulResult$kotlinx_coroutines_core3 = getSuccessfulResult$kotlinx_coroutines_core(state);
                        Result.Companion companion9 = Result.INSTANCE;
                        continuation.resumeWith(Result.m125constructorimpl(successfulResult$kotlinx_coroutines_core3));
                    }
                    Unit unit2 = Unit.INSTANCE;
                    if (undispatchedCoroutineUpdateUndispatchedCompletion != null) {
                        ThreadContextKt.restoreThreadContext(context$iv, oldValue$iv);
                    } else {
                        ThreadContextKt.restoreThreadContext(context$iv, oldValue$iv);
                    }
                    Result.Companion companion10 = Result.INSTANCE;
                    DispatchedTask<T> dispatchedTask2 = this;
                    taskContext.afterTask();
                    result = Result.m125constructorimpl(Unit.INSTANCE);
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Throwable e) {
            fatalException = e;
            try {
                Result.Companion companion11 = Result.INSTANCE;
                DispatchedTask<T> dispatchedTask3 = this;
                taskContext.afterTask();
                result = Result.m125constructorimpl(Unit.INSTANCE);
            } catch (Throwable th6) {
                th = th6;
                Result.Companion companion12 = Result.INSTANCE;
                result = Result.m125constructorimpl(ResultKt.createFailure(th));
            }
        }
        handleFatalException(fatalException, Result.m128exceptionOrNullimpl(result));
    }

    public final void handleFatalException(Throwable exception, Throwable finallyException) {
        if (exception == null && finallyException == null) {
            return;
        }
        if (exception != null && finallyException != null) {
            kotlin.ExceptionsKt.addSuppressed(exception, finallyException);
        }
        Throwable cause = exception == null ? finallyException : exception;
        Intrinsics.checkNotNull(cause);
        CoroutinesInternalError reason = new CoroutinesInternalError("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", cause);
        CoroutineExceptionHandlerKt.handleCoroutineException(getDelegate$kotlinx_coroutines_core().getContext(), reason);
    }
}
