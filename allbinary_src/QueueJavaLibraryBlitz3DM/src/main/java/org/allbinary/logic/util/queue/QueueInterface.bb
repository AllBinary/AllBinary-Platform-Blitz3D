; jpackage org.allbinary.logic.util.queue
; jinterface QueueInterface
; jabstract QueueInterface offer_1
; jabstract QueueInterface remove_1
; jabstract QueueInterface remove_0
Global QueueInterface__sinit% = 0
Function QueueInterface__clinit%()
    If (QueueInterface__sinit <> 0) Then
        Return 0
    EndIf
    QueueInterface__sinit = 1
    Return 0
    Return 0
End Function

