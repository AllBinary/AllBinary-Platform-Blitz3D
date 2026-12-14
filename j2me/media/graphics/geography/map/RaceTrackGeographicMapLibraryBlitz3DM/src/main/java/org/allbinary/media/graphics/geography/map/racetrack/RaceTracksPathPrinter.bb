; jpackage org.allbinary.media.graphics.geography.map.racetrack
; jclass RaceTracksPathPrinter extends Object
Global RaceTracksPathPrinter__sinit% = 0
Function RaceTracksPathPrinter__clinit%()
    If (RaceTracksPathPrinter__sinit <> 0) Then
        Return 0
    EndIf
    RaceTracksPathPrinter__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function RaceTracksPathPrinter__initFields%(this%)
    Return 0
    Return 0
End Function
Function RaceTracksPathPrinter__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return RaceTracksPathPrinter__initFields(this)
    Return 0
End Function
Function RaceTracksPathPrinter__new_0%()
    Local this%
    RaceTracksPathPrinter__clinit()
    this = jnew(jcid_RaceTracksPathPrinter, jsize_RaceTracksPathPrinter)
    RaceTracksPathPrinter__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RaceTracksPathPrinter__m_printPath_1__pO%(this%, p_list%)
    Local l_list%, l_size%, l_index%, jfirst_N67053%, l_anyType%
    l_list = p_list
    l_size = jm_size_0(l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N67053 = 1
    Repeat
        If (Not jfirst_N67053) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N67053 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_anyType = jm_get_1__hI(l_list, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_2c7088df6d49add1)), jm_toString_0(l_anyType)), jr_str(jls_616cc2f80e5fb298))), this, jr_str(jls_3df239ed55b417a8))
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
Function RaceTracksPathPrinter__m_printPaths_1__pO%(this%, p_list%)
    Local l_list%, l_size%, l_index%, jfirst_N67383%
    l_list = p_list
    l_size = jm_size_0(l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N67383 = 1
    Repeat
        If (Not jfirst_N67383) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N67383 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jr_println(jm_toString_0(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_8bd1a8bd5e18ab78)), l_index), jgetf_COLON_SEP(CommonLabels__s_getInstance_0()))))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_printPath_1__hO__xBasicArrayList(this, jm_get_1__hI(l_list, l_index))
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
; jstr jls_2c7088df6d49add1 "pathList.add(cellPositionFactory.getInstance"
; jstr jls_3df239ed55b417a8 "printPath"
; jstr jls_616cc2f80e5fb298 ");"
; jstr jls_8bd1a8bd5e18ab78 " Path "

