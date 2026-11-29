; jpackage org.allbinary.graphics
; jclass RelativeRelationship extends Object
; jfield RelativeRelationship typesAllowedList x y z
Global RelativeRelationship__sinit% = 0
Global RelativeRelationship__sv_NULL_RELATIVE_RELATIONSHIP% = 0
Function RelativeRelationship__sget_NULL_RELATIVE_RELATIONSHIP%()
    RelativeRelationship__clinit()
    Return RelativeRelationship__sv_NULL_RELATIVE_RELATIONSHIP
    Return 0
End Function
Function RelativeRelationship__sset_NULL_RELATIVE_RELATIONSHIP%(v%)
    RelativeRelationship__clinit()
    RelativeRelationship__sv_NULL_RELATIVE_RELATIONSHIP = v
    Return v
    Return 0
End Function
Function RelativeRelationship__clinit%()
    If (RelativeRelationship__sinit <> 0) Then
        Return 0
    EndIf
    RelativeRelationship__sinit = 1
    Object__clinit()
    RelativeRelationship__sv_NULL_RELATIVE_RELATIONSHIP = RelativeRelationship__new_2(jgetf_ZERO_ZERO(PointFactory__s_getInstance_0()), jm_getImmutableInstance_0(BasicArrayListUtil__s_getInstance_0()))
    Return 0
    Return 0
End Function
Function RelativeRelationship__initFields%(this%)
    Return 0
    Return 0
End Function
Function RelativeRelationship__init_2%(this%, p_point%, p_typesAllowedList%)
    Local l_point%, l_typesAllowedList%
    l_point = p_point
    l_typesAllowedList = p_typesAllowedList
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RelativeRelationship__initFields(this)
    RelativeRelationship__uset_x(this, jm_getX_0(l_point))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RelativeRelationship__uset_y(this, jm_getY_0(l_point))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RelativeRelationship__uset_z(this, jm_getZ_0(l_point))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RelativeRelationship__uset_typesAllowedList(this, l_typesAllowedList)
    Return 0
    Return 0
End Function
Function RelativeRelationship__new_2%(p_point%, p_typesAllowedList%)
    Local this%
    RelativeRelationship__clinit()
    this = jnew(jcid_RelativeRelationship, jsize_RelativeRelationship)
    RelativeRelationship__init_2(this, p_point, p_typesAllowedList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RelativeRelationship__m_getX_0%(this%)
    Return RelativeRelationship__uget_x(this)
    Return 0
    Return 0
End Function
Function RelativeRelationship__m_getY_0%(this%)
    Return RelativeRelationship__uget_y(this)
    Return 0
    Return 0
End Function
Function RelativeRelationship__m_getZ_0%(this%)
    Return RelativeRelationship__uget_z(this)
    Return 0
    Return 0
End Function
Function RelativeRelationship__m_getTypesAllowedList_0%(this%)
    Return RelativeRelationship__uget_typesAllowedList(this)
    Return 0
    Return 0
End Function
Function RelativeRelationship__m_setTypesAllowedList_1__pO%(this%, p_typesAllowedList%)
    Local l_typesAllowedList%
    l_typesAllowedList = p_typesAllowedList
    RelativeRelationship__uset_typesAllowedList(this, l_typesAllowedList)
    Return 0
    Return 0
End Function

