; jpackage views.business.context
; jclass OverrideObjectConfigRootContextView extends HttpStoreComponentView
; jfield OverrideObjectConfigRootContextView logUtil
Global OverrideObjectConfigRootContextView__sinit% = 0
Function OverrideObjectConfigRootContextView__clinit%()
    If (OverrideObjectConfigRootContextView__sinit <> 0) Then
        Return 0
    EndIf
    OverrideObjectConfigRootContextView__sinit = 1
    HttpStoreComponentView__clinit()
    Return 0
    Return 0
End Function
Function OverrideObjectConfigRootContextView__initFields%(this%)
    OverrideObjectConfigRootContextView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OverrideObjectConfigRootContextView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    HttpStoreComponentView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OverrideObjectConfigRootContextView__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(OverrideObjectConfigRootContextView__uget_logUtil(this), jr_concat(jr_str(jls_a3719120b49eb653), jm_getName_0(l_transformInfoInterface)), this, jr_str(jls_a956d7792b1d031f))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function OverrideObjectConfigRootContextView__new_1%(p_transformInfoInterface%)
    Local this%
    OverrideObjectConfigRootContextView__clinit()
    this = jnew(jcid_OverrideObjectConfigRootContextView, jsize_OverrideObjectConfigRootContextView)
    OverrideObjectConfigRootContextView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OverrideObjectConfigRootContextView__m_view_0%(this%)
    Local l_rootTransformInfoInterface%, l_stringBuffer%, l_nameStart%, l_overrideObjectConfigDocument%
    Local l_transformFactory%, l_rootComponentInterface%, l_transformTemplateInterface%, l_componentInterface%
    Local l_transformInfoObjectConfigInterface%, jt_0%, l_e%
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(OverrideObjectConfigRootContextView__uget_logUtil(this), jr_concat(jr_str(jls_a3719120b49eb653), jm_getName_0(jm_getTransformInfoInterface_0(this))), this, jr_str(jls_e7d89f033c027be4))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_rootTransformInfoInterface = TransformInfoHttp__new_1(jm_getTransformInfoInterface_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_getStoreName_0(jm_getTransformInfoInterface_0(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_SPACE(CommonSeps__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_nameStart = jm_toString_0(l_stringBuffer)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_indexOf_1__hS(jm_getName_0(jm_getTransformInfoInterface_0(this)), GeneratorTransformInfoData__sget_NAME()) > 0) Then
            jm_setName_1__hS(l_rootTransformInfoInterface, jr_concat(l_nameStart, GeneratorTransformInfoData__sget_NAME()))
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf (jm_indexOf_1__hS(jm_getName_0(jm_getTransformInfoInterface_0(this)), RootTransformInfoData__sget_NAME()) > 0) Then
            jm_setName_1__hS(l_rootTransformInfoInterface, jr_concat(l_nameStart, RootTransformInfoData__sget_NAME()))
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jthrow(Exception__new_1(jr_str(jls_0be0461f9f3dbd0b)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_overrideObjectConfigDocument = jm_toXmlDoc_0(jm_getObjectConfigInterface_0(jm_getTransformInfoInterface_0(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(OverrideObjectConfigRootContextView__uget_logUtil(this), jr_concat(jr_str(jls_662ef76e7dbac190), XmlDocumentHelper__s_toString_1__hO(l_overrideObjectConfigDocument)), this, jr_str(jls_e7d89f033c027be4))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_transformFactory = TransformFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_rootComponentInterface = jm_getInstance_3__hUSO(l_transformFactory, OverrideObjectConfigRootContextView__uget_abeClientInformation(this), jm_getName_0(l_rootTransformInfoInterface), l_rootTransformInfoInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_transformTemplateInterface = l_rootComponentInterface
        l_componentInterface = jm_getInstance_3__hUSU(l_transformFactory, OverrideObjectConfigRootContextView__uget_abeClientInformation(this), jm_getName_0(l_transformTemplateInterface), jm_getTransformInfoInterface_0(l_rootComponentInterface))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_transformInfoObjectConfigInterface = jm_getInstance_3__hUUO(TransformInfoObjectConfigAndManipulatorFactory__s_getInstance_0(), OverrideObjectConfigRootContextView__uget_abeClientInformation(this), jm_getTransformInfoInterface_0(l_componentInterface), l_overrideObjectConfigDocument)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setObjectConfigInterface_1__hO(jm_getTransformInfoInterface_0(l_componentInterface), l_transformInfoObjectConfigInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(OverrideObjectConfigRootContextView__uget_logUtil(this), jr_concat(jr_str(jls_af4fc8b3f36e9be0), jm_toString_0(jm_getObjectConfigInterface_0(jm_getTransformInfoInterface_0(l_componentInterface)))), this, jr_str(jls_e7d89f033c027be4))
            If (jexc <> 0) Then
                Exit
            EndIf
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
            jm_put_4__hSOSU(OverrideObjectConfigRootContextView__uget_logUtil(this), jgetf_EXCEPTION(OverrideObjectConfigRootContextView__uget_commonStrings(this)), this, jr_str(jls_e7d89f033c027be4), l_e)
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
; jstr jls_0be0461f9f3dbd0b "Override Currently Not Supported"
; jstr jls_662ef76e7dbac190 "Retrieved OverrideObjectConfig: "
; jstr jls_a3719120b49eb653 "View Name: "
; jstr jls_a956d7792b1d031f "OverrideObjectRootContextView()"
; jstr jls_af4fc8b3f36e9be0 "Set OverrideObjectConfig: "
; jstr jls_e7d89f033c027be4 "view()"

