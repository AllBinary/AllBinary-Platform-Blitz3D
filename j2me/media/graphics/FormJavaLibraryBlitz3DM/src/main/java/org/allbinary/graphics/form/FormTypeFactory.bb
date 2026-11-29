; jpackage org.allbinary.graphics.form
; jclass FormTypeFactory extends Object
; jfield FormTypeFactory UNK NULL_FORM_TYPE TEMP_HORIZONTAL_FORM HORIZONTAL_FORM VERTICAL_CENTER_FORM
Global FormTypeFactory__sinit% = 0
Global FormTypeFactory__sv_instance% = 0
Function FormTypeFactory__sget_instance%()
    FormTypeFactory__clinit()
    Return FormTypeFactory__sv_instance
    Return 0
End Function
Function FormTypeFactory__sset_instance%(v%)
    FormTypeFactory__clinit()
    FormTypeFactory__sv_instance = v
    Return v
    Return 0
End Function
Function FormTypeFactory__clinit%()
    If (FormTypeFactory__sinit <> 0) Then
        Return 0
    EndIf
    FormTypeFactory__sinit = 1
    Object__clinit()
    FormTypeFactory__sv_instance = FormTypeFactory__new_0()
    Return 0
    Return 0
End Function
Function FormTypeFactory__initFields%(this%)
    FormTypeFactory__uset_UNK(this, jr_str(jls_4ea7963adfc562a5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FormTypeFactory__uset_NULL_FORM_TYPE(this, FormType__new_1(jgetf_NULL_STRING(StringUtil__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FormTypeFactory__uset_TEMP_HORIZONTAL_FORM(this, FormType__new_1(jr_str(jls_70687ff41520023b)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FormTypeFactory__uset_HORIZONTAL_FORM(this, FormType__new_1(jr_str(jls_c1b5fa03ecdb95d4)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FormTypeFactory__uset_VERTICAL_CENTER_FORM(this, FormType__new_1(jr_str(jls_06ce2a25e5d12c16)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FormTypeFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return FormTypeFactory__initFields(this)
    Return 0
End Function
Function FormTypeFactory__new_0%()
    Local this%
    FormTypeFactory__clinit()
    this = jnew(jcid_FormTypeFactory, jsize_FormTypeFactory)
    FormTypeFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FormTypeFactory__s_getInstance_0%()
    FormTypeFactory__clinit()
    Return FormTypeFactory__sget_instance()
    Return 0
    Return 0
End Function
Function FormTypeFactory__m_getFormType_0%(this%)
    Local l_displayInfo%, l_formType%
    l_displayInfo = DisplayInfoSingleton__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_formType = 0
    If (jm_isPortrait_0(l_displayInfo) <> 0) Then
        l_formType = FormTypeFactory__uget_VERTICAL_CENTER_FORM(this)
    Else
        l_formType = FormTypeFactory__uget_HORIZONTAL_FORM(this)
    EndIf
    Return l_formType
    Return 0
    Return 0
End Function
; jstr jls_06ce2a25e5d12c16 "Vertical"
; jstr jls_4ea7963adfc562a5 "Unknown FormType"
; jstr jls_70687ff41520023b "TempHorizontal"
; jstr jls_c1b5fa03ecdb95d4 "Horizontal"

