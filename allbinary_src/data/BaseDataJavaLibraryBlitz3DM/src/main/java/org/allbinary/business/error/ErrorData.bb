; jpackage org.allbinary.business.error
; jclass ErrorData extends Object
; jfield ErrorData NAME TEXT
Global ErrorData__sinit% = 0
Global ErrorData__sv_instance% = 0
Function ErrorData__sget_instance%()
    ErrorData__clinit()
    Return ErrorData__sv_instance
    Return 0
End Function
Function ErrorData__sset_instance%(v%)
    ErrorData__clinit()
    ErrorData__sv_instance = v
    Return v
    Return 0
End Function
Function ErrorData__clinit%()
    If (ErrorData__sinit <> 0) Then
        Return 0
    EndIf
    ErrorData__sinit = 1
    Object__clinit()
    ErrorData__sv_instance = ErrorData__new_0()
    Return 0
    Return 0
End Function
Function ErrorData__initFields%(this%)
    ErrorData__uset_NAME(this, jr_str(jls_fac2e0a2d5504aad))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ErrorData__uset_TEXT(this, jr_str(jls_f230b828496bacf2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ErrorData__s_getInstance_0%()
    ErrorData__clinit()
    Return ErrorData__sget_instance()
    Return 0
    Return 0
End Function
Function ErrorData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ErrorData__initFields(this)
    Return 0
    Return 0
End Function
Function ErrorData__new_0%()
    Local this%
    ErrorData__clinit()
    this = jnew(jcid_ErrorData, jsize_ErrorData)
    ErrorData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_f230b828496bacf2 "ERROR_TEXT"
; jstr jls_fac2e0a2d5504aad "ERROR_NAME"

