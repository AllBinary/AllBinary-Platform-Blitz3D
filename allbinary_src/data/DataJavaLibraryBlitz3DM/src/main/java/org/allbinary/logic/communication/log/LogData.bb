; jpackage org.allbinary.logic.communication.log
; jclass LogData extends Object
; jfield LogData MAX extension backupFileExt ALLBINARY NAME DESCRIPTION
Global LogData__sinit% = 0
Function LogData__clinit%()
    If (LogData__sinit <> 0) Then
        Return 0
    EndIf
    LogData__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function LogData__initFields%(this%)
    LogData__uset_MAX(this, 5000000)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogData__uset_extension(this, jr_str(jls_dc1d71bbb5c4d2a5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogData__uset_backupFileExt(this, jr_concat(jr_concat(jr_concat(jgetf_EXTENSION_SEP(AbPathData__s_getInstance_0()), jr_str(jls_0a751581d5e1b56c)), jgetf_EXTENSION_SEP(AbPathData__s_getInstance_0())), jr_str(jls_c7824f3d4d5f7b2f)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogData__uset_ALLBINARY(this, jr_str(jls_c798b03f6ef845c9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogData__uset_NAME(this, jr_str(jls_e6fe4d9233022e37))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogData__uset_DESCRIPTION(this, jr_str(jls_65cf6d0ef0719fcf))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LogData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return LogData__initFields(this)
    Return 0
End Function
Function LogData__new_0%()
    Local this%
    LogData__clinit()
    this = jnew(jcid_LogData, jsize_LogData)
    LogData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_0a751581d5e1b56c "bak"
; jstr jls_65cf6d0ef0719fcf "LOG_DESCRIPTION"
; jstr jls_c7824f3d4d5f7b2f "txt"
; jstr jls_c798b03f6ef845c9 "allbinary"
; jstr jls_dc1d71bbb5c4d2a5 "log"
; jstr jls_e6fe4d9233022e37 "LOG_NAME"

