; jpackage org.allbinary.logic.visual.transform
; jclass TransformFactory extends Object
; jfield TransformFactory logUtil commonStrings
Global TransformFactory__sinit% = 0
Global TransformFactory__sv_instance% = 0
Function TransformFactory__sget_instance%()
    TransformFactory__clinit()
    Return TransformFactory__sv_instance
    Return 0
End Function
Function TransformFactory__sset_instance%(v%)
    TransformFactory__clinit()
    TransformFactory__sv_instance = v
    Return v
    Return 0
End Function
Function TransformFactory__clinit%()
    If (TransformFactory__sinit <> 0) Then
        Return 0
    EndIf
    TransformFactory__sinit = 1
    Object__clinit()
    TransformFactory__sv_instance = TransformFactory__new_0()
    Return 0
    Return 0
End Function
Function TransformFactory__initFields%(this%)
    TransformFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformFactory__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformFactory__s_getInstance_0%()
    TransformFactory__clinit()
    Return TransformFactory__sget_instance()
    Return 0
    Return 0
End Function
Function TransformFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformFactory__initFields(this)
    Return 0
    Return 0
End Function
Function TransformFactory__new_0%()
    Local this%
    TransformFactory__clinit()
    this = jnew(jcid_TransformFactory, jsize_TransformFactory)
    TransformFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformFactory__m_getInstance_3__pOSO%(this%, p_abeClientInformation%, p_viewName%, p_ownerTransformInfoInterface%)
    Local l_abeClientInformation%, l_viewName%, l_ownerTransformInfoInterface%, l_ownerTransformInfoHttpInterface%
    Local l_transformInfoEntity%, l_transformInfoInterface%, l_anyType%, jt_0%, l_e%
    l_abeClientInformation = p_abeClientInformation
    l_viewName = p_viewName
    l_ownerTransformInfoInterface = p_ownerTransformInfoInterface
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERFACTORY(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(TransformFactory__uget_logUtil(this), jr_concat(jr_str(jls_7b37ad1e6d7340f8), l_viewName), this, jgetf_GET_INSTANCE(TransformFactory__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_ownerTransformInfoHttpInterface = l_ownerTransformInfoInterface
        l_transformInfoEntity = TransformInfoEntityBuilder__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_transformInfoInterface = jm_get_3__hSUU(l_transformInfoEntity, l_viewName, jm_getPropertiesHashMap_0(l_ownerTransformInfoHttpInterface), jm_getPageContext_0(l_ownerTransformInfoHttpInterface))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_transformInfoInterface = 0) Then
            jthrow(Exception__new_1(jr_concat(jr_str(jls_6971eaebbc589d04), l_viewName)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_setChild_0(l_transformInfoInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_anyType = jm_getInstance_2__hOO(TransformInfoObjectFactory__s_getInstance_0(), l_abeClientInformation, l_transformInfoInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERFACTORY(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(TransformFactory__uget_logUtil(this), jr_concat(jr_str(jls_12545e5819d9247a), l_viewName), this, jgetf_GET_INSTANCE(TransformFactory__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_anyType
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERFACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(TransformFactory__uget_logUtil(this), jgetf_EXCEPTION(TransformFactory__uget_commonStrings(this)), this, jgetf_GET_INSTANCE(TransformFactory__uget_commonStrings(this)), l_e)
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
Function TransformFactory__m_getInstance_3__pOOO%(this%, p_abeClientInformation%, p_propertiesHashMap%, p_pageContext%)
    Local l_abeClientInformation%, l_propertiesHashMap%, l_pageContext%, l_transformInfoData%
    Local l_transformInfoEntity%, l_transformInfoInterface%, l_anyType%, jt_0%, l_e%, l_stringBuffer%
    l_abeClientInformation = p_abeClientInformation
    l_propertiesHashMap = p_propertiesHashMap
    l_pageContext = p_pageContext
    Repeat
        l_transformInfoData = TransformInfoData__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERFACTORY(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(TransformFactory__uget_logUtil(this), jr_concat(jr_str(jls_7b37ad1e6d7340f8), jr_strOf(jm_get_1__hS(l_propertiesHashMap, jgetf_NAME(l_transformInfoData)))), this, jgetf_GET_INSTANCE(TransformFactory__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_transformInfoEntity = TransformInfoEntityBuilder__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_transformInfoInterface = jm_get_3__hOOO(l_transformInfoEntity, jm_get_1__hS(l_propertiesHashMap, jgetf_NAME(l_transformInfoData)), l_propertiesHashMap, l_pageContext)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_transformInfoInterface <> 0) Then
            jm_override_1__hO(l_transformInfoInterface, l_propertiesHashMap)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            l_transformInfoInterface = TransformInfoHttpFactory__s_getInstance_2__hOO(l_propertiesHashMap, l_pageContext)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_anyType = jm_getInstance_2__hOO(TransformInfoObjectFactory__s_getInstance_0(), l_abeClientInformation, l_transformInfoInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERFACTORY(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(TransformFactory__uget_logUtil(this), jr_concat(jr_str(jls_12545e5819d9247a), jr_strOf(jm_get_1__hS(l_propertiesHashMap, jgetf_NAME(l_transformInfoData)))), this, jgetf_GET_INSTANCE(TransformFactory__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_anyType
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERFACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            l_stringBuffer = StringMaker__new_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_c515dbf005e41a57))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1(l_stringBuffer, jr_strOf(jm_get_1__hS(l_propertiesHashMap, jgetf_NAME(TransformInfoData__s_getInstance_0()))))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_012751e5ed849425))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_put_4__hSOSU(TransformFactory__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jgetf_GET_INSTANCE(TransformFactory__uget_commonStrings(this)), l_e)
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
Function TransformFactory__m_getInstance_2__pOO%(this%, p_abeClientInformation%, p_transformInfoInterface%)
    Local l_abeClientInformation%, l_transformInfoInterface%, l_anyType%, jt_0%, l_e%
    l_abeClientInformation = p_abeClientInformation
    l_transformInfoInterface = p_transformInfoInterface
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERFACTORY(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(TransformFactory__uget_logUtil(this), jr_concat(jr_str(jls_7b37ad1e6d7340f8), jm_getName_0(l_transformInfoInterface)), this, jr_str(jls_aef4cae736601f1f))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_anyType = jm_getInstance_2__hOO(TransformInfoObjectFactory__s_getInstance_0(), l_abeClientInformation, l_transformInfoInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERFACTORY(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(TransformFactory__uget_logUtil(this), jr_concat(jr_str(jls_12545e5819d9247a), jm_getName_0(l_transformInfoInterface)), this, jr_str(jls_aef4cae736601f1f))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_anyType
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERFACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(TransformFactory__uget_logUtil(this), jgetf_EXCEPTION(TransformFactory__uget_commonStrings(this)), this, jr_str(jls_aef4cae736601f1f), l_e)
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
; jstr jls_012751e5ed849425 "->TransformFactory"
; jstr jls_12545e5819d9247a "Created Transform: "
; jstr jls_6971eaebbc589d04 "No Such View In DB: "
; jstr jls_7b37ad1e6d7340f8 "Creating Transform: "
; jstr jls_aef4cae736601f1f "getInstance(TransformInfoInterface)"
; jstr jls_c515dbf005e41a57 "Failed To Get Instance: "

