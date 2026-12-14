; jpackage org.allbinary.game.resource
; jclass FeaturedResourceRelativeRelationshipFactory extends FeaturedResourceFactory
; jfield FeaturedResourceRelativeRelationshipFactory basicArrayListUtil
Global FeaturedResourceRelativeRelationshipFactory__sinit% = 0
Global FeaturedResourceRelativeRelationshipFactory__sv_INSTANCE% = 0
Function FeaturedResourceRelativeRelationshipFactory__sget_INSTANCE%()
    FeaturedResourceRelativeRelationshipFactory__clinit()
    Return FeaturedResourceRelativeRelationshipFactory__sv_INSTANCE
    Return 0
End Function
Function FeaturedResourceRelativeRelationshipFactory__sset_INSTANCE%(v%)
    FeaturedResourceRelativeRelationshipFactory__clinit()
    FeaturedResourceRelativeRelationshipFactory__sv_INSTANCE = v
    Return v
    Return 0
End Function
Function FeaturedResourceRelativeRelationshipFactory__clinit%()
    If (FeaturedResourceRelativeRelationshipFactory__sinit <> 0) Then
        Return 0
    EndIf
    FeaturedResourceRelativeRelationshipFactory__sinit = 1
    FeaturedResourceFactory__clinit()
    FeaturedResourceRelativeRelationshipFactory__sv_INSTANCE = FeaturedResourceRelativeRelationshipFactory__new_0()
    Return 0
    Return 0
End Function
Function FeaturedResourceRelativeRelationshipFactory__initFields%(this%)
    FeaturedResourceRelativeRelationshipFactory__uset_basicArrayListUtil(this, BasicArrayListUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FeaturedResourceRelativeRelationshipFactory__init_0%(this%)
    FeaturedResourceFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FeaturedResourceRelativeRelationshipFactory__initFields(this)
    Return 0
    Return 0
End Function
Function FeaturedResourceRelativeRelationshipFactory__new_0%()
    Local this%
    FeaturedResourceRelativeRelationshipFactory__clinit()
    this = jnew(jcid_FeaturedResourceRelativeRelationshipFactory, jsize_FeaturedResourceRelativeRelationshipFactory)
    FeaturedResourceRelativeRelationshipFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FeaturedResourceRelativeRelationshipFactory__s_getInstance_0%()
    FeaturedResourceRelativeRelationshipFactory__clinit()
    Return FeaturedResourceRelativeRelationshipFactory__sget_INSTANCE()
    Return 0
    Return 0
End Function
Function FeaturedResourceRelativeRelationshipFactory__m_getRelativeRelationshipList_2__pSO%(this%, p_resource%, p_layer%)
    Local l_resource%, l_layer%, l_featureReleaseList%, l_size%, l_index%, jfirst_N69859%, l_featureInterface%
    Local l_list%
    l_resource = p_resource
    l_layer = p_layer
    l_featureReleaseList = jm_getList_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(jm_getList_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N69859 = 1
    Repeat
        If (Not jfirst_N69859) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69859 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_featureInterface = jr_aget(jgetf_objectArray(l_featureReleaseList), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isFeature_0(l_featureInterface) <> 0) Then
            l_list = jm_getResourceRelativeRelationshipList_1__hS(l_featureInterface, l_resource)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_list <> jm_getImmutableInstance_0(FeaturedResourceRelativeRelationshipFactory__uget_basicArrayListUtil(this))) Then
                Return jm_duplicate_2__hOO__xBasicArrayList_AllBinaryLayer(this, l_list, l_layer)
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jthrow(Exception__new_1(jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_0caa3bbe89be5cfb)), l_resource))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FeaturedResourceRelativeRelationshipFactory__m_duplicate_2__pOO%(this%, p_list%, p_layer%)
    Local l_list%, l_layer%, l_pointFactory%, l_newList%, l_size%, l_index%, jfirst_N70451%
    Local l_relativeRelationship%
    l_list = p_list
    l_layer = p_layer
    l_pointFactory = PointFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_newList = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N70451 = 1
    Repeat
        If (Not jfirst_N70451) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70451 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_relativeRelationship = jr_aget(jgetf_objectArray(l_list), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO__xRelativeLayerRelationship(l_newList, RelativeLayerRelationship__new_3(l_layer, jm_createXY_2__hII(l_pointFactory, jm_getX_0(l_relativeRelationship), jm_getY_0(l_relativeRelationship)), jm_getImmutableInstance_0(BasicArrayListUtil__s_getInstance_0())))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_newList
    Return 0
    Return 0
End Function
; jstr jls_0caa3bbe89be5cfb "Not available for current feature selection or Resource: "

