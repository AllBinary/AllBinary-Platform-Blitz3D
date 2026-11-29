; jpackage views
; jclass CustomUriTransformView extends Object implements TransformInterface
; jfield CustomUriTransformView logUtil commonStrings abeClientInformation transformInfoInterface transformDocumentInterface NO_TYPE
Global CustomUriTransformView__sinit% = 0
Function CustomUriTransformView__clinit%()
    If (CustomUriTransformView__sinit <> 0) Then
        Return 0
    EndIf
    CustomUriTransformView__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CustomUriTransformView__initFields%(this%)
    CustomUriTransformView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomUriTransformView__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomUriTransformView__uset_abeClientInformation(this, ServiceClientInformationInterfaceFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomUriTransformView__uset_NO_TYPE(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomUriTransformView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomUriTransformView__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(CustomUriTransformView__uget_logUtil(this), jr_concat(jr_str(jls_a3719120b49eb653), jm_getName_0(l_transformInfoInterface)), this, jgetf_CONSTRUCTOR(CustomUriTransformView__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_setTransformInfoInterface_1__hO(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTransformDocumentInterface_1__hU(this, TransformDocumentFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomUriTransformView__new_1%(p_transformInfoInterface%)
    Local this%
    CustomUriTransformView__clinit()
    this = jnew(jcid_CustomUriTransformView, jsize_CustomUriTransformView)
    CustomUriTransformView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CustomUriTransformView__m_getTypeId_0%(this%)
    Return CustomUriTransformView__uget_NO_TYPE(this)
    Return 0
    Return 0
End Function
Function CustomUriTransformView__m_getTransformInfoInterface_0%(this%)
    Return CustomUriTransformView__uget_transformInfoInterface(this)
    Return 0
    Return 0
End Function
Function CustomUriTransformView__m_setTransformInfoInterface_1__pO%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    CustomUriTransformView__uset_transformInfoInterface(this, l_transformInfoInterface)
    Return 0
    Return 0
End Function
Function CustomUriTransformView__m_getTransformDocumentInterface_0%(this%)
    Return CustomUriTransformView__uget_transformDocumentInterface(this)
    Return 0
    Return 0
End Function
Function CustomUriTransformView__m_setTransformDocumentInterface_1__pO%(this%, p_transformDocumentInterface%)
    Local l_transformDocumentInterface%
    l_transformDocumentInterface = p_transformDocumentInterface
    CustomUriTransformView__uset_transformDocumentInterface(this, l_transformDocumentInterface)
    Return 0
    Return 0
End Function
Function CustomUriTransformView__m_toXmlDoc_0%(this%)
    Return jm_getDoc_0(CustomUriTransformView__uget_transformDocumentInterface(this))
    Return 0
    Return 0
End Function
Function CustomUriTransformView__m_getDoc_0%(this%)
    Local l_document%, l_dataNode%
    l_document = jm_getDataDocument_0(jm_getTransformInfoInterface_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_dataNode = jm_importNode_2__hUZ(jm_getDoc_0(jm_getTransformDocumentInterface_0(this)), jm_getFirstChild_0(l_document), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_dataNode <> 0) Then
        jm_appendChild_1__hO(jm_getBaseNode_0(jm_getTransformDocumentInterface_0(this)), l_dataNode)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return jm_getDoc_0(jm_getTransformDocumentInterface_0(this))
    Return 0
    Return 0
End Function
Function CustomUriTransformView__m_view_0%(this%)
    Local l_success%, l_result%, jt_0%, l_e%
    Repeat
        l_success = XmlDocumentHelper__s_toString_1__hO(jm_getDoc_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jm_translate_1__hS(TransformInfoCustomUriTransformer__new_2(CustomUriTransformView__uget_abeClientInformation(this), jm_getTransformInfoInterface_0(this)), l_success)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_result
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
            jm_put_4__hSOSU(CustomUriTransformView__uget_logUtil(this), jgetf_EXCEPTION(CustomUriTransformView__uget_commonStrings(this)), this, jr_str(jls_e7d89f033c027be4), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(l_e)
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
; jstr jls_a3719120b49eb653 "View Name: "
; jstr jls_e7d89f033c027be4 "view()"

