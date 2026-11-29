; jpackage org.allbinary.logic.visual.theme
; jclass ThemesValidation extends Validation implements DomNodeInterface
; jfield ThemesValidation themeVector
Global ThemesValidation__sinit% = 0
Function ThemesValidation__clinit%()
    If (ThemesValidation__sinit <> 0) Then
        Return 0
    EndIf
    ThemesValidation__sinit = 1
    Validation__clinit()
    Return 0
    Return 0
End Function
Function ThemesValidation__initFields%(this%)
    Return 0
    Return 0
End Function
Function ThemesValidation__init_0%(this%)
    Validation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ThemesValidation__initFields(this)
    ThemesValidation__uset_themeVector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ThemesValidation__new_0%()
    Local this%
    ThemesValidation__clinit()
    this = jnew(jcid_ThemesValidation, jsize_ThemesValidation)
    ThemesValidation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ThemesValidation__init_1%(this%, p_node%)
    Local l_node%
    l_node = p_node
    Validation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ThemesValidation__initFields(this)
    Return 0
    Return 0
End Function
Function ThemesValidation__new_1%(p_node%)
    Local this%
    ThemesValidation__clinit()
    this = jnew(jcid_ThemesValidation, jsize_ThemesValidation)
    ThemesValidation__init_1(this, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ThemesValidation__init_b_1%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    Validation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ThemesValidation__initFields(this)
    Return 0
    Return 0
End Function
Function ThemesValidation__new_b_1%(p_hashMap%)
    Local this%
    ThemesValidation__clinit()
    this = jnew(jcid_ThemesValidation, jsize_ThemesValidation)
    ThemesValidation__init_b_1(this, p_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ThemesValidation__m_isValid_0%(this%)
    Return 1
    Return 0
    Return 0
End Function
Function ThemesValidation__m_validationInfo_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function ThemesValidation__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function ThemesValidation__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function ThemesValidation__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_node%, l_size%, l_i%, jfirst_N68921%, l_themeDomNodeInterface%
    l_document = p_document
    l_node = jm_createElement_1__hS(l_document, jgetf_NAME(ThemesData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(ThemesValidation__uget_themeVector(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_i = 0
    jfirst_N68921 = 1
    Repeat
        If (Not jfirst_N68921) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N68921 = 0
        If (Not (l_i < l_size)) Then
            Exit
        EndIf
        l_themeDomNodeInterface = jm_get_1__hI(ThemesValidation__uget_themeVector(this), l_i)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hU(l_node, jm_toXmlNode_1__hO(l_themeDomNodeInterface, l_document))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function

