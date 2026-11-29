; jpackage org.allbinary.business.user.commerce.shipping.modules
; jclass NoShippingModuleView extends NoShippingModule implements DomNodeInterface
; jfield NoShippingModuleView logUtil
Global NoShippingModuleView__sinit% = 0
Function NoShippingModuleView__clinit%()
    If (NoShippingModuleView__sinit <> 0) Then
        Return 0
    EndIf
    NoShippingModuleView__sinit = 1
    NoShippingModule__clinit()
    Return 0
    Return 0
End Function
Function NoShippingModuleView__initFields%(this%)
    NoShippingModuleView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NoShippingModuleView__init_0%(this%)
    NoShippingModule__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NoShippingModuleView__initFields(this)
    Return 0
    Return 0
End Function
Function NoShippingModuleView__new_0%()
    Local this%
    NoShippingModuleView__clinit()
    this = jnew(jcid_NoShippingModuleView, jsize_NoShippingModuleView)
    NoShippingModuleView__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NoShippingModuleView__m_isValid_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function NoShippingModuleView__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function NoShippingModuleView__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function NoShippingModuleView__m_toXmlDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function NoShippingModuleView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_shippingMethodNode%, jt_0%, l_e%
    l_document = p_document
    Repeat
        l_shippingMethodNode = jm_createElement_1__hS(l_document, ShippingMethodData__sget_NAME())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hU(l_shippingMethodNode, ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, ShippingMethodData__sget_NAME(), jm_getName_0(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hU(l_shippingMethodNode, ModDomHelper__s_createNameValueNodes_3__hOSU(l_document, ShippingMethodData__sget_DESCRIPTION(), jm_getDescription_0(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_shippingMethodNode
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(NoShippingModuleView__uget_logUtil(this), jgetf_EXCEPTION(NoShippingModuleView__uget_commonStrings(this)), this, jr_str(jls_9bed7bde36131d90), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NoShippingModuleView__m_validationInfo_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function NoShippingModuleView__m_view_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
; jstr jls_9bed7bde36131d90 "toXmlNode"

