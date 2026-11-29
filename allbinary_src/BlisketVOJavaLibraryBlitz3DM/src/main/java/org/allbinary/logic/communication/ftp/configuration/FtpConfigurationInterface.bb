; jpackage org.allbinary.logic.communication.ftp.configuration
; jinterface FtpConfigurationInterface
; jabstract FtpConfigurationInterface getServer_0
; jabstract FtpConfigurationInterface getPath_0
; jabstract FtpConfigurationInterface getUserName_0
; jabstract FtpConfigurationInterface getPassword_0
; jabstract FtpConfigurationInterface setServer_1
; jabstract FtpConfigurationInterface setPath_1
; jabstract FtpConfigurationInterface setUserName_1
; jabstract FtpConfigurationInterface setPassword_1
Global FtpConfigurationInterface__sinit% = 0
Function FtpConfigurationInterface__clinit%()
    If (FtpConfigurationInterface__sinit <> 0) Then
        Return 0
    EndIf
    FtpConfigurationInterface__sinit = 1
    Return 0
    Return 0
End Function

