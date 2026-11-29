; jpackage org.allbinary.media
; jclass ScaleProperties extends Object
; jfield ScaleProperties scaleX scaleY scaleWidth scaleHeight shouldScale
Global ScaleProperties__sinit% = 0
Global ScaleProperties__sv_instance% = 0
Function ScaleProperties__sget_instance%()
    ScaleProperties__clinit()
    Return ScaleProperties__sv_instance
    Return 0
End Function
Function ScaleProperties__sset_instance%(v%)
    ScaleProperties__clinit()
    ScaleProperties__sv_instance = v
    Return v
    Return 0
End Function
Function ScaleProperties__clinit%()
    If (ScaleProperties__sinit <> 0) Then
        Return 0
    EndIf
    ScaleProperties__sinit = 1
    Object__clinit()
    ScaleProperties__sv_instance = ScaleProperties__new_0()
    Return 0
    Return 0
End Function
Function ScaleProperties__initFields%(this%)
    ScaleProperties__uset_scaleX(this, 1065353216)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScaleProperties__uset_scaleY(this, 1065353216)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ScaleProperties__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ScaleProperties__initFields(this)
    Return 0
End Function
Function ScaleProperties__new_0%()
    Local this%
    ScaleProperties__clinit()
    this = jnew(jcid_ScaleProperties, jsize_ScaleProperties)
    ScaleProperties__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ScaleProperties__m_toString_0%(this%)
    Return jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(jm_appendfloat_1__hD(jm_append_1__hS(jm_appendfloat_1__hD(jm_append_1__hS(jm_appendboolean_1__hZ(jm_append_1__hS(StringMaker__new_0(), jgetf_COLON_SEP(CommonLabels__s_getInstance_0())), ScaleProperties__uget_shouldScale(this)), jr_str(jls_0dee104953a0a9db)), ScaleProperties__uget_scaleX(this)), jr_str(jls_6feb3dd26f7f6703)), ScaleProperties__uget_scaleY(this)), jr_str(jls_602a64d37ed3e816)), ScaleProperties__uget_scaleWidth(this)), jr_str(jls_9dc4a3b030000b06)), ScaleProperties__uget_scaleHeight(this)))
    Return 0
    Return 0
End Function
; jstr jls_0dee104953a0a9db "scaleX: "
; jstr jls_602a64d37ed3e816 "scaleWidth: "
; jstr jls_6feb3dd26f7f6703 "scaleY: "
; jstr jls_9dc4a3b030000b06 "scaleHeight: "

