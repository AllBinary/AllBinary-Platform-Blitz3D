; jpackage org.allbinary.media.graphics.geography.map
; jclass GeographicMapCellType extends Object
; jfield GeographicMapCellType logUtil type
Global GeographicMapCellType__sinit% = 0
Global GeographicMapCellType__sv_NULL_GEOGRAPHIC_MAP_CELL_TYPE_ARRAY% = 0
Function GeographicMapCellType__sget_NULL_GEOGRAPHIC_MAP_CELL_TYPE_ARRAY%()
    GeographicMapCellType__clinit()
    Return GeographicMapCellType__sv_NULL_GEOGRAPHIC_MAP_CELL_TYPE_ARRAY
    Return 0
End Function
Function GeographicMapCellType__sset_NULL_GEOGRAPHIC_MAP_CELL_TYPE_ARRAY%(v%)
    GeographicMapCellType__clinit()
    GeographicMapCellType__sv_NULL_GEOGRAPHIC_MAP_CELL_TYPE_ARRAY = v
    Return v
    Return 0
End Function
Global GeographicMapCellType__sv_NULL_GEOGRAPHIC_MAP_CELL_TYPE% = 0
Function GeographicMapCellType__sget_NULL_GEOGRAPHIC_MAP_CELL_TYPE%()
    GeographicMapCellType__clinit()
    Return GeographicMapCellType__sv_NULL_GEOGRAPHIC_MAP_CELL_TYPE
    Return 0
End Function
Function GeographicMapCellType__sset_NULL_GEOGRAPHIC_MAP_CELL_TYPE%(v%)
    GeographicMapCellType__clinit()
    GeographicMapCellType__sv_NULL_GEOGRAPHIC_MAP_CELL_TYPE = v
    Return v
    Return 0
End Function
Function GeographicMapCellType__clinit%()
    If (GeographicMapCellType__sinit <> 0) Then
        Return 0
    EndIf
    GeographicMapCellType__sinit = 1
    Object__clinit()
    GeographicMapCellType__sv_NULL_GEOGRAPHIC_MAP_CELL_TYPE_ARRAY = jr_newArray(0)
    GeographicMapCellType__sv_NULL_GEOGRAPHIC_MAP_CELL_TYPE = GeographicMapCellType__new_2(Integer__sget_MIN_VALUE(), 0)
    Return 0
    Return 0
End Function
Function GeographicMapCellType__initFields%(this%)
    GeographicMapCellType__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GeographicMapCellType__init_2%(this%, p_type%, p_reset%)
    Local l_type%, l_reset%, l_geographicMapCellTypeFactory%, l_geographicMapCellTypeArray%
    l_type = p_type
    l_reset = p_reset
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapCellType__initFields(this)
    GeographicMapCellType__uset_type(this, l_type)
    If (l_type <> Integer__sget_MIN_VALUE()) Then
        l_geographicMapCellTypeFactory = GeographicMapCellTypeFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_geographicMapCellTypeArray = jm_getGeographicMapCellTypeArray_0(l_geographicMapCellTypeFactory)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If ((jr_aget(l_geographicMapCellTypeArray, l_type) = 0) Or (l_reset = 1)) Then
            jr_aset(l_geographicMapCellTypeArray, l_type, this)
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            If (l_reset <> ($FFFFFFFF)) Then
                jthrow(RuntimeException__new_0())
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function GeographicMapCellType__new_2%(p_type%, p_reset%)
    Local this%
    GeographicMapCellType__clinit()
    this = jnew(jcid_GeographicMapCellType, jsize_GeographicMapCellType)
    GeographicMapCellType__init_2(this, p_type, p_reset)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GeographicMapCellType__m_getType_0%(this%)
    Return GeographicMapCellType__uget_type(this)
    Return 0
    Return 0
End Function
Function GeographicMapCellType__m_toString_0%(this%)
    Return jm_toString_0(jm_getAt_1__hI(SmallIntegerSingletonFactory__s_getInstance_0(), GeographicMapCellType__uget_type(this)))
    Return 0
    Return 0
End Function

