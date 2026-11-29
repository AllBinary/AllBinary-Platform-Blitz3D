; jpackage views.business.context.modules.storefront.customizer.includes.style.css
; jclass CssCustomizerView extends HttpStoreComponentView
; jfield CssCustomizerView logUtil styleValidationInterface
Global CssCustomizerView__sinit% = 0
Function CssCustomizerView__clinit%()
    If (CssCustomizerView__sinit <> 0) Then
        Return 0
    EndIf
    CssCustomizerView__sinit = 1
    HttpStoreComponentView__clinit()
    Return 0
    Return 0
End Function
Function CssCustomizerView__initFields%(this%)
    CssCustomizerView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CssCustomizerView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    HttpStoreComponentView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CssCustomizerView__initFields(this)
    Return 0
    Return 0
End Function
Function CssCustomizerView__new_1%(p_transformInfoInterface%)
    Local this%
    CssCustomizerView__clinit()
    this = jnew(jcid_CssCustomizerView, jsize_CssCustomizerView)
    CssCustomizerView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CssCustomizerView__m_addDomNodeInterfaces_0%(this%)
    jm_addDomNodeInterface_1__hO(this, CssCustomizerView__uget_styleValidationInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CssCustomizerView__m_view_0%(this%)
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
            jm_put_4__hSOSU(CssCustomizerView__uget_logUtil(this), jgetf_EXCEPTION(CssCustomizerView__uget_commonStrings(this)), this, jr_str(jls_e7d89f033c027be4), l_e)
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

