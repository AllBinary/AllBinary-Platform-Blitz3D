; jpackage views.business.context
; jclass RootContextView extends HttpStoreComponentView implements TransformTemplateInterface
; jfield RootContextView logUtil
Global RootContextView__sinit% = 0
Function RootContextView__clinit%()
    If (RootContextView__sinit <> 0) Then
        Return 0
    EndIf
    RootContextView__sinit = 1
    HttpStoreComponentView__clinit()
    Return 0
    Return 0
End Function
Function RootContextView__initFields%(this%)
    RootContextView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RootContextView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    HttpStoreComponentView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RootContextView__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(RootContextView__uget_logUtil(this), jr_concat(jr_str(jls_a3719120b49eb653), jm_getName_0(l_transformInfoInterface)), this, jr_str(jls_39dcfe528bd1334a))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function RootContextView__new_1%(p_transformInfoInterface%)
    Local this%
    RootContextView__clinit()
    this = jnew(jcid_RootContextView, jsize_RootContextView)
    RootContextView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RootContextView__m_view_0%(this%)
    Local l_viewName%, l_componentInterface%, jt_0%, l_e%
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(RootContextView__uget_logUtil(this), jr_concat(jr_str(jls_a3719120b49eb653), jm_getName_0(jm_getTransformInfoInterface_0(this))), this, jr_str(jls_e7d89f033c027be4))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_viewName = jm_getName_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_componentInterface = jm_getInstance_3__hUSU(TransformFactory__s_getInstance_0(), RootContextView__uget_abeClientInformation(this), l_viewName, jm_getTransformInfoInterface_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_view_0(l_componentInterface)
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
            jm_put_4__hSOSU(RootContextView__uget_logUtil(this), jgetf_EXCEPTION(RootContextView__uget_commonStrings(this)), this, jr_str(jls_e7d89f033c027be4), l_e)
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
Function RootContextView__m_getName_0%(this%)
    Local l_objectConfig%, l_componentsVector%, l_transformInfoInterface%, l_viewName%, jt_0%
    Local l_e%
    Repeat
        l_objectConfig = NoTemplateTransformInfoObjectConfig__new_2(jm_getTransformInfoInterface_0(this), jm_toXmlDoc_0(jm_getObjectConfigInterface_0(jm_getTransformInfoInterface_0(this))))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_componentsVector = jm_getTransforms_0(l_objectConfig)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_size_0(l_componentsVector) = 0) Then
            jthrow(Exception__new_1(jr_str(jls_c0d6b161aa9ba4cb)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jm_size_0(l_componentsVector) > 1) Then
            jthrow(Exception__new_1(jr_concat(jr_str(jls_e338b8ee9f2ff818), jr_strOfLong(jm_size_0(l_componentsVector)))))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_transformInfoInterface = jm_get_1__hI(l_componentsVector, 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_viewName = jm_getName_0(l_transformInfoInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(RootContextView__uget_logUtil(this), jr_concat(jr_str(jls_3c1f277052d8adf8), l_viewName), this, jr_str(jls_24af3616f1a4bfa7))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), l_viewName) <> 0) Then
            jthrow(Exception__new_1(jr_str(jls_71532a64a7c4a08d)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_viewName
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
            jm_put_4__hSOSU(RootContextView__uget_logUtil(this), jgetf_EXCEPTION(RootContextView__uget_commonStrings(this)), this, jr_str(jls_24af3616f1a4bfa7), l_e)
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
; jstr jls_24af3616f1a4bfa7 "getName()"
; jstr jls_39dcfe528bd1334a "RootContextView()"
; jstr jls_3c1f277052d8adf8 "Root Template With View Name: "
; jstr jls_71532a64a7c4a08d "Template View Not Set - No View Name"
; jstr jls_a3719120b49eb653 "View Name: "
; jstr jls_c0d6b161aa9ba4cb "Template View Not Set - No Components"
; jstr jls_e338b8ee9f2ff818 "To Many Root Template Views: "
; jstr jls_e7d89f033c027be4 "view()"

