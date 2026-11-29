; jpackage org.allbinary.media.graphics.geography.map.platform
; jclass BasicPlatormGeographicMapCellType extends Object
; jfield BasicPlatormGeographicMapCellType types
Global BasicPlatormGeographicMapCellType__sinit% = 0
Function BasicPlatormGeographicMapCellType__clinit%()
    If (BasicPlatormGeographicMapCellType__sinit <> 0) Then
        Return 0
    EndIf
    BasicPlatormGeographicMapCellType__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BasicPlatormGeographicMapCellType__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicPlatormGeographicMapCellType__s_createType_1__pI%(p_type%)
    Local l_type%, l_types%, l_basicPlatormGeographicMapCellType%
    BasicPlatormGeographicMapCellType__clinit()
    l_type = p_type
    l_types = BasicArrayListS__new_1(1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(l_types, jm_getAt_1__hI(SmallIntegerSingletonFactory__s_getInstance_0(), l_type))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_basicPlatormGeographicMapCellType = BasicPlatormGeographicMapCellType__new_1(l_types)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_basicPlatormGeographicMapCellType
    Return 0
    Return 0
End Function
Function BasicPlatormGeographicMapCellType__init_1%(this%, p_types%)
    Local l_types%, l_size%, l_typeArray%, l_typeAsInteger%, l_type%, l_index%, jfirst_N67208%
    l_types = p_types
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicPlatormGeographicMapCellType__initFields(this)
    l_size = jm_size_0(l_types)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_typeArray = jr_newArray(l_size)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_typeAsInteger = 0
    l_type = 0
    l_index = 0
    jfirst_N67208 = 1
    Repeat
        If (Not jfirst_N67208) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N67208 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_typeAsInteger = (jm_get_1__hI(l_types, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_type = jm_intValue_0(l_typeAsInteger)
        If (jexc <> 0) Then
            Exit
        EndIf
        GeographicMapCellType__new_2(l_type, 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_typeArray, l_index, l_type)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicPlatormGeographicMapCellType__uset_types(this, l_typeArray)
    Return 0
    Return 0
End Function
Function BasicPlatormGeographicMapCellType__new_1%(p_types%)
    Local this%
    BasicPlatormGeographicMapCellType__clinit()
    this = jnew(jcid_BasicPlatormGeographicMapCellType, jsize_BasicPlatormGeographicMapCellType)
    BasicPlatormGeographicMapCellType__init_1(this, p_types)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicPlatormGeographicMapCellType__m_isType_1__pO%(this%, p_type%)
    Local l_type%
    l_type = p_type
    Return jm_hasType_1__hI(this, jm_getType_0(l_type))
    Return 0
    Return 0
End Function
Function BasicPlatormGeographicMapCellType__m_hasType_1__pI%(this%, p_type%)
    Local l_type%, l_size%, l_index%, jfirst_N67657%
    l_type = p_type
    l_size = jr_alen(BasicPlatormGeographicMapCellType__uget_types(this))
    l_index = 0
    jfirst_N67657 = 1
    Repeat
        If (Not jfirst_N67657) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N67657 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        If (jr_aget(BasicPlatormGeographicMapCellType__uget_types(this), l_index) = l_type) Then
            Return 1
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
    Return 0
End Function

