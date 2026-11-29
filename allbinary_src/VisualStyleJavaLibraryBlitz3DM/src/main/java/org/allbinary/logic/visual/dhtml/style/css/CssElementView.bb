; jpackage org.allbinary.logic.visual.dhtml.style.css
; jclass CssElementView extends Object implements DomNodeInterface
; jfield CssElementView logUtil commonStrings TITLE DESCRIPTION value title description cssElementVector cssPropertyVector
Global CssElementView__sinit% = 0
Function CssElementView__clinit%()
    If (CssElementView__sinit <> 0) Then
        Return 0
    EndIf
    CssElementView__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CssElementView__initFields%(this%)
    CssElementView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CssElementView__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CssElementView__uset_TITLE(this, jr_str(jls_d5d3db1765287eef))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CssElementView__uset_DESCRIPTION(this, jr_str(jls_67daf92c833c41c9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CssElementView__init_0%(this%)
    Local l_stringUtil%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CssElementView__initFields(this)
    CssElementView__uset_cssPropertyVector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringUtil = StringUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    CssElementView__uset_title(this, jgetf_EMPTY_STRING(l_stringUtil))
    CssElementView__uset_description(this, jgetf_EMPTY_STRING(l_stringUtil))
    CssElementView__uset_value(this, jgetf_EMPTY_STRING(l_stringUtil))
    Return 0
    Return 0
End Function
Function CssElementView__new_0%()
    Local this%
    CssElementView__clinit()
    this = jnew(jcid_CssElementView, jsize_CssElementView)
    CssElementView__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CssElementView__init_1%(this%, p_node%)
    Local l_node%, l_valueNode%, l_titleValueNode%, l_stringUtil%, l_descriptionValueNode%, l_cssElementStyleNodeVector%
    Local l_nodeList%, jt_0%, l_e%
    l_node = p_node
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CssElementView__initFields(this)
    Repeat
        l_valueNode = DomSearchHelper__s_getNode_2__hSU(DomData__sget_VALUE(), jm_getChildNodes_0(l_node))
        If (jexc <> 0) Then
            Exit
        EndIf
        CssElementView__uset_value(this, DomNodeHelper__s_getTextNodeValue_1__hO(l_valueNode))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_titleValueNode = DomSearchHelper__s_getNodeNoThrow_2__hSU(CssElementView__uget_TITLE(this), jm_getChildNodes_0(l_node))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_titleValueNode <> 0) Then
            CssElementView__uset_title(this, DomNodeHelper__s_getTextNodeValue_1__hO(l_titleValueNode))
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            l_stringUtil = StringUtil__s_getInstance_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            CssElementView__uset_title(this, jgetf_EMPTY_STRING(l_stringUtil))
        EndIf
        l_descriptionValueNode = DomSearchHelper__s_getNodeNoThrow_2__hSU(CssElementView__uget_DESCRIPTION(this), jm_getChildNodes_0(l_node))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_descriptionValueNode <> 0) Then
            CssElementView__uset_description(this, DomNodeHelper__s_getTextNodeValue_1__hO(l_descriptionValueNode))
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            CssElementView__uset_description(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(CssElementView__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_b308d9d5c1bd5b36)), CssElementView__uget_value(this)), jr_str(jls_930db2b8ec061ce2)), CssElementView__uget_title(this)), jr_str(jls_eeed0752be84ebf6)), CssElementView__uget_description(this))), this, jgetf_CONSTRUCTOR(CssElementView__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_cssElementStyleNodeVector = DomSearchHelper__s_getAllNodes_2__hSU(jgetf_NAME(CssElementData__s_getInstance_0()), jm_getChildNodes_0(l_node))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(CssElementView__uget_logUtil(this), jr_concat(jr_str(jls_e5890ae3e275735d), jr_strOfLong(jm_size_0(l_cssElementStyleNodeVector))), this, jr_str(jls_d1e824729eaf5237))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        CssElementView__uset_cssElementVector(this, CssElementsValidationFactory__s_getInstance_1__hO(l_cssElementStyleNodeVector))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_nodeList = jm_getChildNodes_0(l_node)
        If (jexc <> 0) Then
            Exit
        EndIf
        CssElementView__uset_cssPropertyVector(this, CssPropertiesValidationFactory__s_getInstance_1__hO(l_nodeList))
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEWERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(CssElementView__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_b308d9d5c1bd5b36)), CssElementView__uget_value(this)), jr_str(jls_930db2b8ec061ce2)), CssElementView__uget_title(this)), jr_str(jls_eeed0752be84ebf6)), CssElementView__uget_description(this))), this, jgetf_CONSTRUCTOR(CssElementView__uget_commonStrings(this)), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(Exception__new_1(jr_str(jls_39a3c4a3e20ba218)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CssElementView__new_1%(p_node%)
    Local this%
    CssElementView__clinit()
    this = jnew(jcid_CssElementView, jsize_CssElementView)
    CssElementView__init_1(this, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CssElementView__m_getValue_0%(this%)
    Return CssElementView__uget_value(this)
    Return 0
    Return 0
End Function
Function CssElementView__m_toHashMap_0%(this%)
    Local l_hashMap%
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, DomData__sget_VALUE(), CssElementView__uget_value(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, CssElementView__uget_TITLE(this), CssElementView__uget_title(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, CssElementView__uget_DESCRIPTION(this), CssElementView__uget_description(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function
Function CssElementView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_hashMap%, l_node%, l_size%, l_index%, jfirst_N73196%, l_cssPropertyDomNodeInterface%
    Local l_size2%, jfirst_N73438%, l_cssElementDomNodeInterface%
    l_document = p_document
    l_hashMap = jm_toHashMap_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(CssElementView__uget_logUtil(this), jr_concat(jr_str(jls_d2c9c368966ef1c9), jm_toString_0(l_hashMap)), this, jr_str(jls_9bed7bde36131d90))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_node = ModDomHelper__s_createNodeWithValueNodes_3__hOSO(l_document, jgetf_NAME(CssElementData__s_getInstance_0()), l_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(CssElementView__uget_cssPropertyVector(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N73196 = 1
    Repeat
        If (Not jfirst_N73196) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N73196 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_cssPropertyDomNodeInterface = jm_get_1__hI(CssElementView__uget_cssPropertyVector(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hU(l_node, jm_toXmlNode_1__hO(l_cssPropertyDomNodeInterface, l_document))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size2 = jm_size_0(CssElementView__uget_cssElementVector(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N73438 = 1
    Repeat
        If (Not jfirst_N73438) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N73438 = 0
        If (Not (l_index < l_size2)) Then
            Exit
        EndIf
        l_cssElementDomNodeInterface = jm_get_1__hI(CssElementView__uget_cssElementVector(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hU(l_node, jm_toXmlNode_1__hO(l_cssElementDomNodeInterface, l_document))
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
; jstr jls_39a3c4a3e20ba218 "CssElementView"
; jstr jls_67daf92c833c41c9 "description"
; jstr jls_930db2b8ec061ce2 "~000ATitle: "
; jstr jls_9bed7bde36131d90 "toXmlNode"
; jstr jls_b308d9d5c1bd5b36 "Value: "
; jstr jls_d1e824729eaf5237 "CssElementView()"
; jstr jls_d2c9c368966ef1c9 "CssView HashMap: "
; jstr jls_d5d3db1765287eef "title"
; jstr jls_e5890ae3e275735d "Child Css Elements: "
; jstr jls_eeed0752be84ebf6 "~000ADescription: "

