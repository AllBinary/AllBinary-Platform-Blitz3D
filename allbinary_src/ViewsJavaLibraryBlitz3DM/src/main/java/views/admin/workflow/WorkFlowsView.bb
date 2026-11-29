; jpackage views.admin.workflow
; jclass WorkFlowsView extends HttpStoreComponentView implements DomNodeInterface
; jfield WorkFlowsView logUtil workFlowsVector
Global WorkFlowsView__sinit% = 0
Function WorkFlowsView__clinit%()
    If (WorkFlowsView__sinit <> 0) Then
        Return 0
    EndIf
    WorkFlowsView__sinit = 1
    HttpStoreComponentView__clinit()
    Return 0
    Return 0
End Function
Function WorkFlowsView__initFields%(this%)
    WorkFlowsView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkFlowsView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    HttpStoreComponentView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkFlowsView__initFields(this)
    WorkFlowsView__uset_workFlowsVector(this, jm_get_1__hS(jm_create2_0(WorkFlowEntityFactory__s_getInstance_0()), jm_getStoreName_0(jm_getWeblisketSession_0(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkFlowsView__new_1%(p_transformInfoInterface%)
    Local this%
    WorkFlowsView__clinit()
    this = jnew(jcid_WorkFlowsView, jsize_WorkFlowsView)
    WorkFlowsView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WorkFlowsView__m_addDomNodeInterfaces_0%(this%)
    jm_addDomNodeInterface_1__hO(this, this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkFlowsView__m_view_0%(this%)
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(WorkFlowsView__uget_logUtil(this), jgetf_EXCEPTION(WorkFlowsView__uget_commonStrings(this)), this, jr_str(jls_e7d89f033c027be4), l_e)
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
Function WorkFlowsView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_node%, l_size%, l_index%, jfirst_N71751%, l_workFlowInterface%, jt_0%
    Local l_e%
    l_document = p_document
    Repeat
        l_node = jm_createElement_1__hS(l_document, jgetf_WORKFLOWS(WorkFlowData__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jm_size_0(WorkFlowsView__uget_workFlowsVector(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N71751 = 1
        Repeat
            If (Not jfirst_N71751) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N71751 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_workFlowInterface = jm_get_1__hI(WorkFlowsView__uget_workFlowsVector(this), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_node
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
            jm_put_4__hSOSU(WorkFlowsView__uget_logUtil(this), jgetf_EXCEPTION(WorkFlowsView__uget_commonStrings(this)), this, jr_str(jls_22e5e39834359c16), l_e)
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
; jstr jls_22e5e39834359c16 "toXmlNode()"
; jstr jls_e7d89f033c027be4 "view()"

