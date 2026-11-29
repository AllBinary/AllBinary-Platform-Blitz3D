; jpackage org.allbinary.logic.communication.smtp.configuration.user.event
; jinterface UserEmailEventsConfigurationInterface
; jabstract UserEmailEventsConfigurationInterface getEventConfigurationHashMap_0
; jabstract UserEmailEventsConfigurationInterface addUserEmailEventConfiguration_1
; jabstract UserEmailEventsConfigurationInterface getEventListener_3
Global UserEmailEventsConfigurationInterface__sinit% = 0
Function UserEmailEventsConfigurationInterface__clinit%()
    If (UserEmailEventsConfigurationInterface__sinit <> 0) Then
        Return 0
    EndIf
    UserEmailEventsConfigurationInterface__sinit = 1
    Return 0
    Return 0
End Function

