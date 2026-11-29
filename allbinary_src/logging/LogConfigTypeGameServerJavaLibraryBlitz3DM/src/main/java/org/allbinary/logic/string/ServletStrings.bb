; jpackage org.allbinary.logic.string
; jclass ServletStrings extends Object
; jfield ServletStrings DOPOST DOGET REQUEST_EXCEPTION
Global ServletStrings__sinit% = 0
Global ServletStrings__sv_instance% = 0
Function ServletStrings__sget_instance%()
    ServletStrings__clinit()
    Return ServletStrings__sv_instance
    Return 0
End Function
Function ServletStrings__sset_instance%(v%)
    ServletStrings__clinit()
    ServletStrings__sv_instance = v
    Return v
    Return 0
End Function
Function ServletStrings__clinit%()
    If (ServletStrings__sinit <> 0) Then
        Return 0
    EndIf
    ServletStrings__sinit = 1
    Object__clinit()
    ServletStrings__sv_instance = ServletStrings__new_0()
    Return 0
    Return 0
End Function
Function ServletStrings__initFields%(this%)
    ServletStrings__uset_DOPOST(this, jr_str(jls_afaa9e78302a8446))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ServletStrings__uset_DOGET(this, jr_str(jls_e194e70fa88fb46d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ServletStrings__uset_REQUEST_EXCEPTION(this, jr_str(jls_a71e35f44c09673b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ServletStrings__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ServletStrings__initFields(this)
    Return 0
End Function
Function ServletStrings__new_0%()
    Local this%
    ServletStrings__clinit()
    this = jnew(jcid_ServletStrings, jsize_ServletStrings)
    ServletStrings__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ServletStrings__s_getInstance_0%()
    ServletStrings__clinit()
    Return ServletStrings__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_a71e35f44c09673b "Request Failed"
; jstr jls_afaa9e78302a8446 "doPost"
; jstr jls_e194e70fa88fb46d "doGet"

