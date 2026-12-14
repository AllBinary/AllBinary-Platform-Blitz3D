; jpackage org.allbinary.game.layer
; jclass LayerPlacer extends Object
; jfield LayerPlacer enumerationUtil layerInterfaceVisitor dimension
Global LayerPlacer__sinit% = 0
Function LayerPlacer__clinit%()
    If (LayerPlacer__sinit <> 0) Then
        Return 0
    EndIf
    LayerPlacer__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function LayerPlacer__initFields%(this%)
    LayerPlacer__uset_enumerationUtil(this, EnumerationUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LayerPlacer__init_2%(this%, p_layerInterfaceVisitor%, p_dimension%)
    Local l_layerInterfaceVisitor%, l_dimension%
    l_layerInterfaceVisitor = p_layerInterfaceVisitor
    l_dimension = p_dimension
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LayerPlacer__initFields(this)
    LayerPlacer__uset_layerInterfaceVisitor(this, l_layerInterfaceVisitor)
    LayerPlacer__uset_dimension(this, l_dimension)
    Return 0
    Return 0
End Function
Function LayerPlacer__new_2%(p_layerInterfaceVisitor%, p_dimension%)
    Local this%
    LayerPlacer__clinit()
    this = jnew(jcid_LayerPlacer, jsize_LayerPlacer)
    LayerPlacer__init_2(this, p_layerInterfaceVisitor, p_dimension)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LayerPlacer__m_processList_1__pO%(this%, p_list%)
    Local l_list%, l_size%, l_layerPlacementInterface%, l_index%, jfirst_N70066%
    l_list = p_list
    l_size = jm_size_0(l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_layerPlacementInterface = 0
    l_index = 0
    jfirst_N70066 = 1
    Repeat
        If (Not jfirst_N70066) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70066 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_layerPlacementInterface = jr_aget(jgetf_objectArray(l_list), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_process_1__hO__xLayerPlacementInterface(this, l_layerPlacementInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LayerPlacer__m_process_1__pO%(this%, p_layerPlacementInterface%)
    Local l_layerPlacementInterface%, l_relativePoint%, l_layerInterfaceFactory%, l_hashtable%
    Local l_enumeration%, l_point%, l_layerHashtable%, l_x%, l_y%, l_z%, l_layerInterface%
    l_layerPlacementInterface = p_layerPlacementInterface
    l_relativePoint = jm_getPoint_1__hO__xLayerPlacementInterface(this, l_layerPlacementInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_layerInterfaceFactory = LayerInterfaceFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hashtable = jm_getInstance_0(l_layerPlacementInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_enumeration = jm_keys_0(l_hashtable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_point = 0
    l_layerHashtable = 0
    l_x = 0
    l_y = 0
    l_z = 0
    l_layerInterface = 0
    While (jm_hasMoreElements_1__hO__xEnumeration(LayerPlacer__uget_enumerationUtil(this), l_enumeration) <> 0)
        l_point = jm_nextElement_1__hO__xEnumeration(LayerPlacer__uget_enumerationUtil(this), l_enumeration)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_layerHashtable = jm_get_1__hO__xGPoint(l_hashtable, l_point)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_x = (jm_getX_0(l_point) + jm_getX_0(l_relativePoint))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_y = (jm_getY_0(l_point) + jm_getY_0(l_relativePoint))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_z = (jm_getZ_0(l_point) + jm_getZ_0(l_relativePoint))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_layerInterface = jm_getNexInstance_4__hOIII__xABHashtable_int_int_int(l_layerInterfaceFactory, l_layerHashtable, l_x, l_y, l_z)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_visit_1__hO__xAllBinaryLayer(LayerPlacer__uget_layerInterfaceVisitor(this), l_layerInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LayerPlacer__m_getPoint_1__pO%(this%, p_layerPlacementInterface%)
    Local l_layerPlacementInterface%, l_pointFactory%, l_layerPlacementType%, l_width%, l_height%
    Local l_x%, l_y%
    l_layerPlacementInterface = p_layerPlacementInterface
    l_pointFactory = PointFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_layerPlacementType = jm_getLayerType_0(l_layerPlacementInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_layerPlacementType = jgetf_MAP(LayerPlacementTypeFactory__s_getInstance_0())) Then
        l_width = jm_getWidth_0(l_layerPlacementInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_height = jm_getHeight_0(l_layerPlacementInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_x = (jidiv(((jm_getX_0(LayerPlacer__uget_dimension(this)) - l_width)), 2))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_y = (jidiv(((jm_getY_0(LayerPlacer__uget_dimension(this)) - l_height)), 2))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return jm_createXY_2__hII(l_pointFactory, l_x, l_y)
    ElseIf (l_layerPlacementType = jgetf_UP(LayerPlacementTypeFactory__s_getInstance_0())) Then
        l_width = jm_getWidth_0(l_layerPlacementInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_height = jm_getHeight_0(l_layerPlacementInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_x = (jidiv(((jm_getX_0(LayerPlacer__uget_dimension(this)) - l_width)), 2))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_y = (0 - l_height)
        Return jm_createXY_2__hII(l_pointFactory, l_x, l_y)
    Else
        jthrow(Exception__new_1(jr_str(jls_49a30f699ffa04b3)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_49a30f699ffa04b3 "PlacementType Not Recognized"

