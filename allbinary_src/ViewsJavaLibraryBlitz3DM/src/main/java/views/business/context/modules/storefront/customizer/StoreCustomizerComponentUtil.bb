; jpackage views.business.context.modules.storefront.customizer
; jclass StoreCustomizerComponentUtil extends Object
; jfield StoreCustomizerComponentUtil logUtil
Global StoreCustomizerComponentUtil__sinit% = 0
Global StoreCustomizerComponentUtil__sv_instance% = 0
Function StoreCustomizerComponentUtil__sget_instance%()
    StoreCustomizerComponentUtil__clinit()
    Return StoreCustomizerComponentUtil__sv_instance
    Return 0
End Function
Function StoreCustomizerComponentUtil__sset_instance%(v%)
    StoreCustomizerComponentUtil__clinit()
    StoreCustomizerComponentUtil__sv_instance = v
    Return v
    Return 0
End Function
Function StoreCustomizerComponentUtil__clinit%()
    If (StoreCustomizerComponentUtil__sinit <> 0) Then
        Return 0
    EndIf
    StoreCustomizerComponentUtil__sinit = 1
    Object__clinit()
    StoreCustomizerComponentUtil__sv_instance = StoreCustomizerComponentUtil__new_0()
    Return 0
    Return 0
End Function
Function StoreCustomizerComponentUtil__initFields%(this%)
    StoreCustomizerComponentUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreCustomizerComponentUtil__s_getInstance_0%()
    StoreCustomizerComponentUtil__clinit()
    Return StoreCustomizerComponentUtil__sget_instance()
    Return 0
    Return 0
End Function
Function StoreCustomizerComponentUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreCustomizerComponentUtil__initFields(this)
    Return 0
    Return 0
End Function
Function StoreCustomizerComponentUtil__new_0%()
    Local this%
    StoreCustomizerComponentUtil__clinit()
    this = jnew(jcid_StoreCustomizerComponentUtil, jsize_StoreCustomizerComponentUtil)
    StoreCustomizerComponentUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreCustomizerComponentUtil__m_generate_2__pOO%(this%, p_abeClientInformation%, p_transformInfoInterface%)
    Local l_abeClientInformation%, l_transformInfoInterface%, l_customizerUtil%, l_allCustomizedViews%
    Local l_size%, l_index%, jfirst_N70557%, l_nextTransformInfoInterface%, l_allViewsToBeModified%
    l_abeClientInformation = p_abeClientInformation
    l_transformInfoInterface = p_transformInfoInterface
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(StoreCustomizerComponentUtil__uget_logUtil(this), jr_concat(jr_str(jls_fb39535a2843c5f4), jm_getName_0(l_transformInfoInterface)), this, jr_str(jls_8ec7379675758c1c))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_customizerUtil = CustomizerUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_allCustomizedViews = jm_getTransformInfoObjectConfigGroupComponentNodes_1__hO(l_customizerUtil, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_allCustomizedViews)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N70557 = 1
    Repeat
        If (Not jfirst_N70557) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70557 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_nextTransformInfoInterface = jm_get_1__hI(l_allCustomizedViews, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_allViewsToBeModified = jm_getTransformInfoObjectConfigComponentNodesToCustomize_2__hOO(l_customizerUtil, l_transformInfoInterface, l_nextTransformInfoInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(StoreCustomizerComponentUtil__uget_logUtil(this), jr_concat(jr_str(jls_ded06b81930b8960), jm_getName_0(l_nextTransformInfoInterface)), this, jr_str(jls_8ec7379675758c1c))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_generate_3__hOOO(this, l_abeClientInformation, l_transformInfoInterface, l_allViewsToBeModified)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function StoreCustomizerComponentUtil__m_generate_3__pOOO%(this%, p_abeClientInformation%, p_transformInfoInterface%, p_allViewsToBeModifiedVector%)
    Local l_abeClientInformation%, l_transformInfoInterface%, l_allViewsToBeModifiedVector%
    Local l_customizerUtil%, l_size%, l_index%, jfirst_N71134%, l_nextTransformInfoInterface%
    Local l_specifiedTransformInfoInterface%
    l_abeClientInformation = p_abeClientInformation
    l_transformInfoInterface = p_transformInfoInterface
    l_allViewsToBeModifiedVector = p_allViewsToBeModifiedVector
    l_customizerUtil = CustomizerUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_allViewsToBeModifiedVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N71134 = 1
    Repeat
        If (Not jfirst_N71134) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N71134 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_nextTransformInfoInterface = jm_get_1__hI(l_allViewsToBeModifiedVector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_specifiedTransformInfoInterface = jm_getTransformInfoInterfaceToCustomize_2__hOO(l_customizerUtil, l_transformInfoInterface, l_nextTransformInfoInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(StoreCustomizerComponentUtil__uget_logUtil(this), jr_concat(jr_str(jls_345a722036776059), jm_getName_0(l_specifiedTransformInfoInterface)), this, jr_str(jls_8ec7379675758c1c))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_generate_3__hOOO(TransformGeneratorUtil__s_getInstance_0(), l_abeClientInformation, l_nextTransformInfoInterface, l_specifiedTransformInfoInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_345a722036776059 "Retrieved: "
; jstr jls_8ec7379675758c1c "generateModifiedViews()"
; jstr jls_ded06b81930b8960 "View or component that was modified by a Customizer: "
; jstr jls_fb39535a2843c5f4 "Generating Modified Views For: "

