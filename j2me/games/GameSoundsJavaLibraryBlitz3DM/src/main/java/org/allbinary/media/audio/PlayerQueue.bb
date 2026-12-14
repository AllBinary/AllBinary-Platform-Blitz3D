; jpackage org.allbinary.media.audio
; jclass PlayerQueue extends Object
; jfield PlayerQueue commonStrings list max
Global PlayerQueue__sinit% = 0
Global PlayerQueue__sv_TOTAL% = 0
Function PlayerQueue__sget_TOTAL%()
    PlayerQueue__clinit()
    Return PlayerQueue__sv_TOTAL
    Return 0
End Function
Function PlayerQueue__sset_TOTAL%(v%)
    PlayerQueue__clinit()
    PlayerQueue__sv_TOTAL = v
    Return v
    Return 0
End Function
Function PlayerQueue__clinit%()
    If (PlayerQueue__sinit <> 0) Then
        Return 0
    EndIf
    PlayerQueue__sinit = 1
    Object__clinit()
    PlayerQueue__sv_TOTAL = jr_str(jls_bbfb87893c632312)
    Return 0
    Return 0
End Function
Function PlayerQueue__initFields%(this%)
    PlayerQueue__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PlayerQueue__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PlayerQueue__init_1%(this%, p_max%)
    Local l_max%
    l_max = p_max
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PlayerQueue__initFields(this)
    PlayerQueue__uset_max(this, l_max)
    Return 0
    Return 0
End Function
Function PlayerQueue__new_1%(p_max%)
    Local this%
    PlayerQueue__clinit()
    this = jnew(jcid_PlayerQueue, jsize_PlayerQueue)
    PlayerQueue__init_1(this, p_max)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PlayerQueue__m_add_1__pO%(this%, p_sound%)
    Local l_sound%, jt_0%, l_e%
    l_sound = p_sound
    Repeat
        If (jm_contains_1__hO__xSound(PlayerQueue__uget_list(this), l_sound) = 0) Then
            jm_add_1__hO__xSound(PlayerQueue__uget_list(this), l_sound)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        PreLogUtil__s_put_3__hSOS(jgetf_EXCEPTION(PlayerQueue__uget_commonStrings(this)), this, jgetf_ADD(PlayerQueue__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PlayerQueue__m_process_0%(this%)
    Local l_sound%, l_played%, jt_0%, l_e%, l_resource%
    l_sound = NoSound__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_played = 0
        If (jm_size_0(PlayerQueue__uget_list(this)) > 0) Then
            l_sound = jm_removeAt_1__hI(PlayerQueue__uget_list(this), 0)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_sound <> 0) Then
                jm_start_0(jm_getPlayerP_0(l_sound))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            While (jm_size_0(PlayerQueue__uget_list(this)) > PlayerQueue__uget_max(this))
                jm_removeAt_1__hI(PlayerQueue__uget_list(this), 0)
                If (jexc <> 0) Then
                    Exit
                EndIf
            Wend
            If (jexc <> 0) Then
                Exit
            EndIf
            l_played = 1
        EndIf
        Return l_played
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_resource = jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_sound <> 0) Then
            l_resource = jm_getResource_0(l_sound)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_EXCEPTION_LABEL(PlayerQueue__uget_commonStrings(this))), l_resource)), this, jgetf_PROCESS(PlayerQueue__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PlayerQueue__m_clear_0%(this%)
    jm_clear_0(PlayerQueue__uget_list(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PlayerQueue__m_toString_0%(this%)
    Return jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), PlayerQueue__sget_TOTAL()), jm_size_0(PlayerQueue__uget_list(this))))
    Return 0
    Return 0
End Function
; jstr jls_bbfb87893c632312 "Sounds In Queue: "

