; jpackage views.business.context.modules.storefront.customizer.includes.globals
; jclass GlobalsView extends HttpStoreComponentView implements DomNodeInterface
; jfield GlobalsView logUtil globalsValidation
Global GlobalsView__sinit% = 0
Function GlobalsView__clinit%()
    If (GlobalsView__sinit <> 0) Then
        Return 0
    EndIf
    GlobalsView__sinit = 1
    HttpStoreComponentView__clinit()
    Return 0
    Return 0
End Function
Function GlobalsView__initFields%(this%)
    GlobalsView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GlobalsView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    HttpStoreComponentView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GlobalsView__initFields(this)
    GlobalsView__uset_globalsValidation(this, GlobalsValidation__new_1(jm_getStoreName_0(jm_getWeblisketSession_0(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GlobalsView__new_1%(p_transformInfoInterface%)
    Local this%
    GlobalsView__clinit()
    this = jnew(jcid_GlobalsView, jsize_GlobalsView)
    GlobalsView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GlobalsView__m_addDomNodeInterfaces_0%(this%)
    jm_addDomNodeInterface_1__hO(this, GlobalsView__uget_globalsValidation(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GlobalsView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, jt_0%, l_e%
    l_document = p_document
    Repeat
        Return jm_toXmlNode_1__hO(GlobalsView__uget_globalsValidation(this), l_document)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_XSLLOGGINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(GlobalsView__uget_logUtil(this), jgetf_FAILURE(GlobalsView__uget_commonStrings(this)), this, jr_str(jls_9bed7bde36131d90), l_e)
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
Function GlobalsView__m_view_0%(this%)
    Local jt_0%, l_e%
    Repeat
        jm_addDomNodeInterfaces_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return HttpStoreComponentView__m_view_0(this)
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
            jm_put_4__hSOSU(GlobalsView__uget_logUtil(this), jgetf_EXCEPTION(GlobalsView__uget_commonStrings(this)), this, jr_str(jls_e7d89f033c027be4), l_e)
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
; jstr jls_9bed7bde36131d90 "toXmlNode"
; jstr jls_e7d89f033c027be4 "view()"

