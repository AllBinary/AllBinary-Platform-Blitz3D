; jpackage org.allbinary.logic.io
; jclass AbIOSystem extends Object
; jfield AbIOSystem type
Global AbIOSystem__sinit% = 0
Global AbIOSystem__sv_instance% = 0
Function AbIOSystem__sget_instance%()
    AbIOSystem__clinit()
    Return AbIOSystem__sv_instance
    Return 0
End Function
Function AbIOSystem__sset_instance%(v%)
    AbIOSystem__clinit()
    AbIOSystem__sv_instance = v
    Return v
    Return 0
End Function
Function AbIOSystem__clinit%()
    If (AbIOSystem__sinit <> 0) Then
        Return 0
    EndIf
    AbIOSystem__sinit = 1
    Object__clinit()
    AbIOSystem__sv_instance = AbIOSystem__new_0()
    Return 0
    Return 0
End Function
Function AbIOSystem__initFields%(this%)
    AbIOSystem__uset_type(this, jr_str(jls_a3a76ebef5a41e52))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbIOSystem__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AbIOSystem__initFields(this)
    Return 0
End Function
Function AbIOSystem__new_0%()
    Local this%
    AbIOSystem__clinit()
    this = jnew(jcid_AbIOSystem, jsize_AbIOSystem)
    AbIOSystem__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbIOSystem__s_getInstance_0%()
    AbIOSystem__clinit()
    Return AbIOSystem__sget_instance()
    Return 0
    Return 0
End Function
Function AbIOSystem__m_getType_0%(this%)
    Return AbIOSystem__uget_type(this)
    Return 0
    Return 0
End Function
Function AbIOSystem__m_isType_1__pS%(this%, p_type%)
    Local l_type%
    l_type = p_type
    If (jm_compareTo_1__hS(AbIOSystem__uget_type(this), l_type) = 0) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_a3a76ebef5a41e52 "java.io"

