; jpackage org.allbinary.logic.communication.ftp.configuration
; jclass FtpConfigurationData extends Object
Global FtpConfigurationData__sinit% = 0
Global FtpConfigurationData__sv_NAME% = 0
Function FtpConfigurationData__sget_NAME%()
    FtpConfigurationData__clinit()
    Return FtpConfigurationData__sv_NAME
    Return 0
End Function
Function FtpConfigurationData__sset_NAME%(v%)
    FtpConfigurationData__clinit()
    FtpConfigurationData__sv_NAME = v
    Return v
    Return 0
End Function
Global FtpConfigurationData__sv_SERVER% = 0
Function FtpConfigurationData__sget_SERVER%()
    FtpConfigurationData__clinit()
    Return FtpConfigurationData__sv_SERVER
    Return 0
End Function
Function FtpConfigurationData__sset_SERVER%(v%)
    FtpConfigurationData__clinit()
    FtpConfigurationData__sv_SERVER = v
    Return v
    Return 0
End Function
Global FtpConfigurationData__sv_PATH% = 0
Function FtpConfigurationData__sget_PATH%()
    FtpConfigurationData__clinit()
    Return FtpConfigurationData__sv_PATH
    Return 0
End Function
Function FtpConfigurationData__sset_PATH%(v%)
    FtpConfigurationData__clinit()
    FtpConfigurationData__sv_PATH = v
    Return v
    Return 0
End Function
Global FtpConfigurationData__sv_USERNAME% = 0
Function FtpConfigurationData__sget_USERNAME%()
    FtpConfigurationData__clinit()
    Return FtpConfigurationData__sv_USERNAME
    Return 0
End Function
Function FtpConfigurationData__sset_USERNAME%(v%)
    FtpConfigurationData__clinit()
    FtpConfigurationData__sv_USERNAME = v
    Return v
    Return 0
End Function
Global FtpConfigurationData__sv_PASSWORD% = 0
Function FtpConfigurationData__sget_PASSWORD%()
    FtpConfigurationData__clinit()
    Return FtpConfigurationData__sv_PASSWORD
    Return 0
End Function
Function FtpConfigurationData__sset_PASSWORD%(v%)
    FtpConfigurationData__clinit()
    FtpConfigurationData__sv_PASSWORD = v
    Return v
    Return 0
End Function
Function FtpConfigurationData__clinit%()
    If (FtpConfigurationData__sinit <> 0) Then
        Return 0
    EndIf
    FtpConfigurationData__sinit = 1
    Object__clinit()
    FtpConfigurationData__sv_NAME = jr_str(jls_0a1a1f07e93dd850)
    FtpConfigurationData__sv_SERVER = jr_str(jls_65e60cc4aedcb173)
    FtpConfigurationData__sv_PATH = jr_str(jls_59ffbc4bd4f437a9)
    FtpConfigurationData__sv_USERNAME = jr_str(jls_20a9792d1024372d)
    FtpConfigurationData__sv_PASSWORD = jr_str(jls_e99572db80648d69)
    Return 0
    Return 0
End Function
Function FtpConfigurationData__initFields%(this%)
    Return 0
    Return 0
End Function
Function FtpConfigurationData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FtpConfigurationData__initFields(this)
    Return 0
    Return 0
End Function
Function FtpConfigurationData__new_0%()
    Local this%
    FtpConfigurationData__clinit()
    this = jnew(jcid_FtpConfigurationData, jsize_FtpConfigurationData)
    FtpConfigurationData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_0a1a1f07e93dd850 "FTP_NAME"
; jstr jls_20a9792d1024372d "FTP_USERNAME"
; jstr jls_59ffbc4bd4f437a9 "FTP_PATH"
; jstr jls_65e60cc4aedcb173 "FTP_SERVER"
; jstr jls_e99572db80648d69 "FTP_PASSWORD"

