; jpackage org.allbinary.logic.communication.http.request
; jclass RequestData extends Object
Global RequestData__sinit% = 0
Global RequestData__sv_REQUEST% = 0
Function RequestData__sget_REQUEST%()
    RequestData__clinit()
    Return RequestData__sv_REQUEST
    Return 0
End Function
Function RequestData__sset_REQUEST%(v%)
    RequestData__clinit()
    RequestData__sv_REQUEST = v
    Return v
    Return 0
End Function
Global RequestData__sv_PARAMETER% = 0
Function RequestData__sget_PARAMETER%()
    RequestData__clinit()
    Return RequestData__sv_PARAMETER
    Return 0
End Function
Function RequestData__sset_PARAMETER%(v%)
    RequestData__clinit()
    RequestData__sv_PARAMETER = v
    Return v
    Return 0
End Function
Global RequestData__sv_VIEWS% = 0
Function RequestData__sget_VIEWS%()
    RequestData__clinit()
    Return RequestData__sv_VIEWS
    Return 0
End Function
Function RequestData__sset_VIEWS%(v%)
    RequestData__clinit()
    RequestData__sv_VIEWS = v
    Return v
    Return 0
End Function
Global RequestData__sv_VISITORS% = 0
Function RequestData__sget_VISITORS%()
    RequestData__clinit()
    Return RequestData__sv_VISITORS
    Return 0
End Function
Function RequestData__sset_VISITORS%(v%)
    RequestData__clinit()
    RequestData__sv_VISITORS = v
    Return v
    Return 0
End Function
Function RequestData__clinit%()
    If (RequestData__sinit <> 0) Then
        Return 0
    EndIf
    RequestData__sinit = 1
    Object__clinit()
    RequestData__sv_REQUEST = jr_str(jls_fd6b72d5232ecc77)
    RequestData__sv_PARAMETER = jr_str(jls_feba4455228053b3)
    RequestData__sv_VIEWS = jr_str(jls_b11994d43dfadc02)
    RequestData__sv_VISITORS = jr_str(jls_66d4e1d0b312b58b)
    Return 0
    Return 0
End Function
Function RequestData__initFields%(this%)
    Return 0
    Return 0
End Function
Function RequestData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RequestData__initFields(this)
    Return 0
    Return 0
End Function
Function RequestData__new_0%()
    Local this%
    RequestData__clinit()
    this = jnew(jcid_RequestData, jsize_RequestData)
    RequestData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_66d4e1d0b312b58b "REQUESTDATA_VISITORS"
; jstr jls_b11994d43dfadc02 "REQUESTDATA_VIEWS"
; jstr jls_fd6b72d5232ecc77 "REQUESTDATA_REQUEST"
; jstr jls_feba4455228053b3 "REQUESTDATA_PARAMETER"

