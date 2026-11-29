; jpackage org.allbinary.graphics.j2me.workarea.tools
; jclass GraphicItemBuilder extends Object
Global GraphicItemBuilder__sinit% = 0
Function GraphicItemBuilder__clinit%()
    If (GraphicItemBuilder__sinit <> 0) Then
        Return 0
    EndIf
    GraphicItemBuilder__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function GraphicItemBuilder__initFields%(this%)
    Return 0
    Return 0
End Function
Function GraphicItemBuilder__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GraphicItemBuilder__initFields(this)
    Return 0
    Return 0
End Function
Function GraphicItemBuilder__new_0%()
    Local this%
    GraphicItemBuilder__clinit()
    this = jnew(jcid_GraphicItemBuilder, jsize_GraphicItemBuilder)
    GraphicItemBuilder__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GraphicItemBuilder__s_getInstance_1__pO%(p_node%)
    Local l_node%, l_graphicItemName%
    GraphicItemBuilder__clinit()
    l_node = p_node
    l_graphicItemName = jm_getNodeName_0(l_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_compareTo_1__hS(l_graphicItemName, jgetf_LINES(PointsDomUtil__s_getInstance_0())) = 0) Then
        Return LinesGraphicItem__new_1(l_node)
    Else
        jthrow(Exception__new_1(jr_concat(jr_str(jls_b82d0f0dbac9b053), l_graphicItemName)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_b82d0f0dbac9b053 "Graphic Item Does Not Exist: "

