; jpackage org.allbinary.business.category.properties
; jclass CategoryPropertiesFactory extends Object implements CategoryPropertiesFactoryInterface
; jfield CategoryPropertiesFactory logUtil categoryPropertiesInterface
Global CategoryPropertiesFactory__sinit% = 0
Function CategoryPropertiesFactory__clinit%()
    If (CategoryPropertiesFactory__sinit <> 0) Then
        Return 0
    EndIf
    CategoryPropertiesFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CategoryPropertiesFactory__initFields%(this%)
    CategoryPropertiesFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CategoryPropertiesFactory__init_1%(this%, p_name%)
    Local l_name%
    l_name = p_name
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CategoryPropertiesFactory__initFields(this)
    CategoryPropertiesFactory__uset_categoryPropertiesInterface(this, CategoryProperties__new_1(l_name))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CategoryPropertiesFactory__new_1%(p_name%)
    Local this%
    CategoryPropertiesFactory__clinit()
    this = jnew(jcid_CategoryPropertiesFactory, jsize_CategoryPropertiesFactory)
    CategoryPropertiesFactory__init_1(this, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CategoryPropertiesFactory__init_b_1%(this%, p_node%)
    Local l_node%
    l_node = p_node
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CategoryPropertiesFactory__initFields(this)
    CategoryPropertiesFactory__uset_categoryPropertiesInterface(this, CategoryProperties__new_1(l_node))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CategoryPropertiesFactory__new_b_1%(p_node%)
    Local this%
    CategoryPropertiesFactory__clinit()
    this = jnew(jcid_CategoryPropertiesFactory, jsize_CategoryPropertiesFactory)
    CategoryPropertiesFactory__init_b_1(this, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CategoryPropertiesFactory__init_c_1%(this%, p_categoryPropertiesHashMap%)
    Local l_categoryPropertiesHashMap%
    l_categoryPropertiesHashMap = p_categoryPropertiesHashMap
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CategoryPropertiesFactory__initFields(this)
    CategoryPropertiesFactory__uset_categoryPropertiesInterface(this, CategoryProperties__new_1(l_categoryPropertiesHashMap))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CategoryPropertiesFactory__new_c_1%(p_categoryPropertiesHashMap%)
    Local this%
    CategoryPropertiesFactory__clinit()
    this = jnew(jcid_CategoryPropertiesFactory, jsize_CategoryPropertiesFactory)
    CategoryPropertiesFactory__init_c_1(this, p_categoryPropertiesHashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CategoryPropertiesFactory__m_getInstance_0%(this%)
    Local jt_0%, l_e%, l_commonStrings%
    Repeat
        Return CategoryPropertiesFactory__uget_categoryPropertiesInterface(this)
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
            jm_put_4__hSOSU(CategoryPropertiesFactory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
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

