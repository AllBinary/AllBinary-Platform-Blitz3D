; jpackage org.allbinary.business.category
; jclass CategoryAbstractFactory extends Object implements CategoryFactoryInterface
; jfield CategoryAbstractFactory logUtil commonStrings
Global CategoryAbstractFactory__sinit% = 0
Function CategoryAbstractFactory__clinit%()
    If (CategoryAbstractFactory__sinit <> 0) Then
        Return 0
    EndIf
    CategoryAbstractFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CategoryAbstractFactory__initFields%(this%)
    CategoryAbstractFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CategoryAbstractFactory__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CategoryAbstractFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CategoryAbstractFactory__initFields(this)
    Return 0
    Return 0
End Function
Function CategoryAbstractFactory__new_0%()
    Local this%
    CategoryAbstractFactory__clinit()
    this = jnew(jcid_CategoryAbstractFactory, jsize_CategoryAbstractFactory)
    CategoryAbstractFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CategoryAbstractFactory__m_getRootInstance_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CategoryAbstractFactory__m_getRootInstance_1__pO%(this%, p_categoryAbPath%)
    Local l_categoryAbPath%
    l_categoryAbPath = p_categoryAbPath
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CategoryAbstractFactory__m_getRootInstanceFromNode_1__pO%(this%, p_node%)
    Local l_node%
    l_node = p_node
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CategoryAbstractFactory__m_getInstance_1__pS%(this%, p_categoryName%)
    Local l_categoryName%, l_categoryPropertiesFactoryInterface%, jt_0%, l_e%
    l_categoryName = p_categoryName
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_CATEGORY(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(CategoryAbstractFactory__uget_logUtil(this), jgetf_START(CategoryAbstractFactory__uget_commonStrings(this)), this, jr_str(jls_fe83dfaa3b5df979))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_categoryPropertiesFactoryInterface = CategoryPropertiesFactory__new_1(l_categoryName)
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
            jm_put_4__hSOSU(CategoryAbstractFactory__uget_logUtil(this), jgetf_EXCEPTION(CategoryAbstractFactory__uget_commonStrings(this)), this, jr_str(jls_d1edad6a40180bae), l_e)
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
Function CategoryAbstractFactory__m_getInstance_3__pOOS%(this%, p_rootCategoryInterface%, p_parentCategoryInterface%, p_categoryName%)
    Local l_rootCategoryInterface%, l_parentCategoryInterface%, l_categoryName%, l_categoryPropertiesFactoryInterface%
    Local jt_0%, l_e%
    l_rootCategoryInterface = p_rootCategoryInterface
    l_parentCategoryInterface = p_parentCategoryInterface
    l_categoryName = p_categoryName
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_CATEGORY(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(CategoryAbstractFactory__uget_logUtil(this), jgetf_START(CategoryAbstractFactory__uget_commonStrings(this)), this, jr_str(jls_aeb2b71d5bfd07d4))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_categoryPropertiesFactoryInterface = CategoryPropertiesFactory__new_1(l_categoryName)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return Category__new_3(l_rootCategoryInterface, l_parentCategoryInterface, l_categoryPropertiesFactoryInterface)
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
            jm_put_4__hSOSU(CategoryAbstractFactory__uget_logUtil(this), jgetf_EXCEPTION(CategoryAbstractFactory__uget_commonStrings(this)), this, jr_str(jls_918ec86df0be277f), l_e)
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
Function CategoryAbstractFactory__m_getInstance_1__pO%(this%, p_node%)
    Local l_node%, l_categoryPropertiesFactoryInterface%, jt_0%, l_e%
    l_node = p_node
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_CATEGORY(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(CategoryAbstractFactory__uget_logUtil(this), jgetf_START(CategoryAbstractFactory__uget_commonStrings(this)), this, jr_str(jls_d9021acd1b843210))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_categoryPropertiesFactoryInterface = CategoryPropertiesFactory__new_1(l_node)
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
            jm_put_4__hSOSU(CategoryAbstractFactory__uget_logUtil(this), jgetf_EXCEPTION(CategoryAbstractFactory__uget_commonStrings(this)), this, jr_str(jls_a6fedfc73a5efd08), l_e)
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
Function CategoryAbstractFactory__m_getInstance_3__pOOO%(this%, p_rootCategoryInterface%, p_parentCategoryInterface%, p_node%)
    Local l_rootCategoryInterface%, l_parentCategoryInterface%, l_node%, l_categoryPropertiesFactoryInterface%
    Local jt_0%, l_e%
    l_rootCategoryInterface = p_rootCategoryInterface
    l_parentCategoryInterface = p_parentCategoryInterface
    l_node = p_node
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_CATEGORY(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(CategoryAbstractFactory__uget_logUtil(this), jgetf_START(CategoryAbstractFactory__uget_commonStrings(this)), this, jr_str(jls_e5ad028c607ffd84))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_categoryPropertiesFactoryInterface = CategoryPropertiesFactory__new_1(l_node)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return Category__new_3(l_rootCategoryInterface, l_parentCategoryInterface, l_categoryPropertiesFactoryInterface)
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
            jm_put_4__hSOSU(CategoryAbstractFactory__uget_logUtil(this), jgetf_EXCEPTION(CategoryAbstractFactory__uget_commonStrings(this)), this, jr_str(jls_cbfed7287ab8cb07), l_e)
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
Function CategoryAbstractFactory__m_getInstance_3__pOOO%(this%, p_rootCategoryInterface%, p_parentCategoryInterface%, p_categoryPropertiesHashMap%)
    Local l_rootCategoryInterface%, l_parentCategoryInterface%, l_categoryPropertiesHashMap%
    Local l_categoryPropertiesFactoryInterface%, jt_0%, l_e%
    l_rootCategoryInterface = p_rootCategoryInterface
    l_parentCategoryInterface = p_parentCategoryInterface
    l_categoryPropertiesHashMap = p_categoryPropertiesHashMap
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_CATEGORY(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(CategoryAbstractFactory__uget_logUtil(this), jgetf_START(CategoryAbstractFactory__uget_commonStrings(this)), this, jr_str(jls_afbb8319a17c3ceb))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_categoryPropertiesFactoryInterface = CategoryPropertiesFactory__new_1(l_categoryPropertiesHashMap)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return Category__new_3(l_rootCategoryInterface, l_parentCategoryInterface, l_categoryPropertiesFactoryInterface)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_CATEGORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(CategoryAbstractFactory__uget_logUtil(this), jgetf_EXCEPTION(CategoryAbstractFactory__uget_commonStrings(this)), this, jr_str(jls_afbb8319a17c3ceb), l_e)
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
; jstr jls_918ec86df0be277f "getInstance(CategoryInterface, CategoryInterface , String, int)"
; jstr jls_a6fedfc73a5efd08 "getInstance(Node, int)"
; jstr jls_aeb2b71d5bfd07d4 "getInstance(CategoryInterface, CategoryInterface, String)"
; jstr jls_afbb8319a17c3ceb "getInstance(CategoryInterface, CategoryInterface, HashMap)"
; jstr jls_cbfed7287ab8cb07 "getInstance(CategoryInterface, CategoryInterface, Node, int)"
; jstr jls_d1edad6a40180bae "getInstance(String, int)"
; jstr jls_d9021acd1b843210 "getInstance(Node)"
; jstr jls_e5ad028c607ffd84 "getInstance(CategoryInterface, CategoryInterface, Node)"
; jstr jls_fe83dfaa3b5df979 "getInstance(String)"

