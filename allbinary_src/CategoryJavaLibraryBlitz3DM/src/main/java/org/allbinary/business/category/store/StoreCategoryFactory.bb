; jpackage org.allbinary.business.category.store
; jclass StoreCategoryFactory extends CategoryAbstractFactory implements CategoryFactoryInterface
; jfield StoreCategoryFactory logUtil transformInfoInterface
Global StoreCategoryFactory__sinit% = 0
Function StoreCategoryFactory__clinit%()
    If (StoreCategoryFactory__sinit <> 0) Then
        Return 0
    EndIf
    StoreCategoryFactory__sinit = 1
    CategoryAbstractFactory__clinit()
    Return 0
    Return 0
End Function
Function StoreCategoryFactory__initFields%(this%)
    StoreCategoryFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreCategoryFactory__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    CategoryAbstractFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreCategoryFactory__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_CATEGORY(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(StoreCategoryFactory__uget_logUtil(this), jgetf_START(StoreCategoryFactory__uget_commonStrings(this)), this, jr_str(jls_ec881bb7af4aa084))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    StoreCategoryFactory__uset_transformInfoInterface(this, l_transformInfoInterface)
    Return 0
    Return 0
End Function
Function StoreCategoryFactory__new_1%(p_transformInfoInterface%)
    Local this%
    StoreCategoryFactory__clinit()
    this = jnew(jcid_StoreCategoryFactory, jsize_StoreCategoryFactory)
    StoreCategoryFactory__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreCategoryFactory__m_getRootInstance_0%(this%)
    Local l_categoryPropertiesFactoryInterface%, jt_0%, l_e%
    Repeat
        l_categoryPropertiesFactoryInterface = RootStoreCategoryPropertiesFactory__new_1(StoreCategoryFactory__uget_transformInfoInterface(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return Category__new_1(l_categoryPropertiesFactoryInterface)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_ENTITYFACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(StoreCategoryFactory__uget_logUtil(this), jgetf_EXCEPTION(StoreCategoryFactory__uget_commonStrings(this)), this, jr_str(jls_d1edad6a40180bae), l_e)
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
Function StoreCategoryFactory__m_getRootInstance_1__pO%(this%, p_categoryPath%)
    Local l_categoryPath%, l_level%, l_categoryPropertiesFactoryInterface%, jt_0%, l_e%
    l_categoryPath = p_categoryPath
    Repeat
        l_level = CategoryUtil__s_getPathLevel_1__hO(l_categoryPath)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_categoryPropertiesFactoryInterface = RootStoreCategoryPropertiesFactory__new_2(StoreCategoryFactory__uget_transformInfoInterface(this), l_categoryPath)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return Category__new_2(l_categoryPropertiesFactoryInterface, l_level)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_ENTITYFACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(StoreCategoryFactory__uget_logUtil(this), jgetf_EXCEPTION(StoreCategoryFactory__uget_commonStrings(this)), this, jr_str(jls_d1edad6a40180bae), l_e)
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
Function StoreCategoryFactory__m_getRootInstanceFromNode_1__pO%(this%, p_node%)
    Local l_node%, l_categoryPropertiesFactoryInterface%, l_categoryPath%, l_level%, jt_0%, l_e%
    l_node = p_node
    Repeat
        l_categoryPropertiesFactoryInterface = RootStoreCategoryPropertiesFactory__new_2(StoreCategoryFactory__uget_transformInfoInterface(this), l_node)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_categoryPath = AbPath__new_2(CategoryUtil__s_getNameFromNode_1__hO(l_node), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_level = CategoryUtil__s_getPathLevel_1__hO(l_categoryPath)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return Category__new_2(l_categoryPropertiesFactoryInterface, l_level)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_ENTITYFACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(StoreCategoryFactory__uget_logUtil(this), jgetf_EXCEPTION(StoreCategoryFactory__uget_commonStrings(this)), this, jr_str(jls_d1edad6a40180bae), l_e)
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
; jstr jls_d1edad6a40180bae "getInstance(String, int)"
; jstr jls_ec881bb7af4aa084 "StoreCategoryFactory(TransformInfoInterface transformInfoInterface)"

