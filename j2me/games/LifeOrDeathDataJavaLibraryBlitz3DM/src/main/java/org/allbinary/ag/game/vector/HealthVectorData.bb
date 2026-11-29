; jpackage org.allbinary.ag.game.vector
; jclass HealthVectorData extends Object
Global HealthVectorData__sinit% = 0
Global HealthVectorData__sv_points% = 0
Function HealthVectorData__sget_points%()
    HealthVectorData__clinit()
    Return HealthVectorData__sv_points
    Return 0
End Function
Function HealthVectorData__sset_points%(v%)
    HealthVectorData__clinit()
    HealthVectorData__sv_points = v
    Return v
    Return 0
End Function
Function HealthVectorData__clinit%()
    Local jt_0%, jt_1%, jt_2%, jt_3%, jt_4%, jt_5%, jt_6%, jt_7%, jt_8%, jt_9%, jt_10%, jt_11%
    Local jt_12%, jt_13%, jt_14%, jt_15%, jt_16%, jt_17%, jt_18%, jt_19%, jt_20%, jt_21%, jt_22%
    If (HealthVectorData__sinit <> 0) Then
        Return 0
    EndIf
    HealthVectorData__sinit = 1
    Object__clinit()
    jt_22 = jr_newArray(1)
    jt_21 = jr_newArray(21)
    jt_0 = jr_newArray(2)
    jr_aput(jt_0, 0, 2)
    jr_aput(jt_0, 1, 1)
    jr_aput(jt_21, 0, jt_0)
    jt_1 = jr_newArray(2)
    jr_aput(jt_1, 0, 3)
    jr_aput(jt_1, 1, 2)
    jr_aput(jt_21, 1, jt_1)
    jt_2 = jr_newArray(2)
    jr_aput(jt_2, 0, 3)
    jr_aput(jt_2, 1, 2)
    jr_aput(jt_21, 2, jt_2)
    jt_3 = jr_newArray(2)
    jr_aput(jt_3, 0, 4)
    jr_aput(jt_3, 1, 1)
    jr_aput(jt_21, 3, jt_3)
    jt_4 = jr_newArray(2)
    jr_aput(jt_4, 0, 4)
    jr_aput(jt_4, 1, 1)
    jr_aput(jt_21, 4, jt_4)
    jt_5 = jr_newArray(2)
    jr_aput(jt_5, 0, 5)
    jr_aput(jt_5, 1, 1)
    jr_aput(jt_21, 5, jt_5)
    jt_6 = jr_newArray(2)
    jr_aput(jt_6, 0, 5)
    jr_aput(jt_6, 1, 1)
    jr_aput(jt_21, 6, jt_6)
    jt_7 = jr_newArray(2)
    jr_aput(jt_7, 0, 6)
    jr_aput(jt_7, 1, 2)
    jr_aput(jt_21, 7, jt_7)
    jt_8 = jr_newArray(2)
    jr_aput(jt_8, 0, 6)
    jr_aput(jt_8, 1, 2)
    jr_aput(jt_21, 8, jt_8)
    jt_9 = jr_newArray(2)
    jr_aput(jt_9, 0, 6)
    jr_aput(jt_9, 1, 3)
    jr_aput(jt_21, 9, jt_9)
    jt_10 = jr_newArray(2)
    jr_aput(jt_10, 0, 6)
    jr_aput(jt_10, 1, 3)
    jr_aput(jt_21, 10, jt_10)
    jt_11 = jr_newArray(2)
    jr_aput(jt_11, 0, 3)
    jr_aput(jt_11, 1, 6)
    jr_aput(jt_21, 11, jt_11)
    jt_12 = jr_newArray(2)
    jr_aput(jt_12, 0, 3)
    jr_aput(jt_12, 1, 6)
    jr_aput(jt_21, 12, jt_12)
    jt_13 = jr_newArray(2)
    jr_aput(jt_13, 0, 0)
    jr_aput(jt_13, 1, 3)
    jr_aput(jt_21, 13, jt_13)
    jt_14 = jr_newArray(2)
    jr_aput(jt_14, 0, 0)
    jr_aput(jt_14, 1, 3)
    jr_aput(jt_21, 14, jt_14)
    jt_15 = jr_newArray(2)
    jr_aput(jt_15, 0, 0)
    jr_aput(jt_15, 1, 2)
    jr_aput(jt_21, 15, jt_15)
    jt_16 = jr_newArray(2)
    jr_aput(jt_16, 0, 0)
    jr_aput(jt_16, 1, 2)
    jr_aput(jt_21, 16, jt_16)
    jt_17 = jr_newArray(2)
    jr_aput(jt_17, 0, 1)
    jr_aput(jt_17, 1, 1)
    jr_aput(jt_21, 17, jt_17)
    jt_18 = jr_newArray(2)
    jr_aput(jt_18, 0, 1)
    jr_aput(jt_18, 1, 1)
    jr_aput(jt_21, 18, jt_18)
    jt_19 = jr_newArray(2)
    jr_aput(jt_19, 0, 2)
    jr_aput(jt_19, 1, 1)
    jr_aput(jt_21, 19, jt_19)
    jt_20 = jr_newArray(2)
    jr_aput(jt_20, 0, 1000)
    jr_aput(jt_20, 1, 1000)
    jr_aput(jt_21, 20, jt_20)
    jr_aput(jt_22, 0, jt_21)
    HealthVectorData__sv_points = jt_22
    Return 0
    Return 0
End Function
Function HealthVectorData__initFields%(this%)
    Return 0
    Return 0
End Function
Function HealthVectorData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return HealthVectorData__initFields(this)
    Return 0
End Function
Function HealthVectorData__new_0%()
    Local this%
    HealthVectorData__clinit()
    this = jnew(jcid_HealthVectorData, jsize_HealthVectorData)
    HealthVectorData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

