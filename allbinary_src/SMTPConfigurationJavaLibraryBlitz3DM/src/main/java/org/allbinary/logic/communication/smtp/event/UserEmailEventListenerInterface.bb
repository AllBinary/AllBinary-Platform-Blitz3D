; jpackage org.allbinary.logic.communication.smtp.event
; jinterface UserEmailEventListenerInterface extends EventListener
; jabstract UserEmailEventListenerInterface onEmailSendRequest_1
Global UserEmailEventListenerInterface__sinit% = 0
Function UserEmailEventListenerInterface__clinit%()
    If (UserEmailEventListenerInterface__sinit <> 0) Then
        Return 0
    EndIf
    UserEmailEventListenerInterface__sinit = 1
    Return 0
    Return 0
End Function

