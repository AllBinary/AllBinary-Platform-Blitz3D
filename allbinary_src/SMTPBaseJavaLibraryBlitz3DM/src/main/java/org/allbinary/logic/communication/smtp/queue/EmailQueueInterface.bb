; jpackage org.allbinary.logic.communication.smtp.queue
; jinterface EmailQueueInterface
; jabstract EmailQueueInterface offer_1
; jabstract EmailQueueInterface remove_0
Global EmailQueueInterface__sinit% = 0
Function EmailQueueInterface__clinit%()
    If (EmailQueueInterface__sinit <> 0) Then
        Return 0
    EndIf
    EmailQueueInterface__sinit = 1
    Return 0
    Return 0
End Function

