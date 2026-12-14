; jpackage org.allbinary.logic
; jclass PropertyInitUtil extends Object
Global PropertyInitUtil__sinit% = 0
Global PropertyInitUtil__sv_instance% = 0
Function PropertyInitUtil__sget_instance%()
    PropertyInitUtil__clinit()
    Return PropertyInitUtil__sv_instance
    Return 0
End Function
Function PropertyInitUtil__sset_instance%(v%)
    PropertyInitUtil__clinit()
    PropertyInitUtil__sv_instance = v
    Return v
    Return 0
End Function
Function PropertyInitUtil__clinit%()
    If (PropertyInitUtil__sinit <> 0) Then
        Return 0
    EndIf
    PropertyInitUtil__sinit = 1
    Object__clinit()
    PropertyInitUtil__sv_instance = PropertyInitUtil__new_0()
    Return 0
    Return 0
End Function
Function PropertyInitUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function PropertyInitUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PropertyInitUtil__initFields(this)
    Return 0
End Function
Function PropertyInitUtil__new_0%()
    Local this%
    PropertyInitUtil__clinit()
    this = jnew(jcid_PropertyInitUtil, jsize_PropertyInitUtil)
    PropertyInitUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PropertyInitUtil__s_getInstance_1__pI%(p_value%)
    Local l_value%, l_commonStrings%, l_logUtil%
    PropertyInitUtil__clinit()
    l_value = p_value
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS__xString_LogUtil_String(l_logUtil, jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_d96060a7c3790aa1)), l_value)), l_logUtil, jgetf_CONSTRUCTOR(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PropertyInitUtil__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_d96060a7c3790aa1 "PropertyInitUtil: "

