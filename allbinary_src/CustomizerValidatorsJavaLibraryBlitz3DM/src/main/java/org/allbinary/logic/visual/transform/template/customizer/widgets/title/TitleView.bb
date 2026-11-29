; jpackage org.allbinary.logic.visual.transform.template.customizer.widgets.title
; jclass TitleView extends Object implements DomNodeInterface
; jfield TitleView logUtil commonStrings title
Global TitleView__sinit% = 0
Global TitleView__sv_NAME% = 0
Function TitleView__sget_NAME%()
    TitleView__clinit()
    Return TitleView__sv_NAME
    Return 0
End Function
Function TitleView__sset_NAME%(v%)
    TitleView__clinit()
    TitleView__sv_NAME = v
    Return v
    Return 0
End Function
Function TitleView__clinit%()
    If (TitleView__sinit <> 0) Then
        Return 0
    EndIf
    TitleView__sinit = 1
    Object__clinit()
    TitleView__sv_NAME = jr_str(jls_6adf97f83acf6453)
    Return 0
    Return 0
End Function
Function TitleView__initFields%(this%)
    TitleView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TitleView__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TitleView__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TitleView__initFields(this)
    TitleView__uset_title(this, TitleView__sget_NAME())
    Return 0
    Return 0
End Function
Function TitleView__new_0%()
    Local this%
    TitleView__clinit()
    this = jnew(jcid_TitleView, jsize_TitleView)
    TitleView__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TitleView__init_1%(this%, p_node%)
    Local l_node%, l_titleTextNode%, l_valueNode%
    l_node = p_node
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TitleView__initFields(this)
    l_titleTextNode = DomSearchHelper__s_getNode_2__hSU(jgetf_TEXT(TitleData__s_getInstance_0()), jm_getChildNodes_0(l_node))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_valueNode = DomSearchHelper__s_getNode_2__hSU(DomData__sget_VALUE(), jm_getChildNodes_0(l_titleTextNode))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TitleView__uset_title(this, DomNodeHelper__s_getTextNodeValue_1__hO(l_valueNode))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), TitleView__uget_title(this)) <> 0) Then
        TitleView__uset_title(this, TitleView__sget_NAME())
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(TitleView__uget_logUtil(this), jr_concat(jr_str(jls_d155db9190b5acd7), jr_strOf(jm_getTitle_0(this))), this, jr_str(jls_157fb64ba46fec50))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function TitleView__new_1%(p_node%)
    Local this%
    TitleView__clinit()
    this = jnew(jcid_TitleView, jsize_TitleView)
    TitleView__init_1(this, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TitleView__init_b_1%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TitleView__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(TitleView__uget_logUtil(this), jr_concat(jr_str(jls_7c65aed59cbd4d22), jm_toString_0(l_hashMap)), this, jgetf_CONSTRUCTOR(TitleView__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_getFormData_1__hO(this, l_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TitleView__new_b_1%(p_hashMap%)
    Local this%
    TitleView__clinit()
    this = jnew(jcid_TitleView, jsize_TitleView)
    TitleView__init_b_1(this, p_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TitleView__m_getTitle_0%(this%)
    Return TitleView__uget_title(this)
    Return 0
    Return 0
End Function
Function TitleView__m_getFormData_1__pO%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    TitleView__uset_title(this, jm_get_1__hS(l_hashMap, jgetf_TEXT(TitleData__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), TitleView__uget_title(this)) <> 0) Then
        TitleView__uset_title(this, TitleView__sget_NAME())
    EndIf
    Return 0
    Return 0
End Function
Function TitleView__m_toHashMap_0%(this%)
    Local l_hashMap%
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSO(l_hashMap, jgetf_TEXT(TitleData__s_getInstance_0()), jm_getTitle_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function
Function TitleView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_hashMap%
    l_document = p_document
    l_hashMap = jm_toHashMap_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(TitleView__uget_logUtil(this), jr_concat(jr_str(jls_d5d031d80b4b77ed), jm_toString_0(l_hashMap)), this, jr_str(jls_22e5e39834359c16))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return ModDomHelper__s_createNameValueNodes_3__hOSO(l_document, jgetf_NAME(TitleData__s_getInstance_0()), l_hashMap)
    Return 0
    Return 0
End Function
; jstr jls_157fb64ba46fec50 "Consructor()"
; jstr jls_22e5e39834359c16 "toXmlNode()"
; jstr jls_6adf97f83acf6453 "None"
; jstr jls_7c65aed59cbd4d22 "HashMap: "
; jstr jls_d155db9190b5acd7 "Title: "
; jstr jls_d5d031d80b4b77ed "TitleView HashMap: "

