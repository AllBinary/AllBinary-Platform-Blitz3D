; jpackage org.allbinary.graphics.j2me.workarea.tools
; jclass GraphicItemFactory extends Object
; jfield GraphicItemFactory graphicItems DEFAULT
Global GraphicItemFactory__sinit% = 0
Global GraphicItemFactory__sv_instance% = 0
Function GraphicItemFactory__sget_instance%()
    GraphicItemFactory__clinit()
    Return GraphicItemFactory__sv_instance
    Return 0
End Function
Function GraphicItemFactory__sset_instance%(v%)
    GraphicItemFactory__clinit()
    GraphicItemFactory__sv_instance = v
    Return v
    Return 0
End Function
Function GraphicItemFactory__clinit%()
    If (GraphicItemFactory__sinit <> 0) Then
        Return 0
    EndIf
    GraphicItemFactory__sinit = 1
    Object__clinit()
    GraphicItemFactory__sv_instance = GraphicItemFactory__new_0()
    Return 0
    Return 0
End Function
Function GraphicItemFactory__initFields%(this%)
    GraphicItemFactory__uset_DEFAULT(this, SelectionToolFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GraphicItemFactory__s_getInstance_0%()
    GraphicItemFactory__clinit()
    Return GraphicItemFactory__sget_instance()
    Return 0
    Return 0
End Function
Function GraphicItemFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GraphicItemFactory__initFields(this)
    GraphicItemFactory__uset_graphicItems(this, jm_createHashMap_0(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSO(GraphicItemFactory__uget_graphicItems(this), LinesGraphicItem__s_getStaticName_0(), LinesGraphicItemFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GraphicItemFactory__new_0%()
    Local this%
    GraphicItemFactory__clinit()
    this = jnew(jcid_GraphicItemFactory, jsize_GraphicItemFactory)
    GraphicItemFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GraphicItemFactory__m_getInstance_1__pS%(this%, p_itemName%)
    Local l_itemName%, l_graphicsItemInterfaceFactoryInterface%
    l_itemName = p_itemName
    l_graphicsItemInterfaceFactoryInterface = jm_get_1__hS(GraphicItemFactory__uget_graphicItems(this), l_itemName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_graphicsItemInterfaceFactoryInterface = 0) Then
        l_graphicsItemInterfaceFactoryInterface = GraphicItemFactory__uget_DEFAULT(this)
    EndIf
    Return l_graphicsItemInterfaceFactoryInterface
    Return 0
    Return 0
End Function
Function GraphicItemFactory__m_getInstance_1__pO%(this%, p_graphicItemNodeList%)
    Local l_graphicItemNodeList%, l_numberOfItems%, l_graphicItemHashMap%, l_index%, jfirst_N69971%
    Local l_graphicItem%
    l_graphicItemNodeList = p_graphicItemNodeList
    l_numberOfItems = jm_size_0(l_graphicItemNodeList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_graphicItemHashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (LOGGING__s_contains_1__hU(LOGGING__sget_MENUEVENT()) <> 0) Then
    EndIf
    l_index = 0
    jfirst_N69971 = 1
    Repeat
        If (Not jfirst_N69971) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69971 = 0
        If (Not (l_index < l_numberOfItems)) Then
            Exit
        EndIf
        l_graphicItem = GraphicItemBuilder__s_getInstance_1__hO(jm_get_1__hI(l_graphicItemNodeList, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hUO(l_graphicItemHashMap, jm_getTreeNode_0(l_graphicItem), l_graphicItem)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_graphicItemHashMap
    Return 0
    Return 0
End Function

