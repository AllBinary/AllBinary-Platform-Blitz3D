; jpackage views.admin.storefront
; jclass StoreFrontComponent extends HttpStoreComponentView
; jfield StoreFrontComponent logUtil newStoreFrontInterface
Global StoreFrontComponent__sinit% = 0
Function StoreFrontComponent__clinit%()
    If (StoreFrontComponent__sinit <> 0) Then
        Return 0
    EndIf
    StoreFrontComponent__sinit = 1
    HttpStoreComponentView__clinit()
    Return 0
    Return 0
End Function
Function StoreFrontComponent__initFields%(this%)
    StoreFrontComponent__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreFrontComponent__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    HttpStoreComponentView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontComponent__initFields(this)
    StoreFrontComponent__uset_newStoreFrontInterface(this, StoreFront__new_1(jm_getRequest_0(jm_getPageContext_0(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_getName_0(StoreFrontComponent__uget_newStoreFrontInterface(this)) = 0) Then
        jm_setName_1__hS(StoreFrontComponent__uget_newStoreFrontInterface(this), jm_getStoreName_0(jm_getWeblisketSession_0(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function StoreFrontComponent__new_1%(p_transformInfoInterface%)
    Local this%
    StoreFrontComponent__clinit()
    this = jnew(jcid_StoreFrontComponent, jsize_StoreFrontComponent)
    StoreFrontComponent__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreFrontComponent__m_view_0%(this%)
    Local jt_0%, l_e%
    Repeat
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
            jm_put_4__hSOSU(StoreFrontComponent__uget_logUtil(this), jgetf_EXCEPTION(StoreFrontComponent__uget_commonStrings(this)), this, jr_str(jls_1bda80f2be4d3658), l_e)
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
; jstr jls_1bda80f2be4d3658 "view"

