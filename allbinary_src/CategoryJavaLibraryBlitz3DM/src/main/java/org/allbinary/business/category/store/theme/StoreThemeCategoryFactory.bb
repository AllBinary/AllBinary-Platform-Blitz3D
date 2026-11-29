; jpackage org.allbinary.business.category.store.theme
; jclass StoreThemeCategoryFactory extends Object implements CategoryFactoryInterface
; jfield StoreThemeCategoryFactory logUtil commonStrings transformInfoInterface
Global StoreThemeCategoryFactory__sinit% = 0
Function StoreThemeCategoryFactory__clinit%()
    If (StoreThemeCategoryFactory__sinit <> 0) Then
        Return 0
    EndIf
    StoreThemeCategoryFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function StoreThemeCategoryFactory__initFields%(this%)
    StoreThemeCategoryFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreThemeCategoryFactory__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreThemeCategoryFactory__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreThemeCategoryFactory__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_CATEGORY(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(StoreThemeCategoryFactory__uget_logUtil(this), jgetf_START(StoreThemeCategoryFactory__uget_commonStrings(this)), this, jr_str(jls_ec881bb7af4aa084))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    StoreThemeCategoryFactory__uset_transformInfoInterface(this, l_transformInfoInterface)
    Return 0
    Return 0
End Function
Function StoreThemeCategoryFactory__new_1%(p_transformInfoInterface%)
    Local this%
    StoreThemeCategoryFactory__clinit()
    this = jnew(jcid_StoreThemeCategoryFactory, jsize_StoreThemeCategoryFactory)
    StoreThemeCategoryFactory__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreThemeCategoryFactory__m_getRootInstance_0%(this%)
    Local l_categoryPropertiesFactoryInterface%, jt_0%, l_e%
    Repeat
        l_categoryPropertiesFactoryInterface = RootStoreThemeCategoryPropertiesFactory__new_1(StoreThemeCategoryFactory__uget_transformInfoInterface(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return StoreThemeCategory__new_3(StoreThemeCategoryFactory__uget_transformInfoInterface(this), l_categoryPropertiesFactoryInterface, 0)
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
            jm_put_4__hSOSU(StoreThemeCategoryFactory__uget_logUtil(this), jgetf_EXCEPTION(StoreThemeCategoryFactory__uget_commonStrings(this)), this, jr_str(jls_022e06b97b455615), l_e)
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
Function StoreThemeCategoryFactory__m_getRootInstance_1__pO%(this%, p_categoryAbPath%)
    Local l_categoryAbPath%, l_level%, l_categoryPropertiesFactoryInterface%, jt_0%, l_e%
    l_categoryAbPath = p_categoryAbPath
    Repeat
        l_level = CategoryUtil__s_getPathLevel_1__hO(l_categoryAbPath)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_categoryPropertiesFactoryInterface = RootStoreThemeCategoryPropertiesFactory__new_2(StoreThemeCategoryFactory__uget_transformInfoInterface(this), l_categoryAbPath)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return StoreThemeCategory__new_3(StoreThemeCategoryFactory__uget_transformInfoInterface(this), l_categoryPropertiesFactoryInterface, l_level)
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
            jm_put_4__hSOSU(StoreThemeCategoryFactory__uget_logUtil(this), jgetf_EXCEPTION(StoreThemeCategoryFactory__uget_commonStrings(this)), this, jr_str(jls_7ab573d7bdc5fe18), l_e)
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
Function StoreThemeCategoryFactory__m_getRootInstanceFromNode_1__pO%(this%, p_node%)
    Local l_node%, l_categoryPropertiesFactoryInterface%, l_categoryPath%, l_level%, jt_0%, l_e%
    l_node = p_node
    Repeat
        l_categoryPropertiesFactoryInterface = RootStoreThemeCategoryPropertiesFactory__new_2(StoreThemeCategoryFactory__uget_transformInfoInterface(this), l_node)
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
        Return StoreThemeCategory__new_4(StoreThemeCategoryFactory__uget_transformInfoInterface(this), l_node, l_categoryPropertiesFactoryInterface, l_level)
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
            jm_put_4__hSOSU(StoreThemeCategoryFactory__uget_logUtil(this), jgetf_EXCEPTION(StoreThemeCategoryFactory__uget_commonStrings(this)), this, jr_str(jls_6a4c173291b84d17), l_e)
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
Function StoreThemeCategoryFactory__m_getInstance_2__pSI%(this%, p_categoryPath%, p_level%)
    Local l_categoryPath%, l_level%, l_categoryPropertiesFactoryInterface%, jt_0%, l_e%
    l_categoryPath = p_categoryPath
    l_level = p_level
    Repeat
        l_categoryPropertiesFactoryInterface = CategoryPropertiesFactory__new_1(l_categoryPath)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return StoreThemeCategory__new_3(StoreThemeCategoryFactory__uget_transformInfoInterface(this), l_categoryPropertiesFactoryInterface, l_level)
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
            jm_put_4__hSOSU(StoreThemeCategoryFactory__uget_logUtil(this), jgetf_EXCEPTION(StoreThemeCategoryFactory__uget_commonStrings(this)), this, jr_str(jls_d1edad6a40180bae), l_e)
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
Function StoreThemeCategoryFactory__m_getInstance_3__pOOS%(this%, p_rootCategoryInterface%, p_parentCategoryInterface%, p_categoryPath%)
    Local l_rootCategoryInterface%, l_parentCategoryInterface%, l_categoryPath%, l_categoryPropertiesFactoryInterface%
    Local jt_0%, l_e%
    l_rootCategoryInterface = p_rootCategoryInterface
    l_parentCategoryInterface = p_parentCategoryInterface
    l_categoryPath = p_categoryPath
    Repeat
        l_categoryPropertiesFactoryInterface = CategoryPropertiesFactory__new_1(l_categoryPath)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return StoreThemeCategory__new_4(StoreThemeCategoryFactory__uget_transformInfoInterface(this), l_rootCategoryInterface, l_parentCategoryInterface, l_categoryPropertiesFactoryInterface)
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
            jm_put_4__hSOSU(StoreThemeCategoryFactory__uget_logUtil(this), jgetf_EXCEPTION(StoreThemeCategoryFactory__uget_commonStrings(this)), this, jr_str(jls_918ec86df0be277f), l_e)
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
Function StoreThemeCategoryFactory__m_getInstance_2__pOI%(this%, p_node%, p_level%)
    Local l_node%, l_level%, l_categoryPropertiesFactoryInterface%, jt_0%, l_e%
    l_node = p_node
    l_level = p_level
    Repeat
        l_categoryPropertiesFactoryInterface = CategoryPropertiesFactory__new_1(l_node)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return StoreThemeCategory__new_3(StoreThemeCategoryFactory__uget_transformInfoInterface(this), l_categoryPropertiesFactoryInterface, l_level)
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
            jm_put_4__hSOSU(StoreThemeCategoryFactory__uget_logUtil(this), jgetf_EXCEPTION(StoreThemeCategoryFactory__uget_commonStrings(this)), this, jr_str(jls_a6fedfc73a5efd08), l_e)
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
Function StoreThemeCategoryFactory__m_getInstance_3__pOOO%(this%, p_rootCategoryInterface%, p_parentCategoryInterface%, p_node%)
    Local l_rootCategoryInterface%, l_parentCategoryInterface%, l_node%, l_categoryPropertiesFactoryInterface%
    Local jt_0%, l_e%
    l_rootCategoryInterface = p_rootCategoryInterface
    l_parentCategoryInterface = p_parentCategoryInterface
    l_node = p_node
    Repeat
        l_categoryPropertiesFactoryInterface = CategoryPropertiesFactory__new_1(l_node)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return StoreThemeCategory__new_4(StoreThemeCategoryFactory__uget_transformInfoInterface(this), l_rootCategoryInterface, l_parentCategoryInterface, l_categoryPropertiesFactoryInterface)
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
            jm_put_4__hSOSU(StoreThemeCategoryFactory__uget_logUtil(this), jgetf_EXCEPTION(StoreThemeCategoryFactory__uget_commonStrings(this)), this, jr_str(jls_cbfed7287ab8cb07), l_e)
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
Function StoreThemeCategoryFactory__m_getInstance_2__pOI%(this%, p_categoryPropertiesHashMap%, p_level%)
    Local l_categoryPropertiesHashMap%, l_level%, l_categoryPropertiesFactoryInterface%, jt_0%
    Local l_e%
    l_categoryPropertiesHashMap = p_categoryPropertiesHashMap
    l_level = p_level
    Repeat
        l_categoryPropertiesFactoryInterface = CategoryPropertiesFactory__new_1(l_categoryPropertiesHashMap)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return StoreThemeCategory__new_3(StoreThemeCategoryFactory__uget_transformInfoInterface(this), l_categoryPropertiesFactoryInterface, l_level)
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
            jm_put_4__hSOSU(StoreThemeCategoryFactory__uget_logUtil(this), jgetf_EXCEPTION(StoreThemeCategoryFactory__uget_commonStrings(this)), this, jr_str(jls_cdccd4e675907333), l_e)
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
Function StoreThemeCategoryFactory__m_getInstance_3__pOOO%(this%, p_rootCategoryInterface%, p_parentCategoryInterface%, p_categoryPropertiesHashMap%)
    Local l_rootCategoryInterface%, l_parentCategoryInterface%, l_categoryPropertiesHashMap%
    Local l_categoryPropertiesFactoryInterface%, jt_0%, l_e%
    l_rootCategoryInterface = p_rootCategoryInterface
    l_parentCategoryInterface = p_parentCategoryInterface
    l_categoryPropertiesHashMap = p_categoryPropertiesHashMap
    Repeat
        l_categoryPropertiesFactoryInterface = CategoryPropertiesFactory__new_1(l_categoryPropertiesHashMap)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return StoreThemeCategory__new_4(StoreThemeCategoryFactory__uget_transformInfoInterface(this), l_rootCategoryInterface, l_parentCategoryInterface, l_categoryPropertiesFactoryInterface)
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
            jm_put_4__hSOSU(StoreThemeCategoryFactory__uget_logUtil(this), jgetf_EXCEPTION(StoreThemeCategoryFactory__uget_commonStrings(this)), this, jr_str(jls_afbb8319a17c3ceb), l_e)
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
; jstr jls_022e06b97b455615 "getRootInstance()"
; jstr jls_6a4c173291b84d17 "getRootInstance(node)"
; jstr jls_7ab573d7bdc5fe18 "getRootInstance(String)"
; jstr jls_918ec86df0be277f "getInstance(CategoryInterface, CategoryInterface , String, int)"
; jstr jls_a6fedfc73a5efd08 "getInstance(Node, int)"
; jstr jls_afbb8319a17c3ceb "getInstance(CategoryInterface, CategoryInterface, HashMap)"
; jstr jls_cbfed7287ab8cb07 "getInstance(CategoryInterface, CategoryInterface, Node, int)"
; jstr jls_cdccd4e675907333 "getInstance(HashMap)"
; jstr jls_d1edad6a40180bae "getInstance(String, int)"
; jstr jls_ec881bb7af4aa084 "StoreCategoryFactory(TransformInfoInterface transformInfoInterface)"

