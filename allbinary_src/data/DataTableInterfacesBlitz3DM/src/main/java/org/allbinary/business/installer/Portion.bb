; jpackage org.allbinary.business.installer
; jclass Portion extends Object
; jfield Portion current total
Global Portion__sinit% = 0
Function Portion__clinit%()
    If (Portion__sinit <> 0) Then
        Return 0
    EndIf
    Portion__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Portion__initFields%(this%)
    Return 0
    Return 0
End Function
Function Portion__init_1%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Portion__initFields(this)
    Portion__uset_current(this, jm_get_1__hS(l_hashMap, jr_str(jls_43b5c9175984c071)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Portion__uset_total(this, jm_get_1__hS(l_hashMap, jr_str(jls_fbb44b4487415b13)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Portion__new_1%(p_hashMap%)
    Local this%
    Portion__clinit()
    this = jnew(jcid_Portion, jsize_Portion)
    Portion__init_1(this, p_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Portion__m_getCurrent_0%(this%)
    Return Portion__uget_current(this)
    Return 0
    Return 0
End Function
Function Portion__m_getTotal_0%(this%)
    Return Portion__uget_total(this)
    Return 0
    Return 0
End Function
; jstr jls_43b5c9175984c071 "current"
; jstr jls_fbb44b4487415b13 "total"

