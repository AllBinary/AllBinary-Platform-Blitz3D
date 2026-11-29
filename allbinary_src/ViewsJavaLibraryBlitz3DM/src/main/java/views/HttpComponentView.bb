; jpackage views
; jclass HttpComponentView extends TransformInfoHttpComposite implements TransformInterface
; jfield HttpComponentView logUtil abeClientInformation domNodeInterfaceVector transformDocumentInterface NO_TYPE
Global HttpComponentView__sinit% = 0
Function HttpComponentView__clinit%()
    If (HttpComponentView__sinit <> 0) Then
        Return 0
    EndIf
    HttpComponentView__sinit = 1
    TransformInfoHttpComposite__clinit()
    Return 0
    Return 0
End Function
Function HttpComponentView__initFields%(this%)
    HttpComponentView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    HttpComponentView__uset_abeClientInformation(this, ServiceClientInformationInterfaceFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    HttpComponentView__uset_NO_TYPE(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HttpComponentView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    TransformInfoHttpComposite__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HttpComponentView__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(HttpComponentView__uget_logUtil(this), jr_concat(jr_str(jls_a3719120b49eb653), jm_getName_0(l_transformInfoInterface)), this, jgetf_CONSTRUCTOR(HttpComponentView__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    HttpComponentView__uset_domNodeInterfaceVector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTransformDocumentInterface_1__hU(this, TransformHttpRequestDocumentFactory__s_getInstance_2__hUU(jm_getPageContext_0(this), jm_getWeblisketSession_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HttpComponentView__new_1%(p_transformInfoInterface%)
    Local this%
    HttpComponentView__clinit()
    this = jnew(jcid_HttpComponentView, jsize_HttpComponentView)
    HttpComponentView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HttpComponentView__m_getTypeId_0%(this%)
    Return HttpComponentView__uget_NO_TYPE(this)
    Return 0
    Return 0
End Function
Function HttpComponentView__m_getTransformDocumentInterface_0%(this%)
    Return HttpComponentView__uget_transformDocumentInterface(this)
    Return 0
    Return 0
End Function
Function HttpComponentView__m_setTransformDocumentInterface_1__pO%(this%, p_transformDocumentInterface%)
    Local l_transformDocumentInterface%
    l_transformDocumentInterface = p_transformDocumentInterface
    HttpComponentView__uset_transformDocumentInterface(this, l_transformDocumentInterface)
    Return 0
    Return 0
End Function
Function HttpComponentView__m_addDomNodeInterface_1__pO%(this%, p_domNodeInterface%)
    Local l_domNodeInterface%
    l_domNodeInterface = p_domNodeInterface
    jm_add_1__hO(HttpComponentView__uget_domNodeInterfaceVector(this), l_domNodeInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HttpComponentView__m_toXmlDoc_0%(this%)
    Local l_size%, l_index%, jfirst_N72441%, l_domNodeInterface%, jt_0%, l_e%
    Repeat
        l_size = jm_size_0(HttpComponentView__uget_domNodeInterfaceVector(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N72441 = 1
        Repeat
            If (Not jfirst_N72441) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N72441 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_domNodeInterface = jm_get_1__hI(HttpComponentView__uget_domNodeInterfaceVector(this), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_appendChild_1__hU(jm_getBaseNode_0(HttpComponentView__uget_transformDocumentInterface(this)), jm_toXmlNode_1__hU(l_domNodeInterface, jm_getDoc_0(HttpComponentView__uget_transformDocumentInterface(this))))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_getDoc_0(jm_getTransformDocumentInterface_0(this))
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
            jm_put_4__hSOSU(HttpComponentView__uget_logUtil(this), jgetf_EXCEPTION(HttpComponentView__uget_commonStrings(this)), this, jr_str(jls_d9e43321ef33f9bd), l_e)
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
Function HttpComponentView__m_getDoc_0%(this%)
    Local l_document%, l_node%, l_dataNode%
    l_document = jm_getDataDocument_0(jm_getTransformInfoInterface_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_node = DomNodeHelper__s_getFirstChildElement_1__hO(l_document)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_node <> 0) Then
        l_dataNode = jm_importNode_2__hOZ(jm_getDoc_0(jm_getTransformDocumentInterface_0(this)), l_node, 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_dataNode <> 0) Then
            jm_appendChild_1__hO(jm_getBaseNode_0(jm_getTransformDocumentInterface_0(this)), l_dataNode)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return jm_getDoc_0(jm_getTransformDocumentInterface_0(this))
    Return 0
    Return 0
End Function
Function HttpComponentView__m_view_0%(this%)
    Local l_success%, l_result%, jt_0%, l_e%
    Repeat
        jm_toXmlDoc_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_success = XmlDocumentHelper__s_toString_1__hO(jm_getDoc_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jm_translate_1__hS(BasicTransformer__new_2(HttpComponentView__uget_abeClientInformation(this), jm_getTransformInfoInterface_0(this)), l_success)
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(HttpComponentView__uget_logUtil(this), jgetf_EXCEPTION(HttpComponentView__uget_commonStrings(this)), this, jr_str(jls_e7d89f033c027be4), l_e)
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
Function HttpComponentView__m_getTransformInfoInterface_0%(this%)
    Return TransformInfoHttpComposite__m_getTransformInfoInterface_0(this)
    Return 0
    Return 0
End Function
; jstr jls_a3719120b49eb653 "View Name: "
; jstr jls_d9e43321ef33f9bd "toXmlDoc()"
; jstr jls_e7d89f033c027be4 "view()"

