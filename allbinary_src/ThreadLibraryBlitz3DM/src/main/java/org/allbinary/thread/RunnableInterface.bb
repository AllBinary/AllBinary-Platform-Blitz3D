; jpackage org.allbinary.thread
; jinterface RunnableInterface extends Runnable
; jabstract RunnableInterface isRunning_0
; jabstract RunnableInterface setRunning_1
; jabstract RunnableInterface setThread_1
Global RunnableInterface__sinit% = 0
Function RunnableInterface__clinit%()
    If (RunnableInterface__sinit <> 0) Then
        Return 0
    EndIf
    RunnableInterface__sinit = 1
    Return 0
    Return 0
End Function

