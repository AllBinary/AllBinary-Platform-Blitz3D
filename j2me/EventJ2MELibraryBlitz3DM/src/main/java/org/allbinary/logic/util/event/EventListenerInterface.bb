; jpackage org.allbinary.logic.util.event
; jinterface EventListenerInterface
; jabstract EventListenerInterface onEvent_1
Global EventListenerInterface__sinit% = 0
Function EventListenerInterface__clinit%()
    If (EventListenerInterface__sinit <> 0) Then
        Return 0
    EndIf
    EventListenerInterface__sinit = 1
    Return 0
    Return 0
End Function

