; jpackage org.allbinary.vector
; jclass PointsUtil extends Object
Global PointsUtil__sinit% = 0
Global PointsUtil__sv_instance% = 0
Function PointsUtil__sget_instance%()
    PointsUtil__clinit()
    Return PointsUtil__sv_instance
    Return 0
End Function
Function PointsUtil__sset_instance%(v%)
    PointsUtil__clinit()
    PointsUtil__sv_instance = v
    Return v
    Return 0
End Function
Function PointsUtil__clinit%()
    If (PointsUtil__sinit <> 0) Then
        Return 0
    EndIf
    PointsUtil__sinit = 1
    Object__clinit()
    PointsUtil__sv_instance = PointsUtil__new_0()
    Return 0
    Return 0
End Function
Function PointsUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function PointsUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PointsUtil__initFields(this)
    Return 0
End Function
Function PointsUtil__new_0%()
    Local this%
    PointsUtil__clinit()
    this = jnew(jcid_PointsUtil, jsize_PointsUtil)
    PointsUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PointsUtil__s_getInstance_0%()
    PointsUtil__clinit()
    Return PointsUtil__sget_instance()
    Return 0
    Return 0
End Function
Function PointsUtil__m_adjustXY_3__pAII%(this%, p_points%, p_x%, p_y%)
    Local l_points%, l_x%, l_y%, l_size%, l_newPoints%, l_index%, jfirst_N66026%, l_size2%, l_index2%
    Local jfirst_N66152%
    l_points = p_points
    l_x = p_x
    l_y = p_y
    l_size = jr_alen(l_points)
    l_newPoints = jr_newArray3(l_size, 0, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N66026 = 1
    Repeat
        If (Not jfirst_N66026) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N66026 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_size2 = jr_alen(jr_aget(l_points, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_newPoints, l_index, jr_newArray2(l_size2, 2))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index2 = 0
        jfirst_N66152 = 1
        Repeat
            If (Not jfirst_N66152) Then
                l_index2 = (l_index2 + 1)
            EndIf
            jfirst_N66152 = 0
            If (Not (l_index2 < l_size2)) Then
                Exit
            EndIf
            If (jr_aget(jr_aget(jr_aget(l_points, l_index), l_index2), 0) <> 1000) Then
                jr_aset(jr_aget(jr_aget(l_newPoints, l_index), l_index2), 0, (jr_aget(jr_aget(jr_aget(l_points, l_index), l_index2), 0) + l_x))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jr_aset(jr_aget(jr_aget(l_newPoints, l_index), l_index2), 1, (jr_aget(jr_aget(jr_aget(l_points, l_index), l_index2), 1) + l_y))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                jr_aset(jr_aget(jr_aget(l_newPoints, l_index), l_index2), 0, 1000)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jr_aset(jr_aget(jr_aget(l_newPoints, l_index), l_index2), 1, 1000)
                If (jexc <> 0) Then
                    Exit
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
    Return l_newPoints
    Return 0
    Return 0
End Function
Function PointsUtil__m_adjust_2__pAI%(this%, p_points%, p_both%)
    Local l_points%, l_both%
    l_points = p_points
    l_both = p_both
    Return jm_adjust_3__hAII(this, l_points, l_both, l_both)
    Return 0
    Return 0
End Function
Function PointsUtil__m_adjust_3__pAII%(this%, p_points%, p_x%, p_y%)
    Local l_points%, l_x%, l_y%, l_newPoints%, l_index2%, jfirst_N67001%
    l_points = p_points
    l_x = p_x
    l_y = p_y
    l_newPoints = jr_newArray2(jr_alen(l_points), 2)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index2 = 0
    jfirst_N67001 = 1
    Repeat
        If (Not jfirst_N67001) Then
            l_index2 = (l_index2 + 1)
        EndIf
        jfirst_N67001 = 0
        If (Not (l_index2 < jr_alen(l_points))) Then
            Exit
        EndIf
        If (jr_aget(jr_aget(l_points, l_index2), 0) <> 1000) Then
            jr_aset(jr_aget(l_newPoints, l_index2), 0, (jr_aget(jr_aget(l_points, l_index2), 0) + l_x))
            If (jexc <> 0) Then
                Exit
            EndIf
            jr_aset(jr_aget(l_newPoints, l_index2), 1, (jr_aget(jr_aget(l_points, l_index2), 1) + l_y))
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jr_aset(jr_aget(l_newPoints, l_index2), 0, 1000)
            If (jexc <> 0) Then
                Exit
            EndIf
            jr_aset(jr_aget(l_newPoints, l_index2), 1, 1000)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_newPoints
    Return 0
    Return 0
End Function

