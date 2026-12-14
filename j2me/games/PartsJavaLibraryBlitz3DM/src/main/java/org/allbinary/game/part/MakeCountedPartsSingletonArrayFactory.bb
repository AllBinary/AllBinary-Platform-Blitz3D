; jpackage org.allbinary.game.part
; jclass MakeCountedPartsSingletonArrayFactory extends Object
; jfield MakeCountedPartsSingletonArrayFactory logUtil list
Global MakeCountedPartsSingletonArrayFactory__sinit% = 0
Global MakeCountedPartsSingletonArrayFactory__sv_instance% = 0
Function MakeCountedPartsSingletonArrayFactory__sget_instance%()
    MakeCountedPartsSingletonArrayFactory__clinit()
    Return MakeCountedPartsSingletonArrayFactory__sv_instance
    Return 0
End Function
Function MakeCountedPartsSingletonArrayFactory__sset_instance%(v%)
    MakeCountedPartsSingletonArrayFactory__clinit()
    MakeCountedPartsSingletonArrayFactory__sv_instance = v
    Return v
    Return 0
End Function
Function MakeCountedPartsSingletonArrayFactory__clinit%()
    If (MakeCountedPartsSingletonArrayFactory__sinit <> 0) Then
        Return 0
    EndIf
    MakeCountedPartsSingletonArrayFactory__sinit = 1
    Object__clinit()
    MakeCountedPartsSingletonArrayFactory__sv_instance = MakeCountedPartsSingletonArrayFactory__new_0()
    Return 0
    Return 0
End Function
Function MakeCountedPartsSingletonArrayFactory__initFields%(this%)
    MakeCountedPartsSingletonArrayFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MakeCountedPartsSingletonArrayFactory__uset_list(this, jm_getImmutableInstance_0(BasicArrayListUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MakeCountedPartsSingletonArrayFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return MakeCountedPartsSingletonArrayFactory__initFields(this)
    Return 0
End Function
Function MakeCountedPartsSingletonArrayFactory__new_0%()
    Local this%
    MakeCountedPartsSingletonArrayFactory__clinit()
    this = jnew(jcid_MakeCountedPartsSingletonArrayFactory, jsize_MakeCountedPartsSingletonArrayFactory)
    MakeCountedPartsSingletonArrayFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MakeCountedPartsSingletonArrayFactory__s_getInstance_0%()
    MakeCountedPartsSingletonArrayFactory__clinit()
    Return MakeCountedPartsSingletonArrayFactory__sget_instance()
    Return 0
    Return 0
End Function
Function MakeCountedPartsSingletonArrayFactory__m_getUpdated_1__pA%(this%, p_partInterfaceArray%)
    Local l_partInterfaceArray%, l_index%, jfirst_N69594%, l_countedBasicArrayList%, l_layerInterfaceFactoryInterface%
    Local l_size%, jfirst_N69846%, l_stringBuffer%, l_commonStrings%, l_newPartInterfaceArray%
    Local l_newSize%, jfirst_N70449%
    l_partInterfaceArray = p_partInterfaceArray
    MakeCountedPartsSingletonArrayFactory__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N69594 = 1
    Repeat
        If (Not jfirst_N69594) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69594 = 0
        If (Not (l_index < jr_alen(l_partInterfaceArray))) Then
            Exit
        EndIf
        jm_add_1__hO(MakeCountedPartsSingletonArrayFactory__uget_list(this), jr_aget(l_partInterfaceArray, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_countedBasicArrayList = jm_getList_0(CountedPickedUpLayerInterfaceFactoryPool__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_layerInterfaceFactoryInterface = 0
    l_size = jm_size_0(l_countedBasicArrayList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N69846 = 1
    Repeat
        If (Not jfirst_N69846) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69846 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_layerInterfaceFactoryInterface = jr_aget(jgetf_objectArray(l_countedBasicArrayList), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO__xCountedLayerInterfaceFactoryPart(MakeCountedPartsSingletonArrayFactory__uget_list(this), CountedLayerInterfaceFactoryPart__new_2(0, l_layerInterfaceFactoryInterface))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_af8c20bf877e5450))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_size_0(MakeCountedPartsSingletonArrayFactory__uget_list(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_7c78fefbb09de57e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_size_0(l_countedBasicArrayList))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(MakeCountedPartsSingletonArrayFactory__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jgetf_GET_INSTANCE(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_newPartInterfaceArray = jr_newArray(jm_size_0(MakeCountedPartsSingletonArrayFactory__uget_list(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_newSize = jr_alen(l_newPartInterfaceArray)
    l_index = 0
    jfirst_N70449 = 1
    Repeat
        If (Not jfirst_N70449) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70449 = 0
        If (Not (l_index < l_newSize)) Then
            Exit
        EndIf
        jr_aset(l_newPartInterfaceArray, l_index, jm_get_1__hI(MakeCountedPartsSingletonArrayFactory__uget_list(this), l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_newPartInterfaceArray
    Return 0
    Return 0
End Function
; jstr jls_7c78fefbb09de57e " Counted: "
; jstr jls_af8c20bf877e5450 "Total Parts: "

