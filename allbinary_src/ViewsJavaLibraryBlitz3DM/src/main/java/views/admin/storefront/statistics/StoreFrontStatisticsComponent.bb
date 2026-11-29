; jpackage views.admin.storefront.statistics
; jclass StoreFrontStatisticsComponent extends HttpStoreComponentView
; jfield StoreFrontStatisticsComponent logUtil newStoreFrontInterface domNodeInterface
Global StoreFrontStatisticsComponent__sinit% = 0
Function StoreFrontStatisticsComponent__clinit%()
    If (StoreFrontStatisticsComponent__sinit <> 0) Then
        Return 0
    EndIf
    StoreFrontStatisticsComponent__sinit = 1
    HttpStoreComponentView__clinit()
    Return 0
    Return 0
End Function
Function StoreFrontStatisticsComponent__initFields%(this%)
    StoreFrontStatisticsComponent__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreFrontStatisticsComponent__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    HttpStoreComponentView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontStatisticsComponent__initFields(this)
    StoreFrontStatisticsComponent__uset_newStoreFrontInterface(this, StoreFrontFactory__s_getInstance_1__hS(jm_getStoreName_0(l_transformInfoInterface)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontStatisticsComponent__uset_domNodeInterface(this, RealTimeStoreFrontStatisticsView__new_2(RealTimeStoreFrontStatistics__new_1(StoreFrontStatisticsComponent__uget_newStoreFrontInterface(this)), jm_getRole_0(jm_getWeblisketSession_0(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreFrontStatisticsComponent__new_1%(p_transformInfoInterface%)
    Local this%
    StoreFrontStatisticsComponent__clinit()
    this = jnew(jcid_StoreFrontStatisticsComponent, jsize_StoreFrontStatisticsComponent)
    StoreFrontStatisticsComponent__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreFrontStatisticsComponent__m_addDomNodeInterfaces_0%(this%)
    jm_addDomNodeInterface_1__hO(this, StoreFrontStatisticsComponent__uget_domNodeInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreFrontStatisticsComponent__m_view_0%(this%)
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
            jm_put_4__hSOSU(StoreFrontStatisticsComponent__uget_logUtil(this), jgetf_EXCEPTION(StoreFrontStatisticsComponent__uget_commonStrings(this)), this, jr_str(jls_e7d89f033c027be4), l_e)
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
; jstr jls_e7d89f033c027be4 "view()"

