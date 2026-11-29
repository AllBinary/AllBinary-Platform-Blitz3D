; jpackage org.allbinary.business.user.modules.configuration
; jinterface UserConfigurationInterface
; jabstract UserConfigurationInterface getUserEmailConfigurationInterface_0
; jabstract UserConfigurationInterface setUserEmailConfigurationInterface_1
; jabstract UserConfigurationInterface getTimeCreated_0
; jabstract UserConfigurationInterface getTimeLastModified_0
; jabstract UserConfigurationInterface setTimeCreated_1
; jabstract UserConfigurationInterface setTimeLastModified_1
Global UserConfigurationInterface__sinit% = 0
Function UserConfigurationInterface__clinit%()
    If (UserConfigurationInterface__sinit <> 0) Then
        Return 0
    EndIf
    UserConfigurationInterface__sinit = 1
    Return 0
    Return 0
End Function

