; jpackage org.allbinary.business.category.properties.root.store.theme
; jclass RootStoreThemeCategoryPropertiesFactory extends Object implements CategoryPropertiesFactoryInterface
; jfield RootStoreThemeCategoryPropertiesFactory logUtil categoryPropertiesInterface
Global RootStoreThemeCategoryPropertiesFactory__sinit% = 0
Function RootStoreThemeCategoryPropertiesFactory__clinit%()
    If (RootStoreThemeCategoryPropertiesFactory__sinit <> 0) Then
        Return 0
    EndIf
    RootStoreThemeCategoryPropertiesFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function RootStoreThemeCategoryPropertiesFactory__initFields%(this%)
    RootStoreThemeCategoryPropertiesFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RootStoreThemeCategoryPropertiesFactory__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RootStoreThemeCategoryPropertiesFactory__initFields(this)
    RootStoreThemeCategoryPropertiesFactory__uset_categoryPropertiesInterface(this, RootStoreThemeCategoryProperties__new_1(l_transformInfoInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RootStoreThemeCategoryPropertiesFactory__new_1%(p_transformInfoInterface%)
    Local this%
    RootStoreThemeCategoryPropertiesFactory__clinit()
    this = jnew(jcid_RootStoreThemeCategoryPropertiesFactory, jsize_RootStoreThemeCategoryPropertiesFactory)
    RootStoreThemeCategoryPropertiesFactory__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RootStoreThemeCategoryPropertiesFactory__init_2%(this%, p_transformInfoInterface%, p_abPath%)
    Local l_transformInfoInterface%, l_abPath%
    l_transformInfoInterface = p_transformInfoInterface
    l_abPath = p_abPath
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RootStoreThemeCategoryPropertiesFactory__initFields(this)
    RootStoreThemeCategoryPropertiesFactory__uset_categoryPropertiesInterface(this, RootStoreThemeCategoryProperties__new_2(l_transformInfoInterface, l_abPath))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RootStoreThemeCategoryPropertiesFactory__new_2%(p_transformInfoInterface%, p_abPath%)
    Local this%
    RootStoreThemeCategoryPropertiesFactory__clinit()
    this = jnew(jcid_RootStoreThemeCategoryPropertiesFactory, jsize_RootStoreThemeCategoryPropertiesFactory)
    RootStoreThemeCategoryPropertiesFactory__init_2(this, p_transformInfoInterface, p_abPath)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RootStoreThemeCategoryPropertiesFactory__init_b_2%(this%, p_transformInfoInterface%, p_node%)
    Local l_transformInfoInterface%, l_node%
    l_transformInfoInterface = p_transformInfoInterface
    l_node = p_node
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RootStoreThemeCategoryPropertiesFactory__initFields(this)
    RootStoreThemeCategoryPropertiesFactory__uset_categoryPropertiesInterface(this, RootStoreThemeCategoryProperties__new_2(l_transformInfoInterface, l_node))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RootStoreThemeCategoryPropertiesFactory__new_b_2%(p_transformInfoInterface%, p_node%)
    Local this%
    RootStoreThemeCategoryPropertiesFactory__clinit()
    this = jnew(jcid_RootStoreThemeCategoryPropertiesFactory, jsize_RootStoreThemeCategoryPropertiesFactory)
    RootStoreThemeCategoryPropertiesFactory__init_b_2(this, p_transformInfoInterface, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RootStoreThemeCategoryPropertiesFactory__init_c_2%(this%, p_transformInfoInterface%, p_categoryPropertiesHashMap%)
    Local l_transformInfoInterface%, l_categoryPropertiesHashMap%
    l_transformInfoInterface = p_transformInfoInterface
    l_categoryPropertiesHashMap = p_categoryPropertiesHashMap
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RootStoreThemeCategoryPropertiesFactory__initFields(this)
    RootStoreThemeCategoryPropertiesFactory__uset_categoryPropertiesInterface(this, RootStoreThemeCategoryProperties__new_2(l_transformInfoInterface, l_categoryPropertiesHashMap))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RootStoreThemeCategoryPropertiesFactory__new_c_2%(p_transformInfoInterface%, p_categoryPropertiesHashMap%)
    Local this%
    RootStoreThemeCategoryPropertiesFactory__clinit()
    this = jnew(jcid_RootStoreThemeCategoryPropertiesFactory, jsize_RootStoreThemeCategoryPropertiesFactory)
    RootStoreThemeCategoryPropertiesFactory__init_c_2(this, p_transformInfoInterface, p_categoryPropertiesHashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RootStoreThemeCategoryPropertiesFactory__m_getInstance_0%(this%)
    Local jt_0%, l_e%, l_commonStrings%
    Repeat
        Return RootStoreThemeCategoryPropertiesFactory__uget_categoryPropertiesInterface(this)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_ENTITYFACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(RootStoreThemeCategoryPropertiesFactory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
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

