; jpackage org.allbinary.business.init.db
; jinterface DatabaseConnectionInfoInterface
; jabstract DatabaseConnectionInfoInterface getUrl_0
; jabstract DatabaseConnectionInfoInterface getJdbcDriver_0
; jabstract DatabaseConnectionInfoInterface getName_0
; jabstract DatabaseConnectionInfoInterface getUserName_0
; jabstract DatabaseConnectionInfoInterface getPassword_0
; jabstract DatabaseConnectionInfoInterface getHost_0
; jabstract DatabaseConnectionInfoInterface getSchema_0
; jabstract DatabaseConnectionInfoInterface getServer_0
; jabstract DatabaseConnectionInfoInterface getPort_0
; jabstract DatabaseConnectionInfoInterface setJdbcDriver_1
; jabstract DatabaseConnectionInfoInterface setName_1
; jabstract DatabaseConnectionInfoInterface setUserName_1
; jabstract DatabaseConnectionInfoInterface setPassword_1
; jabstract DatabaseConnectionInfoInterface setSchema_1
; jabstract DatabaseConnectionInfoInterface setServer_1
; jabstract DatabaseConnectionInfoInterface setPort_1
; jabstract DatabaseConnectionInfoInterface getUserNameKey_0
; jabstract DatabaseConnectionInfoInterface getPasswordKey_0
Global DatabaseConnectionInfoInterface__sinit% = 0
Function DatabaseConnectionInfoInterface__clinit%()
    If (DatabaseConnectionInfoInterface__sinit <> 0) Then
        Return 0
    EndIf
    DatabaseConnectionInfoInterface__sinit = 1
    Return 0
    Return 0
End Function

