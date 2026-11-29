; jpackage org.allbinary.logic.java.bool
; jclass BooleanFactory extends Object
; jfield BooleanFactory TRUE FALSE TRUE_STRING FALSE_STRING YES NO
Global BooleanFactory__sinit% = 0
Global BooleanFactory__sv_instance% = 0
Function BooleanFactory__sget_instance%()
    BooleanFactory__clinit()
    Return BooleanFactory__sv_instance
    Return 0
End Function
Function BooleanFactory__sset_instance%(v%)
    BooleanFactory__clinit()
    BooleanFactory__sv_instance = v
    Return v
    Return 0
End Function
Function BooleanFactory__clinit%()
    If (BooleanFactory__sinit <> 0) Then
        Return 0
    EndIf
    BooleanFactory__sinit = 1
    Object__clinit()
    BooleanFactory__sv_instance = BooleanFactory__new_0()
    Return 0
    Return 0
End Function
Function BooleanFactory__initFields%(this%)
    BooleanFactory__uset_TRUE(this, Boolean__new_1(1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BooleanFactory__uset_FALSE(this, Boolean__new_1(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BooleanFactory__uset_TRUE_STRING(this, jm_toString_0(BooleanFactory__uget_TRUE(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BooleanFactory__uset_FALSE_STRING(this, jm_toString_0(BooleanFactory__uget_FALSE(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BooleanFactory__uset_YES(this, jr_str(jls_a6105c0a611b41b0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BooleanFactory__uset_NO(this, jr_str(jls_7fa3b767c460b54a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BooleanFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BooleanFactory__initFields(this)
    Return 0
End Function
Function BooleanFactory__new_0%()
    Local this%
    BooleanFactory__clinit()
    this = jnew(jcid_BooleanFactory, jsize_BooleanFactory)
    BooleanFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BooleanFactory__s_getInstance_0%()
    BooleanFactory__clinit()
    Return BooleanFactory__sget_instance()
    Return 0
    Return 0
End Function
Function BooleanFactory__m_toStringb_1__pZ%(this%, p_bool%)
    Local l_bool%
    l_bool = p_bool
    If (l_bool <> 0) Then
        Return BooleanFactory__uget_TRUE_STRING(this)
    Else
        Return BooleanFactory__uget_FALSE_STRING(this)
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_7fa3b767c460b54a "no"
; jstr jls_a6105c0a611b41b0 "yes"

