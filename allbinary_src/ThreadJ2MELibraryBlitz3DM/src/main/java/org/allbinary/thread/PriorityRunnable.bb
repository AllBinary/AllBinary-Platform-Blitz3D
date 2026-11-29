; jpackage org.allbinary.thread
; jinterface PriorityRunnable extends Runnable
; jabstract PriorityRunnable getPriority_0
; jabstract PriorityRunnable isDone_0
; jabstract PriorityRunnable reset_0
Global PriorityRunnable__sinit% = 0
Function PriorityRunnable__clinit%()
    If (PriorityRunnable__sinit <> 0) Then
        Return 0
    EndIf
    PriorityRunnable__sinit = 1
    Return 0
    Return 0
End Function

