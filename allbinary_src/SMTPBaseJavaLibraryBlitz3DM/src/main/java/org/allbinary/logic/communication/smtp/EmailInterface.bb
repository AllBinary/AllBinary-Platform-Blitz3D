; jpackage org.allbinary.logic.communication.smtp
; jinterface EmailInterface extends DomNodeInterface DomDocumentMappingInterface
; jabstract EmailInterface getDebugInfo_0
; jabstract EmailInterface getMimeMessage_0
; jabstract EmailInterface log_0
Global EmailInterface__sinit% = 0
Function EmailInterface__clinit%()
    If (EmailInterface__sinit <> 0) Then
        Return 0
    EndIf
    EmailInterface__sinit = 1
    Return 0
    Return 0
End Function

