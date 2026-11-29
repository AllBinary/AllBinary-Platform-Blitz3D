; jpackage org.allbinary.media.graphics.geography.map.topview
; jclass BasicTopViewGeographicMapCellType extends Object
; jfield BasicTopViewGeographicMapCellType logUtil name cost types
Global BasicTopViewGeographicMapCellType__sinit% = 0
Function BasicTopViewGeographicMapCellType__clinit%()
    If (BasicTopViewGeographicMapCellType__sinit <> 0) Then
        Return 0
    EndIf
    BasicTopViewGeographicMapCellType__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BasicTopViewGeographicMapCellType__initFields%(this%)
    BasicTopViewGeographicMapCellType__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicTopViewGeographicMapCellType__s_createType_3__pSII%(p_name%, p_type%, p_cost%)
    Local l_name%, l_type%, l_cost%, l_types%
    BasicTopViewGeographicMapCellType__clinit()
    l_name = p_name
    l_type = p_type
    l_cost = p_cost
    l_types = BasicArrayListS__new_1(1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hI(l_types, l_type)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BasicTopViewGeographicMapCellType__new_3(l_name, l_types, l_cost)
    Return 0
    Return 0
End Function
Function BasicTopViewGeographicMapCellType__init_3%(this%, p_name%, p_types%, p_cost%)
    Local l_name%, l_types%, l_cost%, l_size%, l_typeArray%, l_typeAsInteger%, l_type%, l_index%
    Local jfirst_N68323%
    l_name = p_name
    l_types = p_types
    l_cost = p_cost
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTopViewGeographicMapCellType__initFields(this)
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
    jfirst_N68323 = 1
    Repeat
        If (Not jfirst_N68323) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N68323 = 0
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
        If (jr_aget(jm_getGeographicMapCellTypeArray_0(GeographicMapCellTypeFactory__s_getInstance_0()), l_type) = 0) Then
            RaceTrackGeographicMapCellType__new_4(l_name, l_type, l_cost, 0)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
        EndIf
        jr_aset(l_typeArray, l_index, l_type)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTopViewGeographicMapCellType__uset_name(this, l_name)
    BasicTopViewGeographicMapCellType__uset_cost(this, l_cost)
    BasicTopViewGeographicMapCellType__uset_types(this, l_typeArray)
    Return 0
    Return 0
End Function
Function BasicTopViewGeographicMapCellType__new_3%(p_name%, p_types%, p_cost%)
    Local this%
    BasicTopViewGeographicMapCellType__clinit()
    this = jnew(jcid_BasicTopViewGeographicMapCellType, jsize_BasicTopViewGeographicMapCellType)
    BasicTopViewGeographicMapCellType__init_3(this, p_name, p_types, p_cost)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicTopViewGeographicMapCellType__m_isType_1__pO%(this%, p_type%)
    Local l_type%
    l_type = p_type
    Return jm_hasType_1__hI(this, jm_getType_0(l_type))
    Return 0
    Return 0
End Function
Function BasicTopViewGeographicMapCellType__m_hasType_1__pI%(this%, p_type%)
    Local l_type%, l_size%, l_index%, jfirst_N68949%
    l_type = p_type
    l_size = jr_alen(BasicTopViewGeographicMapCellType__uget_types(this))
    l_index = 0
    jfirst_N68949 = 1
    Repeat
        If (Not jfirst_N68949) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N68949 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        If (jr_aget(BasicTopViewGeographicMapCellType__uget_types(this), l_index) = l_type) Then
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
Function BasicTopViewGeographicMapCellType__m_getTypes_0%(this%)
    Return BasicTopViewGeographicMapCellType__uget_types(this)
    Return 0
    Return 0
End Function
Function BasicTopViewGeographicMapCellType__m_toString_0%(this%)
    Local l_stringMaker%, l_size%, l_index%, jfirst_N69276%
    l_stringMaker = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(BasicTopViewGeographicMapCellType__uget_types(this))
    l_index = 0
    jfirst_N69276 = 1
    Repeat
        If (Not jfirst_N69276) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69276 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jm_append_1__hS(jm_appendint_1__hI(l_stringMaker, jr_aget(BasicTopViewGeographicMapCellType__uget_types(this), l_index)), jgetf_COMMA(CommonSeps__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringMaker)
    Return 0
    Return 0
End Function

