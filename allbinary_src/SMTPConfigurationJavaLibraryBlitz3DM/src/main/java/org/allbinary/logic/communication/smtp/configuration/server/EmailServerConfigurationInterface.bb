; jpackage org.allbinary.logic.communication.smtp.configuration.server
; jinterface EmailServerConfigurationInterface
; jabstract EmailServerConfigurationInterface setSmtpServer_1
; jabstract EmailServerConfigurationInterface getSmtpServer_0
; jabstract EmailServerConfigurationInterface getAccountName_0
; jabstract EmailServerConfigurationInterface setAccountName_1
; jabstract EmailServerConfigurationInterface getPassword_0
; jabstract EmailServerConfigurationInterface setPassword_1
; jabstract EmailServerConfigurationInterface log_0
; jabstract EmailServerConfigurationInterface toString_0
Global EmailServerConfigurationInterface__sinit% = 0
Function EmailServerConfigurationInterface__clinit%()
    If (EmailServerConfigurationInterface__sinit <> 0) Then
        Return 0
    EndIf
    EmailServerConfigurationInterface__sinit = 1
    Return 0
    Return 0
End Function

