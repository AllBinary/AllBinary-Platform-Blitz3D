; jpackage org.allbinary.logic.java.bool
; jclass BooleanUtil extends Object
; jfield BooleanUtil tsUtil
Global BooleanUtil__sinit% = 0
Global BooleanUtil__sv_instance% = 0
Function BooleanUtil__sget_instance%()
    BooleanUtil__clinit()
    Return BooleanUtil__sv_instance
    Return 0
End Function
Function BooleanUtil__sset_instance%(v%)
    BooleanUtil__clinit()
    BooleanUtil__sv_instance = v
    Return v
    Return 0
End Function
Function BooleanUtil__clinit%()
    If (BooleanUtil__sinit <> 0) Then
        Return 0
    EndIf
    BooleanUtil__sinit = 1
    Object__clinit()
    BooleanUtil__sv_instance = BooleanUtil__new_0()
    Return 0
    Return 0
End Function
Function BooleanUtil__initFields%(this%)
    BooleanUtil__uset_tsUtil(this, TsUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BooleanUtil__s_getInstance_0%()
    BooleanUtil__clinit()
    Return BooleanUtil__sget_instance()
    Return 0
    Return 0
End Function
Function BooleanUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BooleanUtil__initFields(this)
    Return 0
    Return 0
End Function
Function BooleanUtil__new_0%()
    Local this%
    BooleanUtil__clinit()
    this = jnew(jcid_BooleanUtil, jsize_BooleanUtil)
    BooleanUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BooleanUtil__m_getFromString_1__pS%(this%, p_booleanString%)
    Local l_booleanString%, l_stringValidationUtil%, l_booleanFactory%, l_booleanStringLowerCase%
    l_booleanString = p_booleanString
    l_stringValidationUtil = StringValidationUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_booleanFactory = BooleanFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isEmpty_1__hS(l_stringValidationUtil, l_booleanString) <> 0) Then
        Return 0
    EndIf
    l_booleanStringLowerCase = jm_toLowerCase_0(l_booleanString)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_compareTo_2__hSS(BooleanUtil__uget_tsUtil(this), l_booleanStringLowerCase, jgetf_TRUE_STRING(l_booleanFactory)) = 0) Then
        Return 1
    ElseIf (jm_compareTo_2__hSS(BooleanUtil__uget_tsUtil(this), l_booleanStringLowerCase, jgetf_FALSE_STRING(l_booleanFactory)) = 0) Then
        Return 0
    Else
        jthrow(Exception__new_1(jr_str(jls_a848ed7185c838e5)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function BooleanUtil__m_isStringBoolean_1__pS%(this%, p_booleanString%)
    Local l_booleanString%, l_booleanFactory%, l_booleanStringLowerCase%, jt_0%
    l_booleanString = p_booleanString
    l_booleanFactory = BooleanFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_booleanStringLowerCase = jm_toLowerCase_0(l_booleanString)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jm_compareTo_1__hS(l_booleanStringLowerCase, jgetf_TRUE_STRING(l_booleanFactory)) = 0)
    If Not jt_0 Then
        jt_0 = (jm_compareTo_1__hS(l_booleanStringLowerCase, jgetf_FALSE_STRING(l_booleanFactory)) = 0)
    EndIf
    If jt_0 Then
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function BooleanUtil__m_toStringFromBooleanArray_1__pA%(this%, p_booleanArray%)
    Local l_booleanArray%, l_stringMaker%, l_size%, l_index%, jfirst_N67139%
    l_booleanArray = p_booleanArray
    l_stringMaker = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_booleanArray)
    l_index = 0
    jfirst_N67139 = 1
    Repeat
        If (Not jfirst_N67139) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N67139 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jm_appendboolean_1__hZ(l_stringMaker, jr_aget(l_booleanArray, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringMaker)
    Return 0
    Return 0
End Function
; jstr jls_a848ed7185c838e5 "Invalid booleanString - Must be true or false"

