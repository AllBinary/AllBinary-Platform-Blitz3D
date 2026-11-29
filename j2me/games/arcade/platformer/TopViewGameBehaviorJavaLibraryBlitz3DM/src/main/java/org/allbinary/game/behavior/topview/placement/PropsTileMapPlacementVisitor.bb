; jpackage org.allbinary.game.behavior.topview.placement
; jclass PropsTileMapPlacementVisitor extends TileMapPlacementVisitor
; jfield PropsTileMapPlacementVisitor logUtil randomFactory
Global PropsTileMapPlacementVisitor__sinit% = 0
Function PropsTileMapPlacementVisitor__clinit%()
    If (PropsTileMapPlacementVisitor__sinit <> 0) Then
        Return 0
    EndIf
    PropsTileMapPlacementVisitor__sinit = 1
    TileMapPlacementVisitor__clinit()
    Return 0
    Return 0
End Function
Function PropsTileMapPlacementVisitor__initFields%(this%)
    PropsTileMapPlacementVisitor__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PropsTileMapPlacementVisitor__uset_randomFactory(this, MyRandomFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PropsTileMapPlacementVisitor__init_0%(this%)
    TileMapPlacementVisitor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PropsTileMapPlacementVisitor__initFields(this)
    Return 0
End Function
Function PropsTileMapPlacementVisitor__new_0%()
    Local this%
    PropsTileMapPlacementVisitor__clinit()
    this = jnew(jcid_PropsTileMapPlacementVisitor, jsize_PropsTileMapPlacementVisitor)
    PropsTileMapPlacementVisitor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PropsTileMapPlacementVisitor__m_visit_2__pOA%(this%, p_lastMap%, p_mapData%)
    Local l_lastMap%, l_mapData%, l_layerIndex%, l_tileLayer%, l_mapArray%, l_size%, l_size2%
    Local l_index%, jfirst_N70340%, l_index2%, jfirst_N70348%, l_randomInt%
    l_lastMap = p_lastMap
    l_mapData = p_mapData
    l_layerIndex = 0
    l_tileLayer = (jm_getLayer_1__hI(l_lastMap, l_layerIndex))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_mapArray = jm_getMapArray_0(l_tileLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_mapData)
    l_size2 = jr_alen(jr_aget(l_mapData, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N70340 = 1
    Repeat
        If (Not jfirst_N70340) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70340 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_index2 = 0
        jfirst_N70348 = 1
        Repeat
            If (Not jfirst_N70348) Then
                l_index2 = (l_index2 + 1)
            EndIf
            jfirst_N70348 = 0
            If (Not (l_index2 < l_size2)) Then
                Exit
            EndIf
            If (jr_aget(jr_aget(l_mapArray, l_index), l_index2) = 14) Then
            Else
                jm_visit2_4__hAAII(this, l_mapArray, l_mapData, l_index, l_index2)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            If (jirem(l_index, 7) = 0) Then
                If (jr_aget(jr_aget(l_mapArray, l_index), l_index2) = 19) Then
                    l_randomInt = jm_getAbsoluteNextIntAllowZero_1__hI(PropsTileMapPlacementVisitor__uget_randomFactory(this), 3)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    If (l_randomInt = 0) Then
                        jr_aset(jr_aget(l_mapData, l_index), l_index2, 1)
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    ElseIf (l_randomInt = 1) Then
                        jr_aset(jr_aget(l_mapData, l_index), l_index2, 81)
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    ElseIf (l_randomInt = 2) Then
                        jr_aset(jr_aget(l_mapData, l_index), l_index2, 97)
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                ElseIf (jr_aget(jr_aget(l_mapArray, l_index), l_index2) = 17) Then
                    l_randomInt = jm_getAbsoluteNextIntAllowZero_1__hI(PropsTileMapPlacementVisitor__uget_randomFactory(this), 3)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    If (l_randomInt = 0) Then
                        jr_aset(jr_aget(l_mapData, l_index), l_index2, 17)
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    ElseIf (l_randomInt = 1) Then
                        jr_aset(jr_aget(l_mapData, l_index), l_index2, 81)
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    ElseIf (l_randomInt = 2) Then
                        jr_aset(jr_aget(l_mapData, l_index), l_index2, 97)
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                EndIf
            EndIf
            If (jirem(l_index2, 7) = 0) Then
                If (jr_aget(jr_aget(l_mapArray, l_index), l_index2) = 34) Then
                    l_randomInt = jm_getAbsoluteNextIntAllowZero_1__hI(PropsTileMapPlacementVisitor__uget_randomFactory(this), 4)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    If (l_randomInt = 0) Then
                        jr_aset(jr_aget(l_mapData, l_index), l_index2, 33)
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    ElseIf (l_randomInt = 1) Then
                        jr_aset(jr_aget(l_mapData, l_index), l_index2, 65)
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    ElseIf (l_randomInt = 2) Then
                        jr_aset(jr_aget(l_mapData, l_index), l_index2, 81)
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    ElseIf (l_randomInt = 3) Then
                        jr_aset(jr_aget(l_mapData, l_index), l_index2, 97)
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                EndIf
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
Function PropsTileMapPlacementVisitor__m_visit2_4__pAAII%(this%, p_mapArray%, p_mapData%, p_index%, p_index2%)
    Local l_mapArray%, l_mapData%, l_index%, l_index2%, l_commonStrings%, l_countX%, l_countY%
    Local l_index3%, l_index4%, jfirst_N71962%, jt_0%, l_index5%, jfirst_N72182%, l_index6%
    Local jfirst_N72190%, jt_1%, l_x%, l_y%, jt_2%, jt_3%
    l_mapArray = p_mapArray
    l_mapData = p_mapData
    l_index = p_index
    l_index2 = p_index2
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_countX = 0
    l_countY = 0
    l_index3 = (l_index - 1)
    l_index4 = (l_index2 - 1)
    jfirst_N71962 = 1
    Repeat
        If (Not jfirst_N71962) Then
            l_index4 = (l_index4 - 1)
        EndIf
        jfirst_N71962 = 0
        If (Not (l_index4 > 0)) Then
            Exit
        EndIf
        l_index3 = (l_index3 - 1)
        If ((l_index3 < 0) Or (l_index4 < 0)) Then
            Return 0
        EndIf
        jt_0 = (jr_aget(jr_aget(l_mapArray, l_index3), l_index4) <> 14)
        If Not jt_0 Then
            jt_0 = (jr_aget(jr_aget(l_mapData, l_index3), l_index4) <> 0)
        EndIf
        If jt_0 Then
            If ((l_countX > 10) And (l_countY > 10)) Then
                l_index5 = (l_index3 + 1)
                jfirst_N72182 = 1
                Repeat
                    If (Not jfirst_N72182) Then
                        l_index5 = (l_index5 + 1)
                    EndIf
                    jfirst_N72182 = 0
                    If (Not (l_index5 < (l_index - 1))) Then
                        Exit
                    EndIf
                    l_index6 = (l_index4 + 1)
                    jfirst_N72190 = 1
                    Repeat
                        If (Not jfirst_N72190) Then
                            l_index6 = (l_index6 + 1)
                        EndIf
                        jfirst_N72190 = 0
                        If (Not (l_index6 < (l_index2 - 1))) Then
                            Exit
                        EndIf
                        jt_1 = (jr_aget(jr_aget(l_mapArray, l_index5), l_index6) <> 14)
                        If Not jt_1 Then
                            jt_1 = (jr_aget(jr_aget(l_mapData, l_index5), l_index6) <> 0)
                        EndIf
                        If jt_1 Then
                            Return 0
                        EndIf
                    Forever
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                Forever
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_x = (l_index - (jidiv(l_countX, 2)))
                l_y = (l_index2 - (jidiv(l_countY, 2)))
                jt_2 = ((l_x >= 0) And (l_y >= 0))
                If jt_2 Then
                    jt_2 = (l_x < jr_alen(l_mapData))
                EndIf
                jt_3 = jt_2
                If jt_3 Then
                    jt_3 = (l_y < jr_alen(jr_aget(l_mapData, 0)))
                EndIf
                If jt_3 Then
                EndIf
            EndIf
            Return 0
        EndIf
        l_countY = (l_countY + 1)
        l_countX = (l_countX + 1)
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

