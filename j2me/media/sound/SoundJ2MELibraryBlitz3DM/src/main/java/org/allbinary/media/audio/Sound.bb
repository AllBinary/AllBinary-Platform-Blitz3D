; jpackage org.allbinary.media.audio
; jclass Sound extends Object implements SoundInterface Runnable
; jfield Sound resource player
Global Sound__sinit% = 0
Function Sound__clinit%()
    If (Sound__sinit <> 0) Then
        Return 0
    EndIf
    Sound__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Sound__initFields%(this%)
    Sound__uset_player(this, NoPlayer__sget_NO_PLAYER())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Sound__init_1%(this%, p_resource%)
    Local l_resource%
    l_resource = p_resource
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Sound__initFields(this)
    Sound__uset_resource(this, l_resource)
    Return 0
    Return 0
End Function
Function Sound__new_1%(p_resource%)
    Local this%
    Sound__clinit()
    this = jnew(jcid_Sound, jsize_Sound)
    Sound__init_1(this, p_resource)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Sound__m_getResource_0%(this%)
    Return Sound__uget_resource(this)
    Return 0
    Return 0
End Function
Function Sound__m_getPlayerP_0%(this%)
    Return Sound__uget_player(this)
    Return 0
    Return 0
End Function
Function Sound__m_setPlayerP_1__pO%(this%, p_player%)
    Local l_player%
    l_player = p_player
    Sound__uset_player(this, l_player)
    Return 0
    Return 0
End Function
Function Sound__m_init_0%(this%)
    Return 0
    Return 0
End Function
Function Sound__m_getDuration_0%(this%)
    Return ($FFFFFFFF)
    Return 0
    Return 0
End Function
Function Sound__m_run_0%(this%)
    Local jt_0%, l_e%, l_commonStrings%
    Repeat
        jm_start_0(Sound__uget_player(this))
        If (jexc <> 0) Then
            Exit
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
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        PreLogUtil__s_put_3__hSOS(jgetf_EXCEPTION(l_commonStrings), this, jgetf_RUN(l_commonStrings))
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

