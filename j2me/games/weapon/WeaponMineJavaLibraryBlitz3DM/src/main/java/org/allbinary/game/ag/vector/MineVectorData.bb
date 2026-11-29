; jpackage org.allbinary.game.ag.vector
; jclass MineVectorData extends Object
Global MineVectorData__sinit% = 0
Global MineVectorData__sv_points% = 0
Function MineVectorData__sget_points%()
    MineVectorData__clinit()
    Return MineVectorData__sv_points
    Return 0
End Function
Function MineVectorData__sset_points%(v%)
    MineVectorData__clinit()
    MineVectorData__sv_points = v
    Return v
    Return 0
End Function
Function MineVectorData__clinit%()
    Local jt_0%, jt_1%, jt_2%, jt_3%, jt_4%, jt_5%, jt_6%, jt_7%, jt_8%, jt_9%, jt_10%, jt_11%
    Local jt_12%, jt_13%, jt_14%, jt_15%, jt_16%, jt_17%, jt_18%, jt_19%
    If (MineVectorData__sinit <> 0) Then
        Return 0
    EndIf
    MineVectorData__sinit = 1
    Object__clinit()
    jt_19 = jr_newArray(1)
    jt_18 = jr_newArray(18)
    jt_0 = jr_newArray(2)
    jr_aput(jt_0, 0, 10)
    jr_aput(jt_0, 1, 5)
    jr_aput(jt_18, 0, jt_0)
    jt_1 = jr_newArray(2)
    jr_aput(jt_1, 0, 2)
    jr_aput(jt_1, 1, 6)
    jr_aput(jt_18, 1, jt_1)
    jt_2 = jr_newArray(2)
    jr_aput(jt_2, 0, 1000)
    jr_aput(jt_2, 1, 1000)
    jr_aput(jt_18, 2, jt_2)
    jt_3 = jr_newArray(2)
    jr_aput(jt_3, 0, 2)
    jr_aput(jt_3, 1, 2)
    jr_aput(jt_18, 3, jt_3)
    jt_4 = jr_newArray(2)
    jr_aput(jt_4, 0, 10)
    jr_aput(jt_4, 1, 9)
    jr_aput(jt_18, 4, jt_4)
    jt_5 = jr_newArray(2)
    jr_aput(jt_5, 0, 1000)
    jr_aput(jt_5, 1, 1000)
    jr_aput(jt_18, 5, jt_5)
    jt_6 = jr_newArray(2)
    jr_aput(jt_6, 0, 10)
    jr_aput(jt_6, 1, 2)
    jr_aput(jt_18, 6, jt_6)
    jt_7 = jr_newArray(2)
    jr_aput(jt_7, 0, 2)
    jr_aput(jt_7, 1, 9)
    jr_aput(jt_18, 7, jt_7)
    jt_8 = jr_newArray(2)
    jr_aput(jt_8, 0, 1000)
    jr_aput(jt_8, 1, 1000)
    jr_aput(jt_18, 8, jt_8)
    jt_9 = jr_newArray(2)
    jr_aput(jt_9, 0, 2)
    jr_aput(jt_9, 1, 5)
    jr_aput(jt_18, 9, jt_9)
    jt_10 = jr_newArray(2)
    jr_aput(jt_10, 0, 10)
    jr_aput(jt_10, 1, 6)
    jr_aput(jt_18, 10, jt_10)
    jt_11 = jr_newArray(2)
    jr_aput(jt_11, 0, 1000)
    jr_aput(jt_11, 1, 1000)
    jr_aput(jt_18, 11, jt_11)
    jt_12 = jr_newArray(2)
    jr_aput(jt_12, 0, 7)
    jr_aput(jt_12, 1, 9)
    jr_aput(jt_18, 12, jt_12)
    jt_13 = jr_newArray(2)
    jr_aput(jt_13, 0, 5)
    jr_aput(jt_13, 1, 2)
    jr_aput(jt_18, 13, jt_13)
    jt_14 = jr_newArray(2)
    jr_aput(jt_14, 0, 1000)
    jr_aput(jt_14, 1, 1000)
    jr_aput(jt_18, 14, jt_14)
    jt_15 = jr_newArray(2)
    jr_aput(jt_15, 0, 7)
    jr_aput(jt_15, 1, 2)
    jr_aput(jt_18, 15, jt_15)
    jt_16 = jr_newArray(2)
    jr_aput(jt_16, 0, 5)
    jr_aput(jt_16, 1, 9)
    jr_aput(jt_18, 16, jt_16)
    jt_17 = jr_newArray(2)
    jr_aput(jt_17, 0, 1000)
    jr_aput(jt_17, 1, 1000)
    jr_aput(jt_18, 17, jt_17)
    jr_aput(jt_19, 0, jt_18)
    MineVectorData__sv_points = jt_19
    Return 0
    Return 0
End Function
Function MineVectorData__initFields%(this%)
    Return 0
    Return 0
End Function
Function MineVectorData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MineVectorData__initFields(this)
    Return 0
    Return 0
End Function
Function MineVectorData__new_0%()
    Local this%
    MineVectorData__clinit()
    this = jnew(jcid_MineVectorData, jsize_MineVectorData)
    MineVectorData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

