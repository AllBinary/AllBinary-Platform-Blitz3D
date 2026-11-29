; jpackage org.allbinary.game.behavior.topview.placement
; jclass AllAnimationsEverywhereTileMapPlacementVisitor extends TileMapPlacementVisitor
Global AllAnimationsEverywhereTileMapPlacementVisitor__sinit% = 0
Function AllAnimationsEverywhereTileMapPlacementVisitor__clinit%()
    If (AllAnimationsEverywhereTileMapPlacementVisitor__sinit <> 0) Then
        Return 0
    EndIf
    AllAnimationsEverywhereTileMapPlacementVisitor__sinit = 1
    TileMapPlacementVisitor__clinit()
    Return 0
    Return 0
End Function
Function AllAnimationsEverywhereTileMapPlacementVisitor__initFields%(this%)
    Return 0
    Return 0
End Function
Function AllAnimationsEverywhereTileMapPlacementVisitor__init_0%(this%)
    TileMapPlacementVisitor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AllAnimationsEverywhereTileMapPlacementVisitor__initFields(this)
    Return 0
End Function
Function AllAnimationsEverywhereTileMapPlacementVisitor__new_0%()
    Local this%
    AllAnimationsEverywhereTileMapPlacementVisitor__clinit()
    this = jnew(jcid_AllAnimationsEverywhereTileMapPlacementVisitor, jsize_AllAnimationsEverywhereTileMapPlacementVisitor)
    AllAnimationsEverywhereTileMapPlacementVisitor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllAnimationsEverywhereTileMapPlacementVisitor__m_visit_2__pOA%(this%, p_lastMap%, p_mapData%)
    Local l_lastMap%, l_mapData%, l_size%, l_size2%, l_index%, jfirst_N67621%, l_index2%, jfirst_N67629%
    l_lastMap = p_lastMap
    l_mapData = p_mapData
    l_size = jr_alen(l_mapData)
    l_size2 = (jr_alen(jr_aget(l_mapData, 0)) - 7)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N67621 = 1
    Repeat
        If (Not jfirst_N67621) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N67621 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_index2 = 0
        jfirst_N67629 = 1
        Repeat
            If (Not jfirst_N67629) Then
                l_index2 = (l_index2 + 7)
            EndIf
            jfirst_N67629 = 0
            If (Not (l_index2 < l_size2)) Then
                Exit
            EndIf
            jr_aset(jr_aget(l_mapData, l_index), l_index2, 1)
            If (jexc <> 0) Then
                Exit
            EndIf
            jr_aset(jr_aget(l_mapData, l_index), (l_index2 + 1), 17)
            If (jexc <> 0) Then
                Exit
            EndIf
            jr_aset(jr_aget(l_mapData, l_index), (l_index2 + 2), 33)
            If (jexc <> 0) Then
                Exit
            EndIf
            jr_aset(jr_aget(l_mapData, l_index), (l_index2 + 3), 49)
            If (jexc <> 0) Then
                Exit
            EndIf
            jr_aset(jr_aget(l_mapData, l_index), (l_index2 + 4), 65)
            If (jexc <> 0) Then
                Exit
            EndIf
            jr_aset(jr_aget(l_mapData, l_index), (l_index2 + 5), 81)
            If (jexc <> 0) Then
                Exit
            EndIf
            jr_aset(jr_aget(l_mapData, l_index), (l_index2 + 6), 97)
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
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

