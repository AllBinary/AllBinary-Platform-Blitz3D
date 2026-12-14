; jpackage org.allbinary.game.resource
; jclass ResourceRelativeRelationshipFactory extends Object implements ResourceRelativeRelationshipFactoryInterface
; jfield ResourceRelativeRelationshipFactory basicArrayListUtil hashtable initialized
Global ResourceRelativeRelationshipFactory__sinit% = 0
Function ResourceRelativeRelationshipFactory__clinit%()
    If (ResourceRelativeRelationshipFactory__sinit <> 0) Then
        Return 0
    EndIf
    ResourceRelativeRelationshipFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ResourceRelativeRelationshipFactory__initFields%(this%)
    ResourceRelativeRelationshipFactory__uset_basicArrayListUtil(this, BasicArrayListUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ResourceRelativeRelationshipFactory__uset_hashtable(this, jm_createHashtable_0(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ResourceRelativeRelationshipFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ResourceRelativeRelationshipFactory__initFields(this)
    Return 0
End Function
Function ResourceRelativeRelationshipFactory__new_0%()
    Local this%
    ResourceRelativeRelationshipFactory__clinit()
    this = jnew(jcid_ResourceRelativeRelationshipFactory, jsize_ResourceRelativeRelationshipFactory)
    ResourceRelativeRelationshipFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ResourceRelativeRelationshipFactory__m_init_1__pI%(this%, p_level%)
    Local l_level%
    l_level = p_level
    jm_setInitialized_1__hZ(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ResourceRelativeRelationshipFactory__m_getResourceRelativeRelationshipList_1__pS%(this%, p_resource%)
    Local l_resource%, l_listCanBeNull%
    l_resource = p_resource
    l_listCanBeNull = jm_get_1__hS(ResourceRelativeRelationshipFactory__uget_hashtable(this), l_resource)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_listCanBeNull = 0) Then
        Return jm_getImmutableInstance_0(ResourceRelativeRelationshipFactory__uget_basicArrayListUtil(this))
    EndIf
    Return l_listCanBeNull
    Return 0
    Return 0
End Function
Function ResourceRelativeRelationshipFactory__m_addResourceRelativeRelationship_2__pSO%(this%, p_resource%, p_hardPoint%)
    Local l_resource%, l_hardPoint%, l_list%
    l_resource = p_resource
    l_hardPoint = p_hardPoint
    l_list = jm_getResourceRelativeRelationshipList_1__hS(this, l_resource)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_list = jm_getImmutableInstance_0(ResourceRelativeRelationshipFactory__uget_basicArrayListUtil(this))) Then
        l_list = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_add_1__hO__xRelativeRelationship(l_list, l_hardPoint)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSO__xString_BasicArrayList(ResourceRelativeRelationshipFactory__uget_hashtable(this), l_resource, l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ResourceRelativeRelationshipFactory__m_isLoadingLevel_1__pI%(this%, p_level%)
    Local l_level%
    l_level = p_level
    Return 0
    Return 0
    Return 0
End Function
Function ResourceRelativeRelationshipFactory__m_isFeature_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function ResourceRelativeRelationshipFactory__m_setInitialized_1__pZ%(this%, p_initialized%)
    Local l_initialized%
    l_initialized = p_initialized
    ResourceRelativeRelationshipFactory__uset_initialized(this, l_initialized)
    Return 0
    Return 0
End Function
Function ResourceRelativeRelationshipFactory__m_isInitialized_0%(this%)
    Return ResourceRelativeRelationshipFactory__uget_initialized(this)
    Return 0
    Return 0
End Function

